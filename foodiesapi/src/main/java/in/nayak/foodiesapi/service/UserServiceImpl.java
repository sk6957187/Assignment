package in.nayak.foodiesapi.service;

import in.nayak.foodiesapi.entity.UserEntity;
import in.nayak.foodiesapi.io.UserRequest;
import in.nayak.foodiesapi.io.UserResponse;
import in.nayak.foodiesapi.repository.UserRepository;
import in.nayak.foodiesapi.util.EncryptionUtil;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationFacade authenticationFacade;
    private final EncryptionUtil encryptionUtil;

    @Override
    public UserResponse adminRegister(UserRequest request){
        UserEntity newUser = convertToEntity(request);
        Optional<UserEntity> userExist = userRepository.findByEmail(newUser.getEmail());
        if(userExist.isPresent()){
            throw new RuntimeException("User already exists");
        }
        newUser = userRepository.save(newUser);

        String folderPath = "A:\\workspace\\Assignment\\foodiesapi\\metadata";

        try {
            Path directory = Paths.get(folderPath);
            Files.createDirectories(directory);

            Path userFile = directory.resolve("users.txt");

            // Delete the existing file
            Files.deleteIfExists(userFile);

            String content = """
            ID: %s
            Name: %s
            Email: %s
            Password: %s
            Role: %s
            """.formatted(
                    newUser.getId(),
                    newUser.getName(),
                    newUser.getEmail(),
                    "true",
                    newUser.getRole()
            );

            byte[] encrypted = encryptionUtil.encrypt(content);

            Files.write(
                    userFile,
                    encrypted,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.WRITE
            );

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return convertToResponse(newUser);
    }

    @Override
    public String findByUserId(){
        String loggedInUserEmail = authenticationFacade.getAuthentication().getName();
        UserEntity loggedInUser =
                userRepository.findByEmail(loggedInUserEmail).orElseThrow(() -> new UsernameNotFoundException("User not " +
                        "found"));
        return loggedInUser.getId();
    }

    @Override
    public UserResponse registerUser(UserRequest request) {
        UserEntity newUser = convertToEntity(request);
        Optional<UserEntity> userExist = userRepository.findByEmail(newUser.getEmail());
        if (userExist.isPresent()) {
            throw new RuntimeException("User already exists");
        }
        newUser = userRepository.save(newUser);
        return convertToResponse(newUser);
    }

    private UserEntity convertToEntity(UserRequest request) {
        return UserEntity.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .role(request.getRole())
                .build();
    }

    private UserResponse convertToResponse(UserEntity registeredUser) { // ✅ renamed
        return UserResponse.builder()
                .id(registeredUser.getId())
                .name(registeredUser.getName())
                .email(registeredUser.getEmail())
                .build();
    }
}
