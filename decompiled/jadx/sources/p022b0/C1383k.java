package p022b0;

import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: b0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1383k extends AbstractC1426u2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC1426u2.b f6379a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1426u2.a f6380b;

    /* JADX INFO: renamed from: c */
    public final long f6381c;

    public C1383k(AbstractC1426u2.b bVar, AbstractC1426u2.a aVar, long j10) {
        if (bVar == null) {
            C3582i.m15514a("Null configType");
            throw null;
        }
        this.f6379a = bVar;
        if (aVar == null) {
            C3582i.m15514a("Null configSize");
            throw null;
        }
        this.f6380b = aVar;
        this.f6381c = j10;
    }

    @Override // p022b0.AbstractC1426u2
    /* JADX INFO: renamed from: c */
    public AbstractC1426u2.a mo7376c() {
        return this.f6380b;
    }

    @Override // p022b0.AbstractC1426u2
    /* JADX INFO: renamed from: d */
    public AbstractC1426u2.b mo7377d() {
        return this.f6379a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1426u2) {
            AbstractC1426u2 abstractC1426u2 = (AbstractC1426u2) obj;
            if (this.f6379a.equals(abstractC1426u2.mo7377d()) && this.f6380b.equals(abstractC1426u2.mo7376c()) && this.f6381c == abstractC1426u2.mo7378f()) {
                return true;
            }
        }
        return false;
    }

    @Override // p022b0.AbstractC1426u2
    /* JADX INFO: renamed from: f */
    public long mo7378f() {
        return this.f6381c;
    }

    public int hashCode() {
        int iHashCode = (((this.f6379a.hashCode() ^ 1000003) * 1000003) ^ this.f6380b.hashCode()) * 1000003;
        long j10 = this.f6381c;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "SurfaceConfig{configType=" + this.f6379a + ", configSize=" + this.f6380b + ", streamUseCase=" + this.f6381c + "}";
    }
}
