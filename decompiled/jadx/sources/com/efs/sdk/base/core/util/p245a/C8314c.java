package com.efs.sdk.base.core.util.p245a;

import com.efs.sdk.base.core.util.concurrent.RunnableC8321d;
import com.efs.sdk.base.http.HttpResponse;

/* JADX INFO: renamed from: com.efs.sdk.base.core.util.a.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8314c extends RunnableC8321d<HttpResponse> {

    /* JADX INFO: renamed from: a */
    public C8313b f40243a;

    public C8314c(C8313b c8313b) {
        super(c8313b);
        this.f40243a = c8313b;
    }

    /* JADX INFO: renamed from: b */
    public final HttpResponse m44059b() {
        this.f40243a.f40240e = "post";
        return m44068a();
    }
}
