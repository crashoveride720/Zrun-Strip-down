package org.bouncycastle.crypto.params;

/* JADX INFO: loaded from: classes5.dex */
public class GOST3410ValidationParameters {

    /* JADX INFO: renamed from: c */
    private int f88211c;

    /* JADX INFO: renamed from: cL */
    private long f88212cL;

    /* JADX INFO: renamed from: x0 */
    private int f88213x0;
    private long x0L;

    public GOST3410ValidationParameters(int i10, int i11) {
        this.f88213x0 = i10;
        this.f88211c = i11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410ValidationParameters)) {
            return false;
        }
        GOST3410ValidationParameters gOST3410ValidationParameters = (GOST3410ValidationParameters) obj;
        return gOST3410ValidationParameters.f88211c == this.f88211c && gOST3410ValidationParameters.f88213x0 == this.f88213x0 && gOST3410ValidationParameters.f88212cL == this.f88212cL && gOST3410ValidationParameters.x0L == this.x0L;
    }

    public int getC() {
        return this.f88211c;
    }

    public long getCL() {
        return this.f88212cL;
    }

    public int getX0() {
        return this.f88213x0;
    }

    public long getX0L() {
        return this.x0L;
    }

    public int hashCode() {
        int i10 = this.f88213x0 ^ this.f88211c;
        long j10 = this.x0L;
        int i11 = (i10 ^ ((int) j10)) ^ ((int) (j10 >> 32));
        long j11 = this.f88212cL;
        return (i11 ^ ((int) j11)) ^ ((int) (j11 >> 32));
    }

    public GOST3410ValidationParameters(long j10, long j11) {
        this.x0L = j10;
        this.f88212cL = j11;
    }
}
