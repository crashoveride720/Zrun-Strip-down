package com.baidu.p057b.p060c.p061a;

import java.security.InvalidKeyException;

/* JADX INFO: renamed from: com.baidu.b.c.a.d */
/* JADX INFO: loaded from: classes.dex */
class C3546d extends AbstractC3548f {

    /* JADX INFO: renamed from: a */
    protected byte[] f16376a;

    /* JADX INFO: renamed from: e */
    private byte[] f16377e;

    /* JADX INFO: renamed from: f */
    private byte[] f16378f;

    public C3546d(C3544b c3544b) {
        super(c3544b);
        this.f16378f = null;
        int i10 = this.f16390c;
        this.f16377e = new byte[i10];
        this.f16376a = new byte[i10];
    }

    @Override // com.baidu.p057b.p060c.p061a.AbstractC3548f
    /* JADX INFO: renamed from: a */
    public void mo15381a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = i11 + i10;
        while (i10 < i13) {
            for (int i14 = 0; i14 < this.f16390c; i14++) {
                this.f16377e[i14] = (byte) (bArr[i14 + i10] ^ this.f16376a[i14]);
            }
            this.f16389b.m15374a(this.f16377e, 0, bArr2, i12);
            System.arraycopy(bArr2, i12, this.f16376a, 0, this.f16390c);
            int i15 = this.f16390c;
            i10 += i15;
            i12 += i15;
        }
    }

    @Override // com.baidu.p057b.p060c.p061a.AbstractC3548f
    /* JADX INFO: renamed from: b */
    public void mo15383b(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        int i14 = i11 + i10;
        byte[] bArr3 = (bArr != bArr2 || i10 < i12 || i10 - i12 >= this.f16390c) ? null : (byte[]) bArr.clone();
        while (i10 < i14) {
            this.f16389b.m15375b(bArr, i10, this.f16377e, 0);
            int i15 = 0;
            while (true) {
                i13 = this.f16390c;
                if (i15 >= i13) {
                    break;
                }
                bArr2[i15 + i12] = (byte) (this.f16377e[i15] ^ this.f16376a[i15]);
                i15++;
            }
            byte[] bArr4 = this.f16376a;
            if (bArr3 == null) {
                System.arraycopy(bArr, i10, bArr4, 0, i13);
            } else {
                System.arraycopy(bArr3, i10, bArr4, 0, i13);
            }
            int i16 = this.f16390c;
            i10 += i16;
            i12 += i16;
        }
    }

    @Override // com.baidu.p057b.p060c.p061a.AbstractC3548f
    /* JADX INFO: renamed from: c */
    public void mo15384c() {
        System.arraycopy(this.f16378f, 0, this.f16376a, 0, this.f16390c);
    }

    @Override // com.baidu.p057b.p060c.p061a.AbstractC3548f
    /* JADX INFO: renamed from: a */
    public void mo15380a(boolean z10, String str, byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        if (bArr == null || bArr2 == null || bArr2.length != this.f16390c) {
            C3553k.m15397a("Internal error");
            return;
        }
        this.f16391d = bArr2;
        mo15379a();
        this.f16389b.m15373a(z10, str, bArr);
    }

    @Override // com.baidu.p057b.p060c.p061a.AbstractC3548f
    /* JADX INFO: renamed from: a */
    public void mo15379a() {
        System.arraycopy(this.f16391d, 0, this.f16376a, 0, this.f16390c);
    }

    @Override // com.baidu.p057b.p060c.p061a.AbstractC3548f
    /* JADX INFO: renamed from: b */
    public void mo15382b() {
        if (this.f16378f == null) {
            this.f16378f = new byte[this.f16390c];
        }
        System.arraycopy(this.f16376a, 0, this.f16378f, 0, this.f16390c);
    }
}
