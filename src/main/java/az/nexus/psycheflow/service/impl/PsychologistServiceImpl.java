package az.nexus.psycheflow.service.impl;

import az.nexus.psycheflow.dto.request.PsychologistRequest;
import az.nexus.psycheflow.dto.response.PsychologistResponse;
import az.nexus.psycheflow.entity.Psychologist;
import az.nexus.psycheflow.exception.ResourceNotFoundException; // Custom exception əlavə olundu
import az.nexus.psycheflow.mapper.PsychologistMapper;
import az.nexus.psycheflow.repository.PsychologistRepository;
import az.nexus.psycheflow.service.PsychologistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class PsychologistServiceImpl implements PsychologistService {

    private final PsychologistRepository psychologistRepository;
    private final PsychologistMapper psychologistMapper;

    @Override
    @Transactional(readOnly = true)
    public List<PsychologistResponse> getAllPsychologists() {
        return psychologistRepository.findAll()
                .stream()
                .map(psychologistMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PsychologistResponse> getPsychologistById(Long id) {
        return Optional.of(psychologistRepository.findById(id)
                .map(psychologistMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Psixoloq tapılmadı! ID: " + id)));
    }

    @Override
    @Transactional
    public PsychologistResponse savePsychologist(PsychologistRequest request) {
         Psychologist entity = psychologistMapper.toEntity(request);
        Psychologist savedEntity = psychologistRepository.save(entity);
        return psychologistMapper.toResponse(savedEntity);
    }

    @Override
    @Transactional
    public void deletePsychologist(Long id) {
         if (!psychologistRepository.existsById(id)) {
            throw new ResourceNotFoundException("Silmək istədiyiniz psixoloq tapılmadı! ID: " + id);
        }
        psychologistRepository.deleteById(id);
    }
}