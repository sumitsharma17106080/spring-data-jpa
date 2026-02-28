package com.dailycodebuffer.spring_data_jpa.dtos;

import com.dailycodebuffer.spring_data_jpa.entities.Provider;
import com.dailycodebuffer.spring_data_jpa.entities.Role;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserDTO {


    private UUID id;
    private String email;
    private String name;
    private String password;
    private boolean enabled;
    private String gender;
    private String address;
    private Instant createdAt=Instant.now();
    private Instant updatedAt=Instant.now();
    private Provider provider=Provider.LOCAL;
    private Set<RoleDTO> roles=new HashSet<>();
}
