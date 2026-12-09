package com.zorrodev.bpm.contract;

import com.zorrodev.bpm.contract.dto.BpmnErrorOutcomeDTO;
import com.zorrodev.bpm.contract.dto.CancelProcessInstanceDTO;
import com.zorrodev.bpm.contract.dto.ClaimTaskDTO;
import com.zorrodev.bpm.contract.dto.CompleteTaskDTO;
import com.zorrodev.bpm.contract.dto.FailServiceTaskDTO;
import com.zorrodev.bpm.contract.dto.IdDTO;
import com.zorrodev.bpm.contract.dto.ResolveIncidentDTO;
import com.zorrodev.bpm.contract.dto.ServiceTaskFailureDTO;
import com.zorrodev.bpm.contract.dto.StartProcessInstanceDTO;
import com.zorrodev.bpm.contract.dto.ThrowBpmnErrorDTO;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.PostExchange;

import java.util.UUID;

public interface RuntimeContract {

    @PostExchange("/process-instances")
    IdDTO startProcessInstance(@RequestBody StartProcessInstanceDTO dto);

    /**
     * Stops a root process whose only active step is the multi-instance group containing the
     * expected open user task. Completed work is preserved. Retrying with the same task ID succeeds
     * after cancellation; a task or process that has otherwise moved on causes a conflict.
     */
    @PostExchange("/process-instances/{id}/cancel")
    void cancelProcessInstance(@PathVariable UUID id, @RequestBody CancelProcessInstanceDTO dto);

    @PostExchange("/service-tasks/{id}/complete")
    IdDTO completeServiceTask(@PathVariable UUID id, @RequestBody CompleteTaskDTO dto);

    @PostExchange("/service-tasks/{id}/fail")
    ServiceTaskFailureDTO failServiceTask(@PathVariable UUID id, @RequestBody FailServiceTaskDTO dto);

    @PostExchange("/service-tasks/{id}/bpmn-error")
    BpmnErrorOutcomeDTO throwBpmnError(@PathVariable UUID id, @RequestBody ThrowBpmnErrorDTO dto);

    @PostExchange("/user-tasks/{id}/complete")
    IdDTO completeUserTask(@PathVariable UUID id, @RequestBody CompleteTaskDTO dto);

    @PostExchange("/user-tasks/{id}/claim")
    IdDTO claimUserTask(@PathVariable UUID id, @RequestBody ClaimTaskDTO dto);

    @PostExchange("/user-tasks/{id}/unclaim")
    IdDTO unclaimUserTask(@PathVariable UUID id);

    @PostExchange("/incidents/{id}/resolve")
    IdDTO resolveIncident(@PathVariable UUID id, @RequestBody ResolveIncidentDTO dto);

}
