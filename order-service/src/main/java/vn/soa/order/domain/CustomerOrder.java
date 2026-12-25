package vn.soa.order.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="orders")
public class CustomerOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String customerName; private String customerEmail;
 @Column(precision=10,scale=2) private BigDecimal totalAmount;
 private String status; private LocalDateTime createdAt; private LocalDateTime updatedAt;
 @PrePersist void create(){createdAt=LocalDateTime.now();updatedAt=createdAt;}
 @PreUpdate void update(){updatedAt=LocalDateTime.now();}
 public Long getId(){return id;} public String getCustomerName(){return customerName;} public String getCustomerEmail(){return customerEmail;}
 public BigDecimal getTotalAmount(){return totalAmount;} public String getStatus(){return status;}
 public void setCustomerName(String v){customerName=v;} public void setCustomerEmail(String v){customerEmail=v;}
 public void setTotalAmount(BigDecimal v){totalAmount=v;} public void setStatus(String v){status=v;}
}
