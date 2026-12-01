package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.dt */
/* JADX INFO: loaded from: classes3.dex */
public final class C11863dt extends AbstractC11864du {

    /* JADX INFO: renamed from: a */
    private byte[] f67363a;

    /* JADX INFO: renamed from: b */
    private int f67364b;

    /* JADX INFO: renamed from: c */
    private int f67365c;

    public C11863dt(byte[] bArr) {
        m65036a(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: a */
    public int mo65029a(byte[] bArr, int i10, int i11) throws C11865dv {
        int iMo65041h = mo65041h();
        if (i11 > iMo65041h) {
            i11 = iMo65041h;
        }
        if (i11 > 0) {
            System.arraycopy(this.f67363a, this.f67364b, bArr, i10, i11);
            mo65035a(i11);
        }
        return i11;
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: b */
    public void mo65032b(byte[] bArr, int i10, int i11) throws C11865dv {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    /* JADX INFO: renamed from: c */
    public void m65037c(byte[] bArr, int i10, int i11) {
        this.f67363a = bArr;
        this.f67364b = i10;
        this.f67365c = i10 + i11;
    }

    /* JADX INFO: renamed from: e */
    public void m65038e() {
        this.f67363a = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: f */
    public byte[] mo65039f() {
        return this.f67363a;
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: g */
    public int mo65040g() {
        return this.f67364b;
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: h */
    public int mo65041h() {
        return this.f67365c - this.f67364b;
    }

    public C11863dt() {
    }

    public C11863dt(byte[] bArr, int i10, int i11) {
        m65037c(bArr, i10, i11);
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: b */
    public void mo65031b() throws C11865dv {
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: c */
    public void mo65033c() {
    }

    /* JADX INFO: renamed from: a */
    public void m65036a(byte[] bArr) {
        m65037c(bArr, 0, bArr.length);
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: a */
    public boolean mo65030a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.AbstractC11864du
    /* JADX INFO: renamed from: a */
    public void mo65035a(int i10) {
        this.f67364b += i10;
    }
}
