package com.chis.user_service.persistence.user;

import com.chis.user_service.domain.user.User;
import com.chis.user_service.domain.user.UserId;
import com.chis.user_service.persistence.user.entities.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserEntityMapper {

    @Mapping(target = "id", source = "id.value")
    UserEntity toEntity(User user);

    default User toDomain(UserEntity entity) {
        return User.of(
                UserId.of(entity.getId()),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getAddress(),
                entity.isAlerting(),
                entity.getEnergyAlertThreshold(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
