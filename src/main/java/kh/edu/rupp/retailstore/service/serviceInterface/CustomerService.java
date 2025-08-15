package kh.edu.rupp.retailstore.service.serviceInterface;

import kh.edu.rupp.retailstore.dto.customer.CustomerCreateRequest;
import kh.edu.rupp.retailstore.dto.customer.CustomerResponse;

import java.util.List;

public interface CustomerService {
    List<CustomerResponse> getAllCustomers();
    List<CustomerResponse> searchCustomerBySlug(String slug);
    void deleteCustomerByCustomerId(String uuid);
}
