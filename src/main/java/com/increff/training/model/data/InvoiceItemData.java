
package com.increff.training.model.data;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InvoiceItemData {
    private String productName;
    private Integer quantity;
    private Double price;
    private Double total;
}
