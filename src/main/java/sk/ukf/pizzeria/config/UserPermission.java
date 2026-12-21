package sk.ukf.pizzeria.config;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class UserPermission {

    public boolean checkSelf(Long userId, Authentication authentication) {
        Long currentUserId = getUserId(authentication);

        if (userId == null || currentUserId == null || !userId.equals(currentUserId)) {
            throw new AccessDeniedException("Nemáte oprávnenie upravovať tento profil.");
        }

        return true;
    }

    private Long getUserId(Authentication authentication) {
        if (authentication == null ||
                !(authentication.getPrincipal() instanceof UserPrincipal principal)) {
            return null;
        }
        return principal.getId();
    }
}
