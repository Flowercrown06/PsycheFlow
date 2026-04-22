package az.nexus.psycheflow.service;

import az.nexus.psycheflow.dto.request.PsychologistRequest;
import az.nexus.psycheflow.dto.response.PsychologistResponse;
import java.util.List;
import java.util.Optional;

public interface PsychologistService {
     List<PsychologistResponse> getAllPsychologists();
     Optional<PsychologistResponse> getPsychologistById(Long id);
     PsychologistResponse savePsychologist(PsychologistRequest request);
     void deletePsychologist(Long id) ;
}
