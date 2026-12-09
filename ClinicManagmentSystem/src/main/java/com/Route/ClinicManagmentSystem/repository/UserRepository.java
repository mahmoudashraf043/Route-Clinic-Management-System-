package com.Route.ClinicManagmentSystem.repository;

import com.Route.ClinicManagmentSystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<User,Long> {

    User findByName(String name);

    @Query(value = "select * from clinc_user where name = :name and email=:email" , nativeQuery = true)
    User findByEmailAndName(String email , String name);

    boolean existsByEmail(String email);
}
