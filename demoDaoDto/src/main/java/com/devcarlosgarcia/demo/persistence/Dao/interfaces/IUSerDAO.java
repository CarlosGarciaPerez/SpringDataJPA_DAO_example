package com.devcarlosgarcia.demo.persistence.Dao.interfaces;

import com.devcarlosgarcia.demo.persistence.entity.UserEntity;
import com.devcarlosgarcia.demo.presentation.dto.UserDTO;

import java.util.List;
import java.util.Optional;

public interface IUSerDAO {

    List<UserEntity> findAll();

    Optional<UserEntity> findById(Long id);
    void saveUser(UserEntity userEntity);
    void deleteUser(UserEntity userEntity);
    void updateUser(UserEntity userEntity);

}
