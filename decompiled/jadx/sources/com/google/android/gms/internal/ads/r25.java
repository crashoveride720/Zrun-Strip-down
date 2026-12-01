package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class r25 implements hi4 {

    /* JADX INFO: renamed from: g */
    public static final byte[] f55319g = new byte[0];

    /* JADX INFO: renamed from: h */
    public static final byte[] f55320h = {0};

    /* JADX INFO: renamed from: i */
    public static final rp4 f55321i;

    /* JADX INFO: renamed from: j */
    public static final rp4 f55322j;

    /* JADX INFO: renamed from: k */
    public static final rp4 f55323k;

    /* JADX INFO: renamed from: a */
    public final ECPublicKey f55324a;

    /* JADX INFO: renamed from: b */
    public final String f55325b;

    /* JADX INFO: renamed from: c */
    public final s45 f55326c;

    /* JADX INFO: renamed from: d */
    public final byte[] f55327d;

    /* JADX INFO: renamed from: e */
    public final byte[] f55328e;

    /* JADX INFO: renamed from: f */
    public final Provider f55329f;

    static {
        qp4 qp4VarM55220a = rp4.m55220a();
        qp4VarM55220a.m54784a(j55.SHA256, dz4.f46290b);
        qp4VarM55220a.m54784a(j55.SHA384, dz4.f46291c);
        qp4VarM55220a.m54784a(j55.SHA512, dz4.f46292d);
        f55321i = qp4VarM55220a.m54785b();
        qp4 qp4VarM55220a2 = rp4.m55220a();
        qp4VarM55220a2.m54784a(s45.IEEE_P1363, ez4.f47248b);
        qp4VarM55220a2.m54784a(s45.DER, ez4.f47249c);
        f55322j = qp4VarM55220a2.m54785b();
        qp4 qp4VarM55220a3 = rp4.m55220a();
        qp4VarM55220a3.m54784a(r45.NIST_P256, cz4.f45628c);
        qp4VarM55220a3.m54784a(r45.NIST_P384, cz4.f45629d);
        qp4VarM55220a3.m54784a(r45.NIST_P521, cz4.f45630e);
        f55323k = qp4VarM55220a3.m54785b();
    }

    public r25(ECPublicKey eCPublicKey, j55 j55Var, s45 s45Var, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zo4.m58761a(2)) {
            C3558d.m15416a("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
            throw null;
        }
        this.f55325b = x55.m57727a(j55Var);
        this.f55324a = eCPublicKey;
        this.f55326c = s45Var;
        this.f55327d = bArr;
        this.f55328e = bArr2;
        this.f55329f = provider;
    }

    /* JADX INFO: renamed from: b */
    public static hi4 m54937b(kz4 kz4Var, Provider provider) throws GeneralSecurityException {
        return new r25((ECPublicKey) (provider != null ? KeyFactory.getInstance("EC", provider) : (KeyFactory) z45.f60800g.m58517b("EC")).generatePublic(new ECPublicKeySpec(kz4Var.m52081e(), t45.m55985b((r45) f55323k.m55221b(kz4Var.m52082f().m50118d())))), (j55) f55321i.m55221b(kz4Var.m52082f().m50119e()), (s45) f55322j.m55221b(kz4Var.m52082f().m50117c()), kz4Var.mo48508c().m46049c(), kz4Var.m52082f().m50120f().equals(fz4.f47802d) ? f55320h : f55319g, provider);
    }

    @Override // com.google.android.gms.internal.ads.hi4
    /* JADX INFO: renamed from: a */
    public final void mo46813a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f55327d;
        int length = bArr3.length;
        if (length == 0) {
            m54938c(bArr, bArr2);
        } else if (fs4.m49441c(bArr3, bArr)) {
            m54938c(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        } else {
            C3558d.m15416a("Invalid signature (output prefix mismatch)");
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf A[RETURN] */
    /* JADX INFO: renamed from: c */
    public final void m54938c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        byte b10;
        int i15;
        byte b11;
        String str;
        Provider provider;
        Signature signature;
        byte[] bArr3;
        if (this.f55326c == s45.IEEE_P1363) {
            EllipticCurve curve = this.f55324a.getParams().getCurve();
            int length = bArr.length;
            int iBitLength = (pp4.m54355c(curve).subtract(BigInteger.ONE).bitLength() + 7) / 8;
            if (length != iBitLength + iBitLength) {
                C3558d.m15416a("Invalid signature");
                return;
            }
            bArr = t45.m55984a(bArr);
        }
        int length2 = bArr.length;
        if (length2 >= 8 && bArr[0] == 48) {
            int i16 = bArr[1] & 255;
            if (i16 == 129) {
                i16 = bArr[2] & 255;
                if (i16 >= 128) {
                    i10 = 2;
                    if (i16 == (length2 - 1) - i10 && bArr[i10 + 1] == 2 && (i14 = (i13 = (i12 = i10 + 3) + (i11 = bArr[i10 + 2] & 255)) + 1) < length2 && i11 != 0) {
                        b10 = bArr[i12];
                        if ((b10 & 255) < 128 && ((i11 <= 1 || b10 != 0 || (bArr[i10 + 4] & 255) >= 128) && bArr[i13] == 2)) {
                            i15 = bArr[i14] & 255;
                            if (i13 + 2 + i15 == length2 && i15 != 0) {
                                b11 = bArr[i10 + 5 + i11];
                                if ((b11 & 255) < 128 && (i15 <= 1 || b11 != 0 || (bArr[i10 + 6 + i11] & 255) >= 128)) {
                                    str = this.f55325b;
                                    provider = this.f55329f;
                                    if (provider != null) {
                                        signature = Signature.getInstance(str, provider);
                                    } else {
                                        signature = (Signature) z45.f60797d.m58517b(str);
                                    }
                                    signature.initVerify(this.f55324a);
                                    signature.update(bArr2);
                                    bArr3 = this.f55328e;
                                    if (bArr3.length > 0) {
                                        signature.update(bArr3);
                                    }
                                    try {
                                        if (signature.verify(bArr)) {
                                            return;
                                        }
                                    } catch (RuntimeException unused) {
                                    }
                                    C3558d.m15416a("Invalid signature");
                                    return;
                                }
                            }
                        }
                    }
                }
            } else if (i16 != 128 && i16 <= 129) {
                i10 = 1;
                if (i16 == (length2 - 1) - i10) {
                    b10 = bArr[i12];
                    if ((b10 & 255) < 128) {
                        i15 = bArr[i14] & 255;
                        if (i13 + 2 + i15 == length2) {
                            b11 = bArr[i10 + 5 + i11];
                            if ((b11 & 255) < 128) {
                                str = this.f55325b;
                                provider = this.f55329f;
                                if (provider != null) {
                                    signature = Signature.getInstance(str, provider);
                                } else {
                                    signature = (Signature) z45.f60797d.m58517b(str);
                                }
                                signature.initVerify(this.f55324a);
                                signature.update(bArr2);
                                bArr3 = this.f55328e;
                                if (bArr3.length > 0) {
                                    signature.update(bArr3);
                                }
                                if (signature.verify(bArr)) {
                                    return;
                                }
                                C3558d.m15416a("Invalid signature");
                                return;
                            }
                        }
                    }
                }
            }
        }
        C3558d.m15416a("Invalid signature");
    }
}
