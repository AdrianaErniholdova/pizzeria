package sk.ukf.pizzeria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sk.ukf.pizzeria.entity.Tag;

import java.util.List;
import java.util.Optional;

public interface TagRepository extends JpaRepository<Tag, Long> {

    List<Tag> findByDeletedAtIsNullOrderByNameAsc();

    Optional<Tag> findBySlugAndDeletedAtIsNull(String slug);
}
