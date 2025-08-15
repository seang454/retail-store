package kh.edu.rupp.retailstore.mapper;

import kh.edu.rupp.retailstore.domain.Customer;
import kh.edu.rupp.retailstore.dto.customer.CustomerCreateRequest;
import kh.edu.rupp.retailstore.dto.customer.CustomerResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerResponse fromCustomer(Customer customer);

    Customer toCustomer(CustomerCreateRequest customerCreateRequest);
}
