package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C16519r {

    /* JADX INFO: renamed from: a */
    public int f86156a;

    /* JADX INFO: renamed from: b */
    public float f86157b;

    /* JADX INFO: renamed from: c */
    public long f86158c;

    /* JADX INFO: renamed from: d */
    public final String f86159d;

    public C16519r(int i10, float f10, long j10, String str) {
        str.getClass();
        this.f86156a = i10;
        this.f86157b = f10;
        this.f86158c = j10;
        this.f86159d = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m83054a() {
        return this.f86156a;
    }

    /* JADX INFO: renamed from: b */
    public final String m83055b() {
        return this.f86159d;
    }

    /* JADX INFO: renamed from: c */
    public final float m83056c() {
        return this.f86157b;
    }

    /* JADX INFO: renamed from: d */
    public final long m83057d() {
        return this.f86158c;
    }

    /* JADX INFO: renamed from: e */
    public final void m83058e(int i10) {
        this.f86156a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16519r)) {
            return false;
        }
        C16519r c16519r = (C16519r) obj;
        return this.f86156a == c16519r.f86156a && Float.compare(this.f86157b, c16519r.f86157b) == 0 && this.f86158c == c16519r.f86158c && C15526s.m79938b(this.f86159d, c16519r.f86159d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f86156a) * 31) + Float.hashCode(this.f86157b)) * 31) + Long.hashCode(this.f86158c)) * 31) + this.f86159d.hashCode();
    }

    public String toString() {
        return "MetEntity(id=" + this.f86156a + ", metValue=" + this.f86157b + ", time=" + this.f86158c + ", mac=" + this.f86159d + ")";
    }

    public /* synthetic */ C16519r(int i10, float f10, long j10, String str, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10, f10, j10, str);
    }
}
