package com.axs.readycash.user.repository;

import com.axs.readycash.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
