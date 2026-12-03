package com.nayak.oauth.service;

import com.nayak.oauth.entity.UserEntity;
import com.nayak.oauth.repsitery.UserRepository;
import lombok.NonNull;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService  {
    private final UserRepository userRepository;
    private final GithubEmailService githubEmailService;

    public CustomOAuth2UserService(UserRepository userRepository,
                                   GithubEmailService githubEmailService) {
        this.userRepository = userRepository;
        this.githubEmailService = githubEmailService;
    }


    @Override
    public OAuth2User loadUser(@NonNull OAuth2UserRequest userRequest) {

        OAuth2User oauthUser = super.loadUser(userRequest);

        String registrationId = userRequest.getClientRegistration().getRegistrationId();
        UserEntity user = null;

        if ("google".equals(registrationId)) {

            String name = oauthUser.getAttribute("name");
            String email = oauthUser.getAttribute("email");
            String picture = oauthUser.getAttribute("picture");
            String sub = oauthUser.getAttribute("sub");
            Boolean emailVerified = oauthUser.getAttribute("email_verified");

            user = userRepository.findByEmail(email)
                    .orElseGet(UserEntity::new);

            user.setName(name);
            user.setEmail(email);
            user.setPicture(picture);
            user.setSub(sub);
            user.setEmailVerified(emailVerified);
            user.setLoginThrough("GOOGLE");

        } else if ("github".equals(registrationId)) {
            String userEmail = null;

            if ("github".equals(registrationId)) {
                String accessToken = userRequest.getAccessToken().getTokenValue();
                userEmail = githubEmailService.getPrimaryEmail(accessToken);
            } else {

                userEmail = oauthUser.getAttribute("email");
            }

            String name = oauthUser.getAttribute("name");
//            String email = oauthUser.getAttribute(Useremail);
            String avatarUrl = oauthUser.getAttribute("avatar_url");
            Integer id = oauthUser.getAttribute("id");

            user = userRepository.findByEmail(userEmail)
                    .orElseGet(UserEntity::new);

            user.setName(name);
            user.setEmail(userEmail);
            user.setPicture(avatarUrl);
            user.setSub(String.valueOf(id));
            user.setLoginThrough("GITHUB");
            user.setEmailVerified(true); // GitHub doesn't provide this field

        } else {
            throw new IllegalArgumentException("Unsupported provider: " + registrationId);
        }

        userRepository.save(user);

        return oauthUser;
    }
}
