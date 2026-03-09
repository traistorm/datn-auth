package vnpt.tech.umgr.endpoints;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vnpt.tech.constants.Constants;
import vnpt.tech.umgr.endpoints.vm.LoginVM;
import vnpt.tech.umgr.models.User;
import vnpt.tech.umgr.repositories.UserRepository;
import vnpt.tech.umgr.services.AuthService;
import vnpt.tech.constants.UserConstant;
import vnpt.tech.umgr.services.UserService;
import vnpt.tech.umgr.utils.SecurityUtils;

import java.util.Set;

/**
 * Created by quocvi3t on 11/17/17.
 */
@RestController
@RequestMapping("/auth/api/auth")
public class AuthEndpoint {
    private final AuthService authService;
    private UserRepository userRepository;

    @Autowired
    public void setUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Autowired
    public AuthEndpoint(AuthService authService) {
        this.authService = authService;
    }

    @RequestMapping(path = "/token", method = RequestMethod.POST)
    public ResponseEntity<JWTToken> token(@RequestBody LoginVM loginVM) {
        String token = this.authService.token(loginVM.getAccount(),loginVM.getPassword(),loginVM.getRememberMe());
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add(UserConstant.AUTH_HEADER_STRING,"Bearer " + token);
        JWTToken jwtToken = new JWTToken(token);
        return new ResponseEntity<JWTToken>(jwtToken,httpHeaders, HttpStatus.OK);
    }

    @RequestMapping(path = "/switch-user", method = RequestMethod.GET)
    public ResponseEntity<JWTToken> switchUser(@RequestParam("account") String account) {
        String token = this.authService.token(account);
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add(UserConstant.AUTH_HEADER_STRING,"Bearer " + token);
        JWTToken jwtToken = new JWTToken(token);
        return new ResponseEntity<JWTToken>(jwtToken,httpHeaders, HttpStatus.OK);
    }

    /**
     * API cung cấp cho APT GW trigger validate token. token sẽ được validate trong method doFilter của JwtFilter class
     */
    @RequestMapping(path = "/validate-token", method = RequestMethod.POST)
    public ResponseEntity<String> validateToken() {
        if(this.authService.validateToken()) {
            return ResponseEntity.status(HttpStatus.OK).body(null);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
    }

    @RequestMapping(path = "/logout", method = RequestMethod.GET)
    public User logout() {
//        if(!this.authService.validateToken()) {
//            throw new RuntimeException("Invalid access token!");
//        }
//        String account = SecurityUtils.getCurrentUserLogin();
//        return this.userRepository.findFirstByEmailIgnoreCase(account);
        return new User();
    }

    /**
     * Object to return as body in JWT Authentication.
     */
    static class JWTToken {

        private String idToken;

        JWTToken(String idToken) {
            this.idToken = idToken;
        }

        @JsonProperty("id_token")
        String getIdToken() {
            return idToken;
        }

        void setIdToken(String idToken) {
            this.idToken = idToken;
        }
    }
}
