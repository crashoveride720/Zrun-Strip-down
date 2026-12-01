package androidx.lifecycle;

import androidx.room.C1207l0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import p035bp.C2045m0;
import p035bp.InterfaceC2058w;
import p468m.C15837a;
import p468m.C15838b;
import p571q6.C17605g;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.lifecycle.r */
/* JADX INFO: loaded from: classes.dex */
public class C1051r extends AbstractC1035j {

    /* JADX INFO: renamed from: k */
    public static final a f4570k = new a(null);

    /* JADX INFO: renamed from: b */
    public final boolean f4571b;

    /* JADX INFO: renamed from: c */
    public C15837a<InterfaceC1047p, b> f4572c;

    /* JADX INFO: renamed from: d */
    public AbstractC1035j.b f4573d;

    /* JADX INFO: renamed from: e */
    public final WeakReference<LifecycleOwner> f4574e;

    /* JADX INFO: renamed from: f */
    public int f4575f;

    /* JADX INFO: renamed from: g */
    public boolean f4576g;

    /* JADX INFO: renamed from: h */
    public boolean f4577h;

    /* JADX INFO: renamed from: i */
    public ArrayList<AbstractC1035j.b> f4578i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2058w<AbstractC1035j.b> f4579j;

    /* JADX INFO: renamed from: androidx.lifecycle.r$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public AbstractC1035j.b f4580a;

        /* JADX INFO: renamed from: b */
        public InterfaceC1043n f4581b;

        public b(InterfaceC1047p interfaceC1047p, AbstractC1035j.b bVar) {
            bVar.getClass();
            interfaceC1047p.getClass();
            this.f4581b = C1059v.m5361f(interfaceC1047p);
            this.f4580a = bVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m5345a(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
            aVar.getClass();
            AbstractC1035j.b bVarM5300c = aVar.m5300c();
            this.f4580a = C1051r.f4570k.m5344a(this.f4580a, bVarM5300c);
            InterfaceC1043n interfaceC1043n = this.f4581b;
            lifecycleOwner.getClass();
            interfaceC1043n.onStateChanged(lifecycleOwner, aVar);
            this.f4580a = bVarM5300c;
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC1035j.b m5346b() {
            return this.f4580a;
        }
    }

    public C1051r(LifecycleOwner lifecycleOwner, boolean z10) {
        this.f4571b = z10;
        this.f4572c = new C15837a<>();
        AbstractC1035j.b bVar = AbstractC1035j.b.INITIALIZED;
        this.f4573d = bVar;
        this.f4578i = new ArrayList<>();
        this.f4574e = new WeakReference<>(lifecycleOwner);
        this.f4579j = C2045m0.m8759a(bVar);
    }

    @Override // androidx.lifecycle.AbstractC1035j
    /* JADX INFO: renamed from: a */
    public void mo5293a(InterfaceC1047p interfaceC1047p) {
        LifecycleOwner lifecycleOwner;
        interfaceC1047p.getClass();
        m5335g("addObserver");
        AbstractC1035j.b bVar = this.f4573d;
        AbstractC1035j.b bVar2 = AbstractC1035j.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = AbstractC1035j.b.INITIALIZED;
        }
        b bVar3 = new b(interfaceC1047p, bVar2);
        if (this.f4572c.mo80971m(interfaceC1047p, bVar3) == null && (lifecycleOwner = this.f4574e.get()) != null) {
            boolean z10 = this.f4575f != 0 || this.f4576g;
            AbstractC1035j.b bVarM5334f = m5334f(interfaceC1047p);
            this.f4575f++;
            while (bVar3.m5346b().compareTo(bVarM5334f) < 0 && this.f4572c.contains(interfaceC1047p)) {
                m5341m(bVar3.m5346b());
                AbstractC1035j.a aVarM5302b = AbstractC1035j.a.Companion.m5302b(bVar3.m5346b());
                if (aVarM5302b == null) {
                    C1207l0.m6522a("no event up from ", bVar3.m5346b());
                    return;
                } else {
                    bVar3.m5345a(lifecycleOwner, aVarM5302b);
                    m5340l();
                    bVarM5334f = m5334f(interfaceC1047p);
                }
            }
            if (!z10) {
                m5343o();
            }
            this.f4575f--;
        }
    }

    @Override // androidx.lifecycle.AbstractC1035j
    /* JADX INFO: renamed from: b */
    public AbstractC1035j.b mo5294b() {
        return this.f4573d;
    }

    @Override // androidx.lifecycle.AbstractC1035j
    /* JADX INFO: renamed from: d */
    public void mo5296d(InterfaceC1047p interfaceC1047p) {
        interfaceC1047p.getClass();
        m5335g("removeObserver");
        this.f4572c.mo80972o(interfaceC1047p);
    }

