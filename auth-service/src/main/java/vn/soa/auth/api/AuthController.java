package vn.soa.auth.api;
import vn.soa.auth.user.*;
import vn.soa.auth.security.JwtService;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.Map;
@RestController @RequestMapping("/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthController(UserRepository u, PasswordEncoder e, JwtService j){users=u;encoder=e;jwt=j;}
 public record Credentials(@NotBlank String username,@NotBlank String password){}
 @PostMapping("/register") @Operation(summary="Đăng ký tài khoản")
 public ResponseEntity<?> register(@Valid @RequestBody Credentials c){
   if(users.findByUsername(c.username()).isPresent()) return ResponseEntity.status(409).body(Map.of("message","Tên đăng nhập đã tồn tại"));
   User u=new User();u.setUsername(c.username());u.setPassword(encoder.encode(c.password()));users.save(u);
   return ResponseEntity.status(201).body(Map.of("message","Đăng ký thành công","username",u.getUsername()));
 }
 @PostMapping("/login") @Operation(summary="Đăng nhập và nhận JWT")
 public ResponseEntity<?> login(@Valid @RequestBody Credentials c){
   var u=users.findByUsername(c.username());
   if(u.isEmpty() || !encoder.matches(c.password(),u.get().getPassword())) return ResponseEntity.status(401).body(Map.of("message","Sai tài khoản hoặc mật khẩu"));
   return ResponseEntity.ok(Map.of("token",jwt.generate(c.username()),"tokenType","Bearer"));
 }
 @GetMapping("/validate") @Operation(summary="Kiểm tra token hiện tại") @SecurityRequirement(name="Bearer Authentication")
 public Map<String,String> validate(org.springframework.security.core.Authentication a){return Map.of("username",a.getName(),"status","VALID");}
}
