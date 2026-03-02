package workflow.activities;

import io.temporal.activity.ActivityInterface;

@ActivityInterface
public interface MyActivities {
    String step1(String userId);
    String step2(String fromStep1);
}
