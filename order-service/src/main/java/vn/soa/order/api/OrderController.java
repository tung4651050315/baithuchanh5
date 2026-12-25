package vn.soa.order.api;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import vn.soa.order.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.*;
@RestController @RequestMapping("/orders") @SecurityRequirement(name="Bearer Authentication")
public class OrderController {
 private final OrderRepository orders; private final OrderItemRepository items; private final RestClient http=RestClient.create();
 public OrderController(OrderRepository o,OrderItemRepository i){orders=o;items=i;}
 public record ItemRequest(@NotNull Long productId,@Min(1) Integer quantity){}
 public record CreateOrder(@NotBlank String customerName,@NotBlank String customerEmail,@NotEmpty List<@Valid ItemRequest> items){}
 @GetMapping @Operation(summary="Danh sách đơn hàng") public Object all(){return orders.findAll();}
 @GetMapping("/{id}") @Operation(summary="Chi tiết đơn hàng") public Object one(@PathVariable Long id){return orders.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND,"Không tìm thấy đơn hàng"));}
 @PostMapping @Operation(summary="Tạo đơn hàng và kiểm tra tồn kho qua Product Service") public ResponseEntity<?> create(@Valid @RequestBody CreateOrder req, jakarta.servlet.http.HttpServletRequest servletRequest){
   List<Map<String,Object>> products=new ArrayList<>(); BigDecimal total=BigDecimal.ZERO;
   String bearer=servletRequest.getHeader("Authorization");
   for(ItemRequest line:req.items()){
     Map p=http.get().uri("http://localhost:5001/products/"+line.productId()).header("Authorization",bearer).retrieve().body(Map.class);
     int stock=((Number)p.get("quantity")).intValue(); if(stock<line.quantity()) throw new org.springframework.web.server.ResponseStatusException(HttpStatus.BAD_REQUEST,"Không đủ tồn kho cho sản phẩm "+line.productId());
     BigDecimal price=new BigDecimal(p.get("price").toString()); total=total.add(price.multiply(BigDecimal.valueOf(line.quantity())));
     products.add(Map.of("data",p,"qty",line.quantity()));
   }
   CustomerOrder o=new CustomerOrder();o.setCustomerName(req.customerName());o.setCustomerEmail(req.customerEmail());o.setTotalAmount(total);o.setStatus("pending");orders.save(o);
   for(Map<String,Object> x:products){Map p=(Map)x.get("data");int qty=(Integer)x.get("qty");OrderItem it=new OrderItem();it.setOrderId(o.getId());it.setProductId(((Number)p.get("id")).longValue());it.setProductName((String)p.get("name"));it.setQuantity(qty);it.setUnitPrice(new BigDecimal(p.get("price").toString()));it.setTotalPrice(it.getUnitPrice().multiply(BigDecimal.valueOf(qty)));items.save(it);
     int remaining=((Number)p.get("quantity")).intValue()-qty;
     http.patch().uri("http://localhost:5001/products/"+it.getProductId()+"/stock?quantity="+remaining).header("Authorization",bearer).retrieve().toBodilessEntity();
   }
   return ResponseEntity.status(201).body(Map.of("order",o,"items",items.findByOrderId(o.getId())));
 }
 @PutMapping("/{id}") @Operation(summary="Cập nhật trạng thái đơn hàng") public Object status(@PathVariable Long id,@RequestParam String status){CustomerOrder o=orders.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND));if(!List.of("pending","completed","cancelled").contains(status))throw new org.springframework.web.server.ResponseStatusException(HttpStatus.BAD_REQUEST,"Trạng thái không hợp lệ");o.setStatus(status);return orders.save(o);}
 @DeleteMapping("/{id}") @Operation(summary="Xóa đơn hàng") public Object delete(@PathVariable Long id){CustomerOrder o=orders.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND));items.deleteAll(items.findByOrderId(id));orders.delete(o);return Map.of("message","Đã xóa đơn hàng");}
}
