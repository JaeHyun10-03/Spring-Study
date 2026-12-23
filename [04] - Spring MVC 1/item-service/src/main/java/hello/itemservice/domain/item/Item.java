package hello.itemservice.domain.item;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

//@Getter @Setter
@Data // Getter, Setter 다 만들어줌. -> 웬만하면 쓰지마. 위험해
public class Item {

    private Long id;
    private String itemName;
    private Integer price; // Null이 있을 수 있음
    private Integer quantity;  // Null이 있을 수 있음

    public Item() {
    }

    public Item(String itemName, Integer price, Integer quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }
}
