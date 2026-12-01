package com.google.android.gms.internal.ads;

import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class y15 {

    /* JADX INFO: renamed from: h */
    public static final y15 f60040h;

    /* JADX INFO: renamed from: a */
    public final int f60041a;

    /* JADX INFO: renamed from: b */
    public final int f60042b;

    /* JADX INFO: renamed from: c */
    public final int f60043c;

    /* JADX INFO: renamed from: d */
    public final byte[] f60044d;

    /* JADX INFO: renamed from: e */
    public final int f60045e;

    /* JADX INFO: renamed from: f */
    public final int f60046f;

    /* JADX INFO: renamed from: g */
    public int f60047g;

    static {
        la4 la4Var = new la4();
        la4Var.m52217a(1);
        la4Var.m52218b(2);
        la4Var.m52219c(3);
        f60040h = la4Var.m52223g();
        la4 la4Var2 = new la4();
        la4Var2.m52217a(1);
        la4Var2.m52218b(1);
        la4Var2.m52219c(2);
        la4Var2.m52223g();
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ y15(int i10, int i11, int i12, byte[] bArr, int i13, int i14, byte[] bArr2) {
        this.f60041a = i10;
        this.f60042b = i11;
        this.f60043c = i12;
        this.f60044d = bArr;
        this.f60045e = i13;
        this.f60046f = i14;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m58063a(y15 y15Var) {
        if (y15Var == null) {
            return true;
        }
        int i10 = y15Var.f60041a;
        if (i10 != -1 && i10 != 1 && i10 != 2) {
            return false;
        }
        int i11 = y15Var.f60042b;
        if (i11 != -1 && i11 != 2) {
            return false;
        }
        int i12 = y15Var.f60043c;
        if ((i12 != -1 && i12 != 3) || y15Var.f60044d != null) {
            return false;
        }
        int i13 = y15Var.f60046f;
        if (i13 != -1 && i13 != 8) {
            return false;
        }
        int i14 = y15Var.f60045e;
        return i14 == -1 || i14 == 8;
    }

    /* JADX INFO: renamed from: b */
    public static int m58064b(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    /* JADX INFO: renamed from: c */
    public static int m58065c(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 4) {
            return 10;
        }
        if (i10 == 13) {
            return 2;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    /* JADX INFO: renamed from: h */
    public static String m58066h(int i10) {
        if (i10 == -1) {
            return "Unset color space";
        }
        if (i10 == 6) {
            return "BT2020";
        }
        if (i10 == 1) {
            return "BT709";
        }
        if (i10 == 2) {
            return "BT601";
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 22);
        sb2.append("Undefined color space ");
        sb2.append(i10);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    public static String m58067i(int i10) {
        if (i10 == -1) {
            return "Unset color transfer";
        }
        if (i10 == 10) {
            return "Gamma 2.2";
        }
        if (i10 == 1) {
            return "Linear";
        }
        if (i10 == 2) {
            return "sRGB";
        }
        if (i10 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i10 == 6) {
            return "ST2084 PQ";
        }
        if (i10 == 7) {
            return "HLG";
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 25);
        sb2.append("Undefined color transfer ");
        sb2.append(i10);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j */
    public static String m58068j(int i10) {
        if (i10 == -1) {
            return "Unset color range";
        }
        if (i10 == 1) {
            return "Full range";
        }
        if (i10 == 2) {
            return "Limited range";
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 22);
        sb2.append("Undefined color range ");
        sb2.append(i10);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public final la4 m58069d() {
        return new la4(this, null);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m58070e() {
        return (this.f60045e == -1 || this.f60046f == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y15.class == obj.getClass()) {
            y15 y15Var = (y15) obj;
            if (this.f60041a == y15Var.f60041a && this.f60042b == y15Var.f60042b && this.f60043c == y15Var.f60043c && Arrays.equals(this.f60044d, y15Var.f60044d) && this.f60045e == y15Var.f60045e && this.f60046f == y15Var.f60046f) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m58071f() {
        return (this.f60041a == -1 || this.f60042b == -1 || this.f60043c == -1) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public final String m58072g() {
        String str;
        String string;
        if (m58071f()) {
            Object[] objArr = {m58066h(this.f60041a), m58068j(this.f60042b), m58067i(this.f60043c)};
            String str2 = m93.f52494a;
            str = String.format(Locale.US, "%s/%s/%s", objArr);
        } else {
            str = "NA/NA/NA";
        }
        if (m58070e()) {
            int i10 = this.f60045e;
            int i11 = this.f60046f;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 1 + String.valueOf(i11).length());
            sb2.append(i10);
            sb2.append(WatchConstant.FAT_FS_ROOT);
            sb2.append(i11);
            string = sb2.toString();
        } else {
            string = "NA/NA";
        }
        StringBuilder sb3 = new StringBuilder(str.length() + 1 + string.length());
        sb3.append(str);
        sb3.append(WatchConstant.FAT_FS_ROOT);
        sb3.append(string);
        return sb3.toString();
    }

    public final int hashCode() {
        int i10 = this.f60047g;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((((((((((this.f60041a + 527) * 31) + this.f60042b) * 31) + this.f60043c) * 31) + Arrays.hashCode(this.f60044d)) * 31) + this.f60045e) * 31) + this.f60046f;
        this.f60047g = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String string;
        int i10 = this.f60045e;
        int i11 = this.f60043c;
        int i12 = this.f60042b;
        String strM58066h = m58066h(this.f60041a);
        String strM58068j = m58068j(i12);
        String strM58067i = m58067i(i11);
        String string2 = "NA";
        if (i10 != -1) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 8);
            sb2.append(i10);
            sb2.append("bit Luma");
            string = sb2.toString();
        } else {
            string = "NA";
        }
        int i13 = this.f60046f;
        if (i13 != -1) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(i13).length() + 10);
            sb3.append(i13);
            sb3.append("bit Chroma");
            string2 = sb3.toString();
        }
        boolean z10 = this.f60044d != null;
        StringBuilder sb4 = new StringBuilder(strM58066h.length() + 12 + strM58068j.length() + 2 + strM58067i.length() + 2 + String.valueOf(z10).length() + 2 + string.length() + 2 + string2.length() + 1);
        sb4.append("ColorInfo(");
        sb4.append(strM58066h);
        sb4.append(", ");
        sb4.append(strM58068j);
        sb4.append(", ");
        sb4.append(strM58067i);
        sb4.append(", ");
        sb4.append(z10);
        sb4.append(", ");
        sb4.append(string);
        sb4.append(", ");
        sb4.append(string2);
        sb4.append(")");
        return sb4.toString();
    }
}
