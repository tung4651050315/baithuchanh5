package vn.soa.auth.user;
import jakarta.persistence.*;
@Entity @Table(name="users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false, unique=true) private String username;
 @Column(nullable=false) private String password;
 public Long getId(){return id;} public String getUsername(){return username;} public String getPassword(){return password;}
 public void setUsername(String v){username=v;} public void setPassword(String v){password=v;}
}
