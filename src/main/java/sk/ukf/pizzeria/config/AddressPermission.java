package sk.ukf.pizzeria.config;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import sk.ukf.pizzeria.repository.AddressRepository;

@Component
public class AddressPermission {

    private final AddressRepository addressRepository;

    public AddressPermission(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    public boolean checkOwner(Long addressId, Authentication authentication) {
        validateAddressId(addressId);

        Long userId = getUserId(authentication);

        if (!isOwner(addressId, userId)) {
            throw new AccessDeniedException("Nemáte oprávnenie upravovať túto adresu.");
        }

        return true;
    }

    private void validateAddressId(Long addressId) {
        if (addressId == null) {
            throw new AccessDeniedException("Neplatná adresa.");
        }
    }

    private boolean isOwner(Long addressId, Long userId) {
        if (userId == null) {
            return false;
        }
        return addressRepository.existsByIdAndUserIdAndDeletedAtIsNull(addressId, userId);
    }

    private Long getUserId(Authentication authentication) {
        if (authentication == null ||
                !(authentication.getPrincipal() instanceof UserPrincipal principal)) {
            return null;
        }
        return principal.getId();
    }
}
