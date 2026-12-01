package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: androidx.core.view.f0 */
/* JADX INFO: loaded from: classes.dex */
public class C0775f0 {

    /* JADX INFO: renamed from: a */
    public ViewParent f3783a;

    /* JADX INFO: renamed from: b */
    public ViewParent f3784b;

    /* JADX INFO: renamed from: c */
    public final View f3785c;

    /* JADX INFO: renamed from: d */
    public boolean f3786d;

    /* JADX INFO: renamed from: e */
    public int[] f3787e;

    public C0775f0(View view) {
        this.f3785c = view;
    }

    /* JADX INFO: renamed from: a */
    public boolean m4136a(float f10, float f11, boolean z10) {
        ViewParent viewParentM4144i;
        if (!m4148m() || (viewParentM4144i = m4144i(0)) == null) {
            return false;
        }
        return C0784h1.m4176a(viewParentM4144i, this.f3785c, f10, f11, z10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m4137b(float f10, float f11) {
        ViewParent viewParentM4144i;
        if (!m4148m() || (viewParentM4144i = m4144i(0)) == null) {
            return false;
        }
        return C0784h1.m4177b(viewParentM4144i, this.f3785c, f10, f11);
    }

    /* JADX INFO: renamed from: c */
    public boolean m4138c(int i10, int i11, int[] iArr, int[] iArr2) {
        return m4139d(i10, i11, iArr, iArr2, 0);
    }

    /* JADX INFO: renamed from: d */
    public boolean m4139d(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        ViewParent viewParentM4144i;
        int i13;
        int i14;
        if (!m4148m() || (viewParentM4144i = m4144i(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f3785c.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            iArr = m4145j();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        C0784h1.m4178c(viewParentM4144i, this.f3785c, i10, i11, iArr3, i12);
        if (iArr2 != null) {
            this.f3785c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public void m4140e(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        m4143h(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    /* JADX INFO: renamed from: f */
    public boolean m4141f(int i10, int i11, int i12, int i13, int[] iArr) {
        return m4143h(i10, i11, i12, i13, iArr, 0, null);
    }

    /* JADX INFO: renamed from: g */
    public boolean m4142g(int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        return m4143h(i10, i11, i12, i13, iArr, i14, null);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m4143h(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent viewParentM4144i;
        int i15;
        int i16;
        int[] iArr3;
        if (!m4148m() || (viewParentM4144i = m4144i(i14)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f3785c.getLocationInWindow(iArr);
            i15 = iArr[0];
            i16 = iArr[1];
        } else {
            i15 = 0;
            i16 = 0;
        }
        if (iArr2 == null) {
            int[] iArrM4145j = m4145j();
            iArrM4145j[0] = 0;
            iArrM4145j[1] = 0;
            iArr3 = iArrM4145j;
        } else {
            iArr3 = iArr2;
        }
        C0784h1.m4179d(viewParentM4144i, this.f3785c, i10, i11, i12, i13, i14, iArr3);
        if (iArr != null) {
            this.f3785c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i15;
            iArr[1] = iArr[1] - i16;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final ViewParent m4144i(int i10) {
        if (i10 == 0) {
            return this.f3783a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f3784b;
    }

    /* JADX INFO: renamed from: j */
    public final int[] m4145j() {
        if (this.f3787e == null) {
            this.f3787e = new int[2];
        }
        return this.f3787e;
    }

    /* JADX INFO: renamed from: k */
    public boolean m4146k() {
        return m4147l(0);
    }

    /* JADX INFO: renamed from: l */
    public boolean m4147l(int i10) {
        return m4144i(i10) != null;
    }

    /* JADX INFO: renamed from: m */
    public boolean m4148m() {
        return this.f3786d;
    }

    /* JADX INFO: renamed from: n */
    public void m4149n(boolean z10) {
        if (this.f3786d) {
            C0762c1.m3975L0(this.f3785c);
        }
        this.f3786d = z10;
    }

    /* JADX INFO: renamed from: o */
    public final void m4150o(int i10, ViewParent viewParent) {
        if (i10 == 0) {
            this.f3783a = viewParent;
        } else {
            if (i10 != 1) {
                return;
            }
            this.f3784b = viewParent;
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean m4151p(int i10) {
        return m4152q(i10, 0);
    }

    /* JADX INFO: renamed from: q */
    public boolean m4152q(int i10, int i11) {
        if (m4147l(i11)) {
            return true;
        }
        if (!m4148m()) {
            return false;
        }
        View view = this.f3785c;
        for (ViewParent parent = this.f3785c.getParent(); parent != null; parent = parent.getParent()) {
            if (C0784h1.m4181f(parent, view, this.f3785c, i10, i11)) {
                m4150o(i11, parent);
                C0784h1.m4180e(parent, view, this.f3785c, i10, i11);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public void m4153r() {
        m4154s(0);
    }

    /* JADX INFO: renamed from: s */
    public void m4154s(int i10) {
        ViewParent viewParentM4144i = m4144i(i10);
        if (viewParentM4144i != null) {
            C0784h1.m4182g(viewParentM4144i, this.f3785c, i10);
            m4150o(i10, null);
        }
    }
}
