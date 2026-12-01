package p776z7;

/* JADX INFO: renamed from: z7.m */
/* JADX INFO: loaded from: classes.dex */
public class C21097m extends C21091g {

    /* JADX INFO: renamed from: c */
    public int f102548c;

    public C21097m(byte[] bArr, int i10) {
        this.f102498a = bArr;
        this.f102499b = 0;
        this.f102548c = i10;
    }

    @Override // p776z7.C21091g
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ byte[] mo98513a() {
        return super.mo98513a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m98556b(int i10) {
        return i10 <= this.f102548c - this.f102499b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m98557c(byte[] bArr, int i10) {
        if (bArr != null && i10 > 0) {
            try {
                System.arraycopy(this.f102498a, this.f102499b, bArr, 0, i10);
                this.f102499b += i10;
                return true;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public byte m98558d() {
        if (!m98556b(1)) {
            return (byte) -1;
        }
        byte bM98510a = C21090f.m98510a(this.f102498a, this.f102499b);
        this.f102499b++;
        return bM98510a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m98559e(int i10) {
        if (i10 <= 0) {
            return false;
        }
        try {
            System.arraycopy(this.f102498a, this.f102499b, new byte[i10], 0, i10);
            this.f102499b += i10;
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
