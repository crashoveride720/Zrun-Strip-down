package com.baidu.p057b.p060c.p064d;

import java.math.BigInteger;

/* JADX INFO: renamed from: com.baidu.b.c.d.e */
/* JADX INFO: loaded from: classes.dex */
public class C3565e implements InterfaceC3564d {

    /* JADX INFO: renamed from: a */
    private BigInteger f16416a;

    /* JADX INFO: renamed from: b */
    private BigInteger f16417b;

    public C3565e(byte[] bArr, byte[] bArr2) {
        this.f16416a = new BigInteger(bArr);
        this.f16417b = new BigInteger(bArr2);
    }

    @Override // com.baidu.p057b.p060c.p064d.InterfaceC3564d
    /* JADX INFO: renamed from: a */
    public BigInteger mo15434a() {
        return this.f16416a;
    }

    @Override // com.baidu.p057b.p060c.p064d.InterfaceC3564d
    /* JADX INFO: renamed from: b */
    public BigInteger mo15435b() {
        return this.f16417b;
    }
}
