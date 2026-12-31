package com.tarakki.common.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserOrganizationDTO {
    private Long orgId;
    private String orgName;
    private Long orgMemberId;
    private String orgMemberRole;
    private String memberAccountStatus;
    private LocalDateTime createdAt;
}
