package com.dailycodebuffer.spring_data_jpa.dtos;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.*;

import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@Data
@NoArgsConstructor
@Builder
public class RoleDTO {
    private UUID id;
    private String name;

}
