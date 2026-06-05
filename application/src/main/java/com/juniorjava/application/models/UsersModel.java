package com.juniorjava.application.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.sql.Date;

import com.juniorjava.application.models.Gender.GENDER;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Table(name = "users")
public class UsersModel {
    @Id
    @Column (nullable=false, unique=true)
    private String nik;
    private String fullName;
    
    @Enumerated(EnumType.STRING)
    private GENDER gender;

    private Date birthDate;
    private String address;
    private String country;
}
