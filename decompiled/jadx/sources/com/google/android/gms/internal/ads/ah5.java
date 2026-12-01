package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ah5 extends yg5 implements InterfaceC9419rl {

    /* JADX INFO: renamed from: i */
    public int f42770i;

    public ah5(String str) {
        super("mvhd");
    }

    /* JADX INFO: renamed from: e */
    public final int m46265e() {
        if (!this.f60247b) {
            m58222d();
        }
        return this.f42770i;
    }

    /* JADX INFO: renamed from: f */
    public final long m46266f(ByteBuffer byteBuffer) {
        this.f42770i = C9382ql.m54730c(byteBuffer.get());
        C9382ql.m54729b(byteBuffer);
        byteBuffer.get();
        return 4L;
    }
}
