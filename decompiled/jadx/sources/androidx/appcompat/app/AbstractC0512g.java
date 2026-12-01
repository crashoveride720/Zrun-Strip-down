package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.C0604c1;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;
import p382i1.C14441g;
import p400j.AbstractC14702b;
import p566q1.C17541k;
import p743y0.C20365c;

/* JADX INFO: renamed from: androidx.appcompat.app.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0512g {

    /* JADX INFO: renamed from: a */
    public static c f1899a = new c(new d());

    /* JADX INFO: renamed from: b */
    public static int f1900b = -100;

    /* JADX INFO: renamed from: c */
    public static C17541k f1901c = null;

    /* JADX INFO: renamed from: d */
    public static C17541k f1902d = null;

    /* JADX INFO: renamed from: e */
    public static Boolean f1903e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f1904f = false;

    /* JADX INFO: renamed from: g */
    public static final C20365c<WeakReference<AbstractC0512g>> f1905g = new C20365c<>();

    /* JADX INFO: renamed from: h */
    public static final Object f1906h = new Object();

    /* JADX INFO: renamed from: i */
    public static final Object f1907i = new Object();

    /* JADX INFO: renamed from: androidx.appcompat.app.g$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static LocaleList m1977a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.g$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static LocaleList m1978a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        /* JADX INFO: renamed from: b */
        public static void m1979b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.g$c */
    public static class c implements Executor {

        /* JADX INFO: renamed from: a */
        public final Object f1908a = new Object();

        /* JADX INFO: renamed from: b */
        public final Queue<Runnable> f1909b = new ArrayDeque();

        /* JADX INFO: renamed from: c */
        public final Executor f1910c;

        /* JADX INFO: renamed from: d */
        public Runnable f1911d;

        public c(Executor executor) {
            this.f1910c = executor;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m1980a(c cVar, Runnable runnable) {
            cVar.getClass();
            try {
                runnable.run();
            } finally {
                cVar.m1981b();
            }
        }

        /* JADX INFO: renamed from: b */
        public void m1981b() {
            synchronized (this.f1908a) {
                try {
                    Runnable runnablePoll = this.f1909b.poll();
                    this.f1911d = runnablePoll;
                    if (runnablePoll != null) {
                        this.f1910c.execute(runnablePoll);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f1908a) {
                try {
                    this.f1909b.add(new Runnable() { // from class: androidx.appcompat.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC0512g.c.m1980a(this.f1912a, runnable);
                        }
                    });
                    if (this.f1911d == null) {
                        m1981b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.g$d */
    public static class d implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m1960G(AbstractC0512g abstractC0512g) {
        synchronized (f1906h) {
            m1961H(abstractC0512g);
        }
    }

    /* JADX INFO: renamed from: H */
    public static void m1961H(AbstractC0512g abstractC0512g) {
        synchronized (f1906h) {
            try {
                Iterator<WeakReference<AbstractC0512g>> it = f1905g.iterator();
                while (it.hasNext()) {
                    AbstractC0512g abstractC0512g2 = it.next().get();
                    if (abstractC0512g2 == abstractC0512g || abstractC0512g2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public static void m1962J(boolean z10) {
        C0604c1.m2519c(z10);
    }

    /* JADX INFO: renamed from: N */
    public static void m1963N(int i10) {
        if (i10 != -1 && i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f1900b != i10) {
            f1900b = i10;
            m1968g();
        }
    }

    /* JADX INFO: renamed from: T */
    public static void m1964T(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (m1971m().m85588e()) {
                    String strM75406b = C14441g.m75406b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.m1979b(systemService, a.m1977a(strM75406b));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public static void m1965U(final Context context) {
        if (m1975x(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f1904f) {
                    return;
                }
                f1899a.execute(new Runnable() { // from class: androidx.appcompat.app.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC0512g.m1966c(context);
                    }
                });
                return;
            }
            synchronized (f1907i) {
                try {
                    C17541k c17541k = f1901c;
                    if (c17541k == null) {
                        if (f1902d == null) {
                            f1902d = C17541k.m85584b(C14441g.m75406b(context));
                        }
                        if (f1902d.m85588e()) {
                        } else {
                            f1901c = f1902d;
                        }
                    } else if (!c17541k.equals(f1902d)) {
                        C17541k c17541k2 = f1901c;
                        f1902d = c17541k2;
                        C14441g.m75405a(context, c17541k2.m85590g());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m1966c(Context context) {
        m1964T(context);
        f1904f = true;
    }

    /* JADX INFO: renamed from: d */
    public static void m1967d(AbstractC0512g abstractC0512g) {
        synchronized (f1906h) {
            m1961H(abstractC0512g);
            f1905g.add(new WeakReference<>(abstractC0512g));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m1968g() {
        synchronized (f1906h) {
            try {
                Iterator<WeakReference<AbstractC0512g>> it = f1905g.iterator();
                while (it.hasNext()) {
                    AbstractC0512g abstractC0512g = it.next().get();
                    if (abstractC0512g != null) {
                        abstractC0512g.mo1848f();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC0512g m1969j(Activity activity, InterfaceC0510e interfaceC0510e) {
        return new AppCompatDelegateImpl(activity, interfaceC0510e);
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC0512g m1970k(Dialog dialog, InterfaceC0510e interfaceC0510e) {
        return new AppCompatDelegateImpl(dialog, interfaceC0510e);
    }

    /* JADX INFO: renamed from: m */
    public static C17541k m1971m() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objM1973r = m1973r();
            if (objM1973r != null) {
                return C17541k.m85586h(b.m1978a(objM1973r));
            }
        } else {
            C17541k c17541k = f1901c;
            if (c17541k != null) {
                return c17541k;
            }
        }
        return C17541k.m85585d();
    }

    /* JADX INFO: renamed from: o */
    public static int m1972o() {
        return f1900b;
    }

    /* JADX INFO: renamed from: r */
    public static Object m1973r() {
        Context contextMo1863n;
        Iterator<WeakReference<AbstractC0512g>> it = f1905g.iterator();
        while (it.hasNext()) {
            AbstractC0512g abstractC0512g = it.next().get();
            if (abstractC0512g != null && (contextMo1863n = abstractC0512g.mo1863n()) != null) {
                return contextMo1863n.getSystemService("locale");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static C17541k m1974t() {
        return f1901c;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m1975x(Context context) {
        if (f1903e == null) {
            try {
                Bundle bundle = ServiceC0523r.m2015a(context).metaData;
                if (bundle != null) {
                    f1903e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f1903e = Boolean.FALSE;
            }
        }
        return f1903e.booleanValue();
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo1789A();

    /* JADX INFO: renamed from: B */
    public abstract void mo1791B(Bundle bundle);

    /* JADX INFO: renamed from: C */
    public abstract void mo1793C();

    /* JADX INFO: renamed from: D */
    public abstract void mo1795D(Bundle bundle);

    /* JADX INFO: renamed from: E */
    public abstract void mo1797E();

    /* JADX INFO: renamed from: F */
    public abstract void mo1799F();

    /* JADX INFO: renamed from: I */
    public abstract boolean mo1803I(int i10);

    /* JADX INFO: renamed from: K */
    public abstract void mo1806K(int i10);

    /* JADX INFO: renamed from: L */
    public abstract void mo1808L(View view);

    /* JADX INFO: renamed from: M */
    public abstract void mo1810M(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: O */
    public void mo1813O(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    /* JADX INFO: renamed from: P */
    public abstract void mo1815P(Toolbar toolbar);

    /* JADX INFO: renamed from: Q */
    public void mo1817Q(int i10) {
    }

    /* JADX INFO: renamed from: R */
    public abstract void mo1819R(CharSequence charSequence);

    /* JADX INFO: renamed from: S */
    public abstract AbstractC14702b mo1821S(AbstractC14702b.a aVar);

    /* JADX INFO: renamed from: e */
    public abstract void mo1845e(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: f */
    public abstract boolean mo1848f();

    @Deprecated
    /* JADX INFO: renamed from: h */
    public void m1976h(Context context) {
    }

    /* JADX INFO: renamed from: i */
    public Context mo1855i(Context context) {
        m1976h(context);
        return context;
    }

    /* JADX INFO: renamed from: l */
    public abstract <T extends View> T mo1860l(int i10);

    /* JADX INFO: renamed from: n */
    public Context mo1863n() {
        return null;
    }

    /* JADX INFO: renamed from: p */
    public abstract InterfaceC0507b mo1866p();

    /* JADX INFO: renamed from: q */
    public int mo1868q() {
        return -100;
    }

    /* JADX INFO: renamed from: s */
    public abstract MenuInflater mo1870s();

    /* JADX INFO: renamed from: u */
    public abstract AbstractC0506a mo1873u();

    /* JADX INFO: renamed from: v */
    public abstract void mo1875v();

    /* JADX INFO: renamed from: w */
    public abstract void mo1877w();

    /* JADX INFO: renamed from: y */
    public abstract void mo1880y(Configuration configuration);

    /* JADX INFO: renamed from: z */
    public abstract void mo1882z(Bundle bundle);
}
