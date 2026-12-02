package com.omnicart.notification.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
public class SmsNotificationRequestDto {

    @NotBlank
    @Pattern(regexp = "^\\+[1-9]\\d{7,14}$")
    private String phoneNumber;

    @NotBlank
    @Size(max = 1600)
    private String message;

    private String referenceId;
}
