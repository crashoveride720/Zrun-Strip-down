package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C16507f {

    /* JADX INFO: renamed from: a */
    public int f86080a;

    /* JADX INFO: renamed from: b */
    public final float f86081b;

    /* JADX INFO: renamed from: c */
    public final float f86082c;

    /* JADX INFO: renamed from: d */
    public final float f86083d;

    /* JADX INFO: renamed from: e */
    public final float f86084e;

    /* JADX INFO: renamed from: f */
    public final long f86085f;

    /* JADX INFO: renamed from: g */
    public final String f86086g;

    public /* synthetic */ C16507f(int i10, float f10, float f11, float f12, float f13, long j10, String str, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? 0.0f : f10, (i11 & 4) != 0 ? 0.0f : f11, (i11 & 8) != 0 ? 0.0f : f12, (i11 & 16) != 0 ? 0.0f : f13, j10, str);
    }

    /* JADX INFO: renamed from: a */
    public final float m82968a() {
        return this.f86082c;
    }

    /* JADX INFO: renamed from: b */
    public final int m82969b() {
        return this.f86080a;
    }

    /* JADX INFO: renamed from: c */
    public final float m82970c() {
        return this.f86083d;
    }

    /* JADX INFO: renamed from: d */
    public final String m82971d() {
        return this.f86086g;
    }

    /* JADX INFO: renamed from: e */
    public final long m82972e() {
        return this.f86085f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16507f)) {
            return false;
        }
        C16507f c16507f = (C16507f) obj;
        return this.f86080a == c16507f.f86080a && Float.compare(this.f86081b, c16507f.f86081b) == 0 && Float.compare(this.f86082c, c16507f.f86082c) == 0 && Float.compare(this.f86083d, c16507f.f86083d) == 0 && Float.compare(this.f86084e, c16507f.f86084e) == 0 && this.f86085f == c16507f.f86085f && C15526s.m79938b(this.f86086g, c16507f.f86086g);
    }

    /* JADX INFO: renamed from: f */
    public final float m82973f() {
        return this.f86081b;
    }

    /* JADX INFO: renamed from: g */
    public final float m82974g() {
        return this.f86084e;
    }

    /* JADX INFO: renamed from: h */
    public final void m82975h(int i10) {
        this.f86080a = i10;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.f86080a) * 31) + Float.hashCode(this.f86081b)) * 31) + Float.hashCode(this.f86082c)) * 31) + Float.hashCode(this.f86083d)) * 31) + Float.hashCode(this.f86084e)) * 31) + Long.hashCode(this.f86085f)) * 31) + this.f86086g.hashCode();
    }

    public String toString() {
        return "BloodFatEntity(id=" + this.f86080a + ", totalCholesterol=" + this.f86081b + ", highCholesterol=" + this.f86082c + ", lowCholesterol=" + this.f86083d + ", triglycerides=" + this.f86084e + ", time=" + this.f86085f + ", mac=" + this.f86086g + ")";
    }

    public C16507f(int i10, float f10, float f11, float f12, float f13, long j10, String str) {
        str.getClass();
        this.f86080a = i10;
        this.f86081b = f10;
        this.f86082c = f11;
        this.f86083d = f12;
        this.f86084e = f13;
        this.f86085f = j10;
        this.f86086g = str;
    }
}
