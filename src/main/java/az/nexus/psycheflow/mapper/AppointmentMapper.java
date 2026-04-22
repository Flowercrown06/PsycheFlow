package az.nexus.psycheflow.mapper;

import az.nexus.psycheflow.dto.request.AppointmentRequest;
import az.nexus.psycheflow.dto.response.AppointmentResponse;
import az.nexus.psycheflow.entity.Appointment;
import az.nexus.psycheflow.entity.Psychologist;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AppointmentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", expression = "java(az.nexus.psycheflow.enums.AppointmentStatus.PENDING)")
    @Mapping(target = "psychologist", source = "psychologist")
    @Mapping(target = "clientName", source = "request.clientName")
    @Mapping(target = "clientEmail", source = "request.clientEmail")
    @Mapping(target = "appointmentDate", source = "request.appointmentDate")
    Appointment toEntity(AppointmentRequest request, Psychologist psychologist);

    @Mapping(target = "psychologistName", source = "psychologist.fullName")
    AppointmentResponse toResponse(Appointment entity);
}