package com.lab.vetcare_v2.dto;

import com.lab.vetcare_v2.models.Appointment;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Getter
@Setter
public class AppointmentDto {

    private Long id;

    @NotNull(message = "Дата приёма обязательна")
    @PastOrPresent(message = "Дата приёма не может быть в будущем")
    private LocalDateTime date;

    @Size(max = 2000, message = "Заметки не могут превышать 2000 символов")
    private String notes;

    @Size(max = 500, message = "Диагноз не может превышать 500 символов")
    private String diagnosis;

    private Long animalId;

    public static AppointmentDto fromEntity(Appointment appointment) {
        AppointmentDto dto = new AppointmentDto();
        dto.setId(appointment.getAppointmentId());
        dto.setDate(appointment.getDate());
        dto.setNotes(appointment.getNotes());
        dto.setDiagnosis(appointment.getDiagnosis());
        if (appointment.getAnimal() != null) {
            dto.setAnimalId((long) Math.toIntExact(appointment.getAnimal().getAnimalId()));
        }
        return dto;
    }

    public static Appointment toEntity(AppointmentDto dto) {
        Appointment appointment = new Appointment();
        appointment.setAppointmentId(dto.getId());
        appointment.setDate(dto.getDate());
        appointment.setNotes(dto.getNotes());
        appointment.setDiagnosis(dto.getDiagnosis());
        return appointment;
    }
}
