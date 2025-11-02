package com.alexandria.academic_management_system.repository;

import com.alexandria.academic_management_system.model.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
