package com.drake.net.exception;

import kotlin.jvm.internal.C15509j;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class ServerResponseException extends HttpResponseException {
    private Object tag;

    public /* synthetic */ ServerResponseException(Response response, String str, Throwable th2, Object obj, int i10, C15509j c15509j) {
        this(response, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : th2, (i10 & 8) != 0 ? null : obj);
    }

    public final Object getTag() {
        return this.tag;
    }

    public final void setTag(Object obj) {
        this.tag = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerResponseException(Response response, String str, Throwable th2, Object obj) {
        super(response, str, th2);
        response.getClass();
        this.tag = obj;
    }
}
