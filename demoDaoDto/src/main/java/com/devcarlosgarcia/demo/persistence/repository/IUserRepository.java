package com.devcarlosgarcia.demo.persistence.repository;

import com.devcarlosgarcia.demo.persistence.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserRepository  extends CrudRepository<UserEntity, Long> {


}
