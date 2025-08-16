package com.sable.sable.auth.adapter.out.persistence;

import com.sable.sable.auth.adapter.out.persistence.entity.UserEntity;
import com.sable.sable.auth.adapter.out.persistence.mapper.UserMapper;
import com.sable.sable.auth.adapter.out.persistence.repository.UserJpaRepository;
import com.sable.sable.auth.domain.model.User;
import com.sable.sable.auth.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

    @Override
    public Optional<User> findByUsername(String username) {
        return userJpaRepository.findByUsername(username).map(userMapper::toDomain);
    }

    @Override
    public User save(User user) {
        UserEntity userEntity = userMapper.toEntity(user);
        UserEntity savedEntity = userJpaRepository.save(userEntity);
        return userMapper.toDomain(savedEntity);
    }
}
