package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.R$dimen;
import androidx.core.view.C0830t;
import p424k.AbstractC15119d;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.h */
/* JADX INFO: loaded from: classes.dex */
public class C0539h {

    /* JADX INFO: renamed from: a */
    public final Context f2156a;

    /* JADX INFO: renamed from: b */
    public final C0536e f2157b;

    /* JADX INFO: renamed from: c */
    public final boolean f2158c;

    /* JADX INFO: renamed from: d */
    public final int f2159d;

    /* JADX INFO: renamed from: e */
    public final int f2160e;

    /* JADX INFO: renamed from: f */
    public View f2161f;

    /* JADX INFO: renamed from: g */
    public int f2162g;

    /* JADX INFO: renamed from: h */
    public boolean f2163h;

    /* JADX INFO: renamed from: i */
    public InterfaceC0540i.a f2164i;

    /* JADX INFO: renamed from: j */
    public AbstractC15119d f2165j;

    /* JADX INFO: renamed from: k */
    public PopupWindow.OnDismissListener f2166k;

    /* JADX INFO: renamed from: l */
    public final PopupWindow.OnDismissListener f2167l;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.h$a */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C0539h.this.mo2236e();
        }
    }

    public C0539h(Context context, C0536e c0536e, View view, boolean z10, int i10, int i11) {
        this.f2162g = 8388611;
        this.f2167l = new a();
        this.f2156a = context;
        this.f2157b = c0536e;
        this.f2161f = view;
        this.f2158c = z10;
        this.f2159d = i10;
        this.f2160e = i11;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC15119d m2232a() {
        Display defaultDisplay = ((WindowManager) this.f2156a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        AbstractC15119d viewOnKeyListenerC0533b = Math.min(point.x, point.y) >= this.f2156a.getResources().getDimensionPixelSize(R$dimen.abc_cascading_menus_min_smallest_width) ? new ViewOnKeyListenerC0533b(this.f2156a, this.f2161f, this.f2159d, this.f2160e, this.f2158c) : new ViewOnKeyListenerC0542k(this.f2156a, this.f2157b, this.f2161f, this.f2159d, this.f2160e, this.f2158c);
        viewOnKeyListenerC0533b.mo2118m(this.f2157b);
        viewOnKeyListenerC0533b.mo2125w(this.f2167l);
        viewOnKeyListenerC0533b.mo2121r(this.f2161f);
        viewOnKeyListenerC0533b.mo2094e(this.f2164i);
        viewOnKeyListenerC0533b.mo2122t(this.f2163h);
        viewOnKeyListenerC0533b.mo2123u(this.f2162g);
        return viewOnKeyListenerC0533b;
    }

    /* JADX INFO: renamed from: b */
    public void m2233b() {
        if (m2235d()) {
            this.f2165j.dismiss();
        }
    }

    /* JADX INFO: renamed from: c */
    public AbstractC15119d m2234c() {
        if (this.f2165j == null) {
            this.f2165j = m2232a();
        }
        return this.f2165j;
    }

    /* JADX INFO: renamed from: d */
    public boolean m2235d() {
        AbstractC15119d abstractC15119d = this.f2165j;
        return abstractC15119d != null && abstractC15119d.mo2113a();
    }

    /* JADX INFO: renamed from: e */
    public void mo2236e() {
        this.f2165j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f2166k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m2237f(View view) {
        this.f2161f = view;
    }

    /* JADX INFO: renamed from: g */
    public void m2238g(boolean z10) {
        this.f2163h = z10;
        AbstractC15119d abstractC15119d = this.f2165j;
        if (abstractC15119d != null) {
            abstractC15119d.mo2122t(z10);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m2239h(int i10) {
        this.f2162g = i10;
    }

    /* JADX INFO: renamed from: i */
    public void m2240i(PopupWindow.OnDismissListener onDismissListener) {
        this.f2166k = onDismissListener;
    }

    /* JADX INFO: renamed from: j */
    public void m2241j(InterfaceC0540i.a aVar) {
        this.f2164i = aVar;
        AbstractC15119d abstractC15119d = this.f2165j;
        if (abstractC15119d != null) {
            abstractC15119d.mo2094e(aVar);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m2242k() {
        if (m2244m()) {
            return;
        }
        C18248r0.m88772a("MenuPopupHelper cannot be used without an anchor");
    }

    /* JADX INFO: renamed from: l */
    public final void m2243l(int i10, int i11, boolean z10, boolean z11) {
        AbstractC15119d abstractC15119dM2234c = m2234c();
        abstractC15119dM2234c.mo2126x(z11);
        if (z10) {
            if ((C0830t.m4300b(this.f2162g, this.f2161f.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f2161f.getWidth();
            }
            abstractC15119dM2234c.mo2124v(i10);
            abstractC15119dM2234c.mo2127y(i11);
            int i12 = (int) ((this.f2156a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC15119dM2234c.m78197s(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        abstractC15119dM2234c.mo2114c();
    }

    /* JADX INFO: renamed from: m */
    public boolean m2244m() {
        if (m2235d()) {
            return true;
        }
        if (this.f2161f == null) {
            return false;
        }
        m2243l(0, 0, false, false);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m2245n(int i10, int i11) {
        if (m2235d()) {
            return true;
        }
        if (this.f2161f == null) {
            return false;
        }
        m2243l(i10, i11, true, true);
        return true;
    }

    public C0539h(Context context, C0536e c0536e, View view, boolean z10, int i10) {
        this(context, c0536e, view, z10, i10, 0);
    }
}
