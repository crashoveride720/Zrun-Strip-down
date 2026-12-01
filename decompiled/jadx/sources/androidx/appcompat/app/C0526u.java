package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.InterfaceC0540i;
import androidx.appcompat.widget.C0598a1;
import androidx.appcompat.widget.InterfaceC0609e0;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.C0762c1;
import java.util.ArrayList;
import p630t1.C18595i;

/* JADX INFO: renamed from: androidx.appcompat.app.u */
/* JADX INFO: loaded from: classes.dex */
public class C0526u extends AbstractC0506a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0609e0 f1931a;

    /* JADX INFO: renamed from: b */
    public final Window.Callback f1932b;

    /* JADX INFO: renamed from: c */
    public final AppCompatDelegateImpl.InterfaceC0493g f1933c;

    /* JADX INFO: renamed from: d */
    public boolean f1934d;

    /* JADX INFO: renamed from: e */
    public boolean f1935e;

    /* JADX INFO: renamed from: f */
    public boolean f1936f;

    /* JADX INFO: renamed from: g */
    public ArrayList<AbstractC0506a.b> f1937g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public final Runnable f1938h = new a();

    /* JADX INFO: renamed from: i */
    public final Toolbar.InterfaceC0594h f1939i;

    /* JADX INFO: renamed from: androidx.appcompat.app.u$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0526u.this.m2025z();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.u$b */
    public class b implements Toolbar.InterfaceC0594h {
        public b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.InterfaceC0594h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return C0526u.this.f1932b.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.u$c */
    public final class c implements InterfaceC0540i.a {

        /* JADX INFO: renamed from: a */
        public boolean f1942a;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
        /* JADX INFO: renamed from: b */
        public void mo1896b(C0536e c0536e, boolean z10) {
            if (this.f1942a) {
                return;
            }
            this.f1942a = true;
            C0526u.this.f1931a.mo2503q();
            C0526u.this.f1932b.onPanelClosed(108, c0536e);
            this.f1942a = false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
        /* JADX INFO: renamed from: c */
        public boolean mo1897c(C0536e c0536e) {
            C0526u.this.f1932b.onMenuOpened(108, c0536e);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.u$d */
    public final class d implements C0536e.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: a */
        public boolean mo1835a(C0536e c0536e, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: b */
        public void mo1838b(C0536e c0536e) {
            boolean zMo2491e = C0526u.this.f1931a.mo2491e();
            C0526u c0526u = C0526u.this;
            if (zMo2491e) {
                c0526u.f1932b.onPanelClosed(108, c0536e);
            } else if (c0526u.f1932b.onPreparePanel(0, null, c0536e)) {
                C0526u.this.f1932b.onMenuOpened(108, c0536e);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.u$e */
    public class e implements AppCompatDelegateImpl.InterfaceC0493g {
        public e() {
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.InterfaceC0493g
        /* JADX INFO: renamed from: a */
        public boolean mo1895a(int i10) {
            if (i10 != 0) {
                return false;
            }
            C0526u c0526u = C0526u.this;
            if (c0526u.f1934d) {
                return false;
            }
            c0526u.f1931a.mo2492f();
            C0526u.this.f1934d = true;
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.InterfaceC0493g
        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(C0526u.this.f1931a.getContext());
            }
            return null;
        }
    }

    public C0526u(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f1939i = bVar;
        C18595i.m90007g(toolbar);
        C0598a1 c0598a1 = new C0598a1(toolbar, false);
        this.f1931a = c0598a1;
        this.f1932b = (Window.Callback) C18595i.m90007g(callback);
        c0598a1.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        c0598a1.setWindowTitle(charSequence);
        this.f1933c = new e();
    }

    /* JADX INFO: renamed from: A */
    public void m2023A(int i10, int i11) {
        this.f1931a.mo2495i((i10 & i11) | ((~i11) & this.f1931a.mo2508v()));
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: f */
    public boolean mo1923f() {
        return this.f1931a.mo2488b();
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: g */
    public boolean mo1924g() {
        if (!this.f1931a.mo2494h()) {
            return false;
        }
        this.f1931a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: h */
    public void mo1925h(boolean z10) {
        if (z10 == this.f1936f) {
            return;
        }
        this.f1936f = z10;
        int size = this.f1937g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f1937g.get(i10).onMenuVisibilityChanged(z10);
        }
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: i */
    public int mo1926i() {
        return this.f1931a.mo2508v();
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: j */
    public Context mo1927j() {
        return this.f1931a.getContext();
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: k */
    public boolean mo1928k() {
        this.f1931a.mo2499m().removeCallbacks(this.f1938h);
        C0762c1.m4003g0(this.f1931a.mo2499m(), this.f1938h);
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: l */
    public void mo1929l(Configuration configuration) {
        super.mo1929l(configuration);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: m */
    public void mo1930m() {
        this.f1931a.mo2499m().removeCallbacks(this.f1938h);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: n */
    public boolean mo1931n(int i10, KeyEvent keyEvent) {
        Menu menuM2024y = m2024y();
        if (menuM2024y == null) {
            return false;
        }
        menuM2024y.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuM2024y.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: o */
    public boolean mo1932o(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo1933p();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: p */
    public boolean mo1933p() {
        return this.f1931a.mo2489c();
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: q */
    public void mo1934q(boolean z10) {
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: r */
    public void mo1935r(boolean z10) {
        m2023A(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: s */
    public void mo1936s(boolean z10) {
        m2023A(z10 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: t */
    public void mo1937t(boolean z10) {
        m2023A(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: u */
    public void mo1938u(boolean z10) {
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: v */
    public void mo1939v(CharSequence charSequence) {
        this.f1931a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0506a
    /* JADX INFO: renamed from: w */
    public void mo1940w(CharSequence charSequence) {
        this.f1931a.setWindowTitle(charSequence);
    }

    /* JADX INFO: renamed from: y */
    public final Menu m2024y() {
        if (!this.f1935e) {
            this.f1931a.mo2506t(new c(), new d());
            this.f1935e = true;
        }
        return this.f1931a.mo2496j();
    }

    /* JADX INFO: renamed from: z */
    public void m2025z() {
        Menu menuM2024y = m2024y();
        C0536e c0536e = menuM2024y instanceof C0536e ? (C0536e) menuM2024y : null;
        if (c0536e != null) {
            c0536e.m2185i0();
        }
        try {
            menuM2024y.clear();
            if (!this.f1932b.onCreatePanelMenu(0, menuM2024y) || !this.f1932b.onPreparePanel(0, null, menuM2024y)) {
                menuM2024y.clear();
            }
        } finally {
            if (c0536e != null) {
                c0536e.m2183h0();
            }
        }
    }
}
