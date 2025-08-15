package kh.edu.rupp.retailstore.service.imp;

import kh.edu.rupp.retailstore.domain.Customer;
import kh.edu.rupp.retailstore.domain.User;
import kh.edu.rupp.retailstore.dto.customer.CustomerCreateRequest;
import kh.edu.rupp.retailstore.dto.customer.CustomerResponse;
import kh.edu.rupp.retailstore.mapper.CustomerMapper;
import kh.edu.rupp.retailstore.repository.CustomerRepository;
import kh.edu.rupp.retailstore.repository.UserRepository;
import kh.edu.rupp.retailstore.service.serviceInterface.CustomerService;
import kh.edu.rupp.retailstore.util.GenerateSlugWithName;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final UserRepository userRepository;
    private final CustomerMapper customerMapper;
    private final CustomerRepository customerRepository;

    @Override
    public List<CustomerResponse> getAllCustomers() {
        List<Customer> customerList = customerRepository.findAllByIsDeletedFalse();
        if (customerList.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NO_CONTENT, "No customers found");
        }
        return customerList.stream().map(customerMapper::fromCustomer).collect(Collectors.toList());
    }

    @Override
    public List<CustomerResponse> searchCustomerBySlug(String slug) {
        List<Customer> customerList = customerRepository.findBySlugContainingAndIsDeletedFalse(slug);
        return customerList.stream().map(customerMapper::fromCustomer).collect(Collectors.toList());
    }

    @Override
    public void deleteCustomerByCustomerId(String uuid) {
        Customer customer = customerRepository.findByUuidAndIsDeletedFalse(uuid).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Customer can not be deleted"));
        customer.setDeleted(true);
        customerRepository.save(customer);
    }
}
