package org.bouncycastle.util;

/* JADX INFO: loaded from: classes6.dex */
public class StoreException extends RuntimeException {

    /* JADX INFO: renamed from: _e */
    private Throwable f88601_e;

    public StoreException(String str, Throwable th2) {
        super(str);
        this.f88601_e = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f88601_e;
    }
}
