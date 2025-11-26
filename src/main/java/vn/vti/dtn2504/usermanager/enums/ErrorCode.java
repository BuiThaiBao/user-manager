package vn.vti.dtn2504.usermanager.enums;

import lombok.Getter;
import lombok.Setter;


public enum ErrorCode {
    SUCCESS("001"),
    ERROR("002");

    private final String code;

    ErrorCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}

