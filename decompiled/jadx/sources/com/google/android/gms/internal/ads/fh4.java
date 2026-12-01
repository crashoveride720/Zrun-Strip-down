package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C2923a0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class fh4 implements uh4 {

    /* JADX INFO: renamed from: b */
    public static final Charset f47580b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final InputStream f47581a;

    public fh4(InputStream inputStream) {
        this.f47581a = inputStream;
    }

    /* JADX INFO: renamed from: a */
    public static fh4 m49265a(String str) {
        return new fh4(new ByteArrayInputStream(str.getBytes(f47580b)));
    }

    /* JADX INFO: renamed from: b */
    public static int m49266b(i65 i65Var) throws IOException {
        if (!(i65Var instanceof m65)) {
            C2923a0.m12816a("invalid key id: not a JSON primitive");
            return 0;
        }
        if (!i65Var.m50625i().zzc()) {
            C2923a0.m12816a("invalid key id: not a JSON number");
            return 0;
        }
        try {
            long jM57140c = vp4.m57140c(i65Var.m50625i().m52664m());
            if (jM57140c <= 4294967295L && jM57140c >= -2147483648L) {
                return (int) jM57140c;
            }
            C2923a0.m12816a("invalid key id");
            return 0;
        } catch (NumberFormatException e10) {
            throw new IOException(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01ee A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01e6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:59:0x0121  */
    /* JADX WARN: Code duplicated, block: B:60:0x0123  */
    /* JADX WARN: Code duplicated, block: B:62:0x012b  */
    /* JADX WARN: Code duplicated, block: B:63:0x012e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0136  */
    /* JADX WARN: Code duplicated, block: B:66:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0141  */
    /* JADX WARN: Code duplicated, block: B:71:0x0150 A[Catch: all -> 0x0033, UnsupportedOperationException -> 0x0036, IllegalStateException -> 0x0039, l65 -> 0x003c, TryCatch #1 {all -> 0x0033, blocks: (B:3:0x0014, B:4:0x0023, B:6:0x002d, B:15:0x003f, B:17:0x0056, B:19:0x005e, B:21:0x0068, B:23:0x0072, B:25:0x007e, B:27:0x0084, B:29:0x0092, B:31:0x0098, B:33:0x009e, B:35:0x00a4, B:37:0x00ac, B:53:0x00f7, B:69:0x0143, B:71:0x0150, B:73:0x0156, B:75:0x015c, B:89:0x01be, B:90:0x01dc, B:91:0x01e5, B:92:0x01e6, B:93:0x01ed, B:94:0x01ee, B:95:0x01f7, B:96:0x01f8, B:97:0x0201, B:98:0x0202, B:99:0x0209, B:100:0x020a, B:101:0x0211, B:102:0x0212, B:105:0x021e, B:106:0x0225, B:107:0x0226, B:108:0x022d, B:109:0x022e, B:110:0x0235, B:111:0x0236, B:112:0x023b), top: B:115:0x0014 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.uh4
    /* JADX INFO: renamed from: p */
    public final jx4 mo46995p() throws IOException {
        int i10;
        String strMo50185e;
        int i11;
        k65 k65VarM50623g;
        String str = "status";
        String str2 = "keyData";
        try {
            try {
                InputStream inputStream = this.f47581a;
                int i12 = qi4.f55011a;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i13 = inputStream.read(bArr);
                    InputStream inputStream2 = inputStream;
                    if (i13 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i13);
                    inputStream = inputStream2;
                }
                k65 k65VarM50623g2 = vp4.m57139b(new String(byteArrayOutputStream.toByteArray(), f47580b)).m50623g();
                if (!k65VarM50623g2.m51679o("key")) {
                    throw new l65("invalid keyset: no key");
                }
                i65 i65VarM51680q = k65VarM50623g2.m51680q("key");
                if (!(i65VarM51680q instanceof h65)) {
                    throw new l65("invalid keyset: key must be an array");
                }
                h65 h65VarM50624h = i65VarM51680q.m50624h();
                if (h65VarM50624h.m50187m() == 0) {
                    throw new l65("invalid keyset: key is empty");
                }
                gx4 gx4VarM51525k0 = jx4.m51525k0();
                if (k65VarM50623g2.m51679o("primaryKeyId")) {
                    gx4VarM51525k0.m50082A(m49266b(k65VarM50623g2.m51680q("primaryKeyId")));
                }
                int i14 = 0;
                while (i14 < h65VarM50624h.m50187m()) {
                    k65 k65VarM50623g3 = h65VarM50624h.m50188o(i14).m50623g();
                    if (!k65VarM50623g3.m51679o(str2) || !k65VarM50623g3.m51679o(str) || !k65VarM50623g3.m51679o("keyId") || !k65VarM50623g3.m51679o("outputPrefixType")) {
                        throw new l65("invalid key");
                    }
                    i65 i65VarM51680q2 = k65VarM50623g3.m51680q(str2);
                    if (!(i65VarM51680q2 instanceof k65)) {
                        throw new l65("invalid key: keyData must be an object");
                    }
                    hx4 hx4VarM50938h0 = ix4.m50938h0();
                    String strMo50185e2 = k65VarM50623g3.m51680q(str).mo50185e();
                    String str3 = str;
                    int iHashCode = strMo50185e2.hashCode();
                    String str4 = str2;
                    if (iHashCode == -891611359) {
                        if (!strMo50185e2.equals("ENABLED")) {
                            throw new l65("unknown status: ".concat(strMo50185e2));
                        }
                        i10 = 3;
                        hx4VarM50938h0.m50477D(i10);
                        hx4VarM50938h0.m50476C(m49266b(k65VarM50623g3.m51680q("keyId")));
                        strMo50185e = k65VarM50623g3.m51680q("outputPrefixType").mo50185e();
                        int i15 = 6;
                        switch (strMo50185e.hashCode()) {
                            case -2053249079:
                                if (strMo50185e.equals("LEGACY")) {
                                    i11 = 4;
                                    hx4VarM50938h0.m50478E(i11);
                                    k65VarM50623g = i65VarM51680q2.m50623g();
                                    if (k65VarM50623g.m51679o("typeUrl")) {
                                    }
                                    throw new l65("invalid keyData");
                                }
                                break;
                            case 80904:
                                if (strMo50185e.equals("RAW")) {
                                    i11 = 5;
                                    hx4VarM50938h0.m50478E(i11);
                                    k65VarM50623g = i65VarM51680q2.m50623g();
                                    if (k65VarM50623g.m51679o("typeUrl")) {
                                    }
                                    throw new l65("invalid keyData");
                                }
                                break;
                            case 2575090:
                                if (strMo50185e.equals("TINK")) {
                                    i11 = 3;
                                    hx4VarM50938h0.m50478E(i11);
                                    k65VarM50623g = i65VarM51680q2.m50623g();
                                    if (k65VarM50623g.m51679o("typeUrl")) {
                                    }
                                    throw new l65("invalid keyData");
                                }
                                break;
                            case 1761684556:
                                if (strMo50185e.equals("CRUNCHY")) {
                                    i11 = 6;
                                    hx4VarM50938h0.m50478E(i11);
                                    k65VarM50623g = i65VarM51680q2.m50623g();
                                    if (k65VarM50623g.m51679o("typeUrl")) {
                                    }
                                    throw new l65("invalid keyData");
                                }
                                break;
                        }
                        throw new l65("unknown output prefix type: ".concat(strMo50185e));
                    }
                    if (iHashCode == 478389753) {
                        if (!strMo50185e2.equals("DESTROYED")) {
                            throw new l65("unknown status: ".concat(strMo50185e2));
                        }
                        i10 = 5;
                        hx4VarM50938h0.m50477D(i10);
                        hx4VarM50938h0.m50476C(m49266b(k65VarM50623g3.m51680q("keyId")));
                        strMo50185e = k65VarM50623g3.m51680q("outputPrefixType").mo50185e();
                        int i16 = 6;
                        switch (strMo50185e.hashCode()) {
                            case -2053249079:
                                if (strMo50185e.equals("LEGACY")) {
                                    i11 = 4;
                                    hx4VarM50938h0.m50478E(i11);
                                    k65VarM50623g = i65VarM51680q2.m50623g();
                                    if (k65VarM50623g.m51679o("typeUrl")) {
                                    }
                                    throw new l65("invalid keyData");
                                }
                                break;
                            case 80904:
                                if (strMo50185e.equals("RAW")) {
                                    i11 = 5;
                                    hx4VarM50938h0.m50478E(i11);
                                    k65VarM50623g = i65VarM51680q2.m50623g();
                                    if (k65VarM50623g.m51679o("typeUrl")) {
                                    }
                                    throw new l65("invalid keyData");
                                }
                                break;
                            case 2575090:
                                if (strMo50185e.equals("TINK")) {
                                    i11 = 3;
                                    hx4VarM50938h0.m50478E(i11);
                                    k65VarM50623g = i65VarM51680q2.m50623g();
                                    if (k65VarM50623g.m51679o("typeUrl")) {
                                    }
                                    throw new l65("invalid keyData");
                                }
                                break;
                            case 1761684556:
                                if (strMo50185e.equals("CRUNCHY")) {
                                    i11 = 6;
                                    hx4VarM50938h0.m50478E(i11);
                                    k65VarM50623g = i65VarM51680q2.m50623g();
                                    if (k65VarM50623g.m51679o("typeUrl")) {
                                    }
                                    throw new l65("invalid keyData");
                                }
                                break;
                        }
                        throw new l65("unknown output prefix type: ".concat(strMo50185e));
                    }
                    if (iHashCode != 1053567612 || !strMo50185e2.equals("DISABLED")) {
                        throw new l65("unknown status: ".concat(strMo50185e2));
                    }
                    i10 = 4;
                    hx4VarM50938h0.m50477D(i10);
                    hx4VarM50938h0.m50476C(m49266b(k65VarM50623g3.m51680q("keyId")));
                    strMo50185e = k65VarM50623g3.m51680q("outputPrefixType").mo50185e();
                    int i17 = 6;
                    switch (strMo50185e.hashCode()) {
                        case -2053249079:
                            if (strMo50185e.equals("LEGACY")) {
                                i11 = 4;
                                hx4VarM50938h0.m50478E(i11);
                                k65VarM50623g = i65VarM51680q2.m50623g();
                                if (k65VarM50623g.m51679o("typeUrl") || !k65VarM50623g.m51679o("value") || !k65VarM50623g.m51679o("keyMaterialType")) {
                                    throw new l65("invalid keyData");
                                }
                                byte[] bArrM51646a = k45.m51646a(k65VarM50623g.m51680q("value").mo50185e(), 2);
                                zw4 zw4VarM46680h0 = ax4.m46680h0();
                                zw4VarM46680h0.m58817A(k65VarM50623g.m51680q("typeUrl").mo50185e());
                                c85 c85Var = c85.f45180b;
                                zw4VarM46680h0.m58818B(c85.m47680F(bArrM51646a, 0, bArrM51646a.length));
                                String strMo50185e3 = k65VarM50623g.m51680q("keyMaterialType").mo50185e();
                                switch (strMo50185e3.hashCode()) {
                                    case -1881281466:
                                        if (!strMo50185e3.equals("REMOTE")) {
                                            throw new l65("unknown key material type: ".concat(strMo50185e3));
                                        }
                                        break;
                                        break;
                                    case -1609477353:
                                        if (!strMo50185e3.equals("SYMMETRIC")) {
                                            throw new l65("unknown key material type: ".concat(strMo50185e3));
                                        }
                                        i17 = 3;
                                        break;
                                        break;
                                    case 249237018:
                                        if (!strMo50185e3.equals("ASYMMETRIC_PRIVATE")) {
                                            throw new l65("unknown key material type: ".concat(strMo50185e3));
                                        }
                                        i17 = 4;
                                        break;
                                        break;
                                    case 1534613202:
                                        if (!strMo50185e3.equals("ASYMMETRIC_PUBLIC")) {
                                            throw new l65("unknown key material type: ".concat(strMo50185e3));
                                        }
                                        i17 = 5;
                                        break;
                                        break;
                                    default:
                                        throw new l65("unknown key material type: ".concat(strMo50185e3));
                                }
                                zw4VarM46680h0.m58819C(i17);
                                hx4VarM50938h0.m50474A((ax4) zw4VarM46680h0.m48133v());
                                gx4VarM51525k0.m50083B((ix4) hx4VarM50938h0.m48133v());
                                i14++;
                                str = str3;
                                str2 = str4;
                            }
                            break;
                        case 80904:
                            if (strMo50185e.equals("RAW")) {
                                i11 = 5;
                                hx4VarM50938h0.m50478E(i11);
                                k65VarM50623g = i65VarM51680q2.m50623g();
                                if (k65VarM50623g.m51679o("typeUrl")) {
                                }
                                throw new l65("invalid keyData");
                            }
                            break;
                        case 2575090:
                            if (strMo50185e.equals("TINK")) {
                                i11 = 3;
                                hx4VarM50938h0.m50478E(i11);
                                k65VarM50623g = i65VarM51680q2.m50623g();
                                if (k65VarM50623g.m51679o("typeUrl")) {
                                }
                                throw new l65("invalid keyData");
                            }
                            break;
                        case 1761684556:
                            if (strMo50185e.equals("CRUNCHY")) {
                                i11 = 6;
                                hx4VarM50938h0.m50478E(i11);
                                k65VarM50623g = i65VarM51680q2.m50623g();
                                if (k65VarM50623g.m51679o("typeUrl")) {
                                }
                                throw new l65("invalid keyData");
                            }
                            break;
                    }
                    throw new l65("unknown output prefix type: ".concat(strMo50185e));
                }
                jx4 jx4Var = (jx4) gx4VarM51525k0.m48133v();
                this.f47581a.close();
                return jx4Var;
            } catch (Throwable th2) {
                this.f47581a.close();
                throw th2;
            }
        } catch (l65 e10) {
            e = e10;
            throw new IOException(e);
        } catch (IllegalStateException e11) {
            e = e11;
            throw new IOException(e);
        } catch (UnsupportedOperationException e12) {
            e = e12;
            throw new IOException(e);
        }
    }
}
