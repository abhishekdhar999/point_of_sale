
package com.increff.training.model.data;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DailySalesReportData {
    private String date;
    private Integer invoicedOrdersCount;
    private Integer invoicedItemsCount;
    private Double totalRevenue;
}
