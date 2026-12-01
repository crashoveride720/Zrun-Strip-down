package com.google.android.gms.internal.ads;

import android.util.LongSparseArray;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bz5 implements d06 {

    /* JADX INFO: renamed from: a */
    public final d06 f44826a;

    /* JADX INFO: renamed from: b */
    public final d06 f44827b;

    /* JADX INFO: renamed from: c */
    public final dm5 f44828c = new dm5();

    /* JADX INFO: renamed from: d */
    public final wi5 f44829d = new wi5(1, 0);

    /* JADX INFO: renamed from: e */
    public final LongSparseArray f44830e = new LongSparseArray();

    /* JADX INFO: renamed from: f */
    public final int f44831f;

    /* JADX INFO: renamed from: g */
    public byte[] f44832g;

    /* JADX INFO: renamed from: h */
    public long f44833h;

    /* JADX INFO: renamed from: i */
    public boolean f44834i;

    /* JADX INFO: renamed from: j */
    public boolean f44835j;

    public bz5(d06 d06Var, d06 d06Var2, lv5 lv5Var) {
        this.f44826a = d06Var;
        this.f44827b = d06Var2;
        int i10 = lv5Var.f52283r;
        this.f44831f = i10 != -1 ? i10 + 2 : 18;
        this.f44833h = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: a */
    public final int mo47418a(long j10) {
        return this.f44826a.mo47418a(j10);
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: b */
    public final int mo47419b(dm5 dm5Var, wi5 wi5Var, int i10) {
        int length;
        int i11;
        int iMo47419b = this.f44826a.mo47419b(dm5Var, wi5Var, i10);
        if (iMo47419b != -4) {
            return iMo47419b;
        }
        if (!wi5Var.m54706b() && (i10 & 4) == 0) {
            boolean z10 = true;
            if ((i10 & 1) == 0 && !this.f44834i) {
                long j10 = wi5Var.f59111e;
                byte[] bArr = null;
                if (!this.f44835j) {
                    while (true) {
                        wi5 wi5Var2 = this.f44829d;
                        wi5Var2.mo54705a();
                        d06 d06Var = this.f44827b;
                        dm5 dm5Var2 = this.f44828c;
                        int iMo47419b2 = d06Var.mo47419b(dm5Var2, wi5Var2, 0);
                        if (iMo47419b2 == -3) {
                            break;
                        }
                        if (iMo47419b2 != -5) {
                            if (wi5Var2.m54706b()) {
                                this.f44835j = z10;
                                break;
                            }
                            long j11 = wi5Var2.f59111e;
                            long j12 = this.f44833h;
                            if (j12 != -9223372036854775807L && j11 < j12) {
                                this.f44834i = z10;
                                this.f44830e.clear();
                                this.f44832g = null;
                            }
                            this.f44833h = j11;
                            ByteBuffer byteBuffer = wi5Var2.f59110d;
                            if (!this.f44834i && byteBuffer != null) {
                                wi5Var2.m57434m();
                                lv5 lv5Var = dm5Var2.f46060b;
                                if (lv5Var != null) {
                                    int i12 = 0;
                                    length = 0;
                                    while (true) {
                                        List list = lv5Var.f52284s;
                                        if (i12 >= list.size()) {
                                            break;
                                        }
                                        length += ((byte[]) list.get(i12)).length;
                                        i12++;
                                    }
                                } else {
                                    length = 0;
                                }
                                byte[] bArr2 = new byte[length + byteBuffer.remaining()];
                                if (lv5Var != null) {
                                    int i13 = 0;
                                    i11 = 0;
                                    while (true) {
                                        List list2 = lv5Var.f52284s;
                                        if (i13 >= list2.size()) {
                                            break;
                                        }
                                        byte[] bArr3 = (byte[]) list2.get(i13);
                                        int length2 = bArr3.length;
                                        System.arraycopy(bArr3, 0, bArr2, i11, length2);
                                        i11 += length2;
                                        i13++;
                                    }
                                } else {
                                    i11 = 0;
                                }
                                byteBuffer.get(bArr2, i11, byteBuffer.remaining());
                                LongSparseArray longSparseArray = this.f44830e;
                                longSparseArray.put(j11, bArr2);
                                while (longSparseArray.size() > this.f44831f) {
                                    longSparseArray.removeAt(0);
                                }
                            }
                            if (j11 > j10) {
                                break;
                            }
                            z10 = true;
                        }
                    }
                }
                long j13 = wi5Var.f59111e;
                LongSparseArray longSparseArray2 = this.f44830e;
                int size = longSparseArray2.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    if (longSparseArray2.keyAt(size) <= j13) {
                        bArr = (byte[]) longSparseArray2.valueAt(size);
                        break;
                    }
                }
                if (bArr != null) {
                    this.f44832g = bArr;
                }
                byte[] bArr4 = this.f44832g;
                if (bArr4 == null) {
                    return -4;
                }
                wi5Var.m57431j(bArr4.length);
                wi5Var.f59112f.put(bArr4);
                wi5Var.m54712h(268435456);
            }
        }
        return -4;
    }

    /* JADX INFO: renamed from: c */
    public final d06 m47420c() {
        return this.f44826a;
    }

    /* JADX INFO: renamed from: d */
    public final d06 m47421d() {
        return this.f44827b;
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: e */
    public final int mo47422e() {
        return this.f44826a.mo47422e();
    }

    /* JADX INFO: renamed from: f */
    public final void m47423f() {
        this.f44830e.clear();
        this.f44832g = null;
        this.f44833h = -9223372036854775807L;
        this.f44834i = false;
        this.f44835j = false;
        this.f44829d.mo54705a();
    }

    @Override // com.google.android.gms.internal.ads.d06
    /* JADX INFO: renamed from: j */
    public final void mo47424j() throws IOException {
        this.f44826a.mo47424j();
        if (this.f44834i) {
            return;
        }
        this.f44827b.mo47424j();
    }

    @Override // com.google.android.gms.internal.ads.d06
    public final boolean zzc() {
        return this.f44826a.zzc();
    }
}
