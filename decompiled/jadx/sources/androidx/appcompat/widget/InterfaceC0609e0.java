package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.InterfaceC0540i;
import androidx.core.view.C0792j1;

/* JADX INFO: renamed from: androidx.appcompat.widget.e0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0609e0 {
    /* JADX INFO: renamed from: a */
    boolean mo2487a();

    /* JADX INFO: renamed from: b */
    boolean mo2488b();

    /* JADX INFO: renamed from: c */
    boolean mo2489c();

    void collapseActionView();

    /* JADX INFO: renamed from: d */
    void mo2490d(Menu menu, InterfaceC0540i.a aVar);

    /* JADX INFO: renamed from: e */
    boolean mo2491e();

    /* JADX INFO: renamed from: f */
    void mo2492f();

    /* JADX INFO: renamed from: g */
    boolean mo2493g();

    Context getContext();

    CharSequence getTitle();

    /* JADX INFO: renamed from: h */
    boolean mo2494h();

    /* JADX INFO: renamed from: i */
    void mo2495i(int i10);

    /* JADX INFO: renamed from: j */
    Menu mo2496j();

    /* JADX INFO: renamed from: k */
    int mo2497k();

    /* JADX INFO: renamed from: l */
    C0792j1 mo2498l(int i10, long j10);

    /* JADX INFO: renamed from: m */
    ViewGroup mo2499m();

    /* JADX INFO: renamed from: n */
    void mo2500n(boolean z10);

    /* JADX INFO: renamed from: o */
    void mo2501o();

    /* JADX INFO: renamed from: p */
    void mo2502p(boolean z10);

    /* JADX INFO: renamed from: q */
    void mo2503q();

    /* JADX INFO: renamed from: r */
    void mo2504r(C0632p0 c0632p0);

    /* JADX INFO: renamed from: s */
    void mo2505s(int i10);

    void setIcon(int i10);

    void setIcon(Drawable drawable);

    void setTitle(CharSequence charSequence);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    /* JADX INFO: renamed from: t */
    void mo2506t(InterfaceC0540i.a aVar, C0536e.a aVar2);

    /* JADX INFO: renamed from: u */
    void mo2507u(int i10);

    /* JADX INFO: renamed from: v */
    int mo2508v();

    /* JADX INFO: renamed from: w */
    void mo2509w();
}
