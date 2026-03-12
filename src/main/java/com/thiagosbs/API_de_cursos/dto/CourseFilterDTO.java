package com.thiagosbs.API_de_cursos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseFilterDTO {

    private String name;
    private String category;
}
