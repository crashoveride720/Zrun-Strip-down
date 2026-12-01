package com.drake.net.exception;

import kotlin.jvm.internal.C15509j;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public class HttpResponseException extends NetException {
    private final Response response;

    public /* synthetic */ HttpResponseException(Response response, String str, Throwable th2, int i10, C15509j c15509j) {
        this(response, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : th2);
    }

    public Response getResponse() {
        return this.response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpResponseException(Response response, String str, Throwable th2) {
        super(response.request(), str, th2);
        response.getClass();
        this.response = response;
    }
}
