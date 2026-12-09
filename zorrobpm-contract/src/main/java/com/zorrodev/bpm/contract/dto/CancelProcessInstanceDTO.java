package com.zorrodev.bpm.contract.dto;

import java.util.UUID;

public record CancelProcessInstanceDTO(UUID expectedUserTaskId) {
}
