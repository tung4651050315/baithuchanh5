package vn.soa.order.api;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import vn.soa.order.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import java.util.Map;
@RestController @RequestMapping("/order_items") @SecurityRequirement(name="Bearer Authentication")
public class OrderItemController {
 private final OrderItemRepository repo; public OrderItemController(OrderItemRepository r){repo=r;}
 @GetMapping @Operation(summary="Danh sách chi tiết đơn hàng") public Object all(){return repo.findAll();}
 @GetMapping("/{id}") @Operation(summary="Chi tiết một mặt hàng") public Object one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND));}
 @PostMapping @Operation(summary="Tạo chi tiết đơn hàng") public Object create(@RequestBody OrderItem item){item.setTotalPrice(item.getUnitPrice().multiply(java.math.BigDecimal.valueOf(item.getQuantity())));return repo.save(item);}
 @PutMapping("/{id}") @Operation(summary="Cập nhật chi tiết đơn hàng") public Object update(@PathVariable Long id,@RequestBody OrderItem input){OrderItem x=(OrderItem)one(id);x.setQuantity(input.getQuantity());x.setUnitPrice(input.getUnitPrice());x.setTotalPrice(x.getUnitPrice().multiply(java.math.BigDecimal.valueOf(x.getQuantity())));return repo.save(x);}
 @DeleteMapping("/{id}") @Operation(summary="Xóa chi tiết đơn hàng") public Object delete(@PathVariable Long id){repo.delete((OrderItem)one(id));return Map.of("message","Đã xóa chi tiết đơn hàng");}
}
