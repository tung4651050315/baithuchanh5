package vn.soa.report.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="orders_reports")
public class OrderReport {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long orderId;
 @Column(precision=10,scale=2) private BigDecimal totalRevenue;
 @Column(precision=10,scale=2) private BigDecimal totalCost;
 @Column(precision=10,scale=2) private BigDecimal totalProfit;
 public Long getId(){return id;} public Long getOrderId(){return orderId;} public BigDecimal getTotalRevenue(){return totalRevenue;}
 public BigDecimal getTotalCost(){return totalCost;} public BigDecimal getTotalProfit(){return totalProfit;}
 public void setOrderId(Long v){orderId=v;} public void setTotalRevenue(BigDecimal v){totalRevenue=v;} public void setTotalCost(BigDecimal v){totalCost=v;} public void setTotalProfit(BigDecimal v){totalProfit=v;}
}
