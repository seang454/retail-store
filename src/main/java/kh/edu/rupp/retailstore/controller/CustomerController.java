package kh.edu.rupp.retailstore.controller;

import kh.edu.rupp.retailstore.dto.customer.CustomerCreateRequest;
import kh.edu.rupp.retailstore.dto.customer.CustomerResponse;
import kh.edu.rupp.retailstore.service.serviceInterface.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/customers")
public class CustomerController {
    private final CustomerService customerService;

    @GetMapping
    public List<CustomerResponse> getAllCustomers(){
        return customerService.getAllCustomers();
    }

    @GetMapping("/slug")
    public List<CustomerResponse> searchCustomerBySlug(@RequestParam String slug){
        return customerService.searchCustomerBySlug(slug);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{uuid}")
    public void deleteCustomerByCustomerId(@PathVariable String uuid){
        customerService.deleteCustomerByCustomerId(uuid);
    }

}
