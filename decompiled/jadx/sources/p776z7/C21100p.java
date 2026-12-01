package p776z7;

/* JADX INFO: renamed from: z7.p */
/* JADX INFO: loaded from: classes.dex */
public class C21100p extends C21091g {

    /* JADX INFO: renamed from: c */
    public int f102556c;

    /* JADX INFO: renamed from: d */
    public int f102557d;

    public C21100p(int i10) {
        this.f102556c = 0;
        this.f102557d = i10;
        this.f102498a = new byte[i10];
        this.f102499b = 0;
        this.f102556c = i10;
    }

    @Override // p776z7.C21091g
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ byte[] mo98513a() {
        return super.mo98513a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m98566b(byte b10) {
        if (!m98567c(1) || !C21090f.m98511b(this.f102498a, this.f102499b, b10)) {
            return false;
        }
        this.f102499b++;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m98567c(int i10) {
        int i11 = this.f102556c;
        int i12 = this.f102499b;
        if (i10 <= i11 - i12) {
            return true;
        }
        int i13 = (i10 - i11) + i12;
        byte[] bArr = this.f102498a;
        int i14 = i11 + i13;
        this.f102556c = i14;
        byte[] bArr2 = new byte[i14];
        this.f102498a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public boolean m98568d(byte[] bArr) {
        if (!m98567c(bArr.length)) {
            return false;
        }
        for (byte b10 : bArr) {
            m98566b(b10);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m98569e(byte[] bArr, int i10) {
        if (bArr == null || !m98567c(i10)) {
            return false;
        }
        try {
            System.arraycopy(bArr, 0, this.f102498a, this.f102499b, i10);
            this.f102499b += i10;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m98570f(int i10) {
        if (!m98567c(4) || !C21090f.m98512c(this.f102498a, this.f102499b, i10)) {
            return false;
        }
        this.f102499b += 4;
        return true;
    }
}
