package p679vb;

import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.map.NodeType;
import ng.C16475f;
import p456ld.C15703m0;
import p614rp.C18246q0;

/* JADX INFO: renamed from: vb.a0 */
/* JADX INFO: loaded from: classes3.dex */
public class C19285a0 implements C19321z.d {

    /* JADX INFO: renamed from: b */
    public final int f97417b;

    /* JADX INFO: renamed from: c */
    public final int f97418c;

    /* JADX INFO: renamed from: d */
    public final int f97419d;

    /* JADX INFO: renamed from: e */
    public final int f97420e;

    /* JADX INFO: renamed from: f */
    public final int f97421f;

    /* JADX INFO: renamed from: g */
    public final int f97422g;

    /* JADX INFO: renamed from: vb.a0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f97423a = 250000;

        /* JADX INFO: renamed from: b */
        public int f97424b = 750000;

        /* JADX INFO: renamed from: c */
        public int f97425c = 4;

        /* JADX INFO: renamed from: d */
        public int f97426d = 250000;

        /* JADX INFO: renamed from: e */
        public int f97427e = 50000000;

        /* JADX INFO: renamed from: f */
        public int f97428f = 2;

        /* JADX INFO: renamed from: g */
        public C19285a0 m93157g() {
            return new C19285a0(this);
        }
    }

    public C19285a0(a aVar) {
        this.f97417b = aVar.f97423a;
        this.f97418c = aVar.f97424b;
        this.f97419d = aVar.f97425c;
        this.f97420e = aVar.f97426d;
        this.f97421f = aVar.f97427e;
        this.f97422g = aVar.f97428f;
    }

    /* JADX INFO: renamed from: b */
    public static int m93144b(int i10, int i11, int i12) {
        return C16475f.m82782e(((((long) i10) * ((long) i11)) * ((long) i12)) / 1000000);
    }

    /* JADX INFO: renamed from: d */
    public static int m93145d(int i10) {
        switch (i10) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return ComplexPt.TEN_THOUSAND;
            case 11:
                return 16000;
            case 12:
                return NodeType.E_PARTICLE;
            case 13:
            default:
                C18246q0.m88765a();
                return 0;
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
        }
    }

    @Override // p679vb.C19321z.d
    /* JADX INFO: renamed from: a */
    public int mo93146a(int i10, int i11, int i12, int i13, int i14, double d10) {
        return (((Math.max(i10, (int) (((double) m93147c(i10, i11, i12, i13, i14)) * d10)) + i13) - 1) / i13) * i13;
    }

    /* JADX INFO: renamed from: c */
    public int m93147c(int i10, int i11, int i12, int i13, int i14) {
        if (i12 == 0) {
            return m93150g(i10, i14, i13);
        }
        if (i12 == 1) {
            return m93148e(i11);
        }
        if (i12 == 2) {
            return m93149f(i11);
        }
        C18246q0.m88765a();
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public int m93148e(int i10) {
        return C16475f.m82782e((((long) this.f97421f) * ((long) m93145d(i10))) / 1000000);
    }

    /* JADX INFO: renamed from: f */
    public int m93149f(int i10) {
        int i11 = this.f97420e;
        if (i10 == 5) {
            i11 *= this.f97422g;
        }
        return C16475f.m82782e((((long) i11) * ((long) m93145d(i10))) / 1000000);
    }

    /* JADX INFO: renamed from: g */
    public int m93150g(int i10, int i11, int i12) {
        return C15703m0.m80646p(i10 * this.f97419d, m93144b(this.f97417b, i11, i12), m93144b(this.f97418c, i11, i12));
    }
}
