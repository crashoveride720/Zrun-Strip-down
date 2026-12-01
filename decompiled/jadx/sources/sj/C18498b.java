package sj;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import p000a.TheRouterServiceProvideInjecter;
import p583qj.C17710i;
import p583qj.C17712k;
import p614rp.C18229i;
import p662uj.C19088b;
import p662uj.InterfaceC19089c;

/* JADX INFO: renamed from: sj.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C18498b {

    /* JADX INFO: renamed from: e */
    public volatile boolean f94216e;

    /* JADX INFO: renamed from: a */
    public final HashMap<String, C18503g> f94212a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public final HashMap<String, C18504h> f94213b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList<C18503g> f94214c = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArrayList<Runnable> f94215d = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: f */
    public final List<C18503g> f94217f = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static void m89755a(C18498b c18498b) {
        c18498b.getClass();
        C17710i.m86353f("init", "TheRouter.init() method do @FlowTask init", null, 4, null);
        c18498b.m89763i();
        C17710i.m86353f("init", "TheRouter.init() method do @FlowTask schedule", null, 4, null);
        C18505i.m89784a();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m89756b(Runnable runnable) {
        runnable.getClass();
        return this.f94215d.add(runnable);
    }

    /* JADX INFO: renamed from: c */
    public final void m89757c(Context context) {
        TheRouterServiceProvideInjecter.m4a(context, this);
        C17710i.m86353f("init", "TheRouter.init() method do @FlowTask before task", null, 4, null);
        if (!TheRouterServiceProvideInjecter.asm) {
            C19088b.m92513a(context);
            if (context != null) {
                Iterator<T> it = C19088b.m92516d().iterator();
                while (it.hasNext()) {
                    ((InterfaceC19089c) it.next()).initFlowTask(context, this);
                }
            }
        }
        m89758d();
        C17712k.m86364f(new Runnable() { // from class: sj.a
            @Override // java.lang.Runnable
            public final void run() {
                C18498b.m89755a(this.f94211a);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final void m89758d() {
        C18504h c18504hM89762h = m89762h("TheRouter_Before_Initialization");
        this.f94213b.put("TheRouter_Before_Initialization", c18504hM89762h);
        c18504hM89762h.mo89780i();
        Collection<C18503g> collectionValues = this.f94212a.values();
        collectionValues.getClass();
        for (C18503g c18503g : collectionValues) {
            if (!c18503g.m89774c() && c18503g.m89775d().size() == 1 && c18503g.m89775d().contains("TheRouter_Before_Initialization")) {
                c18503g.mo89780i();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m89759e(C18503g c18503g) {
        if (c18503g.m89778g()) {
            return;
        }
        Set<C18503g> setM89760f = m89760f(c18503g);
        if (!C18499c.m89770d(setM89760f)) {
            if (this.f94214c.contains(c18503g)) {
                return;
            }
            this.f94214c.add(c18503g);
            return;
        }
        boolean zContains = this.f94217f.contains(c18503g);
        List<C18503g> list = this.f94217f;
        if (zContains) {
            C18229i.m88596a("TheRouter::Digraph::Cyclic dependency ", C18499c.m89769c(list, c18503g));
            return;
        }
        list.add(c18503g);
        Iterator<C18503g> it = setM89760f.iterator();
        while (it.hasNext()) {
            m89759e(it.next());
        }
        this.f94217f.remove(c18503g);
        if (this.f94214c.contains(c18503g)) {
            return;
        }
        this.f94214c.add(c18503g);
    }

    /* JADX INFO: renamed from: f */
    public final Set<C18503g> m89760f(C18503g c18503g) {
        c18503g.getClass();
        HashSet hashSet = new HashSet();
        for (String str : c18503g.m89775d()) {
            C18503g c18503g2 = this.f94212a.get(str);
            if (c18503g2 == null) {
                HashMap<String, C18504h> map = this.f94213b;
                str.getClass();
                map.put(str, m89764j(str));
            } else {
                hashSet.add(c18503g2);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m89761g() {
        return this.f94216e;
    }

    /* JADX INFO: renamed from: h */
    public final C18504h m89762h(String str) {
        str.getClass();
        C18504h c18504hM89764j = this.f94213b.get(str);
        if (c18504hM89764j == null) {
            c18504hM89764j = m89764j(str);
            this.f94213b.put(str, c18504hM89764j);
        }
        c18504hM89764j.getClass();
        return c18504hM89764j;
    }

    /* JADX INFO: renamed from: i */
    public final void m89763i() {
        for (C18503g c18503g : this.f94212a.values()) {
            c18503g.getClass();
            m89759e(c18503g);
        }
        this.f94216e = true;
        Iterator<T> it = this.f94215d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final C18504h m89764j(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -570693157) {
            if (iHashCode != -136502702) {
                if (iHashCode == 1312134309 && str.equals("TheRouter_Initialization")) {
                    return new C18504h("TheRouter_Initialization", "TheRouter_Before_Initialization");
                }
            } else if (str.equals("TheRouter_activity_splash")) {
                return new C18504h("TheRouter_activity_splash", "TheRouter_Initialization");
            }
        } else if (str.equals("TheRouter_Before_Initialization")) {
            return new C18504h(str, null, 2, 0 == true ? 1 : 0);
        }
        return new C18504h(str, "TheRouter_Initialization");
    }

    /* JADX INFO: renamed from: k */
    public final void m89765k(String str) {
        str.getClass();
        Collection<C18504h> collectionValues = this.f94213b.values();
        collectionValues.getClass();
        for (C18504h c18504h : collectionValues) {
            if (c18504h.m89775d().contains(str)) {
                c18504h.m89783l();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m89766l() {
        for (C18503g c18503g : this.f94214c) {
            if (c18503g.m89779h()) {
                boolean z10 = true;
                for (String str : c18503g.m89775d()) {
                    C18504h c18504h = this.f94212a.get(str);
                    if (c18504h == null) {
                        c18504h = this.f94213b.get(str);
                    }
                    if (c18504h != null && !c18504h.m89778g()) {
                        z10 = false;
                    }
                }
                if (z10) {
                    c18503g.mo89780i();
                }
            }
        }
    }
}
