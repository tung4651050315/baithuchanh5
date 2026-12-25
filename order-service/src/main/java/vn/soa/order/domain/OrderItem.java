package vn.soa.order.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="order_items")
public class OrderItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long orderId; private Long productId; private String productName; private Integer quantity;
 @Column(precision=10,scale=2) private BigDecimal unitPrice;
 @Column(precision=10,scale=2) private BigDecimal totalPrice;
 public Long getId(){return id;} public Long getOrderId(){return orderId;} public Long getProductId(){return productId;}
 public String getProductName(){return productName;} public Integer getQuantity(){return quantity;}
 public BigDecimal getUnitPrice(){return unitPrice;} public BigDecimal getTotalPrice(){return totalPrice;}
 public void setOrderId(Long v){orderId=v;} public void setProductId(Long v){productId=v;} public void setProductName(String v){productName=v;}
 public void setQuantity(Integer v){quantity=v;} public void setUnitPrice(BigDecimal v){unitPrice=v;} public void setTotalPrice(BigDecimal v){totalPrice=v;}
}
