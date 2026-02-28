package com.dailycodebuffer.spring_data_jpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="user_roles")
@Entity
public class Role{
    @Id
    private UUID id;
    @Column(unique = true, nullable = false)
    private String name;

}
