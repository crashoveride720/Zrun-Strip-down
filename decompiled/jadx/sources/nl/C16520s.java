package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C16520s {

    /* JADX INFO: renamed from: g */
    public static final a f86160g = new a(null);

    /* JADX INFO: renamed from: a */
    public final int f86161a;

    /* JADX INFO: renamed from: b */
    public String f86162b;

    /* JADX INFO: renamed from: c */
    public final String f86163c;

    /* JADX INFO: renamed from: d */
    public long f86164d;

    /* JADX INFO: renamed from: e */
    public boolean f86165e;

    /* JADX INFO: renamed from: f */
    public final int f86166f;

    public /* synthetic */ C16520s(int i10, String str, String str2, long j10, boolean z10, int i11, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? "" : str, (i12 & 4) != 0 ? "" : str2, (i12 & 8) != 0 ? 0L : j10, (i12 & 16) != 0 ? false : z10, (i12 & 32) != 0 ? 0 : i11);
    }

    /* JADX INFO: renamed from: a */
    public final String m83059a() {
        return this.f86163c;
    }

    /* JADX INFO: renamed from: b */
    public final int m83060b() {
        return this.f86161a;
    }

    /* JADX INFO: renamed from: c */
    public final String m83061c() {
        return this.f86162b;
    }

    /* JADX INFO: renamed from: d */
    public final int m83062d() {
        return this.f86166f;
    }

    /* JADX INFO: renamed from: e */
    public final long m83063e() {
        return this.f86164d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16520s)) {
            return false;
        }
        C16520s c16520s = (C16520s) obj;
        return this.f86161a == c16520s.f86161a && C15526s.m79938b(this.f86162b, c16520s.f86162b) && C15526s.m79938b(this.f86163c, c16520s.f86163c) && this.f86164d == c16520s.f86164d && this.f86165e == c16520s.f86165e && this.f86166f == c16520s.f86166f;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m83064f() {
        return this.f86165e;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f86161a) * 31) + this.f86162b.hashCode()) * 31) + this.f86163c.hashCode()) * 31) + Long.hashCode(this.f86164d)) * 31) + Boolean.hashCode(this.f86165e)) * 31) + Integer.hashCode(this.f86166f);
    }

    public String toString() {
        return "MusicEntity(id=" + this.f86161a + ", songTitle=" + this.f86162b + ", filePath=" + this.f86163c + ", time=" + this.f86164d + ", isUploaded=" + this.f86165e + ", sourceType=" + this.f86166f + ")";
    }

    /* JADX INFO: renamed from: nl.s$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public C16520s(int i10, String str, String str2, long j10, boolean z10, int i11) {
        str.getClass();
        str2.getClass();
        this.f86161a = i10;
        this.f86162b = str;
        this.f86163c = str2;
        this.f86164d = j10;
        this.f86165e = z10;
        this.f86166f = i11;
    }

    public C16520s() {
        this(0, null, null, 0L, false, 0, 63, null);
    }
}
