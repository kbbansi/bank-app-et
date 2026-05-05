package io.etranzact.BankApp.domain.repo;

import io.etranzact.BankApp.domain.entity.CustomerEntity;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerEntityRepo extends JpaRepository<CustomerEntity, Long> {
    Optional<Boolean> findByPhoneNumber(@NotNull(message = "Phone number is required")
                                        @Size(min = 10, max = 10, message = "Phone number must not be more or less than 10 characters long")
                                        String phoneNumber);

    Optional<CustomerEntity> findByCustomerID(@NotNull(message = "Customer ID is required")
                                            @Size(min = 2, message = "Customer ID must be at least 2 characters long")
                                            String customerId);
}
