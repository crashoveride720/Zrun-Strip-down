package com.baidu.tts.aop.tts;

import com.baidu.tts.C7990b3;
import com.baidu.tts.EnumC8131x2;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;

/* JADX INFO: loaded from: classes3.dex */
public class TtsError {

    /* JADX INFO: renamed from: a */
    public Throwable f38524a;

    /* JADX INFO: renamed from: b */
    public int f38525b;

    /* JADX INFO: renamed from: c */
    public String f38526c;

    /* JADX INFO: renamed from: d */
    public C7990b3 f38527d;

    /* JADX INFO: renamed from: e */
    public String f38528e;

    public int getCode() {
        return this.f38525b;
    }

    public int getDetailCode() {
        C7990b3 c7990b3 = this.f38527d;
        return c7990b3 != null ? c7990b3.f38548a.f39418b : this.f38525b;
    }

    public String getDetailMessage() {
        C7990b3 c7990b3 = this.f38527d;
        if (c7990b3 == null) {
            String str = this.f38526c;
            return str != null ? str : "TtsErrorFlyweight is null";
        }
        int code = getCode();
        String message = getMessage();
        Throwable throwable = getThrowable();
        EnumC8131x2 enumC8131x2 = c7990b3.f38548a;
        String str2 = "(" + enumC8131x2.f39418b + ")" + enumC8131x2.f39419c;
        if (message != null) {
            str2 = str2 + "[(" + code + ")" + message + "]";
        } else if (code != 0) {
            str2 = str2 + "[(" + code + ")]";
        }
        if (throwable == null) {
            return str2;
        }
        return str2 + "[(cause)" + throwable.toString() + "]";
    }

    public EnumC8131x2 getErrorEnum() {
        C7990b3 c7990b3 = this.f38527d;
        if (c7990b3 == null) {
            return null;
        }
        return c7990b3.f38548a;
    }

    public String getMessage() {
        return this.f38526c;
    }

    public String getSN() {
        return this.f38528e;
    }

    public Throwable getThrowable() {
        return this.f38524a;
    }

    public C7990b3 getTtsErrorFlyweight() {
        return this.f38527d;
    }

    public void log() {
        LoggerProxy.m42870d("TtsError", "ErrorSn: " + this.f38528e + ", ErrorCode:" + getDetailCode() + ",ErrorMsg: " + getDetailMessage());
    }

    public void setCode(int i10) {
        this.f38525b = i10;
    }

    public void setMessage(String str) {
        this.f38526c = str;
    }

    public void setSN(String str) {
        this.f38528e = str;
    }

    public void setThrowable(Throwable th2) {
        this.f38524a = th2;
    }

    public void setTtsErrorFlyweight(C7990b3 c7990b3) {
        this.f38527d = c7990b3;
    }
}
