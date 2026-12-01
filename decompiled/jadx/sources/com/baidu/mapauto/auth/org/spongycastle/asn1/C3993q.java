package com.baidu.mapauto.auth.org.spongycastle.asn1;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C3993q extends IllegalStateException {

    /* JADX INFO: renamed from: a */
    public Throwable f20026a;

    public C3993q(String str, Exception exc) {
        super(str);
        this.f20026a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f20026a;
    }

    public C3993q(String str) {
        super(str);
    }
}
