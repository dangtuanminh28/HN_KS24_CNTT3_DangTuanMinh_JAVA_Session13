import java.util.LinkedList;

class EmergencyRoom {
    private LinkedList<String> queue = new LinkedList<>();

    // Chèn cuối hàng
    public void patientCheckIn(String name) {
        queue.addLast(name);
    }

    // Chèn đầu hàng
    public void emergencyCheckIn(String name) {
        queue.addFirst(name);
    }

    public void treatPatient() {
        if (queue.isEmpty()) {
            System.out.println("Ko có bệnh nhân.");
            return;
        }

        // Lấy và xóa bệnh nhân ở đầu
        String currentPatient = queue.removeFirst();

        // Kiểm tra bệnh nhân
        if (currentPatient.equals("C")) {
            System.out.println("Đang cấp cứu: " + currentPatient);
        } else {
            System.out.println("Đang khám: " + currentPatient);
        }
    }
}
public class Bai4 {
    public static void main(String[] args) {
            EmergencyRoom er = new EmergencyRoom();

            er.patientCheckIn("A");
            er.patientCheckIn("B");
            er.emergencyCheckIn("C");

            er.treatPatient();
            er.treatPatient();
            er.treatPatient();
        }
}