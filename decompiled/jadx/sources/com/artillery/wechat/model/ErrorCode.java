package com.artillery.wechat.model;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ErrorCode {
    public static final int ERROR_CODE_ALREADY_LOGGED_IN = 9107;
    public static final int ERROR_CODE_FAILED_PROXY = 9100;
    public static final int ERROR_CODE_FAILED_PROXY_AVAILABLE = 9102;
    public static final int ERROR_CODE_INIT = 9101;
    public static final int ERROR_CODE_INIT_9103 = 9103;
    public static final int ERROR_CODE_LOGIN_CANCELED = 101;
    public static final int ERROR_CODE_LOGIN_UNCONFIRMED = 9108;
    public static final int ERROR_CODE_LOGOUT_IN_PROGRESS = 9106;
    public static final int ERROR_CODE_QR_FAILED = 9105;
    public static final int ERROR_CODE_QR_FAIL_9104 = 9104;
    public static final ErrorCode INSTANCE = new ErrorCode();

    private ErrorCode() {
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof ErrorCode);
    }

    public int hashCode() {
        return 38914333;
    }

    public String toString() {
        return "ErrorCode";
    }
}
