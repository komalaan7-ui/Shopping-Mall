package net.codejava;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CustomerController {

    @Autowired
    private CustomerService service;

    @GetMapping("/customers")
    public List<Customer> list() {
        return service.listAll();
    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> get(@PathVariable Integer id) {

        try {
            Customer customer = service.get(id);
            return new ResponseEntity<Customer>(customer, HttpStatus.OK);

        } catch (NoSuchElementException e) {
            return new ResponseEntity<Customer>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/customers")
    public void add(@RequestBody Customer customer) {
        service.save(customer);
    }

    @PutMapping("/customers/{id}")
    public ResponseEntity<?> update(@RequestBody Customer customer,
                                    @PathVariable Integer id) {

        try {
            Customer existCustomer = service.get(id);
            service.save(customer);

            return new ResponseEntity<>(HttpStatus.OK);

        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/customers/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
