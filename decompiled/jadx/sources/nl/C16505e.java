package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C16505e {

    /* JADX INFO: renamed from: g */
    public static final a f86067g = new a(null);

    /* JADX INFO: renamed from: a */
    public final int f86068a;

    /* JADX INFO: renamed from: b */
    public final String f86069b;

    /* JADX INFO: renamed from: c */
    public final int f86070c;

    /* JADX INFO: renamed from: d */
    public final String f86071d;

    /* JADX INFO: renamed from: e */
    public final String f86072e;

    /* JADX INFO: renamed from: f */
    public final long f86073f;

    public C16505e(int i10, String str, int i11, String str2, String str3, long j10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f86068a = i10;
        this.f86069b = str;
        this.f86070c = i11;
        this.f86071d = str2;
        this.f86072e = str3;
        this.f86073f = j10;
    }

    /* JADX INFO: renamed from: a */
    public final int m82956a() {
        return this.f86068a;
    }

    /* JADX INFO: renamed from: b */
    public final String m82957b() {
        return this.f86069b;
    }

    /* JADX INFO: renamed from: c */
    public final int m82958c() {
        return this.f86070c;
    }

    /* JADX INFO: renamed from: d */
    public final String m82959d() {
        return this.f86071d;
    }

    /* JADX INFO: renamed from: e */
    public final String m82960e() {
        return this.f86072e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16505e)) {
            return false;
        }
        C16505e c16505e = (C16505e) obj;
        return this.f86068a == c16505e.f86068a && C15526s.m79938b(this.f86069b, c16505e.f86069b) && this.f86070c == c16505e.f86070c && C15526s.m79938b(this.f86071d, c16505e.f86071d) && C15526s.m79938b(this.f86072e, c16505e.f86072e) && this.f86073f == c16505e.f86073f;
    }

    /* JADX INFO: renamed from: f */
    public final long m82961f() {
        return this.f86073f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f86068a) * 31) + this.f86069b.hashCode()) * 31) + Integer.hashCode(this.f86070c)) * 31) + this.f86071d.hashCode()) * 31) + this.f86072e.hashCode()) * 31) + Long.hashCode(this.f86073f);
    }

    public String toString() {
        return "BadgeMediaEntity(id=" + this.f86068a + ", mac=" + this.f86069b + ", mediaType=" + this.f86070c + ", previewPath=" + this.f86071d + ", pushPath=" + this.f86072e + ", time=" + this.f86073f + ")";
    }

    /* JADX INFO: renamed from: nl.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ C16505e(int i10, String str, int i11, String str2, String str3, long j10, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 0 : i10, str, i11, str2, str3, j10);
    }
}
