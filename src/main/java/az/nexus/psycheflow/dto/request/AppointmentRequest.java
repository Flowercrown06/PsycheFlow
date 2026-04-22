package az.nexus.psycheflow.dto.request;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotBlank(message = "Müştəri adı boş ola bilməz")
        @Size(min = 2, max = 50, message = "Müştəri adı 2 ilə 50 simvol arası olmalıdır")
        String clientName,

        @NotBlank(message = "E-poçt boş ola bilməz")
        @Email(message = "Düzgün e-poçt formatı daxil edin")
        String clientEmail,

        @NotNull(message = "Görüş tarixi təyin edilməlidir")
        @Future(message = "Görüş tarixi keçmiş zaman ola bilməz")
        LocalDateTime appointmentDate,

        @NotNull(message = "Psixoloq seçilməlidir")
        Long psychologistId
) {}