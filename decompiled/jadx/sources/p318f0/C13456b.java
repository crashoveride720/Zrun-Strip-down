package p318f0;

/* JADX INFO: renamed from: f0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13456b extends AbstractC13461g {

    /* JADX INFO: renamed from: a */
    public final float f75387a;

    /* JADX INFO: renamed from: b */
    public final float f75388b;

    /* JADX INFO: renamed from: c */
    public final float f75389c;

    /* JADX INFO: renamed from: d */
    public final float f75390d;

    public C13456b(float f10, float f11, float f12, float f13) {
        this.f75387a = f10;
        this.f75388b = f11;
        this.f75389c = f12;
        this.f75390d = f13;
    }

    @Override // p318f0.AbstractC13461g, p742y.InterfaceC20320l2
    /* JADX INFO: renamed from: a */
    public float mo72010a() {
        return this.f75388b;
    }

    @Override // p318f0.AbstractC13461g, p742y.InterfaceC20320l2
    /* JADX INFO: renamed from: b */
    public float mo72011b() {
        return this.f75390d;
    }

    @Override // p318f0.AbstractC13461g, p742y.InterfaceC20320l2
    /* JADX INFO: renamed from: c */
    public float mo72012c() {
        return this.f75389c;
    }

    @Override // p318f0.AbstractC13461g, p742y.InterfaceC20320l2
    /* JADX INFO: renamed from: d */
    public float mo72013d() {
        return this.f75387a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC13461g) {
            AbstractC13461g abstractC13461g = (AbstractC13461g) obj;
            if (Float.floatToIntBits(this.f75387a) == Float.floatToIntBits(abstractC13461g.mo72013d()) && Float.floatToIntBits(this.f75388b) == Float.floatToIntBits(abstractC13461g.mo72010a()) && Float.floatToIntBits(this.f75389c) == Float.floatToIntBits(abstractC13461g.mo72012c()) && Float.floatToIntBits(this.f75390d) == Float.floatToIntBits(abstractC13461g.mo72011b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f75387a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f75388b)) * 1000003) ^ Float.floatToIntBits(this.f75389c)) * 1000003) ^ Float.floatToIntBits(this.f75390d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f75387a + ", maxZoomRatio=" + this.f75388b + ", minZoomRatio=" + this.f75389c + ", linearZoom=" + this.f75390d + "}";
    }
}
