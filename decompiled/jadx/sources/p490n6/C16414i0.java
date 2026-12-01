package p490n6;

import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import p614rp.C18238m0;
import p687vo.C19601a;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: n6.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C16414i0 {
    /* JADX INFO: renamed from: a */
    public static final C16410g0 m82602a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (str != null || str2 != null || str3 != null || str4 != null || str5 != null) {
            return new C16410g0(m82604c(str, str2, str3, str4, str5), str6, str, str2, str3, str4, str5);
        }
        C16412h0.m82600a("At least one of scheme, authority, path, query, or fragment must be non-null.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C16410g0 m82603b(String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            str5 = null;
        }
        if ((i10 & 32) != 0) {
            str6 = C18238m0.f93350c;
        }
        return m82602a(str, str2, str3, str4, str5, str6);
    }

    /* JADX INFO: renamed from: c */
    public static final String m82604c(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(str);
            sb2.append(':');
        }
        if (str2 != null) {
            sb2.append("//");
            sb2.append(str2);
        }
        if (str3 != null) {
            sb2.append(str3);
        }
        if (str4 != null) {
            sb2.append('?');
            sb2.append(str4);
        }
        if (str5 != null) {
            sb2.append('#');
            sb2.append(str5);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static final String m82605d(C16410g0 c16410g0) {
        List<String> listM82607f = m82607f(c16410g0);
        if (listM82607f.isEmpty()) {
            return null;
        }
        String strM82572b = c16410g0.m82572b();
        strM82572b.getClass();
        return C20771a0.m97542h0(listM82607f, c16410g0.m82574d(), C19606c0.m93828U(strM82572b, c16410g0.m82574d(), false, 2, null) ? c16410g0.m82574d() : "", null, 0, null, null, 60, null);
    }

    /* JADX INFO: renamed from: e */
    public static final int m82606e(String str) {
        if (str != null) {
            return str.length();
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public static final List<String> m82607f(C16410g0 c16410g0) {
        String strM82572b = c16410g0.m82572b();
        if (strM82572b == null) {
            return C20803r.m97725l();
        }
        ArrayList arrayList = new ArrayList();
        int iM93917l0 = -1;
        while (iM93917l0 < strM82572b.length()) {
            int i10 = iM93917l0 + 1;
            iM93917l0 = C19614g0.m93917l0(strM82572b, '/', i10, false, 4, null);
            if (iM93917l0 == -1) {
                iM93917l0 = strM82572b.length();
            }
            String strSubstring = strM82572b.substring(i10, iM93917l0);
            if (strSubstring.length() > 0) {
                arrayList.add(strSubstring);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static final C16410g0 m82608g(String str, String str2, String str3) {
        String strSubstring;
        String strSubstring2;
        boolean z10 = true;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = 0;
        while (i15 < str.length()) {
            char cCharAt = str.charAt(i15);
            if (cCharAt != '#') {
                if (cCharAt != '/') {
                    if (cCharAt != ':') {
                        if (cCharAt == '?' && i12 == -1 && i10 == -1) {
                            i12 = i15 + 1;
                        }
                    } else if (z10 && i12 == -1 && i10 == -1) {
                        int i16 = i15 + 2;
                        if (i16 < str2.length() && str2.charAt(i15 + 1) == '/' && str2.charAt(i16) == '/') {
                            i13 = i15 + 3;
                            z10 = false;
                            i14 = i15;
                            i15 = i16;
                        } else if (C15526s.m79938b(str, str2)) {
                            i11 = i15 + 1;
                            i14 = i15;
                            i15 = i11;
                            i13 = i15;
                        }
                    }
                } else if (i11 == -1 && i12 == -1 && i10 == -1) {
                    i11 = i13 == -1 ? 0 : i15;
                    z10 = false;
                }
            } else if (i10 == -1) {
                i10 = i15 + 1;
            }
            i15++;
        }
        int iMin = Math.min(i10 == -1 ? Integer.MAX_VALUE : i10 - 1, str.length());
        int iMin2 = Math.min(i12 == -1 ? Integer.MAX_VALUE : i12 - 1, iMin);
        if (i13 != -1) {
            strSubstring2 = str.substring(0, i14);
            strSubstring = str.substring(i13, Math.min(i11 != -1 ? i11 : Integer.MAX_VALUE, iMin2));
        } else {
            strSubstring = null;
            strSubstring2 = null;
        }
        String strSubstring3 = i11 != -1 ? str.substring(i11, iMin2) : null;
        String strSubstring4 = i12 != -1 ? str.substring(i12, iMin) : null;
        String strSubstring5 = i10 != -1 ? str.substring(i10, str.length()) : null;
        byte[] bArr = new byte[Math.max(0, Math.max(m82606e(strSubstring2), Math.max(m82606e(strSubstring), Math.max(m82606e(strSubstring3), Math.max(m82606e(strSubstring4), m82606e(strSubstring5))))) - 2)];
        return new C16410g0(str, str3, strSubstring2 != null ? m82609h(strSubstring2, bArr) : null, strSubstring != null ? m82609h(strSubstring, bArr) : null, strSubstring3 != null ? m82609h(strSubstring3, bArr) : null, strSubstring4 != null ? m82609h(strSubstring4, bArr) : null, strSubstring5 != null ? m82609h(strSubstring5, bArr) : null);
    }

    /* JADX INFO: renamed from: h */
    public static final String m82609h(String str, byte[] bArr) {
        byte[] bArr2;
        int length = str.length();
        int i10 = 0;
        int iMax = Math.max(0, length - 2);
        int i11 = 0;
        while (true) {
            if (i10 < iMax) {
                bArr2 = bArr;
                if (str.charAt(i10) == '%') {
                    int i12 = i10 + 3;
                    try {
                        bArr2[i11] = (byte) Integer.parseInt(str.substring(i10 + 1, i12), C19601a.m93794a(16));
                        i11++;
                        bArr = bArr2;
                        i10 = i12;
                    } catch (NumberFormatException unused) {
                        bArr2[i11] = (byte) str.charAt(i10);
                        i11++;
                        i10++;
                        bArr = bArr2;
                    }
                }
            } else {
                if (i10 == i11) {
                    return str;
                }
                if (i10 >= length) {
                    return C19606c0.m93811D(bArr, 0, i11, false, 5, null);
                }
                bArr2 = bArr;
            }
            bArr2[i11] = (byte) str.charAt(i10);
            i11++;
            i10++;
            bArr = bArr2;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final C16410g0 m82610i(String str, String str2) {
        String str3;
        String str4;
        if (C15526s.m79938b(str2, WatchConstant.FAT_FS_ROOT)) {
            str3 = str;
            str4 = str2;
        } else {
            str3 = str;
            str4 = str2;
            str = C19606c0.m93824Q(str3, str4, WatchConstant.FAT_FS_ROOT, false, 4, null);
        }
        return m82608g(str, str3, str4);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ C16410g0 m82611j(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = C18238m0.f93350c;
        }
        return m82610i(str, str2);
    }
}
