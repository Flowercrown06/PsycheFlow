package az.nexus.psycheflow.service;


import az.nexus.psycheflow.dto.request.AppointmentRequest;
import az.nexus.psycheflow.dto.response.AppointmentResponse;

import java.util.List;

public interface AppointmentService {
    AppointmentResponse createAppointment(AppointmentRequest request);
    List<AppointmentResponse> getAllAppointments();
    void cancelAppointment(Long id);
}
