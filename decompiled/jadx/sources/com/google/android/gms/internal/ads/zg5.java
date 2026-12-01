package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class zg5 extends ch5 implements InterfaceC9419rl {

    /* JADX INFO: renamed from: h */
    public final String f61079h = "moov";

    public zg5(String str) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9419rl
    /* JADX INFO: renamed from: c */
    public final void mo55143c(dh5 dh5Var, ByteBuffer byteBuffer, long j10, InterfaceC9307ol interfaceC9307ol) throws IOException {
        dh5Var.zzc();
        byteBuffer.remaining();
        byteBuffer.remaining();
        this.f45332b = dh5Var;
        this.f45334d = dh5Var.zzc();
        dh5Var.mo48227f(dh5Var.zzc() + j10);
        this.f45335e = dh5Var.zzc();
        this.f45331a = interfaceC9307ol;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9419rl
    /* JADX INFO: renamed from: k */
    public final String mo55144k() {
        return this.f61079h;
    }
}
