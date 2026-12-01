package nl;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C16511j {

    /* JADX INFO: renamed from: a */
    public final long f86103a;

    /* JADX INFO: renamed from: b */
    public final String f86104b;

    /* JADX INFO: renamed from: c */
    public final String f86105c;

    /* JADX INFO: renamed from: d */
    public final int f86106d;

    /* JADX INFO: renamed from: e */
    public final int f86107e;

    /* JADX INFO: renamed from: f */
    public final int f86108f;

    /* JADX INFO: renamed from: g */
    public final int f86109g;

    /* JADX INFO: renamed from: h */
    public final String f86110h;

    /* JADX INFO: renamed from: i */
    public final String f86111i;

    /* JADX INFO: renamed from: j */
    public final long f86112j;

    public C16511j(long j10, String str, String str2, int i10, int i11, int i12, int i13, String str3, String str4, long j11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f86103a = j10;
        this.f86104b = str;
        this.f86105c = str2;
        this.f86106d = i10;
        this.f86107e = i11;
        this.f86108f = i12;
        this.f86109g = i13;
        this.f86110h = str3;
        this.f86111i = str4;
        this.f86112j = j11;
    }

    /* JADX INFO: renamed from: a */
    public final int m82995a() {
        return this.f86109g;
    }

    /* JADX INFO: renamed from: b */
    public final int m82996b() {
        return this.f86106d;
    }

    /* JADX INFO: renamed from: c */
    public final int m82997c() {
        return this.f86108f;
    }

    /* JADX INFO: renamed from: d */
    public final int m82998d() {
        return this.f86107e;
    }

    /* JADX INFO: renamed from: e */
    public final long m82999e() {
        return this.f86103a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16511j)) {
            return false;
        }
        C16511j c16511j = (C16511j) obj;
        return this.f86103a == c16511j.f86103a && C15526s.m79938b(this.f86104b, c16511j.f86104b) && C15526s.m79938b(this.f86105c, c16511j.f86105c) && this.f86106d == c16511j.f86106d && this.f86107e == c16511j.f86107e && this.f86108f == c16511j.f86108f && this.f86109g == c16511j.f86109g && C15526s.m79938b(this.f86110h, c16511j.f86110h) && C15526s.m79938b(this.f86111i, c16511j.f86111i) && this.f86112j == c16511j.f86112j;
    }

    /* JADX INFO: renamed from: f */
    public final String m83000f() {
        return this.f86104b;
    }

    /* JADX INFO: renamed from: g */
    public final String m83001g() {
        return this.f86110h;
    }

    /* JADX INFO: renamed from: h */
    public final String m83002h() {
        return this.f86111i;
    }

    public int hashCode() {
        return (((((((((((((((((Long.hashCode(this.f86103a) * 31) + this.f86104b.hashCode()) * 31) + this.f86105c.hashCode()) * 31) + Integer.hashCode(this.f86106d)) * 31) + Integer.hashCode(this.f86107e)) * 31) + Integer.hashCode(this.f86108f)) * 31) + Integer.hashCode(this.f86109g)) * 31) + this.f86110h.hashCode()) * 31) + this.f86111i.hashCode()) * 31) + Long.hashCode(this.f86112j);
    }

    /* JADX INFO: renamed from: i */
    public final String m83003i() {
        return this.f86105c;
    }

    /* JADX INFO: renamed from: j */
    public final long m83004j() {
        return this.f86112j;
    }

    public String toString() {
        return "DanmakuHistoryEntity(id=" + this.f86103a + ", mac=" + this.f86104b + ", text=" + this.f86105c + ", duration=" + this.f86106d + ", fontSize=" + this.f86107e + ", fontColor=" + this.f86108f + ", backgroundColor=" + this.f86109g + ", previewPath=" + this.f86110h + ", pushPath=" + this.f86111i + ", time=" + this.f86112j + ")";
    }
}
