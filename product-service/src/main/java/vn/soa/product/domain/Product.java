package vn.soa.product.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(columnDefinition="TEXT") private String description;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal price;
 @Column(nullable=false) private Integer quantity;
 private LocalDateTime createdAt; private LocalDateTime updatedAt;
 @PrePersist void create(){createdAt=LocalDateTime.now();updatedAt=createdAt;}
 @PreUpdate void update(){updatedAt=LocalDateTime.now();}
 public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;}
 public BigDecimal getPrice(){return price;} public Integer getQuantity(){return quantity;}
 public void setName(String v){name=v;} public void setDescription(String v){description=v;}
 public void setPrice(BigDecimal v){price=v;} public void setQuantity(Integer v){quantity=v;}
}
