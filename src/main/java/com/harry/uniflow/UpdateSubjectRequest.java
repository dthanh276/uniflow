package com.harry.uniflow;

import jakarta.validation.constraints.NotBlank;

public record UpdateSubjectRequest(@NotBlank(message = "Subject's name is required") String name){}
    

