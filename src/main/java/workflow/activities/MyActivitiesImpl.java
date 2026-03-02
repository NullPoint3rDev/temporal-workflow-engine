package workflow.activities;

import org.springframework.stereotype.Component;

@Component
public class MyActivitiesImpl implements MyActivities{

    @Override
    public String step1(String userId) {
        return "done-step1-" + userId;
    }

    @Override
    public String step2(String fromStep1) {
        return "done-step2-" + fromStep1;
    }
}
