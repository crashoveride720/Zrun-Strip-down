package com.baidu.mapframework.nirvana;

/* JADX INFO: loaded from: classes2.dex */
public class NirvanaTask {

    /* JADX INFO: renamed from: a */
    private String f20097a = "";

    /* JADX INFO: renamed from: b */
    private ExceptionCallback f20098b;

    public void appendDescription(String str) {
        this.f20097a += " | " + str;
    }

    public String getDescription() {
        return this.f20097a;
    }

    public ExceptionCallback getExceptionCallback() {
        return this.f20098b;
    }

    public void setExceptionCallback(ExceptionCallback exceptionCallback) {
        this.f20098b = exceptionCallback;
    }

    public String toString() {
        return "NirvanaTask{description='" + this.f20097a + "}";
    }
}
