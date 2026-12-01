package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C3962g extends IOException {

    /* JADX INFO: renamed from: a */
    public Throwable f19985a;

    public C3962g(String str, IllegalArgumentException illegalArgumentException) {
        super(str);
        this.f19985a = illegalArgumentException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f19985a;
    }

    public C3962g(String str) {
        super(str);
    }
}
