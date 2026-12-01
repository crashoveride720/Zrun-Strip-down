package com.baidu.p057b.p060c.p061a;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;

/* JADX INFO: renamed from: com.baidu.b.c.a.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3547e {

    /* JADX INFO: renamed from: a */
    private byte[] f16379a;

    /* JADX INFO: renamed from: b */
    private int f16380b;

    /* JADX INFO: renamed from: c */
    private int f16381c;

    /* JADX INFO: renamed from: f */
    private int f16384f;

    /* JADX INFO: renamed from: g */
    private InterfaceC3551i f16385g;

    /* JADX INFO: renamed from: h */
    private AbstractC3548f f16386h;

    /* JADX INFO: renamed from: d */
    private int f16382d = 0;

    /* JADX INFO: renamed from: e */
    private int f16383e = 0;

    /* JADX INFO: renamed from: i */
    private int f16387i = 1;

    /* JADX INFO: renamed from: j */
    private boolean f16388j = false;

    public C3547e(C3544b c3544b, int i10) {
        this.f16379a = null;
        this.f16385g = null;
        this.f16386h = null;
        this.f16380b = i10;
        this.f16381c = i10;
        this.f16384f = i10;
        this.f16379a = new byte[i10 * 2];
        this.f16386h = new C3546d(c3544b);
        this.f16385g = new C3550h(this.f16380b);
    }

    /* JADX INFO: renamed from: a */
    public int m15387a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int iMo15393a;
        byte[] bArr3;
        int i13;
        InterfaceC3551i interfaceC3551i;
        int iM15385a;
        int i14 = this.f16382d + i11;
        int i15 = this.f16381c;
        int i16 = this.f16380b;
        if (i15 != i16) {
            int i17 = this.f16384f;
            iMo15393a = i14 < i17 ? i17 - i14 : i16 - ((i14 - i17) % i16);
        } else {
            InterfaceC3551i interfaceC3551i2 = this.f16385g;
            iMo15393a = interfaceC3551i2 != null ? interfaceC3551i2.mo15393a(i14) : 0;
        }
        if (iMo15393a > 0 && iMo15393a != this.f16380b && this.f16385g != null && this.f16388j) {
            throw new IllegalBlockSizeException("Input length must be multiple of " + this.f16380b + " when decrypting with padded cipher");
        }
        boolean z10 = this.f16388j;
        int i18 = (z10 || this.f16385g == null) ? i14 : i14 + iMo15393a;
        if (bArr2 == null) {
            throw new ShortBufferException("Output buffer is null");
        }
        int length = bArr2.length - i12;
        if (((!z10 || this.f16385g == null) && length < i18) || (z10 && length < i18 - this.f16380b)) {
            throw new ShortBufferException("Output buffer too short: " + length + " bytes given, " + i18 + " bytes needed");
        }
        int i19 = this.f16382d;
        if (i19 == 0 && (z10 || this.f16385g == null)) {
            bArr3 = bArr;
            i13 = i10;
        } else {
            byte[] bArr4 = new byte[i18];
            if (i19 != 0) {
                System.arraycopy(this.f16379a, 0, bArr4, 0, i19);
            }
            if (i11 != 0) {
                System.arraycopy(bArr, i10, bArr4, this.f16382d, i11);
            }
            if (!this.f16388j && (interfaceC3551i = this.f16385g) != null) {
                interfaceC3551i.mo15394a(bArr4, i14, iMo15393a);
            }
            bArr3 = bArr4;
            i13 = 0;
        }
        if (this.f16388j) {
            if (length < i18) {
                this.f16386h.mo15382b();
            }
            byte[] bArr5 = new byte[i14];
            int iM15385a2 = m15385a(bArr3, i13, bArr5, 0, i14);
            InterfaceC3551i interfaceC3551i3 = this.f16385g;
            if (interfaceC3551i3 != null && (iM15385a2 = interfaceC3551i3.mo15395b(bArr5, 0, iM15385a2)) < 0) {
                throw new BadPaddingException("Given final block not properly padded");
            }
            if (bArr2.length - i12 < iM15385a2) {
                this.f16386h.mo15384c();
                throw new ShortBufferException("Output buffer too short: " + (bArr2.length - i12) + " bytes given, " + iM15385a2 + " bytes needed");
            }
            for (int i20 = 0; i20 < iM15385a2; i20++) {
                bArr2[i12 + i20] = bArr5[i20];
            }
            iM15385a = iM15385a2;
        } else {
            iM15385a = m15385a(bArr3, i13, bArr2, i12, i18);
        }
        this.f16382d = 0;
        this.f16384f = this.f16380b;
        if (this.f16387i != 0) {
            this.f16386h.mo15379a();
        }
        return iM15385a;
    }

    /* JADX INFO: renamed from: a */
    public int m15386a(int i10) {
        int i11 = this.f16382d + i10;
        InterfaceC3551i interfaceC3551i = this.f16385g;
        if (interfaceC3551i == null || this.f16388j) {
            return i11;
        }
        int i12 = this.f16381c;
        int i13 = this.f16380b;
        if (i12 == i13) {
            return i11 + interfaceC3551i.mo15393a(i11);
        }
        int i14 = this.f16384f;
        return i11 < i14 ? i14 : (i11 + i13) - ((i11 - i14) % i13);
    }

    /* JADX INFO: renamed from: a */
    private int m15385a(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) throws IllegalBlockSizeException {
        if (bArr == null || i12 == 0) {
            return 0;
        }
        int i13 = this.f16387i;
        if (i13 == 2 || i13 == 3 || i12 % this.f16381c == 0 || i13 == 6) {
            boolean z10 = this.f16388j;
            AbstractC3548f abstractC3548f = this.f16386h;
            if (z10) {
                abstractC3548f.m15391d(bArr, i10, i12, bArr2, i11);
                return i12;
            }
            abstractC3548f.m15390c(bArr, i10, i12, bArr2, i11);
            return i12;
        }
        if (this.f16385g != null) {
            throw new IllegalBlockSizeException("Input length (with padding) not multiple of " + this.f16381c + " bytes");
        }
        throw new IllegalBlockSizeException("Input length not multiple of " + this.f16381c + " bytes");
    }

    /* JADX INFO: renamed from: a */
    public void m15388a(int i10, byte[] bArr, byte[] bArr2, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        boolean z10 = i10 == 2 || i10 == 4;
        this.f16388j = z10;
        if (this.f16387i == 0) {
            if (bArr2 != null) {
                C3554l.m15398a("ECB mode cannot use IV");
                return;
            }
        } else if (bArr2 == null) {
            if (z10) {
                C3554l.m15398a("Parameters missing");
                return;
            }
            if (secureRandom == null) {
                secureRandom = C3545c.f16374a;
            }
            bArr2 = new byte[this.f16380b];
            secureRandom.nextBytes(bArr2);
        }
        this.f16382d = 0;
        this.f16384f = this.f16380b;
        this.f16386h.mo15380a(this.f16388j, "", bArr, bArr2);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m15389a(byte[] bArr, int i10, int i11) throws BadPaddingException, IllegalBlockSizeException {
        try {
            int iM15386a = m15386a(i11);
            byte[] bArr2 = new byte[iM15386a];
            int iM15387a = m15387a(bArr, i10, i11, bArr2, 0);
            if (iM15387a >= iM15386a) {
                return bArr2;
            }
            byte[] bArr3 = new byte[iM15387a];
            if (iM15387a != 0) {
                try {
                    System.arraycopy(bArr2, 0, bArr3, 0, iM15387a);
                } catch (ShortBufferException unused) {
                    return bArr3;
                }
            }
            return bArr3;
        } catch (ShortBufferException unused2) {
            return null;
        }
    }
}
