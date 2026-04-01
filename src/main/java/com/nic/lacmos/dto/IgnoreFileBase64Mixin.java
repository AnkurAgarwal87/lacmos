package com.nic.lacmos.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

public abstract class IgnoreFileBase64Mixin {

    @JsonIgnore
    abstract String getFileBase64();
}
