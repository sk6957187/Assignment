package com.nayak.oauth.config;

import com.nayak.oauth.entity.GithubOauth;
import com.nayak.oauth.entity.GoogleOauth;
import com.nayak.oauth.service.CustomOAuth2UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.InMemoryClientRegistrationRepository;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.oidc.IdTokenClaimNames;
import org.springframework.security.web.SecurityFilterChain;

import java.io.IOException;

@Configuration
public class SecurityConfig {

    private final CustomOAuth2UserService customOAuth2UserService;
    private final ReadExternalConfig readExternalConfig;

    public SecurityConfig(CustomOAuth2UserService customOAuth2UserService, ReadExternalConfig readExternalConfig) {
        this.customOAuth2UserService = customOAuth2UserService;
        this.readExternalConfig = readExternalConfig;
    }

//    clientRegistrationRepository method required for manually registered in Google
//    when credential write inside application.properties file that time not required
@Bean
public ClientRegistrationRepository clientRegistrationRepository() throws IOException {

    GoogleOauth googleOauth = readExternalConfig.readGoogleOauth();
    GithubOauth githubOauth = readExternalConfig.readGithubOauth();

    ClientRegistration google =
            ClientRegistration.withRegistrationId("google")
                    .clientId(googleOauth.getClientId())
                    .clientSecret(googleOauth.getClientSecret())
                    .scope(googleOauth.getScope())
                    .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                    .redirectUri("{baseUrl}/login/oauth2/code/{registrationId}")
                    .authorizationUri("https://accounts.google.com/o/oauth2/v2/auth")
                    .tokenUri("https://oauth2.googleapis.com/token")
                    .userInfoUri("https://openidconnect.googleapis.com/v1/userinfo")
                    .userNameAttributeName(IdTokenClaimNames.SUB)
                    .clientName("Google")
                    .build();

    ClientRegistration github =
            ClientRegistration.withRegistrationId("github")
                    .clientId(githubOauth.getClientId())
                    .clientSecret(githubOauth.getClientSecret())
                    .scope("read:user", "user:email")
                    .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                    .redirectUri("{baseUrl}/login/oauth2/code/{registrationId}")
                    .authorizationUri("https://github.com/login/oauth/authorize")
                    .tokenUri("https://github.com/login/oauth/access_token")
                    .userInfoUri("https://api.github.com/user")
                    .userNameAttributeName("id")
                    .clientName("GitHub")
                    .build();

    return new InMemoryClientRegistrationRepository(google, github);
}

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/").permitAll()
                        .anyRequest().authenticated()
                )
                .oauth2Login(oauth -> oauth
                        .userInfoEndpoint(userInfo ->
                                userInfo.userService(customOAuth2UserService)
                        )
                );

        return http.build();
    }
}