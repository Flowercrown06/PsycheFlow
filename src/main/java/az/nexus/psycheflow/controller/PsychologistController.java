package az.nexus.psycheflow.controller;

import az.nexus.psycheflow.dto.request.PsychologistRequest;
import az.nexus.psycheflow.dto.response.ApiResponse;
import az.nexus.psycheflow.dto.response.PsychologistResponse;
import az.nexus.psycheflow.service.PsychologistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/psychologists")
@RequiredArgsConstructor
public class PsychologistController {

    private final PsychologistService psychologistService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PsychologistResponse>>> getAll() {
        List<PsychologistResponse> psychologists = psychologistService.getAllPsychologists();
        return ResponseEntity.ok(ApiResponse.success(psychologists, "Psixoloqların siyahısı gətirildi."));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PsychologistResponse>> getById(@PathVariable Long id) {
        return psychologistService.getPsychologistById(id)
                .map(response -> ResponseEntity.ok(ApiResponse.success(response, "Psixoloq tapıldı.")))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error("Psixoloq tapılmadı!")));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PsychologistResponse>> create(@RequestBody @Valid PsychologistRequest request) {
        PsychologistResponse response = psychologistService.savePsychologist(request);
        return new ResponseEntity<>(
                ApiResponse.success(response, "Psixoloq uğurla qeydiyyata alındı."),
                HttpStatus.CREATED
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        psychologistService.deletePsychologist(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Psixoloq sistemdən silindi."));
    }
}