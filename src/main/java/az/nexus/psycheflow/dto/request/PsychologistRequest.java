package az.nexus.psycheflow.dto.request;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;


public record PsychologistRequest(
        @NotBlank(message = "Tam ad boş ola bilməz")
        String fullName,

        @NotBlank(message = "İxtisas sahəsi boş ola bilməz")
        String specialty,

        @Min(value = 0, message = "Təcrübə ili mənfi ola bilməz")
        Integer experienceYears,

        String education,
        String bio
) {}