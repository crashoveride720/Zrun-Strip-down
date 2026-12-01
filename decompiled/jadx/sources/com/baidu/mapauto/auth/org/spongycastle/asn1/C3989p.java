package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.p055ar.C2923a0;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.p */
/* JADX INFO: loaded from: classes2.dex */
public class C3989p {

    /* JADX INFO: renamed from: a */
    public OutputStream f20020a;

    /* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.p$a */
    public class a extends C3989p {

        /* JADX INFO: renamed from: b */
        public boolean f20021b;

        public a(OutputStream outputStream) {
            super(outputStream);
            this.f20021b = true;
        }

        @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.C3989p
        /* JADX INFO: renamed from: a */
        public final void mo17342a(int i10) throws IOException {
            if (this.f20021b) {
                this.f20021b = false;
            } else {
                this.f20020a.write(i10);
            }
        }
    }

    public C3989p(OutputStream outputStream) {
        this.f20020a = outputStream;
    }

    /* JADX INFO: renamed from: a */
    public final void m17343a(int i10, int i11) throws IOException {
        if (i11 < 31) {
            mo17342a(i10 | i11);
            return;
        }
        mo17342a(i10 | 31);
        if (i11 < 128) {
            mo17342a(i11);
            return;
        }
        byte[] bArr = new byte[5];
        int i12 = 4;
        bArr[4] = (byte) (i11 & 127);
        do {
            i11 >>= 7;
            i12--;
            bArr[i12] = (byte) ((i11 & 127) | 128);
        } while (i11 > 127);
        this.f20020a.write(bArr, i12, 5 - i12);
    }

    /* JADX INFO: renamed from: b */
    public final void m17347b(int i10) throws IOException {
        if (i10 <= 127) {
            mo17342a((byte) i10);
            return;
        }
        int i11 = i10;
        int i12 = 1;
        while (true) {
            i11 >>>= 8;
            if (i11 == 0) {
                break;
            } else {
                i12++;
            }
        }
        mo17342a((byte) (i12 | 128));
        for (int i13 = (i12 - 1) * 8; i13 >= 0; i13 -= 8) {
            mo17342a((byte) (i10 >> i13));
        }
    }

    /* JADX INFO: renamed from: b */
    public C3989p mo17346b() {
        return new C3976k1(this.f20020a);
    }

    /* JADX INFO: renamed from: a */
    public void mo17342a(int i10) throws IOException {
        this.f20020a.write(i10);
    }

    /* JADX INFO: renamed from: a */
    public C4013x0 mo17341a() {
        return new C4013x0(this.f20020a);
    }

    /* JADX INFO: renamed from: a */
    public void mo17330a(InterfaceC3953d interfaceC3953d) throws IOException {
        if (interfaceC3953d != null) {
            interfaceC3953d.mo17312c().mo17307a(this);
        } else {
            C2923a0.m12816a("null object detected");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17344a(AbstractC3996r abstractC3996r) throws IOException {
        abstractC3996r.mo17307a(new a(this.f20020a));
    }

    /* JADX INFO: renamed from: a */
    public final void m17345a(byte[] bArr, int i10) throws IOException {
        mo17342a(i10);
        m17347b(bArr.length);
        this.f20020a.write(bArr);
    }
}
