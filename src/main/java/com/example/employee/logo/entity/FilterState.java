package com.example.employee.logo.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Type;
import java.util.Map;
import  io.hypersistence.utils.hibernate.type.json.JsonType;




@Entity
@Table(name = "employee_filterstate_data")
@Data
@AllArgsConstructor
@RequiredArgsConstructor



public class FilterState {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id")
    private long id;

    @Type(JsonType.class)
    @Column(name = "filter_state", columnDefinition = "jsonb")
    private Map<String ,Object>filterState;
}
