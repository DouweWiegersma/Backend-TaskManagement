package nl.wiegersma.taskmanagement.service;
import lombok.RequiredArgsConstructor;
import nl.wiegersma.taskmanagement.dto.UserResponseDto;
import nl.wiegersma.taskmanagement.entity.Users;
import nl.wiegersma.taskmanagement.exceptions.RecordNotFoundException;
import nl.wiegersma.taskmanagement.mapper.UserMapper;
import nl.wiegersma.taskmanagement.repository.UserRepository;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@RequiredArgsConstructor
@Transactional
@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponseDto createUser(Jwt jwt){
        if( userRepository.findBySub(jwt.getSubject()).isPresent()){
            Users user = userRepository.findBySub(jwt.getSubject()).orElseThrow(() -> new RecordNotFoundException("can't find a record with sub: " + jwt.getSubject() ));
            return userMapper.toDto(user);
        } else{
            Users newUser = new Users();
            newUser.setSub(jwt.getSubject());
            newUser.setEMail(jwt.getClaimAsString("email"));
            newUser.setUserName(jwt.getClaimAsString("preferred_username"));
            Users saved = userRepository.save(newUser);
            return userMapper.toDto(saved);
        }
    }

    public UserResponseDto getUser(String sub){
        Users user = userRepository.findBySub(sub).orElseThrow(() -> new RecordNotFoundException("can't find a record with sub: " + sub));
        return userMapper.toDto(user);
    }


}
