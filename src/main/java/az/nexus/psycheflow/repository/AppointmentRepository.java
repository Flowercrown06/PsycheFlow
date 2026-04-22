package az.nexus.psycheflow.repository;


import az.nexus.psycheflow.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}