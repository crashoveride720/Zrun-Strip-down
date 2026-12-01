package com.drake.net.exception;

import java.io.IOException;
import kotlin.jvm.internal.C15509j;
import okhttp3.Request;

/* JADX INFO: loaded from: classes3.dex */
public class NetException extends IOException {
    private String occurred;
    private final Request request;

    public /* synthetic */ NetException(Request request, String str, Throwable th2, int i10, C15509j c15509j) {
        this(request, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : th2);
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (getMessage() == null) {
            str = "";
        } else {
            str = getMessage() + ' ';
        }
        sb2.append(str);
        sb2.append(getRequest().url());
        sb2.append(this.occurred);
        return sb2.toString();
    }

    public final String getOccurred() {
        return this.occurred;
    }

    public Request getRequest() {
        return this.request;
    }

    public final void setOccurred(String str) {
        str.getClass();
        this.occurred = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetException(Request request, String str, Throwable th2) {
        super(str, th2);
        request.getClass();
        this.request = request;
        this.occurred = "";
    }
}
