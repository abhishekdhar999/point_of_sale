
package com.increff.training.dto;

import com.increff.training.api.OrderApi;
import com.increff.training.flow.OrderFlow;
import com.increff.training.model.data.ErrorData;
import com.increff.training.model.data.OrderData;
import com.increff.training.model.data.OrderError;
import com.increff.training.model.data.OrderItemData;
import com.increff.training.model.form.OrderFilters;
import com.increff.training.model.form.OrderItemForm;
import com.increff.training.pojo.OrderItemPojo;
import com.increff.training.pojo.OrderPojo;
import com.increff.training.utils.ApiException;
import com.increff.training.utils.UtilMethods;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class OrderDto {
    @Autowired
    private OrderApi orderApi;

    @Autowired
    private OrderFlow orderFlow;

    public ErrorData<OrderError> create(List<OrderItemForm> orderItemFormList){

        List<OrderError> orderErrorList = UtilMethods.validateOrderFormList(orderItemFormList);
        List<OrderItemPojo> orderItemPojoList = DtoHelper.convertOrderFormListToOrderItemPojoList(orderItemFormList);
        List<String> barcodeList = orderItemFormList.stream().map(OrderItemForm::getBarcode).collect(Collectors.toList());
        if(!orderErrorList.isEmpty()){
            ErrorData<OrderError> errorData = new ErrorData<>();
            errorData.setErrorList(orderErrorList);
            return errorData;
        }
        ErrorData<OrderError> orderErrorData = orderFlow.create(orderItemPojoList, barcodeList);
        return orderErrorData;
    }

    public OrderData getOrderDetails(Integer orderId) throws ApiException {
        OrderPojo orderPojo = orderFlow.getOrderById(orderId);
        List<OrderItemPojo> orderItemPojoList = orderFlow.getOrderItemsByOrderId(orderId);
        List<OrderItemData> orderItemDataList = DtoHelper.convertOrderItemPojoListToOrderItemDataList(orderItemPojoList);
        return DtoHelper.convertToOrderData(orderPojo, orderItemDataList);
    }

    public void makeOrderInvoiced(Integer id) throws ApiException {
        orderApi.makeOrderInvoiced(id);
    }

    public List<OrderData> getAll(OrderFilters orderFilters) throws ApiException{
        List<OrderPojo> orderPojoList = orderFlow.getAllOrders(orderFilters);
        List<OrderData> orderDataList = new ArrayList<>();
        for(OrderPojo orderPojo: orderPojoList){
            List<OrderItemPojo> orderItemPojoList = orderFlow.getOrderItemsByOrderId(orderPojo.getId());
            List<OrderItemData> orderItemDataList = DtoHelper.convertOrderItemPojoListToOrderItemDataList(orderItemPojoList);
            orderDataList.add(DtoHelper.convertToOrderData(orderPojo, orderItemDataList));
        }
        return orderDataList;
    }

    public Long getTotalCount(OrderFilters orderFilters) {
        return orderApi.getTotalCount(orderFilters);
    }
}
