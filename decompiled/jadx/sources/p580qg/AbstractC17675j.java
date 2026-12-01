package p580qg;

/* JADX INFO: renamed from: qg.j */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17675j {

    /* JADX INFO: renamed from: a */
    public final int f90319a;

    /* JADX INFO: renamed from: b */
    public final int f90320b;

    public AbstractC17675j(int i10, int i11) {
        this.f90319a = i10;
        this.f90320b = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m86246a() {
        return this.f90320b;
    }

    /* JADX INFO: renamed from: b */
    public abstract byte[] mo86241b();

    /* JADX INFO: renamed from: c */
    public abstract byte[] mo86242c(int i10, byte[] bArr);

    /* JADX INFO: renamed from: d */
    public final int m86247d() {
        return this.f90319a;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC17675j mo86243e() {
        return new C17674i(this);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo86244f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC17675j mo86245g() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        char c10;
        int i10 = this.f90319a;
        byte[] bArrMo86242c = new byte[i10];
        StringBuilder sb2 = new StringBuilder(this.f90320b * (i10 + 1));
        for (int i11 = 0; i11 < this.f90320b; i11++) {
            bArrMo86242c = mo86242c(i11, bArrMo86242c);
            for (int i12 = 0; i12 < this.f90319a; i12++) {
                int i13 = bArrMo86242c[i12] & 255;
                if (i13 < 64) {
                    c10 = '#';
                } else if (i13 < 128) {
                    c10 = '+';
                } else {
                    c10 = i13 < 192 ? '.' : ' ';
                }
                sb2.append(c10);
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
