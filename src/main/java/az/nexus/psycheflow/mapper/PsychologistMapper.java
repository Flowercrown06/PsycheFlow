package az.nexus.psycheflow.mapper;
import az.nexus.psycheflow.dto.request.PsychologistRequest;
import az.nexus.psycheflow.dto.response.PsychologistResponse;
import az.nexus.psycheflow.entity.Psychologist;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PsychologistMapper {


    Psychologist toEntity(PsychologistRequest request);

    PsychologistResponse toResponse(Psychologist entity);
}