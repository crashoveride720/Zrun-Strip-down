package p742y;

import android.graphics.Matrix;
import com.baidu.p057b.C3582i;
import p022b0.C1434w2;

/* JADX INFO: renamed from: y.g */
/* JADX INFO: loaded from: classes.dex */
public final class C20297g extends AbstractC20291e1 {

    /* JADX INFO: renamed from: a */
    public final C1434w2 f100121a;

    /* JADX INFO: renamed from: b */
    public final long f100122b;

    /* JADX INFO: renamed from: c */
    public final int f100123c;

    /* JADX INFO: renamed from: d */
    public final Matrix f100124d;

    public C20297g(C1434w2 c1434w2, long j10, int i10, Matrix matrix) {
        if (c1434w2 == null) {
            C3582i.m15514a("Null tagBundle");
            throw null;
        }
        this.f100121a = c1434w2;
        this.f100122b = j10;
        this.f100123c = i10;
        if (matrix != null) {
            this.f100124d = matrix;
        } else {
            C3582i.m15514a("Null sensorToBufferTransformMatrix");
            throw null;
        }
    }

    @Override // p742y.AbstractC20291e1, p742y.InterfaceC20358y0
    /* JADX INFO: renamed from: b */
    public C1434w2 mo167b() {
        return this.f100121a;
    }

    @Override // p742y.AbstractC20291e1, p742y.InterfaceC20358y0
    /* JADX INFO: renamed from: c */
    public int mo168c() {
        return this.f100123c;
    }

    @Override // p742y.AbstractC20291e1
    /* JADX INFO: renamed from: e */
    public Matrix mo95763e() {
        return this.f100124d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC20291e1) {
            AbstractC20291e1 abstractC20291e1 = (AbstractC20291e1) obj;
            if (this.f100121a.equals(abstractC20291e1.mo167b()) && this.f100122b == abstractC20291e1.getTimestamp() && this.f100123c == abstractC20291e1.mo168c() && this.f100124d.equals(abstractC20291e1.mo95763e())) {
                return true;
            }
        }
        return false;
    }

    @Override // p742y.AbstractC20291e1, p742y.InterfaceC20358y0
    public long getTimestamp() {
        return this.f100122b;
    }

    public int hashCode() {
        int iHashCode = (this.f100121a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f100122b;
        return ((((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f100123c) * 1000003) ^ this.f100124d.hashCode();
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f100121a + ", timestamp=" + this.f100122b + ", rotationDegrees=" + this.f100123c + ", sensorToBufferTransformMatrix=" + this.f100124d + "}";
    }
}
