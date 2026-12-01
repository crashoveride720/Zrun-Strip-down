package com.drake.net.exception;

import kotlin.jvm.internal.C15509j;
import okhttp3.Request;
import p303ea.C13323b;

/* JADX INFO: loaded from: classes3.dex */
public final class NoCacheException extends NetException {
    public /* synthetic */ NoCacheException(Request request, String str, Throwable th2, int i10, C15509j c15509j) {
        this(request, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : th2);
    }

    @Override // com.drake.net.exception.NetException, java.lang.Throwable
    public String getLocalizedMessage() {
        return "cacheKey = " + C13323b.f75066d.m71704a(getRequest()) + ' ' + super.getLocalizedMessage();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoCacheException(Request request, String str, Throwable th2) {
        super(request, str, th2);
        request.getClass();
    }
}
