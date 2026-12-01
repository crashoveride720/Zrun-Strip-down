package p022b0;

import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: b0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1367g extends AbstractC1346b2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC1341a2 f6310a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1341a2 f6311b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1341a2 f6312c;

    /* JADX INFO: renamed from: d */
    public final AbstractC1341a2 f6313d;

    public C1367g(AbstractC1341a2 abstractC1341a2, AbstractC1341a2 abstractC1341a3, AbstractC1341a2 abstractC1341a4, AbstractC1341a2 abstractC1341a5) {
        if (abstractC1341a2 == null) {
            C3582i.m15514a("Null previewOutputSurface");
            throw null;
        }
        this.f6310a = abstractC1341a2;
        if (abstractC1341a3 == null) {
            C3582i.m15514a("Null imageCaptureOutputSurface");
            throw null;
        }
        this.f6311b = abstractC1341a3;
        this.f6312c = abstractC1341a4;
        this.f6313d = abstractC1341a5;
    }

    @Override // p022b0.AbstractC1346b2
    /* JADX INFO: renamed from: b */
    public AbstractC1341a2 mo7194b() {
        return this.f6312c;
    }

    @Override // p022b0.AbstractC1346b2
    /* JADX INFO: renamed from: c */
    public AbstractC1341a2 mo7195c() {
        return this.f6311b;
    }

    @Override // p022b0.AbstractC1346b2
    /* JADX INFO: renamed from: d */
    public AbstractC1341a2 mo7196d() {
        return this.f6313d;
    }

    @Override // p022b0.AbstractC1346b2
    /* JADX INFO: renamed from: e */
    public AbstractC1341a2 mo7197e() {
        return this.f6310a;
    }

    public boolean equals(Object obj) {
        AbstractC1341a2 abstractC1341a2;
        AbstractC1341a2 abstractC1341a3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1346b2) {
            AbstractC1346b2 abstractC1346b2 = (AbstractC1346b2) obj;
            if (this.f6310a.equals(abstractC1346b2.mo7197e()) && this.f6311b.equals(abstractC1346b2.mo7195c()) && ((abstractC1341a2 = this.f6312c) != null ? abstractC1341a2.equals(abstractC1346b2.mo7194b()) : abstractC1346b2.mo7194b() == null) && ((abstractC1341a3 = this.f6313d) != null ? abstractC1341a3.equals(abstractC1346b2.mo7196d()) : abstractC1346b2.mo7196d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f6310a.hashCode() ^ 1000003) * 1000003) ^ this.f6311b.hashCode()) * 1000003;
        AbstractC1341a2 abstractC1341a2 = this.f6312c;
        int iHashCode2 = (iHashCode ^ (abstractC1341a2 == null ? 0 : abstractC1341a2.hashCode())) * 1000003;
        AbstractC1341a2 abstractC1341a3 = this.f6313d;
        return iHashCode2 ^ (abstractC1341a3 != null ? abstractC1341a3.hashCode() : 0);
    }

    public String toString() {
        return "OutputSurfaceConfiguration{previewOutputSurface=" + this.f6310a + ", imageCaptureOutputSurface=" + this.f6311b + ", imageAnalysisOutputSurface=" + this.f6312c + ", postviewOutputSurface=" + this.f6313d + "}";
    }
}
