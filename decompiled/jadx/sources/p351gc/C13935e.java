package p351gc;

import com.baidu.mapapi.UIMsg;
import java.io.IOException;
import java.util.Arrays;
import p456ld.C15678a;
import p456ld.C15681b0;
import p754yb.C20592k;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: gc.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C13935e {

    /* JADX INFO: renamed from: a */
    public final C13936f f77294a = new C13936f();

    /* JADX INFO: renamed from: b */
    public final C15681b0 f77295b = new C15681b0(new byte[UIMsg.m_AppUI.V_WM_WIFISTATECHANGE], 0);

    /* JADX INFO: renamed from: c */
    public int f77296c = -1;

    /* JADX INFO: renamed from: d */
    public int f77297d;

    /* JADX INFO: renamed from: e */
    public boolean f77298e;

    /* JADX INFO: renamed from: a */
    public final int m73732a(int i10) {
        int i11;
        int i12 = 0;
        this.f77297d = 0;
        do {
            int i13 = this.f77297d;
            int i14 = i10 + i13;
            C13936f c13936f = this.f77294a;
            if (i14 >= c13936f.f77305g) {
                break;
            }
            int[] iArr = c13936f.f77308j;
            this.f77297d = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    /* JADX INFO: renamed from: b */
    public C13936f m73733b() {
        return this.f77294a;
    }

    /* JADX INFO: renamed from: c */
    public C15681b0 m73734c() {
        return this.f77295b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m73735d(InterfaceC20590i interfaceC20590i) throws IOException {
        int i10;
        C15678a.m80394f(interfaceC20590i != null);
        if (this.f77298e) {
            this.f77298e = false;
            this.f77295b.m80430L(0);
        }
        while (!this.f77298e) {
            if (this.f77296c < 0) {
                if (!this.f77294a.m73740c(interfaceC20590i) || !this.f77294a.m73738a(interfaceC20590i, true)) {
                    return false;
                }
                C13936f c13936f = this.f77294a;
                int iM73732a = c13936f.f77306h;
                if ((c13936f.f77300b & 1) == 1 && this.f77295b.m80441f() == 0) {
                    iM73732a += m73732a(0);
                    i10 = this.f77297d;
                } else {
                    i10 = 0;
                }
                if (!C20592k.m97112e(interfaceC20590i, iM73732a)) {
                    return false;
                }
                this.f77296c = i10;
            }
            int iM73732a2 = m73732a(this.f77296c);
            int i11 = this.f77296c + this.f77297d;
            if (iM73732a2 > 0) {
                C15681b0 c15681b0 = this.f77295b;
                c15681b0.m80438c(c15681b0.m80441f() + iM73732a2);
                if (!C20592k.m97111d(interfaceC20590i, this.f77295b.m80439d(), this.f77295b.m80441f(), iM73732a2)) {
                    return false;
                }
                C15681b0 c15681b1 = this.f77295b;
                c15681b1.m80433O(c15681b1.m80441f() + iM73732a2);
                this.f77298e = this.f77294a.f77308j[i11 + (-1)] != 255;
            }
            if (i11 == this.f77294a.f77305g) {
                i11 = -1;
            }
            this.f77296c = i11;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m73736e() {
        this.f77294a.m73739b();
        this.f77295b.m80430L(0);
        this.f77296c = -1;
        this.f77298e = false;
    }

    /* JADX INFO: renamed from: f */
    public void m73737f() {
        if (this.f77295b.m80439d().length == 65025) {
            return;
        }
        C15681b0 c15681b0 = this.f77295b;
        c15681b0.m80432N(Arrays.copyOf(c15681b0.m80439d(), Math.max(UIMsg.m_AppUI.V_WM_WIFISTATECHANGE, this.f77295b.m80441f())), this.f77295b.m80441f());
    }
}
