package vn.soa.product.api;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import vn.soa.product.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Map;
@RestController @RequestMapping("/products") @SecurityRequirement(name="Bearer Authentication")
public class ProductController {
 private final ProductRepository repo;
 public ProductController(ProductRepository r){repo=r;}
 public record ProductRequest(@NotBlank String name,String description,@NotNull @DecimalMin("0.0") BigDecimal price,@NotNull @Min(0) Integer quantity){}
 @GetMapping @Operation(summary="Danh sách sản phẩm") public Object all(){return repo.findAll();}
 @GetMapping("/{id}") @Operation(summary="Chi tiết sản phẩm") public Object one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND,"Không tìm thấy sản phẩm"));}
 @PostMapping @Operation(summary="Thêm sản phẩm") public ResponseEntity<?> create(@Valid @RequestBody ProductRequest r){Product p=new Product();apply(p,r);return ResponseEntity.status(201).body(repo.save(p));}
 @PutMapping("/{id}") @Operation(summary="Cập nhật sản phẩm") public Object update(@PathVariable Long id,@Valid @RequestBody ProductRequest r){Product p=(Product)one(id);apply(p,r);return repo.save(p);}
 @DeleteMapping("/{id}") @Operation(summary="Xóa sản phẩm") public Object delete(@PathVariable Long id){repo.delete((Product)one(id));return Map.of("message","Đã xóa sản phẩm");}
 @PatchMapping("/{id}/stock") @Operation(summary="Điều chỉnh tồn kho (dùng cho Order Service)") public Object stock(@PathVariable Long id,@RequestParam @Min(0) Integer quantity){Product p=(Product)one(id);p.setQuantity(quantity);return repo.save(p);}
 private void apply(Product p,ProductRequest r){p.setName(r.name());p.setDescription(r.description());p.setPrice(r.price());p.setQuantity(r.quantity());}
}
