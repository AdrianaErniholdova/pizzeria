package sk.ukf.pizzeria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sk.ukf.pizzeria.entity.Tag;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface TagRepository extends JpaRepository<Tag, Long> {

    List<Tag> findByDeletedAtIsNullOrderByNameAsc();

    List<Tag> findByDeletedAtIsNotNullOrderByNameAsc();

    List<Tag> findByIdInAndDeletedAtIsNull(Collection<Long> ids);

    Optional<Tag> findBySlugAndDeletedAtIsNull(String slug);

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

    boolean existsBySlug(String slug);
}
