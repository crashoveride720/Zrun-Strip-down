package p718x2;

import android.graphics.Matrix;
import p631t2.C18598a;
import p631t2.C18617j0;

/* JADX INFO: renamed from: x2.k2 */
/* JADX INFO: loaded from: classes.dex */
public final class C19873k2 implements InterfaceC19928y1 {

    /* JADX INFO: renamed from: a */
    public final int f98724a;

    /* JADX INFO: renamed from: b */
    public final int f98725b;

    /* JADX INFO: renamed from: c */
    public float f98726c;

    /* JADX INFO: renamed from: d */
    public final int f98727d;

    /* JADX INFO: renamed from: e */
    public final int f98728e;

    /* JADX INFO: renamed from: f */
    public final boolean f98729f;

    /* JADX INFO: renamed from: g */
    public float f98730g;

    /* JADX INFO: renamed from: h */
    public float f98731h;

    /* JADX INFO: renamed from: i */
    public Matrix f98732i;

    public C19873k2(int i10, int i11, float f10, int i12, int i13, boolean z10) {
        C18598a.m90013b(f10 == -1.0f || i10 == -1, "width and aspect ratio should not both be set");
        this.f98724a = i10;
        this.f98725b = i11;
        this.f98726c = f10;
        this.f98727d = i12;
        this.f98728e = i13;
        this.f98729f = z10;
        this.f98730g = -1.0f;
        this.f98731h = -1.0f;
        this.f98732i = new Matrix();
    }

    /* JADX INFO: renamed from: j */
    public static void m94501j(int i10) {
        boolean z10 = true;
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            z10 = false;
        }
        C18598a.m90013b(z10, "invalid layout " + i10);
    }

    /* JADX INFO: renamed from: k */
    public static C19873k2 m94502k(int i10, int i11, int i12) {
        C18598a.m90013b(i10 > 0, "width " + i10 + " must be positive");
        C18598a.m90013b(i11 > 0, "height " + i11 + " must be positive");
        m94501j(i12);
        return new C19873k2(i10, i11, -1.0f, i12, 9729, false);
    }

    @Override // p718x2.InterfaceC19924x1
    /* JADX INFO: renamed from: c */
    public int mo94503c() {
        return this.f98728e;
    }

    @Override // p718x2.InterfaceC19924x1
    /* JADX INFO: renamed from: d */
    public C18617j0 mo5744d(int i10, int i11) {
        int i12;
        C18598a.m90013b(i10 > 0, "inputWidth must be positive");
        C18598a.m90013b(i11 > 0, "inputHeight must be positive");
        this.f98732i = new Matrix();
        this.f98730g = i10;
        this.f98731h = i11;
        int i13 = this.f98724a;
        if (i13 != -1 && (i12 = this.f98725b) != -1) {
            this.f98726c = i13 / i12;
        }
        if (this.f98726c != -1.0f) {
            m94504i();
        }
        int i14 = this.f98725b;
        if (i14 != -1) {
            int i15 = this.f98724a;
            if (i15 != -1) {
                this.f98730g = i15;
                this.f98731h = i14;
            } else if (!this.f98729f || i11 <= i10) {
                this.f98730g = (i14 * this.f98730g) / this.f98731h;
                this.f98731h = i14;
            } else {
                this.f98731h = (i14 * this.f98731h) / this.f98730g;
                this.f98730g = i14;
            }
        }
        return new C18617j0(Math.round(this.f98730g), Math.round(this.f98731h));
    }

    @Override // p718x2.InterfaceC19920w1
    /* JADX INFO: renamed from: g */
    public boolean mo5745g(int i10, int i11) {
        mo5744d(i10, i11);
        return ((Matrix) C18598a.m90020i(this.f98732i)).isIdentity() && i10 == Math.round(this.f98730g) && i11 == Math.round(this.f98731h);
    }

    @Override // p718x2.InterfaceC19928y1
    /* JADX INFO: renamed from: h */
    public Matrix mo5746h(long j10) {
        return (Matrix) C18598a.m90021j(this.f98732i, "configure must be called first");
    }

    /* JADX INFO: renamed from: i */
    public final void m94504i() {
        float f10 = this.f98730g;
        float f11 = this.f98731h;
        float f12 = f10 / f11;
        int i10 = this.f98727d;
        if (i10 == 0) {
            float f13 = this.f98726c;
            Matrix matrix = this.f98732i;
            if (f13 > f12) {
                matrix.setScale(f12 / f13, 1.0f);
                this.f98730g = this.f98731h * this.f98726c;
                return;
            } else {
                matrix.setScale(1.0f, f13 / f12);
                this.f98731h = this.f98730g / this.f98726c;
                return;
            }
        }
        if (i10 != 1) {
            if (i10 == 2) {
                float f14 = this.f98726c;
                if (f14 > f12) {
                    this.f98730g = f11 * f14;
                    return;
                } else {
                    this.f98731h = f10 / f14;
                    return;
                }
            }
            return;
        }
        float f15 = this.f98726c;
        Matrix matrix2 = this.f98732i;
        if (f15 > f12) {
            matrix2.setScale(1.0f, f15 / f12);
            this.f98731h = this.f98730g / this.f98726c;
        } else {
            matrix2.setScale(f12 / f15, 1.0f);
            this.f98730g = this.f98731h * this.f98726c;
        }
    }
}
