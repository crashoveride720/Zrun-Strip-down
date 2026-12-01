package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C16509h {

    /* JADX INFO: renamed from: a */
    public final int f86091a;

    /* JADX INFO: renamed from: b */
    public String f86092b;

    /* JADX INFO: renamed from: c */
    public final int f86093c;

    /* JADX INFO: renamed from: d */
    public final long f86094d;

    /* JADX INFO: renamed from: e */
    public final int f86095e;

    /* JADX INFO: renamed from: f */
    public final String f86096f;

    /* JADX INFO: renamed from: g */
    public final String f86097g;

    /* JADX INFO: renamed from: h */
    public final String f86098h;

    /* JADX INFO: renamed from: i */
    public final int f86099i;

    public /* synthetic */ C16509h(int i10, String str, int i11, long j10, int i12, String str2, String str3, String str4, int i13, int i14, C15509j c15509j) {
        this((i14 & 1) != 0 ? 0 : i10, (i14 & 2) != 0 ? "" : str, i11, j10, (i14 & 16) != 0 ? 0 : i12, (i14 & 32) != 0 ? null : str2, (i14 & 64) != 0 ? null : str3, (i14 & 128) != 0 ? null : str4, (i14 & 256) != 0 ? 0 : i13);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C16509h m82981b(C16509h c16509h, int i10, String str, int i11, long j10, int i12, String str2, String str3, String str4, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = c16509h.f86091a;
        }
        if ((i14 & 2) != 0) {
            str = c16509h.f86092b;
        }
        if ((i14 & 4) != 0) {
            i11 = c16509h.f86093c;
        }
        if ((i14 & 8) != 0) {
            j10 = c16509h.f86094d;
        }
        if ((i14 & 16) != 0) {
            i12 = c16509h.f86095e;
        }
        if ((i14 & 32) != 0) {
            str2 = c16509h.f86096f;
        }
        if ((i14 & 64) != 0) {
            str3 = c16509h.f86097g;
        }
        if ((i14 & 128) != 0) {
            str4 = c16509h.f86098h;
        }
        if ((i14 & 256) != 0) {
            i13 = c16509h.f86099i;
        }
        int i15 = i13;
        String str5 = str3;
        int i16 = i12;
        long j11 = j10;
        int i17 = i11;
        return c16509h.m82982a(i10, str, i17, j11, i16, str2, str5, str4, i15);
    }

    /* JADX INFO: renamed from: a */
    public final C16509h m82982a(int i10, String str, int i11, long j10, int i12, String str2, String str3, String str4, int i13) {
        str.getClass();
        return new C16509h(i10, str, i11, j10, i12, str2, str3, str4, i13);
    }

    /* JADX INFO: renamed from: c */
    public final int m82983c() {
        return this.f86099i;
    }

    /* JADX INFO: renamed from: d */
    public final String m82984d() {
        return this.f86098h;
    }

    /* JADX INFO: renamed from: e */
    public final String m82985e() {
        return this.f86097g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16509h)) {
            return false;
        }
        C16509h c16509h = (C16509h) obj;
        return this.f86091a == c16509h.f86091a && C15526s.m79938b(this.f86092b, c16509h.f86092b) && this.f86093c == c16509h.f86093c && this.f86094d == c16509h.f86094d && this.f86095e == c16509h.f86095e && C15526s.m79938b(this.f86096f, c16509h.f86096f) && C15526s.m79938b(this.f86097g, c16509h.f86097g) && C15526s.m79938b(this.f86098h, c16509h.f86098h) && this.f86099i == c16509h.f86099i;
    }

    /* JADX INFO: renamed from: f */
    public final int m82986f() {
        return this.f86091a;
    }

    /* JADX INFO: renamed from: g */
    public final int m82987g() {
        return this.f86095e;
    }

    /* JADX INFO: renamed from: h */
    public final int m82988h() {
        return this.f86093c;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.f86091a) * 31) + this.f86092b.hashCode()) * 31) + Integer.hashCode(this.f86093c)) * 31) + Long.hashCode(this.f86094d)) * 31) + Integer.hashCode(this.f86095e)) * 31;
        String str = this.f86096f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f86097g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f86098h;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.f86099i);
    }

    /* JADX INFO: renamed from: i */
    public final String m82989i() {
        return this.f86092b;
    }

    /* JADX INFO: renamed from: j */
    public final long m82990j() {
        return this.f86094d;
    }

    /* JADX INFO: renamed from: k */
    public final String m82991k() {
        return this.f86096f;
    }

    public String toString() {
        return "ChatMessageEntity(id=" + this.f86091a + ", text=" + this.f86092b + ", sender=" + this.f86093c + ", timestamp=" + this.f86094d + ", msgType=" + this.f86095e + ", userID=" + this.f86096f + ", filePath=" + this.f86097g + ", chatId=" + this.f86098h + ", aiType=" + this.f86099i + ")";
    }

    public C16509h(int i10, String str, int i11, long j10, int i12, String str2, String str3, String str4, int i13) {
        str.getClass();
        this.f86091a = i10;
        this.f86092b = str;
        this.f86093c = i11;
        this.f86094d = j10;
        this.f86095e = i12;
        this.f86096f = str2;
        this.f86097g = str3;
        this.f86098h = str4;
        this.f86099i = i13;
    }
}
