
package com.increff.training.controller;
import com.increff.training.dto.ClientDto;
import com.increff.training.model.data.ClientData;
import com.increff.training.model.form.ClientForm;
import com.increff.training.utils.ApiException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api
@RestController
@RequestMapping("/api/clients")
public class ClientController {
    @Autowired
    private ClientDto clientDto;

    @ApiOperation("adds a client")
    @RequestMapping(method = RequestMethod.POST)
    public void add(@RequestBody ClientForm client) throws ApiException {
        clientDto.add(client);
    }

    @ApiOperation("updates a client")
    @RequestMapping(path = "/{id}", method = RequestMethod.PUT)
    public void update(@PathVariable Integer id,  @RequestBody ClientForm client) throws ApiException{
        clientDto.update(id, client);
    }

    @ApiOperation("gets all the client")
    @RequestMapping(method = RequestMethod.GET)
    public List<ClientData> getAll(@RequestParam Integer page, @RequestParam Integer size){
        return clientDto.getAll(page, size);
    }

    @RequestMapping(path = "/{id}" , method = RequestMethod.GET)
    public ClientData getById(@PathVariable Integer id) throws ApiException{
        return clientDto.getById(id);
    }

    @RequestMapping(path = "/get-total-count", method = RequestMethod.GET)
    public Long getTotalCount(){
        return clientDto.getTotalCount();
    }

    @RequestMapping(path = "/search-by-name", method = RequestMethod.GET)
    public List<String> searchByName(@RequestParam Integer page, @RequestParam Integer size, @RequestParam String name){
        return clientDto.searchByName(page, size, name);
    }
}
