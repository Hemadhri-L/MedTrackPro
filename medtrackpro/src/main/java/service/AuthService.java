package service;

import dao.DoctorDAO;
import model.Doctor;

public class AuthService {

    private static Doctor loggedInDoctor;
    private static final DoctorDAO doctorDAO = new DoctorDAO();

    public static boolean register(String username, String password) {
        return doctorDAO.registerDoctor(new Doctor(username, password));
    }

    public static boolean login(String username, String password) {
        Doctor doctor = doctorDAO.loginDoctor(username, password);
        if (doctor != null) {
            loggedInDoctor = doctor;
            return true;
        }
        return false;
    }

    public static Doctor getLoggedInDoctor() {
        return loggedInDoctor;
    }

    public static void logout() {
        loggedInDoctor = null;
    }
}
