package com.example.usermang.Repository;

import com.example.usermang.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {


    User findUserById(Integer id);

    User findUserByUsernameAndPassword(String username, String password);





    @Query("select u from User u where u.email = ?1")
    User getUserByEmailJPQL(String email);


    @Query("select u from User u where u.role = ?1")
    List<User> getUsersByRoleJPQL(String role);


    @Query("select u from User u where u.age >= ?1")
    List<User> getUsersByAgeJPQL(Integer age);
}
