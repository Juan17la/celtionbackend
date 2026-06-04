package com.disenofinal.celtion.entity;

import com.disenofinal.celtion.enums.DiasSemanaEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "disponibilidades_servicio")
public class DisponibilidadServicio {
    @Id
    private String id;
    private String servicioId;
    private List<DiasSemanaEnum> diasSemana;
}
