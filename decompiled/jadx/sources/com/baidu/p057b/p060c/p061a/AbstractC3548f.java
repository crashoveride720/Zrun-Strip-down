package com.baidu.p057b.p060c.p061a;

import java.security.InvalidKeyException;

/* JADX INFO: renamed from: com.baidu.b.c.a.f */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3548f {

    /* JADX INFO: renamed from: b */
    final C3544b f16389b;

    /* JADX INFO: renamed from: c */
    final int f16390c;

    /* JADX INFO: renamed from: d */
    byte[] f16391d;

    public AbstractC3548f(C3544b c3544b) {
        this.f16389b = c3544b;
        this.f16390c = c3544b.m15372a();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo15379a();

    /* JADX INFO: renamed from: a */
    public abstract void mo15380a(boolean z10, String str, byte[] bArr, byte[] bArr2) throws InvalidKeyException;

    /* JADX INFO: renamed from: a */
    public abstract void mo15381a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);

    /* JADX INFO: renamed from: b */
    public abstract void mo15382b();

    /* JADX INFO: renamed from: b */
    public abstract void mo15383b(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);

    /* JADX INFO: renamed from: c */
    public abstract void mo15384c();

    /* JADX INFO: renamed from: c */
    public void m15390c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        mo15381a(bArr, i10, i11, bArr2, i12);
    }

    /* JADX INFO: renamed from: d */
    public void m15391d(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        mo15383b(bArr, i10, i11, bArr2, i12);
    }
}
