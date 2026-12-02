package com.omnicart.notification.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

/**
 * Created by Ranjit Soni on 02-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmailNotificationRequestDto {

    @NotBlank
    @Email
    private String to;

    @NotBlank
    @Size(max = 200)
    private String subject;

    @NotBlank
    private String body;
    private boolean html;
    private String referenceId;
}
