package com.company.jmixpmsecurity.repository;

import com.company.jmixpmsecurity.entity.Task;
import io.jmix.core.FetchPlan;
import io.jmix.core.repository.ApplyConstraints;
import io.jmix.core.repository.JmixDataRepository;

import java.util.List;
import java.util.UUID;

public interface TaskRepository extends JmixDataRepository<Task, UUID> {
    @Override
    @ApplyConstraints(value = false)
    List<Task> findAll(Iterable<UUID> uuids, FetchPlan fetchPlan);
}