    /* JADX INFO: renamed from: e */
    public final void m5333e(LifecycleOwner lifecycleOwner) {
        Iterator<Map.Entry<InterfaceC1047p, b>> itDescendingIterator = this.f4572c.descendingIterator();
        itDescendingIterator.getClass();
        while (itDescendingIterator.hasNext() && !this.f4577h) {
            Map.Entry<InterfaceC1047p, b> next = itDescendingIterator.next();
            next.getClass();
            InterfaceC1047p key = next.getKey();
            b value = next.getValue();
            while (value.m5346b().compareTo(this.f4573d) > 0 && !this.f4577h && this.f4572c.contains(key)) {
                AbstractC1035j.a aVarM5301a = AbstractC1035j.a.Companion.m5301a(value.m5346b());
                if (aVarM5301a == null) {
                    C1207l0.m6522a("no event down from ", value.m5346b());
                    return;
                } else {
                    m5341m(aVarM5301a.m5300c());
                    value.m5345a(lifecycleOwner, aVarM5301a);
                    m5340l();
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC1035j.b m5334f(InterfaceC1047p interfaceC1047p) {
        b value;
        Map.Entry<InterfaceC1047p, b> entryM80973q = this.f4572c.m80973q(interfaceC1047p);
        AbstractC1035j.b bVar = null;
        AbstractC1035j.b bVarM5346b = (entryM80973q == null || (value = entryM80973q.getValue()) == null) ? null : value.m5346b();
        if (!this.f4578i.isEmpty()) {
            ArrayList<AbstractC1035j.b> arrayList = this.f4578i;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        a aVar = f4570k;
        return aVar.m5344a(aVar.m5344a(this.f4573d, bVarM5346b), bVar);
    }

    /* JADX INFO: renamed from: g */
    public final void m5335g(String str) {
        if (!this.f4571b || C1055t.m5353a()) {
            return;
        }
        C17605g.m86006a("Method ", str, " must be called on the main thread");
    }

    /* JADX INFO: renamed from: h */
    public final void m5336h(LifecycleOwner lifecycleOwner) {
        C15838b<InterfaceC1047p, b>.d dVarM80975h = this.f4572c.m80975h();
        dVarM80975h.getClass();
        while (dVarM80975h.hasNext() && !this.f4577h) {
            Map.Entry next = dVarM80975h.next();
            InterfaceC1047p interfaceC1047p = (InterfaceC1047p) next.getKey();
            b bVar = (b) next.getValue();
            while (bVar.m5346b().compareTo(this.f4573d) < 0 && !this.f4577h && this.f4572c.contains(interfaceC1047p)) {
                m5341m(bVar.m5346b());
                AbstractC1035j.a aVarM5302b = AbstractC1035j.a.Companion.m5302b(bVar.m5346b());
                if (aVarM5302b == null) {
                    C1207l0.m6522a("no event up from ", bVar.m5346b());
                    return;
                } else {
                    bVar.m5345a(lifecycleOwner, aVarM5302b);
                    m5340l();
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m5337i(AbstractC1035j.a aVar) {
        aVar.getClass();
        m5335g("handleLifecycleEvent");
        m5339k(aVar.m5300c());
    }

    /* JADX INFO: renamed from: j */
    public final boolean m5338j() {
        if (this.f4572c.size() == 0) {
            return true;
        }
        Map.Entry<InterfaceC1047p, b> entryM80974e = this.f4572c.m80974e();
        entryM80974e.getClass();
        AbstractC1035j.b bVarM5346b = entryM80974e.getValue().m5346b();
        Map.Entry<InterfaceC1047p, b> entryM80976i = this.f4572c.m80976i();
        entryM80976i.getClass();
        AbstractC1035j.b bVarM5346b2 = entryM80976i.getValue().m5346b();
        return bVarM5346b == bVarM5346b2 && this.f4573d == bVarM5346b2;
    }

    /* JADX INFO: renamed from: k */
    public final void m5339k(AbstractC1035j.b bVar) {
        AbstractC1035j.b bVar2 = this.f4573d;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 == AbstractC1035j.b.INITIALIZED && bVar == AbstractC1035j.b.DESTROYED) {
            StringBuilder sb2 = new StringBuilder("State must be at least CREATED to move to ");
            sb2.append(bVar);
            sb2.append(", but was ");
            sb2.append(this.f4573d);
            LifecycleOwner lifecycleOwner = this.f4574e.get();
            sb2.append(" in component ");
            sb2.append(lifecycleOwner);
            throw new IllegalStateException(sb2.toString().toString());
        }
        this.f4573d = bVar;
        if (this.f4576g || this.f4575f != 0) {
            this.f4577h = true;
            return;
        }
        this.f4576g = true;
        m5343o();
        this.f4576g = false;
        if (this.f4573d == AbstractC1035j.b.DESTROYED) {
            this.f4572c = new C15837a<>();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5340l() {
        ArrayList<AbstractC1035j.b> arrayList = this.f4578i;
        arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: m */
    public final void m5341m(AbstractC1035j.b bVar) {
        this.f4578i.add(bVar);
    }

    /* JADX INFO: renamed from: n */
    public void m5342n(AbstractC1035j.b bVar) {
        bVar.getClass();
        m5335g("setCurrentState");
        m5339k(bVar);
    }

    /* JADX INFO: renamed from: o */
    public final void m5343o() {
        LifecycleOwner lifecycleOwner = this.f4574e.get();
        if (lifecycleOwner == null) {
            C18248r0.m88772a("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (!m5338j()) {
            this.f4577h = false;
            AbstractC1035j.b bVar = this.f4573d;
            Map.Entry<InterfaceC1047p, b> entryM80974e = this.f4572c.m80974e();
            entryM80974e.getClass();
            if (bVar.compareTo(entryM80974e.getValue().m5346b()) < 0) {
                m5333e(lifecycleOwner);
            }
            Map.Entry<InterfaceC1047p, b> entryM80976i = this.f4572c.m80976i();
            if (!this.f4577h && entryM80976i != null && this.f4573d.compareTo(entryM80976i.getValue().m5346b()) > 0) {
                m5336h(lifecycleOwner);
            }
        }
        this.f4577h = false;
        this.f4579j.setValue(mo5294b());
    }

    /* JADX INFO: renamed from: androidx.lifecycle.r$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC1035j.b m5344a(AbstractC1035j.b bVar, AbstractC1035j.b bVar2) {
            bVar.getClass();
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1051r(LifecycleOwner lifecycleOwner) {
        this(lifecycleOwner, true);
        lifecycleOwner.getClass();
    }
}
