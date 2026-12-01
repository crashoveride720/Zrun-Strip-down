package p616s0;

import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1020c0;
import androidx.lifecycle.InterfaceC1047p;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p022b0.C1390l2;
import p318f0.C13460f;
import p630t1.C18595i;
import p742y.AbstractC20312j2;
import p742y.AbstractC20324n;
import p742y.C20316k2;
import p768z.InterfaceC20931a;

/* JADX INFO: renamed from: s0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C18315c {

    /* JADX INFO: renamed from: a */
    public final Object f93526a = new Object();

    /* JADX INFO: renamed from: b */
    public final Map<a, C18314b> f93527b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Map<b, Set<a>> f93528c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final ArrayDeque<LifecycleOwner> f93529d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e */
    public InterfaceC20931a f93530e;

    /* JADX INFO: renamed from: s0.c$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public static a m88916a(LifecycleOwner lifecycleOwner, C13460f.b bVar) {
            return new C18313a(lifecycleOwner, bVar);
        }

        /* JADX INFO: renamed from: b */
        public abstract C13460f.b mo88892b();

        /* JADX INFO: renamed from: c */
        public abstract LifecycleOwner mo88893c();
    }

    /* JADX INFO: renamed from: s0.c$b */
    public static class b implements InterfaceC1047p {

        /* JADX INFO: renamed from: a */
        public final C18315c f93531a;

        /* JADX INFO: renamed from: b */
        public final LifecycleOwner f93532b;

        public b(LifecycleOwner lifecycleOwner, C18315c c18315c) {
            this.f93532b = lifecycleOwner;
            this.f93531a = c18315c;
        }

        /* JADX INFO: renamed from: a */
        public LifecycleOwner m88917a() {
            return this.f93532b;
        }

        @InterfaceC1020c0(AbstractC1035j.a.ON_DESTROY)
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            this.f93531a.m88914l(lifecycleOwner);
        }

        @InterfaceC1020c0(AbstractC1035j.a.ON_START)
        public void onStart(LifecycleOwner lifecycleOwner) {
            this.f93531a.m88910h(lifecycleOwner);
        }

        @InterfaceC1020c0(AbstractC1035j.a.ON_STOP)
        public void onStop(LifecycleOwner lifecycleOwner) {
            this.f93531a.m88911i(lifecycleOwner);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m88903a(C18314b c18314b, C20316k2 c20316k2, List<AbstractC20324n> list, Collection<AbstractC20312j2> collection, InterfaceC20931a interfaceC20931a) {
        synchronized (this.f93526a) {
            try {
                C18595i.m90001a(!collection.isEmpty());
                this.f93530e = interfaceC20931a;
                LifecycleOwner lifecycleOwnerM88896q = c18314b.m88896q();
                b bVarM88906d = m88906d(lifecycleOwnerM88896q);
                if (bVarM88906d == null) {
                    return;
                }
                Set<a> set = this.f93528c.get(bVarM88906d);
                InterfaceC20931a interfaceC20931a2 = this.f93530e;
                if (interfaceC20931a2 == null || interfaceC20931a2.mo94014b() != 2) {
                    Iterator<a> it = set.iterator();
                    while (it.hasNext()) {
                        C18314b c18314b2 = (C18314b) C18595i.m90007g(this.f93527b.get(it.next()));
                        if (!c18314b2.equals(c18314b) && !c18314b2.m88898s().isEmpty()) {
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                        }
                    }
                }
                try {
                    c18314b.m88895l().m72047b0(c20316k2);
                    c18314b.m88895l().m72046Z(list);
                    c18314b.m88894d(collection);
                    if (lifecycleOwnerM88896q.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.STARTED)) {
                        m88910h(lifecycleOwnerM88896q);
                    }
                } catch (C13460f.a e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public C18314b m88904b(LifecycleOwner lifecycleOwner, C13460f c13460f) {
        synchronized (this.f93526a) {
            try {
                C18595i.m90002b(this.f93527b.get(a.m88916a(lifecycleOwner, c13460f.m72037D())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                C18314b c18314b = new C18314b(lifecycleOwner, c13460f);
                if (c13460f.m72041J().isEmpty()) {
                    c18314b.m88900u();
                }
                if (lifecycleOwner.getLifecycle().mo5294b() == AbstractC1035j.b.DESTROYED) {
                    return c18314b;
                }
                m88909g(c18314b);
                return c18314b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public C18314b m88905c(LifecycleOwner lifecycleOwner, C13460f.b bVar) {
        C18314b c18314b;
        synchronized (this.f93526a) {
            c18314b = this.f93527b.get(a.m88916a(lifecycleOwner, bVar));
        }
        return c18314b;
    }

    /* JADX INFO: renamed from: d */
    public final b m88906d(LifecycleOwner lifecycleOwner) {
        synchronized (this.f93526a) {
            try {
                for (b bVar : this.f93528c.keySet()) {
                    if (lifecycleOwner.equals(bVar.m88917a())) {
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public Collection<C18314b> m88907e() {
        Collection<C18314b> collectionUnmodifiableCollection;
        synchronized (this.f93526a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.f93527b.values());
        }
        return collectionUnmodifiableCollection;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m88908f(LifecycleOwner lifecycleOwner) {
        synchronized (this.f93526a) {
            try {
                b bVarM88906d = m88906d(lifecycleOwner);
                if (bVarM88906d == null) {
                    return false;
                }
                Iterator<a> it = this.f93528c.get(bVarM88906d).iterator();
                while (it.hasNext()) {
                    if (!((C18314b) C18595i.m90007g(this.f93527b.get(it.next()))).m88898s().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m88909g(C18314b c18314b) {
        synchronized (this.f93526a) {
            try {
                LifecycleOwner lifecycleOwnerM88896q = c18314b.m88896q();
                a aVarM88916a = a.m88916a(lifecycleOwnerM88896q, C13460f.m72015B((C1390l2) c18314b.mo7292b(), (C1390l2) c18314b.m88897r()));
                b bVarM88906d = m88906d(lifecycleOwnerM88896q);
                Set<a> hashSet = bVarM88906d != null ? this.f93528c.get(bVarM88906d) : new HashSet<>();
                hashSet.add(aVarM88916a);
                this.f93527b.put(aVarM88916a, c18314b);
                if (bVarM88906d == null) {
                    b bVar = new b(lifecycleOwnerM88896q, this);
                    this.f93528c.put(bVar, hashSet);
                    lifecycleOwnerM88896q.getLifecycle().mo5293a(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m88910h(LifecycleOwner lifecycleOwner) {
        synchronized (this.f93526a) {
            try {
                if (m88908f(lifecycleOwner)) {
                    if (this.f93529d.isEmpty()) {
                        this.f93529d.push(lifecycleOwner);
                    } else {
                        InterfaceC20931a interfaceC20931a = this.f93530e;
                        if (interfaceC20931a == null || interfaceC20931a.mo94014b() != 2) {
                            LifecycleOwner lifecycleOwnerPeek = this.f93529d.peek();
                            if (!lifecycleOwner.equals(lifecycleOwnerPeek)) {
                                m88912j(lifecycleOwnerPeek);
                                this.f93529d.remove(lifecycleOwner);
                                this.f93529d.push(lifecycleOwner);
                            }
                        }
                    }
                    m88915m(lifecycleOwner);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m88911i(LifecycleOwner lifecycleOwner) {
        synchronized (this.f93526a) {
            try {
                this.f93529d.remove(lifecycleOwner);
                m88912j(lifecycleOwner);
                if (!this.f93529d.isEmpty()) {
                    m88915m(this.f93529d.peek());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m88912j(LifecycleOwner lifecycleOwner) {
        synchronized (this.f93526a) {
            try {
                b bVarM88906d = m88906d(lifecycleOwner);
                if (bVarM88906d == null) {
                    return;
                }
                Iterator<a> it = this.f93528c.get(bVarM88906d).iterator();
                while (it.hasNext()) {
                    ((C18314b) C18595i.m90007g(this.f93527b.get(it.next()))).m88900u();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m88913k() {
        synchronized (this.f93526a) {
            try {
                Iterator<a> it = this.f93527b.keySet().iterator();
                while (it.hasNext()) {
                    C18314b c18314b = this.f93527b.get(it.next());
                    c18314b.m88901v();
                    m88911i(c18314b.m88896q());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m88914l(LifecycleOwner lifecycleOwner) {
        synchronized (this.f93526a) {
            try {
                b bVarM88906d = m88906d(lifecycleOwner);
                if (bVarM88906d == null) {
                    return;
                }
                m88911i(lifecycleOwner);
                Iterator<a> it = this.f93528c.get(bVarM88906d).iterator();
                while (it.hasNext()) {
                    this.f93527b.remove(it.next());
                }
                this.f93528c.remove(bVarM88906d);
                bVarM88906d.m88917a().getLifecycle().mo5296d(bVarM88906d);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m88915m(LifecycleOwner lifecycleOwner) {
        synchronized (this.f93526a) {
            try {
                Iterator<a> it = this.f93528c.get(m88906d(lifecycleOwner)).iterator();
                while (it.hasNext()) {
                    C18314b c18314b = this.f93527b.get(it.next());
                    if (!((C18314b) C18595i.m90007g(c18314b)).m88898s().isEmpty()) {
                        c18314b.m88902w();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
