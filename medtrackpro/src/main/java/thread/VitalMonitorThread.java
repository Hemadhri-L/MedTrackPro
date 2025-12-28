package thread;

import model.Patient;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class VitalMonitorThread extends Thread {

    private List<Patient> patients;
    private DefaultTableModel tableModel;
    private Runnable onUpdate;
    private Random random = new Random();

    private static final long ALERT_INTERVAL = 30_000;
    private Map<Integer, Long> lastAlertTime = new HashMap<>();
    private Map<Integer, Integer> abnormalCounter = new HashMap<>();

    public VitalMonitorThread(List<Patient> patients,
                              DefaultTableModel tableModel,
                              Runnable onUpdate) {

        this.patients = patients;
        this.tableModel = tableModel;
        this.onUpdate = onUpdate;

        for (Patient p : patients) {
            lastAlertTime.put(p.getId(), 0L);
            abnormalCounter.put(p.getId(), 0);
        }
    }

    @Override
    public void run() {

        while (true) {
            try {
                Thread.sleep(3000);
                long now = System.currentTimeMillis();

                for (int i = 0; i < patients.size(); i++) {

                    Patient p = patients.get(i);

                    int heartRate = p.getHeartRate();
                    double temperature = p.getTemperature();
                    int spo2 = p.getSpo2();

                    heartRate += random.nextInt(5) - 2;
                    temperature += (random.nextDouble() - 0.5) * 0.2;
                    spo2 += random.nextInt(3) - 1;

                    heartRate = clamp(heartRate, 65, 100);
                    temperature = clampDouble(temperature, 36.2, 37.6);
                    spo2 = clamp(spo2, 95, 99);

                    if (abnormalCounter.get(p.getId()) > 0) {
                        heartRate = 112 + random.nextInt(10);
                        temperature = 38.2 + random.nextDouble() * 0.6;
                        spo2 = 90 + random.nextInt(3);
                        abnormalCounter.put(p.getId(), abnormalCounter.get(p.getId()) - 1);
                    } else if (random.nextInt(100) < 10) {
                        abnormalCounter.put(p.getId(), 3 + random.nextInt(3));
                    }

                    p.setHeartRate(heartRate);
                    p.setTemperature(Math.round(temperature * 10.0) / 10.0);
                    p.setSpo2(spo2);

                    boolean critical =
                            heartRate > 110 ||
                            temperature > 38.0 ||
                            spo2 < 93;

                    p.setStatus(critical ? "CRITICAL" : "NORMAL");

                    int row = i;

                    SwingUtilities.invokeLater(() -> {
                        tableModel.setValueAt(p.getHeartRate(), row, 2);
                        tableModel.setValueAt(p.getTemperature(), row, 3);
                        tableModel.setValueAt(p.getSpo2(), row, 4);
                        tableModel.setValueAt(p.getStatus(), row, 5);
                    });

                    if (critical) {
                        long last = lastAlertTime.get(p.getId());
                        if (now - last > ALERT_INTERVAL) {
                            showAlert(p);
                            lastAlertTime.put(p.getId(), now);
                        }
                    } else {
                        lastAlertTime.put(p.getId(), 0L);
                    }
                }

                if (onUpdate != null) {
                    SwingUtilities.invokeLater(onUpdate);
                }

            } catch (InterruptedException e) {
                break;
            }
        }
    }

    private void showAlert(Patient p) {
        SwingUtilities.invokeLater(() -> {

            // 🔔 SOUND ALERT
            Toolkit.getDefaultToolkit().beep();

            JOptionPane.showMessageDialog(
                    null,
                    "⚠ ABNORMAL READING ALERT ⚠\n\n"
                            + "Patient: " + p.getName() + "\n"
                            + "Heart Rate: " + p.getHeartRate() + "\n"
                            + "Temperature: " + p.getTemperature() + " °C\n"
                            + "SpO₂: " + p.getSpo2() + " %",
                    "Critical Condition Detected",
                    JOptionPane.WARNING_MESSAGE
            );
        });
    }

    private int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }

    private double clampDouble(double v, double min, double max) {
        return Math.max(min, Math.min(max, v));
    }
}
