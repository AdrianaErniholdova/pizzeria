package sk.ukf.pizzeria.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.ukf.pizzeria.dto.profile.AddressForm;
import sk.ukf.pizzeria.entity.Address;
import sk.ukf.pizzeria.entity.User;
import sk.ukf.pizzeria.exception.ResourceNotFoundException;
import sk.ukf.pizzeria.repository.AddressRepository;
import sk.ukf.pizzeria.repository.UserRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public AddressService(AddressRepository addressRepository, UserRepository userRepository) {
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    @PreAuthorize("hasRole('CUSTOMER') and @userPermission.checkSelf(#userId, authentication)")
    public List<Address> findAddresses(Long userId) {
        return addressRepository.findByUserIdAndDeletedAtIsNullOrderByDefaultAddressDescIdAsc(userId);
    }

    @PreAuthorize("hasRole('CUSTOMER') and @addressPermission.checkOwner(#addressId, authentication)")
    public AddressForm findAddressForm(Long addressId) {
        Address address = findActiveAddress(addressId);

        AddressForm form = new AddressForm();
        form.setId(address.getId());
        form.setStreet(address.getStreet());
        form.setHouseNumber(address.getHouseNumber());
        form.setCity(address.getCity());
        form.setZipCode(address.getZipCode());
        form.setDefaultAddress(address.isDefaultAddress());

        return form;
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and @userPermission.checkSelf(#userId, authentication)")
    public void createAddress(Long userId, AddressForm form) {
        User user = userRepository.findByIdAndDeletedAtIsNull(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Používateľ s ID " + userId + " neexistuje"));

        boolean first = addressRepository
                .findFirstByUserIdAndDeletedAtIsNullOrderByIdAsc(userId)
                .isEmpty();

        Address address = new Address();
        address.setUser(user);
        fillAddress(address, form);

        if (first || form.isDefaultAddress()) {
            clearDefault(userId);
            address.setDefaultAddress(true);
        }

        addressRepository.save(address);
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and @addressPermission.checkOwner(#addressId, authentication)")
    public void updateAddress(Long addressId, AddressForm form) {
        Address address = findActiveAddress(addressId);

        fillAddress(address, form);

        if (form.isDefaultAddress() && !address.isDefaultAddress()) {
            clearDefault(address.getUser().getId());
            address.setDefaultAddress(true);
        }
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and @addressPermission.checkOwner(#addressId, authentication)")
    public void setDefaultAddress(Long addressId) {
        Address address = findActiveAddress(addressId);

        clearDefault(address.getUser().getId());
        address.setDefaultAddress(true);
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and @addressPermission.checkOwner(#addressId, authentication)")
    public void deleteAddress(Long addressId) {
        Address address = findActiveAddress(addressId);
        Long userId = address.getUser().getId();
        boolean wasDefault = address.isDefaultAddress();

        address.setDefaultAddress(false);
        address.softDelete();
        addressRepository.flush();

        if (wasDefault) {
            addressRepository.findFirstByUserIdAndDeletedAtIsNullOrderByIdAsc(userId)
                    .ifPresent(next -> next.setDefaultAddress(true));
        }
    }

    private void fillAddress(Address address, AddressForm form) {
        address.setStreet(form.getStreet());
        address.setHouseNumber(form.getHouseNumber());
        address.setCity(form.getCity());
        address.setZipCode(form.getZipCode());
    }

    private void clearDefault(Long userId) {
        addressRepository.findByUserIdAndDefaultAddressTrueAndDeletedAtIsNull(userId)
                .forEach(existing -> existing.setDefaultAddress(false));
        addressRepository.flush();
    }

    private Address findActiveAddress(Long addressId) {
        return addressRepository.findByIdAndDeletedAtIsNull(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Adresa s ID " + addressId + " neexistuje"));
    }
}
