package p322f4;

import p472m3.C15870f0;
import p472m3.C15880k0;
import p472m3.InterfaceC15878j0;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: f4.j */
/* JADX INFO: loaded from: classes.dex */
public final class C13571j implements InterfaceC13568g {

    /* JADX INFO: renamed from: a */
    public final long f76036a;

    /* JADX INFO: renamed from: b */
    public final int f76037b;

    /* JADX INFO: renamed from: c */
    public final long f76038c;

    /* JADX INFO: renamed from: d */
    public final int f76039d;

    /* JADX INFO: renamed from: e */
    public final long f76040e;

    /* JADX INFO: renamed from: f */
    public final long f76041f;

    /* JADX INFO: renamed from: g */
    public final long[] f76042g;

    public C13571j(long j10, int i10, long j11, int i11, long j12, long[] jArr) {
        this.f76036a = j10;
        this.f76037b = i10;
        this.f76038c = j11;
        this.f76039d = i11;
        this.f76040e = j12;
        this.f76042g = jArr;
        this.f76041f = j12 != -1 ? j10 + j12 : -1L;
    }

    /* JADX INFO: renamed from: a */
    public static C13571j m72656a(C13570i c13570i, long j10) {
        long jM72655a = c13570i.m72655a();
        if (jM72655a == -9223372036854775807L) {
            return null;
        }
        C15870f0.a aVar = c13570i.f76030a;
        return new C13571j(j10, aVar.f84236c, jM72655a, aVar.f84239f, c13570i.f76032c, c13570i.f76035f);
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: b */
    public InterfaceC15878j0.a mo72628b(long j10) {
        if (!mo72629d()) {
            return new InterfaceC15878j0.a(new C15880k0(0L, this.f76036a + ((long) this.f76037b)));
        }
        long jM90438o = C18643w0.m90438o(j10, 0L, this.f76038c);
        double d10 = (jM90438o * 100.0d) / this.f76038c;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i10 = (int) d10;
                long[] jArr = (long[]) C18598a.m90020i(this.f76042g);
                double d12 = jArr[i10];
                d11 = d12 + ((d10 - ((double) i10)) * ((i10 == 99 ? 256.0d : jArr[i10 + 1]) - d12));
            }
        }
        return new InterfaceC15878j0.a(new C15880k0(jM90438o, this.f76036a + C18643w0.m90438o(Math.round((d11 / 256.0d) * this.f76040e), this.f76037b, this.f76040e - 1)));
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: c */
    public long mo72622c() {
        return this.f76041f;
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: d */
    public boolean mo72629d() {
        return this.f76042g != null;
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: e */
    public long mo72623e(long j10) {
        long j11 = j10 - this.f76036a;
        if (!mo72629d() || j11 <= this.f76037b) {
            return 0L;
        }
        long[] jArr = (long[]) C18598a.m90020i(this.f76042g);
        double d10 = (j11 * 256.0d) / this.f76040e;
        int iM90420g = C18643w0.m90420g(jArr, (long) d10, true, true);
        long jM72657g = m72657g(iM90420g);
        long j12 = jArr[iM90420g];
        int i10 = iM90420g + 1;
        long jM72657g2 = m72657g(i10);
        long j13 = iM90420g == 99 ? 256L : jArr[i10];
        return jM72657g + Math.round((j12 == j13 ? 0.0d : (d10 - j12) / (j13 - j12)) * (jM72657g2 - jM72657g));
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: f */
    public long mo72506f() {
        return this.f76038c;
    }

    /* JADX INFO: renamed from: g */
    public final long m72657g(int i10) {
        return (this.f76038c * ((long) i10)) / 100;
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: h */
    public long mo72624h() {
        return this.f76036a + ((long) this.f76037b);
    }

    @Override // p322f4.InterfaceC13568g
    /* JADX INFO: renamed from: m */
    public int mo72626m() {
        return this.f76039d;
    }
}
