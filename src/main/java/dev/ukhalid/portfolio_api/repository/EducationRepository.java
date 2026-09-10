package dev.ukhalid.portfolio_api.repository;

import dev.ukhalid.portfolio_api.model.Education;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EducationRepository extends CrudRepository<Education, Integer> {
}
