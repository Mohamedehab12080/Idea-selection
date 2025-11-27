package com.eelu.select.idea.Idea.selector.repository.Jpa;

import com.eelu.select.idea.Idea.selector.model.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByEmail(String email);

    @Query("SELECT a FROM Admin a WHERE a.email = :email AND a.password = :password")
    Optional<Admin> findByEmailAndPassword(@Param("email") String email, @Param("password") String password);

    boolean existsByEmail(String email);
}