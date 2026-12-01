package com.drake.net.exception;

import kotlin.jvm.internal.C15509j;
import okhttp3.Request;

/* JADX INFO: loaded from: classes3.dex */
public final class NetSocketTimeoutException extends HttpFailureException {
    public /* synthetic */ NetSocketTimeoutException(Request request, String str, Throwable th2, int i10, C15509j c15509j) {
        this(request, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetSocketTimeoutException(Request request, String str, Throwable th2) {
        super(request, str, th2);
        request.getClass();
    }
}
