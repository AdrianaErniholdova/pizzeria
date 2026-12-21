package sk.ukf.pizzeria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sk.ukf.pizzeria.entity.Address;

import java.util.List;
import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Long> {

    List<Address> findByUserIdAndDeletedAtIsNullOrderByDefaultAddressDescIdAsc(Long userId);

    List<Address> findByUserIdAndDefaultAddressTrueAndDeletedAtIsNull(Long userId);

    Optional<Address> findFirstByUserIdAndDeletedAtIsNullOrderByIdAsc(Long userId);

    Optional<Address> findByIdAndDeletedAtIsNull(Long id);

    boolean existsByIdAndUserIdAndDeletedAtIsNull(Long id, Long userId);
}
