package com.chis.user_service.domain.user;

import com.chis.user_service.shared.domain.DomainEntity;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class User extends DomainEntity<UserId> {

    private final String firstName;
    private final String lastName;
    private final String email;
    private final String address;
    private final boolean alerting;
    private final double energyAlertThreshold;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public User(UserId id, String firstName, String lastName, String email,
                String address, boolean alerting, double energyAlertThreshold,
                LocalDateTime createdAt, LocalDateTime updatedAt) {
        super(id);
        this.firstName = Objects.requireNonNull(firstName, "firstName cannot be null");
        this.lastName = Objects.requireNonNull(lastName, "lastName cannot be null");
        this.email = Objects.requireNonNull(email, "email cannot be null");
        this.address = Objects.requireNonNull(address, "address cannot be null");
        this.alerting = alerting;
        this.energyAlertThreshold = energyAlertThreshold;
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt cannot be null");
        this.updatedAt = updatedAt;
    }

    public static User of(UserId id, String firstName, String lastName, String email,
                          String address, boolean alerting, double energyAlertThreshold,
                          LocalDateTime createdAt, LocalDateTime updatedAt) {
        return new User(id, firstName, lastName, email, address, alerting, energyAlertThreshold, createdAt, updatedAt);
    }

    public static User of(String firstName, String lastName, String email,
                          String address, boolean alerting, double energyAlertThreshold,
                          LocalDateTime createdAt, LocalDateTime updatedAt) {
        return new User(UserId.create(), firstName, lastName, email, address, alerting, energyAlertThreshold, createdAt, updatedAt);
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public boolean isAlerting() {
        return alerting;
    }

    public double getEnergyAlertThreshold() {
        return energyAlertThreshold;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", address='" + address + '\'' +
                ", alerting=" + alerting +
                ", energyAlertThreshold=" + energyAlertThreshold +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
