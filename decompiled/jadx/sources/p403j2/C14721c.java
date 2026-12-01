package p403j2;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20799o0;

/* JADX INFO: renamed from: j2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C14721c {

    /* JADX INFO: renamed from: a */
    public static final C14721c f80327a = new C14721c();

    /* JADX INFO: renamed from: b */
    public static c f80328b = c.f80340d;

    /* JADX INFO: renamed from: j2.c$a */
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* JADX INFO: renamed from: j2.c$b */
    public interface b {
    }

    /* JADX INFO: renamed from: a */
    public static void m76438a(String str, AbstractC14731m abstractC14731m) {
        abstractC14731m.getClass();
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, abstractC14731m);
        throw abstractC14731m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final void m76439e(Fragment fragment, String str) {
        fragment.getClass();
        str.getClass();
        C14719a c14719a = new C14719a(fragment, str);
        C14721c c14721c = f80327a;
        c14721c.m76451d(c14719a);
        c cVarM76449b = c14721c.m76449b(fragment);
        if (cVarM76449b.m76455a().contains(a.DETECT_FRAGMENT_REUSE) && c14721c.m76453p(cVarM76449b, fragment.getClass(), c14719a.getClass())) {
            c14721c.m76450c(cVarM76449b, c14719a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static final void m76440f(Fragment fragment, ViewGroup viewGroup) {
        fragment.getClass();
        C14722d c14722d = new C14722d(fragment, viewGroup);
        C14721c c14721c = f80327a;
        c14721c.m76451d(c14722d);
        c cVarM76449b = c14721c.m76449b(fragment);
        if (cVarM76449b.m76455a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && c14721c.m76453p(cVarM76449b, fragment.getClass(), c14722d.getClass())) {
            c14721c.m76450c(cVarM76449b, c14722d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static final void m76441g(Fragment fragment) {
        fragment.getClass();
        C14723e c14723e = new C14723e(fragment);
        C14721c c14721c = f80327a;
        c14721c.m76451d(c14723e);
        c cVarM76449b = c14721c.m76449b(fragment);
        if (cVarM76449b.m76455a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && c14721c.m76453p(cVarM76449b, fragment.getClass(), c14723e.getClass())) {
            c14721c.m76450c(cVarM76449b, c14723e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final void m76442h(Fragment fragment) {
        fragment.getClass();
        C14724f c14724f = new C14724f(fragment);
        C14721c c14721c = f80327a;
        c14721c.m76451d(c14724f);
        c cVarM76449b = c14721c.m76449b(fragment);
        if (cVarM76449b.m76455a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c14721c.m76453p(cVarM76449b, fragment.getClass(), c14724f.getClass())) {
            c14721c.m76450c(cVarM76449b, c14724f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static final void m76443i(Fragment fragment) {
        fragment.getClass();
        C14725g c14725g = new C14725g(fragment);
        C14721c c14721c = f80327a;
        c14721c.m76451d(c14725g);
        c cVarM76449b = c14721c.m76449b(fragment);
        if (cVarM76449b.m76455a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c14721c.m76453p(cVarM76449b, fragment.getClass(), c14725g.getClass())) {
            c14721c.m76450c(cVarM76449b, c14725g);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static final void m76444j(Fragment fragment) {
        fragment.getClass();
        C14727i c14727i = new C14727i(fragment);
        C14721c c14721c = f80327a;
        c14721c.m76451d(c14727i);
        c cVarM76449b = c14721c.m76449b(fragment);
        if (cVarM76449b.m76455a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && c14721c.m76453p(cVarM76449b, fragment.getClass(), c14727i.getClass())) {
            c14721c.m76450c(cVarM76449b, c14727i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public static final void m76445k(Fragment fragment, Fragment fragment2, int i10) {
        fragment.getClass();
        fragment2.getClass();
        C14728j c14728j = new C14728j(fragment, fragment2, i10);
        C14721c c14721c = f80327a;
        c14721c.m76451d(c14728j);
        c cVarM76449b = c14721c.m76449b(fragment);
        if (cVarM76449b.m76455a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c14721c.m76453p(cVarM76449b, fragment.getClass(), c14728j.getClass())) {
            c14721c.m76450c(cVarM76449b, c14728j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public static final void m76446l(Fragment fragment, boolean z10) {
        fragment.getClass();
        C14729k c14729k = new C14729k(fragment, z10);
        C14721c c14721c = f80327a;
        c14721c.m76451d(c14729k);
        c cVarM76449b = c14721c.m76449b(fragment);
        if (cVarM76449b.m76455a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && c14721c.m76453p(cVarM76449b, fragment.getClass(), c14729k.getClass())) {
            c14721c.m76450c(cVarM76449b, c14729k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public static final void m76447m(Fragment fragment, ViewGroup viewGroup) {
        fragment.getClass();
        viewGroup.getClass();
        C14732n c14732n = new C14732n(fragment, viewGroup);
        C14721c c14721c = f80327a;
        c14721c.m76451d(c14732n);
        c cVarM76449b = c14721c.m76449b(fragment);
        if (cVarM76449b.m76455a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && c14721c.m76453p(cVarM76449b, fragment.getClass(), c14732n.getClass())) {
            c14721c.m76450c(cVarM76449b, c14732n);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public static final void m76448n(Fragment fragment, Fragment fragment2, int i10) {
        fragment.getClass();
        fragment2.getClass();
        C14733o c14733o = new C14733o(fragment, fragment2, i10);
        C14721c c14721c = f80327a;
        c14721c.m76451d(c14733o);
        c cVarM76449b = c14721c.m76449b(fragment);
        if (cVarM76449b.m76455a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && c14721c.m76453p(cVarM76449b, fragment.getClass(), c14733o.getClass())) {
            c14721c.m76450c(cVarM76449b, c14733o);
        }
    }

    /* JADX INFO: renamed from: b */
    public final c m76449b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
                parentFragmentManager.getClass();
                if (parentFragmentManager.m4799E0() != null) {
                    c cVarM4799E0 = parentFragmentManager.m4799E0();
                    cVarM4799E0.getClass();
                    return cVarM4799E0;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return f80328b;
    }

    /* JADX INFO: renamed from: c */
    public final void m76450c(c cVar, final AbstractC14731m abstractC14731m) {
        Fragment fragmentM76458a = abstractC14731m.m76458a();
        final String name = fragmentM76458a.getClass().getName();
        if (cVar.m76455a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in ".concat(name), abstractC14731m);
        }
        cVar.m76456b();
        if (cVar.m76455a().contains(a.PENALTY_DEATH)) {
            m76452o(fragmentM76458a, new Runnable() { // from class: j2.b
                @Override // java.lang.Runnable
                public final void run() {
                    C14721c.m76438a(name, abstractC14731m);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m76451d(AbstractC14731m abstractC14731m) {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(abstractC14731m.m76458a().getClass().getName()), abstractC14731m);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m76452o(Fragment fragment, Runnable runnable) {
        if (!fragment.isAdded()) {
            runnable.run();
            return;
        }
        Handler handlerM4952h = fragment.getParentFragmentManager().m4901y0().m4952h();
        if (C15526s.m79938b(handlerM4952h.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerM4952h.post(runnable);
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m76453p(c cVar, Class<? extends Fragment> cls, Class<? extends AbstractC14731m> cls2) {
        Set<Class<? extends AbstractC14731m>> set = cVar.m76457c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (C15526s.m79938b(cls2.getSuperclass(), AbstractC14731m.class) || !C20771a0.m97525Q(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }

    /* JADX INFO: renamed from: j2.c$c */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final a f80339c = new a(null);

        /* JADX INFO: renamed from: d */
        public static final c f80340d = new c(C20799o0.m97709d(), null, C20795m0.m97642h());

        /* JADX INFO: renamed from: a */
        public final Set<a> f80341a;

        /* JADX INFO: renamed from: b */
        public final Map<String, Set<Class<? extends AbstractC14731m>>> f80342b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Set<? extends a> set, b bVar, Map<String, ? extends Set<Class<? extends AbstractC14731m>>> map) {
            set.getClass();
            map.getClass();
            this.f80341a = set;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Set<Class<? extends AbstractC14731m>>> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            this.f80342b = linkedHashMap;
        }

        /* JADX INFO: renamed from: a */
        public final Set<a> m76455a() {
            return this.f80341a;
        }

        /* JADX INFO: renamed from: b */
        public final b m76456b() {
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final Map<String, Set<Class<? extends AbstractC14731m>>> m76457c() {
            return this.f80342b;
        }

        /* JADX INFO: renamed from: j2.c$c$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            public a() {
            }
        }
    }
}
