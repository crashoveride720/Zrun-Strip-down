package p567q2;

import android.view.Surface;
import p631t2.C18598a;

/* JADX INFO: renamed from: q2.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C17567j0 {

    /* JADX INFO: renamed from: a */
    public final Surface f89500a;

    /* JADX INFO: renamed from: b */
    public final int f89501b;

    /* JADX INFO: renamed from: c */
    public final int f89502c;

    /* JADX INFO: renamed from: d */
    public final int f89503d;

    /* JADX INFO: renamed from: e */
    public final boolean f89504e;

    public C17567j0(Surface surface, int i10, int i11, int i12, boolean z10) {
        C18598a.m90013b(i12 == 0 || i12 == 90 || i12 == 180 || i12 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.f89500a = surface;
        this.f89501b = i10;
        this.f89502c = i11;
        this.f89503d = i12;
        this.f89504e = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17567j0)) {
            return false;
        }
        C17567j0 c17567j0 = (C17567j0) obj;
        return this.f89501b == c17567j0.f89501b && this.f89502c == c17567j0.f89502c && this.f89503d == c17567j0.f89503d && this.f89504e == c17567j0.f89504e && this.f89500a.equals(c17567j0.f89500a);
    }

    public int hashCode() {
        return (((((((this.f89500a.hashCode() * 31) + this.f89501b) * 31) + this.f89502c) * 31) + this.f89503d) * 31) + (this.f89504e ? 1 : 0);
    }

    public C17567j0(Surface surface, int i10, int i11, int i12) {
        this(surface, i10, i11, i12, false);
    }

    public C17567j0(Surface surface, int i10, int i11) {
        this(surface, i10, i11, 0);
    }
}
