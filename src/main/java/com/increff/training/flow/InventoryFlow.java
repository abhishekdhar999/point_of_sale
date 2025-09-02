
package com.increff.training.flow;

import com.increff.training.api.InventoryApi;
import com.increff.training.api.ProductApi;
import com.increff.training.pojo.ProductPojo;
import com.increff.training.utils.ApiException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.media.jai.operator.ErodeDescriptor;
import java.util.Objects;

@Component
@Transactional(rollbackFor = ApiException.class)
public class InventoryFlow {
    @Autowired
    private ProductApi productApi;

    public ProductPojo getProductByBarcode(String barcode) throws ApiException{
        ProductPojo productPojo = productApi.getByBarcode(barcode);
        if(Objects.isNull(productPojo)){
            throw new ApiException("Barcode doesn't exists.");
        }
        return productPojo;
    }

    public ProductPojo getProductByProductId(Integer productId) throws ApiException {
        return productApi.getById(productId);
    }

}
