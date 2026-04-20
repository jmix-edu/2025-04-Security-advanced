package com.company.jmixpmsecurity.security;

import com.company.jmixpmsecurity.entity.Notification;
import com.company.jmixpmsecurity.entity.Task;
import com.company.jmixpmsecurity.entity.dashboard.DashboardProject;
import io.jmix.security.model.EntityAttributePolicyAction;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.ResourceRole;

@ResourceRole(name = "Test", code = TestRole.CODE, scope = "UI")
public interface TestRole {
    String CODE = "test";

    @EntityPolicy(entityClass = Notification.class, actions = {EntityPolicyAction.READ, EntityPolicyAction.UPDATE})
    void notification();

    @EntityAttributePolicy(entityClass = DashboardProject.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = DashboardProject.class, actions = EntityPolicyAction.ALL)
    void dashboardProject();

    @EntityAttributePolicy(entityClass = Task.class, attributes = "*", action = EntityAttributePolicyAction.VIEW)
    @EntityPolicy(entityClass = Task.class, actions = EntityPolicyAction.READ)
    void task();
}