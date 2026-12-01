package p026b4;

import ng.C16472c;
import p567q2.C17593z;

/* JADX INFO: renamed from: b4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1517d implements C17593z.a {

    /* JADX INFO: renamed from: a */
    public final float f6995a;

    /* JADX INFO: renamed from: b */
    public final int f6996b;

    public C1517d(float f10, int i10) {
        this.f6995a = f10;
        this.f6996b = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1517d.class == obj.getClass()) {
            C1517d c1517d = (C1517d) obj;
            if (this.f6995a == c1517d.f6995a && this.f6996b == c1517d.f6996b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + C16472c.m82772a(this.f6995a)) * 31) + this.f6996b;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f6995a + ", svcTemporalLayerCount=" + this.f6996b;
    }
}
