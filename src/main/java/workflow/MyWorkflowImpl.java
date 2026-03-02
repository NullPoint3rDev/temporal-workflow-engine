package workflow;

import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;
import workflow.activities.MyActivities;
import workflow.dto.MyInput;

import java.time.Duration;

public class MyWorkflowImpl implements MyWorkflow {

    private final MyActivities activities = Workflow.newActivityStub(
            MyActivities.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofSeconds(30))
                    .build());

    @Override
    public String run(MyInput input) {
        String step1Result = activities.step1(input.userId());
        String step2Result = activities.step2(step1Result);
        return step2Result;
    }
}
