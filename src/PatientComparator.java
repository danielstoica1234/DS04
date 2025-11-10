import java.util.Comparator;

public class PatientComparator implements Comparator<Patient> {

    @Override
    public int compare(Patient p1, Patient p2) {
        int comp = Integer.compare(p1.getSeverityLevel(), p2.getSeverityLevel());
        if (comp == 0) {
            return Integer.compare(p2.getArrivalTime(), p1.getArrivalTime());
        }
        return comp;
    }
}
