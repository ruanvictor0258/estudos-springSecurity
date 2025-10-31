package security.demo.controller;


import jakarta.validation.Valid;
import org.apache.catalina.User;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import security.demo.confing.TokenService;
import security.demo.repository.UserRepository;
import security.demo.user.AuthenticationDTO;
import security.demo.user.LoginResponseDTO;
import security.demo.user.RegistreDTO;
import security.demo.user.Usuario;

@RestController
@RequestMapping("auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository repository;
    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody @Valid AuthenticationDTO body){
        var usernamePassword = new UsernamePasswordAuthenticationToken(body.login(), body.password());
        var auth = authenticationManager.authenticate(usernamePassword);

        var token = tokenService.generateToken((Usuario) auth.getPrincipal());

        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    @PostMapping("/registrar")
    public ResponseEntity registrar(@RequestBody @Valid RegistreDTO body){
                if(this.repository.findByLogin(body.login()) != null) return ResponseEntity.badRequest().build();

                String encryptedPassword = new BCryptPasswordEncoder().encode(body.password());

                Usuario newUser = new Usuario(body.login(), encryptedPassword, body.role());
                this.repository.save(newUser);
                return ResponseEntity.ok().build();
    }
}
