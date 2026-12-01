package p590r;

/* JADX INFO: renamed from: r.e */
/* JADX INFO: loaded from: classes.dex */
public final class C17825e extends C17851h4.b {

    /* JADX INFO: renamed from: a */
    public final int f91718a;

    /* JADX INFO: renamed from: b */
    public final int f91719b;

    /* JADX INFO: renamed from: c */
    public final boolean f91720c;

    /* JADX INFO: renamed from: d */
    public final boolean f91721d;

    public C17825e(int i10, int i11, boolean z10, boolean z11) {
        this.f91718a = i10;
        this.f91719b = i11;
        this.f91720c = z10;
        this.f91721d = z11;
    }

    @Override // p590r.C17851h4.b
    /* JADX INFO: renamed from: a */
    public int mo87161a() {
        return this.f91718a;
    }

    @Override // p590r.C17851h4.b
    /* JADX INFO: renamed from: b */
    public int mo87162b() {
        return this.f91719b;
    }

    @Override // p590r.C17851h4.b
    /* JADX INFO: renamed from: c */
    public boolean mo87163c() {
        return this.f91720c;
    }

    @Override // p590r.C17851h4.b
    /* JADX INFO: renamed from: d */
    public boolean mo87164d() {
        return this.f91721d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C17851h4.b) {
            C17851h4.b bVar = (C17851h4.b) obj;
            if (this.f91718a == bVar.mo87161a() && this.f91719b == bVar.mo87162b() && this.f91720c == bVar.mo87163c() && this.f91721d == bVar.mo87164d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f91718a ^ 1000003) * 1000003) ^ this.f91719b) * 1000003) ^ (this.f91720c ? 1231 : 1237)) * 1000003) ^ (this.f91721d ? 1231 : 1237);
    }

    public String toString() {
        return "FeatureSettings{cameraMode=" + this.f91718a + ", requiredMaxBitDepth=" + this.f91719b + ", previewStabilizationOn=" + this.f91720c + ", ultraHdrOn=" + this.f91721d + "}";
    }
}
