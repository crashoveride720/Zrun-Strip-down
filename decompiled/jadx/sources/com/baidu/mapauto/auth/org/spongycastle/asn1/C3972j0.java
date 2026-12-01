package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3972j0 extends InputStream {

    /* JADX INFO: renamed from: a */
    public final C4008v f19999a;

    /* JADX INFO: renamed from: b */
    public boolean f20000b = true;

    /* JADX INFO: renamed from: c */
    public InputStream f20001c;

    public C3972j0(C4008v c4008v) {
        this.f19999a = c4008v;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        InterfaceC3986o interfaceC3986o;
        int i12 = 0;
        if (this.f20001c == null) {
            if (!this.f20000b || (interfaceC3986o = (InterfaceC3986o) this.f19999a.m17359a()) == null) {
                return -1;
            }
            this.f20000b = false;
            this.f20001c = interfaceC3986o.mo17318b();
        }
        while (true) {
            int i13 = this.f20001c.read(bArr, i10 + i12, i11 - i12);
            if (i13 >= 0) {
                i12 += i13;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                InterfaceC3986o interfaceC3986o2 = (InterfaceC3986o) this.f19999a.m17359a();
                if (interfaceC3986o2 == null) {
                    this.f20001c = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.f20001c = interfaceC3986o2.mo17318b();
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        InterfaceC3986o interfaceC3986o;
        if (this.f20001c == null) {
            if (!this.f20000b || (interfaceC3986o = (InterfaceC3986o) this.f19999a.m17359a()) == null) {
                return -1;
            }
            this.f20000b = false;
            this.f20001c = interfaceC3986o.mo17318b();
        }
        while (true) {
            int i10 = this.f20001c.read();
            if (i10 >= 0) {
                return i10;
            }
            InterfaceC3986o interfaceC3986o2 = (InterfaceC3986o) this.f19999a.m17359a();
            if (interfaceC3986o2 == null) {
                this.f20001c = null;
                return -1;
            }
            this.f20001c = interfaceC3986o2.mo17318b();
        }
    }
}
