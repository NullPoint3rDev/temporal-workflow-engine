package workflow.runner;

import io.temporal.client.WorkflowClient;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import workflow.MyWorkflowImpl;
import workflow.activities.MyActivitiesImpl;

@Component
public class TemporalWorkerRunner implements ApplicationRunner {

    @Value("${temporal.task-queue}") String taskQueue;
    private final WorkflowClient workflowClient;
    private final MyActivitiesImpl myActivities;

    public TemporalWorkerRunner(WorkflowClient workflowClient, MyActivitiesImpl myActivities) {
        this.workflowClient = workflowClient;
        this.myActivities = myActivities;
    }

    @Override
    public void run(ApplicationArguments args) {
        Thread workerThread = new Thread(() -> {
            WorkerFactory factory = WorkerFactory.newInstance(workflowClient);
            Worker worker = factory.newWorker(taskQueue);
            worker.registerWorkflowImplementationTypes(MyWorkflowImpl.class);
            worker.registerActivitiesImplementations(myActivities);
            factory.start();
        });
        workerThread.setName("temporal-worker");
        workerThread.setDaemon(false);
        workerThread.start();
    }
}
