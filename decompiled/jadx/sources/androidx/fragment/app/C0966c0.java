package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;
import p739xn.C20221e0;

/* JADX INFO: renamed from: androidx.fragment.app.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0966c0 {

    /* JADX INFO: renamed from: a */
    public final FragmentManager f4249a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<a> f4250b;

    /* JADX INFO: renamed from: androidx.fragment.app.c0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final FragmentManager.AbstractC0951k f4251a;

        /* JADX INFO: renamed from: b */
        public final boolean f4252b;

        public a(FragmentManager.AbstractC0951k abstractC0951k, boolean z10) {
            abstractC0951k.getClass();
            this.f4251a = abstractC0951k;
            this.f4252b = z10;
        }

        /* JADX INFO: renamed from: a */
        public final FragmentManager.AbstractC0951k m4993a() {
            return this.f4251a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m4994b() {
            return this.f4252b;
        }
    }

    public C0966c0(FragmentManager fragmentManager) {
        fragmentManager.getClass();
        this.f4249a = fragmentManager;
        this.f4250b = new CopyOnWriteArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m4977a(Fragment fragment, Bundle bundle, boolean z10) {
        fragment.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4977a(fragment, bundle, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4922a(this.f4249a, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4978b(Fragment fragment, boolean z10) {
        fragment.getClass();
        Context contextM4950f = this.f4249a.m4901y0().m4950f();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4978b(fragment, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4923b(this.f4249a, fragment, contextM4950f);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4979c(Fragment fragment, Bundle bundle, boolean z10) {
        fragment.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4979c(fragment, bundle, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4924c(this.f4249a, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4980d(Fragment fragment, boolean z10) {
        fragment.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4980d(fragment, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4925d(this.f4249a, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4981e(Fragment fragment, boolean z10) {
        fragment.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4981e(fragment, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4926e(this.f4249a, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4982f(Fragment fragment, boolean z10) {
        fragment.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4982f(fragment, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4927f(this.f4249a, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4983g(Fragment fragment, boolean z10) {
        fragment.getClass();
        Context contextM4950f = this.f4249a.m4901y0().m4950f();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4983g(fragment, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4928g(this.f4249a, fragment, contextM4950f);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m4984h(Fragment fragment, Bundle bundle, boolean z10) {
        fragment.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4984h(fragment, bundle, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4929h(this.f4249a, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m4985i(Fragment fragment, boolean z10) {
        fragment.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4985i(fragment, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4930i(this.f4249a, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m4986j(Fragment fragment, Bundle bundle, boolean z10) {
        fragment.getClass();
        bundle.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4986j(fragment, bundle, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4931j(this.f4249a, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4987k(Fragment fragment, boolean z10) {
        fragment.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4987k(fragment, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4932k(this.f4249a, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4988l(Fragment fragment, boolean z10) {
        fragment.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4988l(fragment, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4933l(this.f4249a, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m4989m(Fragment fragment, View view, Bundle bundle, boolean z10) {
        fragment.getClass();
        view.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4989m(fragment, view, bundle, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().mo4934m(this.f4249a, fragment, view, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m4990n(Fragment fragment, boolean z10) {
        fragment.getClass();
        Fragment fragmentM4793B0 = this.f4249a.m4793B0();
        if (fragmentM4793B0 != null) {
            FragmentManager parentFragmentManager = fragmentM4793B0.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.m4790A0().m4990n(fragment, true);
        }
        for (a aVar : this.f4250b) {
            if (!z10 || aVar.m4994b()) {
                aVar.m4993a().m4935n(this.f4249a, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m4991o(FragmentManager.AbstractC0951k abstractC0951k, boolean z10) {
        abstractC0951k.getClass();
        this.f4250b.add(new a(abstractC0951k, z10));
    }

    /* JADX INFO: renamed from: p */
    public final void m4992p(FragmentManager.AbstractC0951k abstractC0951k) {
        abstractC0951k.getClass();
        synchronized (this.f4250b) {
            try {
                int size = this.f4250b.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (this.f4250b.get(i10).m4993a() == abstractC0951k) {
                        this.f4250b.remove(i10);
                        break;
                    }
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
