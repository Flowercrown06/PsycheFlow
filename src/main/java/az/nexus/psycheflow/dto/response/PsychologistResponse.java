package az.nexus.psycheflow.dto.response;


public record PsychologistResponse(
        Long id,
        String fullName,
        String specialty,
        Integer experienceYears,
        String bio,
        Double rating
) {}