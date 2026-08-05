package com.pb.user.User.Service.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.pb.user.User.Service.Entity.User;


public interface UserRepository extends JpaRepository<User, Long> {

}
