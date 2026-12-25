package vn.soa.report.api;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import vn.soa.report.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Map;
@RestController @RequestMapping("/reports") @SecurityRequirement(name="Bearer Authentication")
public class ReportController {
 private final OrderReportRepository orders; private final ProductReportRepository products;
 public ReportController(OrderReportRepository o,ProductReportRepository p){orders=o;products=p;}
 public record OrderReportRequest(@NotNull Long orderId,@NotNull BigDecimal totalRevenue,@NotNull BigDecimal totalCost){}
 public record ProductReportRequest(@NotNull Long orderReportId,@NotNull Long productId,@Min(0) Integer totalSold,@NotNull BigDecimal revenue,@NotNull BigDecimal cost){}
 @GetMapping("/orders") @Operation(summary="Danh sách báo cáo đơn hàng") public Object orderReports(){return orders.findAll();}
 @GetMapping("/orders/{id}") @Operation(summary="Chi tiết báo cáo đơn hàng") public Object orderReport(@PathVariable Long id){return orders.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND));}
 @PostMapping("/orders") @Operation(summary="Tạo báo cáo đơn hàng") public Object createOrder(@Valid @RequestBody OrderReportRequest r){OrderReport x=new OrderReport();x.setOrderId(r.orderId());x.setTotalRevenue(r.totalRevenue());x.setTotalCost(r.totalCost());x.setTotalProfit(r.totalRevenue().subtract(r.totalCost()));return orders.save(x);}
 @DeleteMapping("/orders/{id}") @Operation(summary="Xóa báo cáo đơn hàng") public Object deleteOrder(@PathVariable Long id){orders.delete(orders.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND)));return Map.of("message","Đã xóa báo cáo đơn hàng");}
 @GetMapping("/products") @Operation(summary="Danh sách báo cáo sản phẩm") public Object productReports(){return products.findAll();}
 @GetMapping("/products/{id}") @Operation(summary="Chi tiết báo cáo sản phẩm") public Object productReport(@PathVariable Long id){return products.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND));}
 @PostMapping("/products") @Operation(summary="Tạo báo cáo sản phẩm") public Object createProduct(@Valid @RequestBody ProductReportRequest r){ProductReport x=new ProductReport();x.setOrderReportId(r.orderReportId());x.setProductId(r.productId());x.setTotalSold(r.totalSold());x.setRevenue(r.revenue());x.setCost(r.cost());x.setProfit(r.revenue().subtract(r.cost()));return products.save(x);}
 @DeleteMapping("/products/{id}") @Operation(summary="Xóa báo cáo sản phẩm") public Object deleteProduct(@PathVariable Long id){products.delete(products.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND)));return Map.of("message","Đã xóa báo cáo sản phẩm");}
}
