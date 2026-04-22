//package edu.sjsu.cmpe172.starterdemo.service;
//
//import edu.sjsu.cmpe172.starterdemo.model.Appointment;
//import edu.sjsu.cmpe172.starterdemo.repository.AppointmentRepository;
//import org.springframework.stereotype.Service;
//
//@Service
//public class AppointmentService {
//
//    private final AppointmentRepository repo;
//
//    public AppointmentService(AppointmentRepository repo) {
//        this.repo = repo;
//    }
//
//    public void cancelAppointment(Long id) {
//        repo.deleteById(id); // or mark status = CANCELLED
//    }
//
//    public Appointment getById(Long id) {
//        return repo.findById(id).orElseThrow();
//    }
//
//    public void updateAppointment(Long id, Appointment updated) {
//        Appointment existing = repo.findById(id).orElseThrow();
//
//        existing.setFullName(updated.getFullName());
//        existing.setPhoneNumber(updated.getPhoneNumber());
//        existing.setEmailAddress(updated.getEmailAddress());
//        existing.setCity(updated.getCity());
//        existing.setDescription(updated.getDescription());
//        existing.setDate(updated.getDate());
//        existing.setTime(updated.getTime());
//        existing.setDurationMinutes(updated.getDurationMinutes());
//
//        repo.save(existing);
//    }
//}
