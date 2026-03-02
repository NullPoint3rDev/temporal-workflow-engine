package workflow;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;
import workflow.dto.MyInput;

@WorkflowInterface
public interface MyWorkflow {
    @WorkflowMethod
    String run(MyInput input);
}
