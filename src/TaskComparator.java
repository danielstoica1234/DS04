import java.util.Comparator;

public class TaskComparator implements Comparator<Task> {

    @Override
    public int compare(Task t1, Task t2) {
        if (Integer.compare(t2.getPriorityLevel(), t1.getPriorityLevel()) == 0) {
            if (Integer.compare(t2.getEstimatedMinutes(), t1.getEstimatedMinutes()) == 0) {
                return t2.getTaskName().compareTo(t1.getTaskName());
            }
            return Integer.compare(t2.getEstimatedMinutes(), t1.getEstimatedMinutes());
        }
        return Integer.compare(t2.getPriorityLevel(), t1.getPriorityLevel());
    }
}
