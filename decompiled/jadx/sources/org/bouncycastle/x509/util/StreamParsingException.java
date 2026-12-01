package org.bouncycastle.x509.util;

/* JADX INFO: loaded from: classes6.dex */
public class StreamParsingException extends Exception {

    /* JADX INFO: renamed from: _e */
    Throwable f88604_e;

    public StreamParsingException(String str, Throwable th2) {
        super(str);
        this.f88604_e = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f88604_e;
    }
}
