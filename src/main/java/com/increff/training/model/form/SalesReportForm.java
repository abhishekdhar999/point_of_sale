
package com.increff.training.model.form;

import com.increff.training.utils.Constants;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
public class SalesReportForm {
    private Integer page;
    private Integer size;
    private String startDate = Constants.MIN_DATE;
    private String endDate = ZonedDateTime.now().toString();
    private String client = "";
    private String productBarcode = "";
}
