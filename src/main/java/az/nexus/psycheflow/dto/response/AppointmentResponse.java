package az.nexus.psycheflow.dto.response;

import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id,
        String clientName,
        LocalDateTime appointmentDate,
        String status,
        String psychologistName
) {}