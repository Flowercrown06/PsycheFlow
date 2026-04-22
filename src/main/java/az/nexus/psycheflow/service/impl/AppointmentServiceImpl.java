package az.nexus.psycheflow.service.impl;

import az.nexus.psycheflow.dto.request.AppointmentRequest;
import az.nexus.psycheflow.dto.response.AppointmentResponse;
import az.nexus.psycheflow.entity.Appointment;
import az.nexus.psycheflow.entity.Psychologist;
import az.nexus.psycheflow.enums.AppointmentStatus;
import az.nexus.psycheflow.exception.ResourceNotFoundException;
import az.nexus.psycheflow.mapper.AppointmentMapper;
import az.nexus.psycheflow.repository.AppointmentRepository;
import az.nexus.psycheflow.repository.PsychologistRepository;
import az.nexus.psycheflow.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PsychologistRepository psychologistRepository;
    private final AppointmentMapper appointmentMapper;

    @Override
    @Transactional
    public AppointmentResponse createAppointment(AppointmentRequest request) {
        Psychologist psychologist = psychologistRepository.findById(request.psychologistId())
                .orElseThrow(() -> new ResourceNotFoundException("Psixoloq tapılmadı! ID: " + request.psychologistId()));

        Appointment appointment = appointmentMapper.toEntity(request, psychologist);
        Appointment saved = appointmentRepository.save(appointment);

        return appointmentMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponse> getAllAppointments() {
        return appointmentRepository.findAll().stream()
                .map(appointmentMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void cancelAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Görüş tapılmadı! ID: " + id));

        appointment.setStatus(AppointmentStatus.CANCELLED);

        appointmentRepository.save(appointment);
    }
}