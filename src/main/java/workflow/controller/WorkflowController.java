package workflow.controller;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.client.WorkflowStub;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import workflow.MyWorkflow;
import workflow.dto.MyInput;

import java.util.UUID;

@RestController
@RequestMapping("/api/workflows")
public class WorkflowController {

    private final WorkflowClient workflowClient;
    @Value("${temporal.task-queue}") String taskQueue;

    public WorkflowController(WorkflowClient workflowClient) {
        this.workflowClient = workflowClient;
    }

    @PostMapping("/my-workflow/start")
    public ResponseEntity<StartWorkflowResponse> start(@RequestBody MyInput input) {
        WorkflowOptions options = WorkflowOptions.newBuilder()
                .setTaskQueue(taskQueue)
                .setWorkflowId("my-workflow-" + UUID.randomUUID())
                .build();

        MyWorkflow workflow = workflowClient.newWorkflowStub(MyWorkflow.class, options);
        WorkflowClient.start(workflow::run, input);
        WorkflowStub untyped = WorkflowStub.fromTyped(workflow);
        String workflowId = untyped.getExecution().getWorkflowId();

        return ResponseEntity.accepted()
                .body(new StartWorkflowResponse(workflowId));
    }
}
