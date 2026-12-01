package com.google.android.gms.internal.ads;

import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.e5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8918e5 {

    /* JADX INFO: renamed from: a */
    public final int f46728a;

    /* JADX INFO: renamed from: b */
    public final int f46729b;

    /* JADX INFO: renamed from: c */
    public final int f46730c;

    /* JADX INFO: renamed from: d */
    public final int f46731d;

    /* JADX INFO: renamed from: e */
    public final String f46732e;

    public C8918e5(int i10, String str, int i11, int i12, int i13) {
        this.f46728a = i10;
        this.f46732e = str;
        this.f46729b = i11;
        this.f46730c = i12;
        this.f46731d = i13;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x020c A[Catch: RuntimeException -> 0x0251, TryCatch #0 {RuntimeException -> 0x0251, blocks: (B:3:0x0008, B:6:0x001b, B:8:0x0039, B:14:0x005f, B:18:0x0083, B:20:0x00c9, B:22:0x00d7, B:24:0x00e5, B:26:0x010d, B:28:0x0113, B:30:0x0124, B:32:0x012d, B:34:0x0135, B:36:0x0146, B:38:0x0153, B:40:0x0164, B:42:0x016a, B:44:0x017b, B:46:0x0181, B:48:0x0192, B:50:0x019a, B:52:0x01a4, B:53:0x01a7, B:54:0x01aa, B:56:0x01c0, B:58:0x01c6, B:60:0x01cf, B:61:0x01d2, B:66:0x01df, B:68:0x01e5, B:70:0x01ea, B:71:0x01ed, B:74:0x01f8, B:77:0x01ff, B:80:0x0206, B:82:0x020c, B:84:0x0218, B:96:0x023c, B:100:0x0247, B:95:0x0238, B:64:0x01d9), top: B:105:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0218 A[Catch: RuntimeException -> 0x0251, TryCatch #0 {RuntimeException -> 0x0251, blocks: (B:3:0x0008, B:6:0x001b, B:8:0x0039, B:14:0x005f, B:18:0x0083, B:20:0x00c9, B:22:0x00d7, B:24:0x00e5, B:26:0x010d, B:28:0x0113, B:30:0x0124, B:32:0x012d, B:34:0x0135, B:36:0x0146, B:38:0x0153, B:40:0x0164, B:42:0x016a, B:44:0x017b, B:46:0x0181, B:48:0x0192, B:50:0x019a, B:52:0x01a4, B:53:0x01a7, B:54:0x01aa, B:56:0x01c0, B:58:0x01c6, B:60:0x01cf, B:61:0x01d2, B:66:0x01df, B:68:0x01e5, B:70:0x01ea, B:71:0x01ed, B:74:0x01f8, B:77:0x01ff, B:80:0x0206, B:82:0x020c, B:84:0x0218, B:96:0x023c, B:100:0x0247, B:95:0x0238, B:64:0x01d9), top: B:105:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0237  */
    /* JADX WARN: Code duplicated, block: B:98:0x0242  */
    /* JADX WARN: Code duplicated, block: B:99:0x0245  */
    /* JADX INFO: renamed from: a */
    public static C8918e5 m48525a(byte[] bArr) throws C8896dj {
        int i10;
        int iM49766j;
        int i11;
        int iM49766j2;
        int i12;
        try {
            gl2 gl2Var = new gl2(bArr, bArr.length);
            gl2Var.m49763g();
            int iM49766j3 = gl2Var.m49766j(7);
            if (iM49766j3 != 1) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(iM49766j3).length() + 26);
                sb2.append("Unsupported av1C version: ");
                sb2.append(iM49766j3);
                t82.m56035c("Av1Config", sb2.toString());
                return null;
            }
            int iM49766j4 = gl2Var.m49766j(3);
            int iM49766j5 = gl2Var.m49766j(5);
            boolean zM49765i = gl2Var.m49765i();
            int i13 = gl2Var.m49765i() ? true != gl2Var.m49765i() ? 10 : 12 : 8;
            gl2Var.m49764h(13);
            Object[] objArr = {Integer.valueOf(iM49766j5)};
            String str = m93.f52494a;
            Locale locale = Locale.US;
            String str2 = String.format(locale, "%02d", objArr);
            String str3 = true != zM49765i ? "M" : "H";
            String str4 = String.format(locale, "%02d", Integer.valueOf(i13));
            StringBuilder sb3 = new StringBuilder(String.valueOf(iM49766j4).length() + 6 + str2.length() + 2 + str4.length());
            sb3.append("av01.");
            sb3.append(iM49766j4);
            sb3.append(".");
            sb3.append(str2);
            sb3.append(str3);
            sb3.append(".");
            sb3.append(str4);
            String string = sb3.toString();
            if (gl2Var.m49759c() <= 0) {
                return new C8918e5(i13, string, -1, -1, -1);
            }
            gl2Var.m49763g();
            int iM49766j6 = gl2Var.m49766j(4);
            if (iM49766j6 != 1) {
                StringBuilder sb4 = new StringBuilder(String.valueOf(iM49766j6).length() + 22);
                sb4.append("Unsupported obu_type: ");
                sb4.append(iM49766j6);
                t82.m56034b("Av1Config", sb4.toString());
                return new C8918e5(i13, string, -1, -1, -1);
            }
            if (gl2Var.m49765i()) {
                t82.m56034b("Av1Config", "Unsupported obu_extension_flag");
                return new C8918e5(i13, string, -1, -1, -1);
            }
            boolean zM49765i2 = gl2Var.m49765i();
            gl2Var.m49763g();
            if (zM49765i2 && gl2Var.m49766j(8) > 127) {
                t82.m56034b("Av1Config", "Excessive obu_size");
                return new C8918e5(i13, string, -1, -1, -1);
            }
            int iM49766j7 = gl2Var.m49766j(3);
            gl2Var.m49763g();
            if (gl2Var.m49765i()) {
                t82.m56034b("Av1Config", "Unsupported reduced_still_picture_header");
                return new C8918e5(i13, string, -1, -1, -1);
            }
            if (gl2Var.m49765i()) {
                t82.m56034b("Av1Config", "Unsupported timing_info_present_flag");
                return new C8918e5(i13, string, -1, -1, -1);
            }
            if (gl2Var.m49765i()) {
                t82.m56034b("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new C8918e5(i13, string, -1, -1, -1);
            }
            int iM49766j8 = gl2Var.m49766j(5);
            boolean z10 = false;
            for (int i14 = 0; i14 <= iM49766j8; i14++) {
                gl2Var.m49764h(12);
                if (gl2Var.m49766j(5) > 7) {
                    gl2Var.m49763g();
                }
            }
            int iM49766j9 = gl2Var.m49766j(4);
            int iM49766j10 = gl2Var.m49766j(4);
            gl2Var.m49764h(iM49766j9 + 1);
            gl2Var.m49764h(iM49766j10 + 1);
            if (gl2Var.m49765i()) {
                i10 = 7;
                gl2Var.m49764h(7);
            } else {
                i10 = 7;
            }
            gl2Var.m49764h(i10);
            boolean zM49765i3 = gl2Var.m49765i();
            if (zM49765i3) {
                gl2Var.m49764h(2);
            }
            if (gl2Var.m49765i() || gl2Var.m49766j(1) > 0) {
                if (!gl2Var.m49765i()) {
                    gl2Var.m49764h(1);
                }
            }
            if (zM49765i3) {
                gl2Var.m49764h(3);
            }
            gl2Var.m49764h(3);
            boolean zM49765i4 = gl2Var.m49765i();
            if (iM49766j7 != 2) {
                if (iM49766j7 == 1) {
                }
                if (!gl2Var.m49765i()) {
                    return new C8918e5(i13, string, -1, -1, -1);
                }
                int iM49766j11 = gl2Var.m49766j(8);
                iM49766j = gl2Var.m49766j(8);
                int iM49766j12 = gl2Var.m49766j(8);
                if (z10 && iM49766j11 == 1) {
                    if (iM49766j == 13) {
                        if (iM49766j12 == 0) {
                            i11 = 13;
                            iM49766j11 = 1;
                            iM49766j2 = 1;
                        } else {
                            i11 = 13;
                        }
                        int iM58064b = y15.m58064b(iM49766j11);
                        if (iM49766j2 == 1) {
                            i12 = 1;
                        } else {
                            i12 = 2;
                        }
                        return new C8918e5(i13, string, iM58064b, i12, y15.m58065c(i11));
                    }
                    i11 = iM49766j;
                    iM49766j11 = 1;
                } else {
                    i11 = iM49766j;
                }
                iM49766j2 = gl2Var.m49766j(1);
                int iM58064b2 = y15.m58064b(iM49766j11);
                if (iM49766j2 == 1) {
                    i12 = 1;
                } else {
                    i12 = 2;
                }
                return new C8918e5(i13, string, iM58064b2, i12, y15.m58065c(i11));
            }
            if (zM49765i4) {
                gl2Var.m49763g();
            }
            if (gl2Var.m49765i()) {
                z10 = true;
            }
            if (!gl2Var.m49765i()) {
                return new C8918e5(i13, string, -1, -1, -1);
            }
            int iM49766j13 = gl2Var.m49766j(8);
            iM49766j = gl2Var.m49766j(8);
            int iM49766j14 = gl2Var.m49766j(8);
            if (z10) {
                i11 = iM49766j;
                iM49766j2 = gl2Var.m49766j(1);
            } else {
                i11 = iM49766j;
                iM49766j2 = gl2Var.m49766j(1);
            }
            int iM58064b3 = y15.m58064b(iM49766j13);
            if (iM49766j2 == 1) {
                i12 = 1;
            } else {
                i12 = 2;
            }
            return new C8918e5(i13, string, iM58064b3, i12, y15.m58065c(i11));
        } catch (RuntimeException e10) {
            throw C8896dj.m48237b("Error parsing AV1 config", e10);
        }
    }
}
