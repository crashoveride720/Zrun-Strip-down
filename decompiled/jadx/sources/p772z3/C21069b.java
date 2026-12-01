package p772z3;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import p567q2.C17592y;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18642w;

/* JADX INFO: renamed from: z3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C21069b implements C17593z.a {

    /* JADX INFO: renamed from: a */
    public final int f102397a;

    /* JADX INFO: renamed from: b */
    public final String f102398b;

    /* JADX INFO: renamed from: c */
    public final String f102399c;

    /* JADX INFO: renamed from: d */
    public final String f102400d;

    /* JADX INFO: renamed from: e */
    public final boolean f102401e;

    /* JADX INFO: renamed from: f */
    public final int f102402f;

    public C21069b(int i10, String str, String str2, String str3, boolean z10, int i11) {
        C18598a.m90012a(i11 == -1 || i11 > 0);
        this.f102397a = i10;
        this.f102398b = str;
        this.f102399c = str2;
        this.f102400d = str3;
        this.f102401e = z10;
        this.f102402f = i11;
    }

    /* JADX INFO: renamed from: b */
    public static C21069b m98422b(Map<String, List<String>> map) {
        boolean z10;
        int i10;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i11;
        List<String> list = map.get("icy-br");
        boolean z11 = true;
        int i12 = -1;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i11 = Integer.parseInt(str4) * 1000;
                if (i11 > 0) {
                    z10 = true;
                } else {
                    try {
                        C18642w.m90344i("IcyHeaders", "Invalid bitrate: " + str4);
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        C18642w.m90344i("IcyHeaders", "Invalid bitrate header: " + str4);
                        z10 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
            i10 = i11;
        } else {
            z10 = false;
            i10 = -1;
        }
        List<String> list2 = map.get("icy-genre");
        if (list2 != null) {
            str = list2.get(0);
            z10 = true;
        } else {
            str = null;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str2 = list3.get(0);
            z10 = true;
        } else {
            str2 = null;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str3 = list4.get(0);
            z10 = true;
        } else {
            str3 = null;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i13 = Integer.parseInt(str5);
                if (i13 > 0) {
                    i12 = i13;
                } else {
                    try {
                        C18642w.m90344i("IcyHeaders", "Invalid metadata interval: " + str5);
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = i13;
                        C18642w.m90344i("IcyHeaders", "Invalid metadata interval: " + str5);
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        int i14 = i12;
        if (z10) {
            return new C21069b(i10, str, str2, str3, zEquals, i14);
        }
        return null;
    }

    @Override // p567q2.C17593z.a
    /* JADX INFO: renamed from: a */
    public void mo660a(C17592y.b bVar) {
        String str = this.f102399c;
        if (str != null) {
            bVar.m85975m0(str);
        }
        String str2 = this.f102398b;
        if (str2 != null) {
            bVar.m85965c0(str2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C21069b.class == obj.getClass()) {
            C21069b c21069b = (C21069b) obj;
            if (this.f102397a == c21069b.f102397a && Objects.equals(this.f102398b, c21069b.f102398b) && Objects.equals(this.f102399c, c21069b.f102399c) && Objects.equals(this.f102400d, c21069b.f102400d) && this.f102401e == c21069b.f102401e && this.f102402f == c21069b.f102402f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (527 + this.f102397a) * 31;
        String str = this.f102398b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f102399c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f102400d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f102401e ? 1 : 0)) * 31) + this.f102402f;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f102399c + "\", genre=\"" + this.f102398b + "\", bitrate=" + this.f102397a + ", metadataInterval=" + this.f102402f;
    }
}
