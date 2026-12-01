package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C16512k {

    /* JADX INFO: renamed from: a */
    public final int f86113a;

    /* JADX INFO: renamed from: b */
    public final String f86114b;

    /* JADX INFO: renamed from: c */
    public final String f86115c;

    /* JADX INFO: renamed from: d */
    public final String f86116d;

    /* JADX INFO: renamed from: e */
    public final int f86117e;

    /* JADX INFO: renamed from: f */
    public final String f86118f;

    /* JADX INFO: renamed from: g */
    public final String f86119g;

    /* JADX INFO: renamed from: h */
    public final int f86120h;

    /* JADX INFO: renamed from: i */
    public final String f86121i;

    public C16512k(int i10, String str, String str2, String str3, int i11, String str4, String str5, int i12, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.f86113a = i10;
        this.f86114b = str;
        this.f86115c = str2;
        this.f86116d = str3;
        this.f86117e = i11;
        this.f86118f = str4;
        this.f86119g = str5;
        this.f86120h = i12;
        this.f86121i = str6;
    }

    /* JADX INFO: renamed from: a */
    public final int m83005a() {
        return this.f86120h;
    }

    /* JADX INFO: renamed from: b */
    public final String m83006b() {
        return this.f86119g;
    }

    /* JADX INFO: renamed from: c */
    public final String m83007c() {
        return this.f86121i;
    }

    /* JADX INFO: renamed from: d */
    public final String m83008d() {
        return this.f86114b;
    }

    /* JADX INFO: renamed from: e */
    public final String m83009e() {
        return this.f86116d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16512k)) {
            return false;
        }
        C16512k c16512k = (C16512k) obj;
        return this.f86113a == c16512k.f86113a && C15526s.m79938b(this.f86114b, c16512k.f86114b) && C15526s.m79938b(this.f86115c, c16512k.f86115c) && C15526s.m79938b(this.f86116d, c16512k.f86116d) && this.f86117e == c16512k.f86117e && C15526s.m79938b(this.f86118f, c16512k.f86118f) && C15526s.m79938b(this.f86119g, c16512k.f86119g) && this.f86120h == c16512k.f86120h && C15526s.m79938b(this.f86121i, c16512k.f86121i);
    }

    /* JADX INFO: renamed from: f */
    public final String m83010f() {
        return this.f86115c;
    }

    /* JADX INFO: renamed from: g */
    public final int m83011g() {
        return this.f86113a;
    }

    /* JADX INFO: renamed from: h */
    public final int m83012h() {
        return this.f86117e;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.f86113a) * 31) + this.f86114b.hashCode()) * 31) + this.f86115c.hashCode()) * 31) + this.f86116d.hashCode()) * 31) + Integer.hashCode(this.f86117e)) * 31) + this.f86118f.hashCode()) * 31) + this.f86119g.hashCode()) * 31) + Integer.hashCode(this.f86120h)) * 31) + this.f86121i.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final String m83013i() {
        return this.f86118f;
    }

    public String toString() {
        return "DetailsDialEntity(id=" + this.f86113a + ", deviceNum=" + this.f86114b + ", dialNum=" + this.f86115c + ", dialId=" + this.f86116d + ", platform=" + this.f86117e + ", previewUrl=" + this.f86118f + ", binUrl=" + this.f86119g + ", binSize=" + this.f86120h + ", categoryName=" + this.f86121i + ")";
    }

    public /* synthetic */ C16512k(int i10, String str, String str2, String str3, int i11, String str4, String str5, int i12, String str6, int i13, C15509j c15509j) {
        this((i13 & 1) != 0 ? 0 : i10, str, str2, str3, i11, str4, str5, (i13 & 128) != 0 ? 0 : i12, (i13 & 256) != 0 ? "" : str6);
    }
}
