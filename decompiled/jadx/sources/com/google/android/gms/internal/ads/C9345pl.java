package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.pl */
/* JADX INFO: loaded from: classes4.dex */
public final class C9345pl extends ch5 implements Closeable {
    static {
        jh5.m51366b(C9345pl.class);
    }

    public C9345pl(dh5 dh5Var, InterfaceC9307ol interfaceC9307ol) throws IOException {
        m47785j(dh5Var, dh5Var.mo48228p(), interfaceC9307ol);
    }

    @Override // com.google.android.gms.internal.ads.ch5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // com.google.android.gms.internal.ads.ch5
    public final String toString() {
        String string = this.f45332b.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 7);
        sb2.append("model(");
        sb2.append(string);
        sb2.append(")");
        return sb2.toString();
    }
}
