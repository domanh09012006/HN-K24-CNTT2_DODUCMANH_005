package org.example.btkt.repository;

import org.example.btkt.entity.Project;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByProjectNameContainingIgnoreCaseOrClientContainingIgnoreCase(String projectName, String client, Sort sort);
}