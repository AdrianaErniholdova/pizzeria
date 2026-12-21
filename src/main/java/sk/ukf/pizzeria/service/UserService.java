package sk.ukf.pizzeria.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.ukf.pizzeria.dto.auth.RegistrationForm;
import sk.ukf.pizzeria.dto.profile.ChangePasswordForm;
import sk.ukf.pizzeria.dto.profile.ProfileForm;
import sk.ukf.pizzeria.entity.Role;
import sk.ukf.pizzeria.entity.User;
import sk.ukf.pizzeria.exception.EmailAlreadyExistsException;
import sk.ukf.pizzeria.exception.InvalidPasswordException;
import sk.ukf.pizzeria.exception.PasswordMismatchException;
import sk.ukf.pizzeria.exception.ResourceNotFoundException;
import sk.ukf.pizzeria.repository.RoleRepository;
import sk.ukf.pizzeria.repository.UserRepository;

@Service
@Transactional(readOnly = true)
public class UserService {
    
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void register(RegistrationForm form) {
        if (form.getPassword() != null && form.getConfirmPassword() != null
                && !form.getPassword().equals(form.getConfirmPassword())) {
            throw new PasswordMismatchException();
        }

        if (userRepository.existsByEmail(form.getEmail())) {
            throw new EmailAlreadyExistsException(form.getEmail());
        }

        Role customerRole = roleRepository.findByName("ROLE_CUSTOMER")
                .orElseThrow(() -> new IllegalStateException("Rola ROLE_CUSTOMER neexistuje."));

        User user = new User();
        user.setFirstName(form.getFirstName());
        user.setLastName(form.getLastName());
        user.setEmail(form.getEmail());
        user.setPhone(form.getPhone().replace(" ", ""));
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.getRoles().add(customerRole);

        userRepository.save(user);
    }

    @PreAuthorize("hasRole('CUSTOMER') and @userPermission.checkSelf(#userId, authentication)")
    public ProfileForm findProfileForm(Long userId) {
        User user = findActiveUser(userId);

        ProfileForm form = new ProfileForm();
        form.setFirstName(user.getFirstName());
        form.setLastName(user.getLastName());
        form.setPhone(user.getPhone());

        return form;
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and @userPermission.checkSelf(#userId, authentication)")
    public void updateProfile(Long userId, ProfileForm form) {
        User user = findActiveUser(userId);

        user.setFirstName(form.getFirstName());
        user.setLastName(form.getLastName());
        user.setPhone(form.getPhone());
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and @userPermission.checkSelf(#userId, authentication)")
    public void changePassword(Long userId, ChangePasswordForm form) {
        User user = findActiveUser(userId);

        if (!passwordEncoder.matches(form.getCurrentPassword(), user.getPassword())) {
            throw new InvalidPasswordException();
        }

        if (form.getNewPassword() != null && form.getConfirmNewPassword() != null
                && !form.getNewPassword().equals(form.getConfirmNewPassword())) {
            throw new PasswordMismatchException();
        }

        user.setPassword(passwordEncoder.encode(form.getNewPassword()));
    }

    private User findActiveUser(Long userId) {
        return userRepository.findByIdAndDeletedAtIsNull(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Používateľ s ID " + userId + " neexistuje"));
    }
}
