package p736xk;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: xk.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C20205d {

    /* JADX INFO: renamed from: a */
    public final String f99969a;

    /* JADX INFO: renamed from: b */
    public final int f99970b;

    /* JADX INFO: renamed from: c */
    public final int f99971c;

    /* JADX INFO: renamed from: d */
    public final long f99972d;

    /* JADX INFO: renamed from: e */
    public final int f99973e;

    /* JADX INFO: renamed from: f */
    public final long f99974f;

    public C20205d(String str, int i10, int i11, long j10, int i12, long j11) {
        str.getClass();
        this.f99969a = str;
        this.f99970b = i10;
        this.f99971c = i11;
        this.f99972d = j10;
        this.f99973e = i12;
        this.f99974f = j11;
    }

    /* JADX INFO: renamed from: a */
    public final long m95544a() {
        return this.f99972d;
    }

    /* JADX INFO: renamed from: b */
    public final String m95545b() {
        return this.f99969a;
    }

    /* JADX INFO: renamed from: c */
    public final int m95546c() {
        return this.f99971c;
    }

    /* JADX INFO: renamed from: d */
    public final int m95547d() {
        return this.f99970b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20205d)) {
            return false;
        }
        C20205d c20205d = (C20205d) obj;
        return C15526s.m79938b(this.f99969a, c20205d.f99969a) && this.f99970b == c20205d.f99970b && this.f99971c == c20205d.f99971c && this.f99972d == c20205d.f99972d && this.f99973e == c20205d.f99973e && this.f99974f == c20205d.f99974f;
    }

    public int hashCode() {
        return (((((((((this.f99969a.hashCode() * 31) + Integer.hashCode(this.f99970b)) * 31) + Integer.hashCode(this.f99971c)) * 31) + Long.hashCode(this.f99972d)) * 31) + Integer.hashCode(this.f99973e)) * 31) + Long.hashCode(this.f99974f);
    }

    public String toString() {
        return "VideoInfo(filePath=" + this.f99969a + ", width=" + this.f99970b + ", height=" + this.f99971c + ", duration=" + this.f99972d + ", fps=" + this.f99973e + ", bitrate=" + this.f99974f + ")";
    }
}
