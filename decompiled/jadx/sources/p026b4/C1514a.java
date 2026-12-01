package p026b4;

import ng.C16477h;
import p567q2.C17593z;

/* JADX INFO: renamed from: b4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1514a implements C17593z.a {

    /* JADX INFO: renamed from: a */
    public final long f6985a;

    /* JADX INFO: renamed from: b */
    public final long f6986b;

    /* JADX INFO: renamed from: c */
    public final long f6987c;

    /* JADX INFO: renamed from: d */
    public final long f6988d;

    /* JADX INFO: renamed from: e */
    public final long f6989e;

    public C1514a(long j10, long j11, long j12, long j13, long j14) {
        this.f6985a = j10;
        this.f6986b = j11;
        this.f6987c = j12;
        this.f6988d = j13;
        this.f6989e = j14;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1514a.class == obj.getClass()) {
            C1514a c1514a = (C1514a) obj;
            if (this.f6985a == c1514a.f6985a && this.f6986b == c1514a.f6986b && this.f6987c == c1514a.f6987c && this.f6988d == c1514a.f6988d && this.f6989e == c1514a.f6989e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + C16477h.m82799c(this.f6985a)) * 31) + C16477h.m82799c(this.f6986b)) * 31) + C16477h.m82799c(this.f6987c)) * 31) + C16477h.m82799c(this.f6988d)) * 31) + C16477h.m82799c(this.f6989e);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f6985a + ", photoSize=" + this.f6986b + ", photoPresentationTimestampUs=" + this.f6987c + ", videoStartPosition=" + this.f6988d + ", videoSize=" + this.f6989e;
    }
}
