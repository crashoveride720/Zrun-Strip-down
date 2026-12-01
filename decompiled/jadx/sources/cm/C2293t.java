package cm;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C2293t {

    /* JADX INFO: renamed from: a */
    public final EnumC2305z f10291a;

    /* JADX INFO: renamed from: b */
    public final int f10292b;

    /* JADX INFO: renamed from: c */
    public final String f10293c;

    /* JADX INFO: renamed from: d */
    public String f10294d;

    /* JADX INFO: renamed from: e */
    public boolean f10295e;

    /* JADX INFO: renamed from: f */
    public boolean f10296f;

    /* JADX INFO: renamed from: g */
    public String f10297g;

    /* JADX INFO: renamed from: h */
    public boolean f10298h;

    /* JADX INFO: renamed from: i */
    public final EnumC2301x f10299i;

    /* JADX INFO: renamed from: j */
    public final String f10300j;

    /* JADX INFO: renamed from: k */
    public final int f10301k;

    /* JADX INFO: renamed from: l */
    public final String f10302l;

    /* JADX INFO: renamed from: m */
    public final int f10303m;

    /* JADX INFO: renamed from: n */
    public final int f10304n;

    /* JADX INFO: renamed from: o */
    public final int f10305o;

    /* JADX INFO: renamed from: p */
    public final String f10306p;

    public /* synthetic */ C2293t(EnumC2305z enumC2305z, int i10, String str, String str2, boolean z10, boolean z11, String str3, boolean z12, EnumC2301x enumC2301x, String str4, int i11, String str5, int i12, int i13, int i14, String str6, int i15, C15509j c15509j) {
        this(enumC2305z, i10, (i15 & 4) != 0 ? "" : str, (i15 & 8) != 0 ? "" : str2, (i15 & 16) != 0 ? false : z10, (i15 & 32) != 0 ? false : z11, (i15 & 64) != 0 ? "" : str3, (i15 & 128) != 0 ? false : z12, (i15 & 256) != 0 ? EnumC2301x.RECTANGLE : enumC2301x, (i15 & 512) != 0 ? "" : str4, (i15 & 1024) != 0 ? 0 : i11, (i15 & 2048) != 0 ? "" : str5, (i15 & 4096) != 0 ? 0 : i12, (i15 & 8192) != 0 ? -1 : i13, (i15 & 16384) != 0 ? 0 : i14, (i15 & 32768) != 0 ? "" : str6);
    }

    /* JADX INFO: renamed from: a */
    public final C2293t m9575a(EnumC2305z enumC2305z, int i10, String str, String str2, boolean z10, boolean z11, String str3, boolean z12, EnumC2301x enumC2301x, String str4, int i11, String str5, int i12, int i13, int i14, String str6) {
        enumC2305z.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new C2293t(enumC2305z, i10, str, str2, z10, z11, str3, z12, enumC2301x, str4, i11, str5, i12, i13, i14, str6);
    }

    /* JADX INFO: renamed from: c */
    public final int m9576c() {
        return this.f10305o;
    }

    /* JADX INFO: renamed from: d */
    public final String m9577d() {
        return this.f10302l;
    }

    /* JADX INFO: renamed from: e */
    public final String m9578e() {
        return this.f10306p;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2293t)) {
            return false;
        }
        C2293t c2293t = (C2293t) obj;
        return this.f10291a == c2293t.f10291a && this.f10292b == c2293t.f10292b && C15526s.m79938b(this.f10293c, c2293t.f10293c) && C15526s.m79938b(this.f10294d, c2293t.f10294d) && this.f10295e == c2293t.f10295e && this.f10296f == c2293t.f10296f && C15526s.m79938b(this.f10297g, c2293t.f10297g) && this.f10298h == c2293t.f10298h && this.f10299i == c2293t.f10299i && C15526s.m79938b(this.f10300j, c2293t.f10300j) && this.f10301k == c2293t.f10301k && C15526s.m79938b(this.f10302l, c2293t.f10302l) && this.f10303m == c2293t.f10303m && this.f10304n == c2293t.f10304n && this.f10305o == c2293t.f10305o && C15526s.m79938b(this.f10306p, c2293t.f10306p);
    }

    /* JADX INFO: renamed from: f */
    public final String m9579f() {
        return this.f10297g;
    }

    /* JADX INFO: renamed from: g */
    public final int m9580g() {
        return this.f10304n;
    }

    /* JADX INFO: renamed from: h */
    public final String m9581h() {
        return this.f10300j;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.f10291a.hashCode() * 31) + Integer.hashCode(this.f10292b)) * 31) + this.f10293c.hashCode()) * 31) + this.f10294d.hashCode()) * 31) + Boolean.hashCode(this.f10295e)) * 31) + Boolean.hashCode(this.f10296f)) * 31) + this.f10297g.hashCode()) * 31) + Boolean.hashCode(this.f10298h)) * 31;
        EnumC2301x enumC2301x = this.f10299i;
        return ((((((((((((((iHashCode + (enumC2301x == null ? 0 : enumC2301x.hashCode())) * 31) + this.f10300j.hashCode()) * 31) + Integer.hashCode(this.f10301k)) * 31) + this.f10302l.hashCode()) * 31) + Integer.hashCode(this.f10303m)) * 31) + Integer.hashCode(this.f10304n)) * 31) + Integer.hashCode(this.f10305o)) * 31) + this.f10306p.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final EnumC2301x m9582i() {
        return this.f10299i;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m9583j() {
        return this.f10295e;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m9584k() {
        return this.f10296f;
    }

    /* JADX INFO: renamed from: l */
    public final int m9585l() {
        return this.f10292b;
    }

    /* JADX INFO: renamed from: m */
    public final int m9586m() {
        return this.f10301k;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m9587n() {
        return this.f10298h;
    }

    /* JADX INFO: renamed from: o */
    public final EnumC2305z m9588o() {
        return this.f10291a;
    }

    /* JADX INFO: renamed from: p */
    public final String m9589p() {
        return this.f10294d;
    }

    /* JADX INFO: renamed from: q */
    public final void m9590q(boolean z10) {
        this.f10298h = z10;
    }

    public String toString() {
        return "DialItemModel(type=" + this.f10291a + ", icon=" + this.f10292b + ", title=" + this.f10293c + ", url=" + this.f10294d + ", hasCustom=" + this.f10295e + ", hasCustomBg=" + this.f10296f + ", customImagePath=" + this.f10297g + ", selected=" + this.f10298h + ", dialShape=" + this.f10299i + ", dialId=" + this.f10300j + ", platform=" + this.f10301k + ", binUrl=" + this.f10302l + ", serial=" + this.f10303m + ", deviceIndex=" + this.f10304n + ", binSize=" + this.f10305o + ", categoryName=" + this.f10306p + ")";
    }

    public C2293t(EnumC2305z enumC2305z, int i10, String str, String str2, boolean z10, boolean z11, String str3, boolean z12, EnumC2301x enumC2301x, String str4, int i11, String str5, int i12, int i13, int i14, String str6) {
        enumC2305z.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.f10291a = enumC2305z;
        this.f10292b = i10;
        this.f10293c = str;
        this.f10294d = str2;
        this.f10295e = z10;
        this.f10296f = z11;
        this.f10297g = str3;
        this.f10298h = z12;
        this.f10299i = enumC2301x;
        this.f10300j = str4;
        this.f10301k = i11;
        this.f10302l = str5;
        this.f10303m = i12;
        this.f10304n = i13;
        this.f10305o = i14;
        this.f10306p = str6;
    }
}
