package vn.soa.report.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="product_reports")
public class ProductReport {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long orderReportId; private Long productId; private Integer totalSold;
 @Column(precision=10,scale=2) private BigDecimal revenue;
 @Column(precision=10,scale=2) private BigDecimal cost;
 @Column(precision=10,scale=2) private BigDecimal profit;
 public Long getId(){return id;} public Long getOrderReportId(){return orderReportId;} public Long getProductId(){return productId;}
 public Integer getTotalSold(){return totalSold;} public BigDecimal getRevenue(){return revenue;} public BigDecimal getCost(){return cost;} public BigDecimal getProfit(){return profit;}
 public void setOrderReportId(Long v){orderReportId=v;} public void setProductId(Long v){productId=v;} public void setTotalSold(Integer v){totalSold=v;}
 public void setRevenue(BigDecimal v){revenue=v;} public void setCost(BigDecimal v){cost=v;} public void setProfit(BigDecimal v){profit=v;}
}
