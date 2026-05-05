package io.etranzact.BankApp.domain.repo;

import io.etranzact.BankApp.domain.entity.CustomerAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerAccountRepo extends JpaRepository<CustomerAccount, Long> {

    Optional<CustomerAccount> findByCustomerId(Long customerId);
}
