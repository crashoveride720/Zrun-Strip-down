package com.jieli.jl_rcsp.model.base;

import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: loaded from: classes4.dex */
public class BaseError {
    private int code;
    private String message;
    private int opCode;

    /* JADX INFO: renamed from: sn */
    private int f65078sn;
    private int subCode;

    public BaseError(int i10, int i11, String str) {
        this.code = i10;
        this.subCode = i11;
        this.message = str;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public int getOpCode() {
        return this.opCode;
    }

    public int getSn() {
        return this.f65078sn;
    }

    public int getSubCode() {
        return this.subCode;
    }

    public BaseError setCode(int i10) {
        this.code = i10;
        return this;
    }

    public BaseError setMessage(String str) {
        this.message = str;
        return this;
    }

    public BaseError setOpCode(int i10) {
        this.opCode = i10;
        return this;
    }

    public BaseError setSn(int i10) {
        this.f65078sn = i10;
        return this;
    }

    public BaseError setSubCode(int i10) {
        this.subCode = i10;
        return this;
    }

    public String toString() {
        return "BaseError{code=" + RcspUtil.formatInt(this.code) + ", subCode=" + RcspUtil.formatInt(this.subCode) + ", opCode=" + RcspUtil.formatInt(this.opCode) + ", sn=" + RcspUtil.formatInt(this.f65078sn) + ", message='" + this.message + "'}";
    }

    public BaseError(int i10) {
        this(i10, RcspErrorCode.getErrorDesc(i10));
    }

    public BaseError(int i10, String str) {
        this(0, i10, str);
    }

    public BaseError() {
        this(0, 0, "");
    }
}
