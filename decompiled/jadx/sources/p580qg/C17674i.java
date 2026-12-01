package p580qg;

/* JADX INFO: renamed from: qg.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C17674i extends AbstractC17675j {

    /* JADX INFO: renamed from: c */
    public final AbstractC17675j f90318c;

    public C17674i(AbstractC17675j abstractC17675j) {
        super(abstractC17675j.m86247d(), abstractC17675j.m86246a());
        this.f90318c = abstractC17675j;
    }

    @Override // p580qg.AbstractC17675j
    /* JADX INFO: renamed from: b */
    public byte[] mo86241b() {
        byte[] bArrMo86241b = this.f90318c.mo86241b();
        int iM86247d = m86247d() * m86246a();
        byte[] bArr = new byte[iM86247d];
        for (int i10 = 0; i10 < iM86247d; i10++) {
            bArr[i10] = (byte) (255 - (bArrMo86241b[i10] & 255));
        }
        return bArr;
    }

    @Override // p580qg.AbstractC17675j
    /* JADX INFO: renamed from: c */
    public byte[] mo86242c(int i10, byte[] bArr) {
        byte[] bArrMo86242c = this.f90318c.mo86242c(i10, bArr);
        int iM86247d = m86247d();
        for (int i11 = 0; i11 < iM86247d; i11++) {
            bArrMo86242c[i11] = (byte) (255 - (bArrMo86242c[i11] & 255));
        }
        return bArrMo86242c;
    }

    @Override // p580qg.AbstractC17675j
    /* JADX INFO: renamed from: e */
    public AbstractC17675j mo86243e() {
        return this.f90318c;
    }

    @Override // p580qg.AbstractC17675j
    /* JADX INFO: renamed from: f */
    public boolean mo86244f() {
        return this.f90318c.mo86244f();
    }

    @Override // p580qg.AbstractC17675j
    /* JADX INFO: renamed from: g */
    public AbstractC17675j mo86245g() {
        return new C17674i(this.f90318c.mo86245g());
    }
}
