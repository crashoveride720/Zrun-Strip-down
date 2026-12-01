package p400j;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: j.e */
/* JADX INFO: loaded from: classes.dex */
public class C14705e extends AbstractC14702b implements C0536e.a {

    /* JADX INFO: renamed from: c */
    public Context f80243c;

    /* JADX INFO: renamed from: d */
    public ActionBarContextView f80244d;

    /* JADX INFO: renamed from: e */
    public AbstractC14702b.a f80245e;

    /* JADX INFO: renamed from: f */
    public WeakReference<View> f80246f;

    /* JADX INFO: renamed from: g */
    public boolean f80247g;

    /* JADX INFO: renamed from: h */
    public boolean f80248h;

    /* JADX INFO: renamed from: i */
    public C0536e f80249i;

    public C14705e(Context context, ActionBarContextView actionBarContextView, AbstractC14702b.a aVar, boolean z10) {
        this.f80243c = context;
        this.f80244d = actionBarContextView;
        this.f80245e = aVar;
        C0536e c0536eM2165X = new C0536e(actionBarContextView.getContext()).m2165X(1);
        this.f80249i = c0536eM2165X;
        c0536eM2165X.mo2164W(this);
        this.f80248h = z10;
    }

    @Override // androidx.appcompat.view.menu.C0536e.a
    /* JADX INFO: renamed from: a */
    public boolean mo1835a(C0536e c0536e, MenuItem menuItem) {
        return this.f80245e.mo1900c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0536e.a
    /* JADX INFO: renamed from: b */
    public void mo1838b(C0536e c0536e) {
        mo2063k();
        this.f80244d.m2257l();
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: c */
    public void mo2057c() {
        if (this.f80247g) {
            return;
        }
        this.f80247g = true;
        this.f80245e.mo1899b(this);
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: d */
    public View mo2058d() {
        WeakReference<View> weakReference = this.f80246f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: e */
    public Menu mo2059e() {
        return this.f80249i;
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: f */
    public MenuInflater mo2060f() {
        return new C14707g(this.f80244d.getContext());
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: g */
    public CharSequence mo2061g() {
        return this.f80244d.getSubtitle();
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: i */
    public CharSequence mo2062i() {
        return this.f80244d.getTitle();
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: k */
    public void mo2063k() {
        this.f80245e.mo1901d(this, this.f80249i);
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: l */
    public boolean mo2064l() {
        return this.f80244d.m2255j();
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: m */
    public void mo2065m(View view) {
        this.f80244d.setCustomView(view);
        this.f80246f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: n */
    public void mo2066n(int i10) {
        mo2067o(this.f80243c.getString(i10));
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: o */
    public void mo2067o(CharSequence charSequence) {
        this.f80244d.setSubtitle(charSequence);
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: q */
    public void mo2068q(int i10) {
        mo2069r(this.f80243c.getString(i10));
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: r */
    public void mo2069r(CharSequence charSequence) {
        this.f80244d.setTitle(charSequence);
    }

    @Override // p400j.AbstractC14702b
    /* JADX INFO: renamed from: s */
    public void mo2070s(boolean z10) {
        super.mo2070s(z10);
        this.f80244d.setTitleOptional(z10);
    }
}
