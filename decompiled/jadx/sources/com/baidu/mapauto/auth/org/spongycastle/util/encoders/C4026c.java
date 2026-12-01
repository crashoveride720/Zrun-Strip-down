package com.baidu.mapauto.auth.org.spongycastle.util.encoders;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.util.encoders.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4026c extends IllegalStateException {

    /* JADX INFO: renamed from: a */
    public Throwable f20070a;

    public C4026c(String str, Exception exc) {
        super(str);
        this.f20070a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f20070a;
    }
}
