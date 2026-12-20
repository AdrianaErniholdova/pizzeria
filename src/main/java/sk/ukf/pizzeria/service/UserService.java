package sk.ukf.pizzeria.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.ukf.pizzeria.dto.auth.RegistrationForm;
import sk.ukf.pizzeria.entity.Role;
import sk.ukf.pizzeria.entity.User;
import sk.ukf.pizzeria.exception.EmailAlreadyExistsException;
import sk.ukf.pizzeria.exception.PasswordMismatchException;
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
}
