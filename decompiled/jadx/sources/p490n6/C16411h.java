package p490n6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import no.InterfaceC16556a;
import p029b7.C1536q;
import p348g7.C13875c;
import p508o6.InterfaceC16670j;
import p571q6.C17615q;
import p571q6.InterfaceC17610l;
import p635t6.InterfaceC18697d;
import p651u6.InterfaceC18967c;
import p675v6.InterfaceC19212c;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.C20238t;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20802q;
import p765yn.C20803r;
import p765yn.C20808w;

/* JADX INFO: renamed from: n6.h */
/* JADX INFO: loaded from: classes.dex */
public final class C16411h {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC18697d> f85755a;

    /* JADX INFO: renamed from: b */
    public final List<C20232n<InterfaceC19212c<? extends Object, ? extends Object>, InterfaceC15538d<? extends Object>>> f85756b;

    /* JADX INFO: renamed from: c */
    public final List<C20232n<InterfaceC18967c<? extends Object>, InterfaceC15538d<? extends Object>>> f85757c;

    /* JADX INFO: renamed from: d */
    public List<? extends InterfaceC16556a<? extends List<? extends C20232n<? extends InterfaceC17610l.a<? extends Object>, ? extends InterfaceC15538d<? extends Object>>>>> f85758d;

    /* JADX INFO: renamed from: e */
    public List<? extends InterfaceC16556a<? extends List<? extends InterfaceC16670j.a>>> f85759e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC20227i f85760f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC20227i f85761g;

    /* JADX WARN: Multi-variable type inference failed */
    public C16411h(List<? extends InterfaceC18697d> list, List<? extends C20232n<? extends InterfaceC19212c<? extends Object, ? extends Object>, ? extends InterfaceC15538d<? extends Object>>> list2, List<? extends C20232n<? extends InterfaceC18967c<? extends Object>, ? extends InterfaceC15538d<? extends Object>>> list3, List<? extends InterfaceC16556a<? extends List<? extends C20232n<? extends InterfaceC17610l.a<? extends Object>, ? extends InterfaceC15538d<? extends Object>>>>> list4, List<? extends InterfaceC16556a<? extends List<? extends InterfaceC16670j.a>>> list5) {
        this.f85755a = list;
        this.f85756b = list2;
        this.f85757c = list3;
        this.f85758d = list4;
        this.f85759e = list5;
        this.f85760f = C20228j.m95603a(new InterfaceC16556a() { // from class: n6.b
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16411h.m82576b(this.f85735a);
            }
        });
        this.f85761g = C20228j.m95603a(new InterfaceC16556a() { // from class: n6.c
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16411h.m82575a(this.f85736a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static List m82575a(C16411h c16411h) {
        List<? extends InterfaceC16556a<? extends List<? extends InterfaceC16670j.a>>> list = c16411h.f85759e;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C20808w.m97740A(arrayList, list.get(i10).invoke());
        }
        c16411h.f85759e = C20803r.m97725l();
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static List m82576b(C16411h c16411h) {
        List<? extends InterfaceC16556a<? extends List<? extends C20232n<? extends InterfaceC17610l.a<? extends Object>, ? extends InterfaceC15538d<? extends Object>>>>> list = c16411h.f85758d;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C20808w.m97740A(arrayList, list.get(i10).invoke());
        }
        c16411h.f85758d = C20803r.m97725l();
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC16670j.a> m82577c() {
        return (List) this.f85761g.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final List<C20232n<InterfaceC17610l.a<? extends Object>, InterfaceC15538d<? extends Object>>> m82578d() {
        return (List) this.f85760f.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC18697d> m82579e() {
        return this.f85755a;
    }

    /* JADX INFO: renamed from: f */
    public final List<C20232n<InterfaceC18967c<? extends Object>, InterfaceC15538d<? extends Object>>> m82580f() {
        return this.f85757c;
    }

    /* JADX INFO: renamed from: g */
    public final List<C20232n<InterfaceC19212c<? extends Object, ? extends Object>, InterfaceC15538d<? extends Object>>> m82581g() {
        return this.f85756b;
    }

    /* JADX INFO: renamed from: h */
    public final Object m82582h(Object obj, C1536q c1536q) {
        List<C20232n<InterfaceC19212c<? extends Object, ? extends Object>, InterfaceC15538d<? extends Object>>> list = this.f85756b;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C20232n<InterfaceC19212c<? extends Object, ? extends Object>, InterfaceC15538d<? extends Object>> c20232n = list.get(i10);
            InterfaceC19212c<? extends Object, ? extends Object> interfaceC19212cM95606a = c20232n.m95606a();
            if (c20232n.m95607b().mo79882f(obj)) {
                interfaceC19212cM95606a.getClass();
                Object objMo92767a = interfaceC19212cM95606a.mo92767a(obj, c1536q);
                if (objMo92767a != null) {
                    obj = objMo92767a;
                }
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: i */
    public final a m82583i() {
        return new a(this);
    }

    /* JADX INFO: renamed from: j */
    public final C20232n<InterfaceC16670j, Integer> m82584j(C17615q c17615q, C1536q c1536q, InterfaceC16424r interfaceC16424r, int i10) {
        int size = m82577c().size();
        while (i10 < size) {
            InterfaceC16670j interfaceC16670jMo74618a = m82577c().get(i10).mo74618a(c17615q, c1536q, interfaceC16424r);
            if (interfaceC16670jMo74618a != null) {
                return C20238t.m95628a(interfaceC16670jMo74618a, Integer.valueOf(i10));
            }
            i10++;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final C20232n<InterfaceC17610l, Integer> m82585k(Object obj, C1536q c1536q, InterfaceC16424r interfaceC16424r, int i10) {
        int size = m82578d().size();
        while (i10 < size) {
            C20232n<InterfaceC17610l.a<? extends Object>, InterfaceC15538d<? extends Object>> c20232n = m82578d().get(i10);
            InterfaceC17610l.a<? extends Object> aVarM95606a = c20232n.m95606a();
            if (c20232n.m95607b().mo79882f(obj)) {
                aVarM95606a.getClass();
                InterfaceC17610l interfaceC17610lMo74609a = aVarM95606a.mo74609a(obj, c1536q, interfaceC16424r);
                if (interfaceC17610lMo74609a != null) {
                    return C20238t.m95628a(interfaceC17610lMo74609a, Integer.valueOf(i10));
                }
            }
            i10++;
        }
        return null;
    }

    public /* synthetic */ C16411h(List list, List list2, List list3, List list4, List list5, C15509j c15509j) {
        this(list, list2, list3, list4, list5);
    }

    public C16411h() {
        this(C20803r.m97725l(), C20803r.m97725l(), C20803r.m97725l(), C20803r.m97725l(), C20803r.m97725l());
    }

    /* JADX INFO: renamed from: n6.h$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC18697d> f85762a;

        /* JADX INFO: renamed from: b */
        public final List<C20232n<InterfaceC19212c<? extends Object, ?>, InterfaceC15538d<? extends Object>>> f85763b;

        /* JADX INFO: renamed from: c */
        public final List<C20232n<InterfaceC18967c<? extends Object>, InterfaceC15538d<? extends Object>>> f85764c;

        /* JADX INFO: renamed from: d */
        public final List<InterfaceC16556a<List<C20232n<InterfaceC17610l.a<? extends Object>, InterfaceC15538d<? extends Object>>>>> f85765d;

        /* JADX INFO: renamed from: e */
        public final List<InterfaceC16556a<List<InterfaceC16670j.a>>> f85766e;

        public a(C16411h c16411h) {
            this.f85762a = C20771a0.m97517F0(c16411h.m82579e());
            this.f85763b = C20771a0.m97517F0(c16411h.m82581g());
            this.f85764c = C20771a0.m97517F0(c16411h.m82580f());
            List<C20232n<InterfaceC17610l.a<? extends Object>, InterfaceC15538d<? extends Object>>> listM82578d = c16411h.m82578d();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM82578d.iterator();
            while (it.hasNext()) {
                final C20232n c20232n = (C20232n) it.next();
                arrayList.add(new InterfaceC16556a() { // from class: n6.e
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C16411h.a.m82588c(c20232n);
                    }
                });
            }
            this.f85765d = arrayList;
            List<InterfaceC16670j.a> listM82577c = c16411h.m82577c();
            ArrayList arrayList2 = new ArrayList();
            for (final InterfaceC16670j.a aVar : listM82577c) {
                arrayList2.add(new InterfaceC16556a() { // from class: n6.f
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C16411h.a.m82586a(aVar);
                    }
                });
            }
            this.f85766e = arrayList2;
        }

        /* JADX INFO: renamed from: a */
        public static List m82586a(InterfaceC16670j.a aVar) {
            return C20802q.m97718e(aVar);
        }

        /* JADX INFO: renamed from: b */
        public static List m82587b(InterfaceC16670j.a aVar) {
            return C20802q.m97718e(aVar);
        }

        /* JADX INFO: renamed from: c */
        public static List m82588c(C20232n c20232n) {
            return C20802q.m97718e(c20232n);
        }

        /* JADX INFO: renamed from: d */
        public static List m82589d(InterfaceC17610l.a aVar, InterfaceC15538d interfaceC15538d) {
            return C20802q.m97718e(C20238t.m95628a(aVar, interfaceC15538d));
        }

        /* JADX INFO: renamed from: e */
        public final a m82590e(final InterfaceC16670j.a aVar) {
            this.f85766e.add(new InterfaceC16556a() { // from class: n6.d
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C16411h.a.m82587b(aVar);
                }
            });
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final <T> a m82591f(final InterfaceC17610l.a<T> aVar, final InterfaceC15538d<T> interfaceC15538d) {
            this.f85765d.add(new InterfaceC16556a() { // from class: n6.g
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C16411h.a.m82589d(aVar, interfaceC15538d);
                }
            });
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final a m82592g(InterfaceC18697d interfaceC18697d) {
            this.f85762a.add(interfaceC18697d);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final <T> a m82593h(InterfaceC18967c<T> interfaceC18967c, InterfaceC15538d<T> interfaceC15538d) {
            this.f85764c.add(C20238t.m95628a(interfaceC18967c, interfaceC15538d));
            return this;
        }

        /* JADX INFO: renamed from: i */
        public final <T> a m82594i(InterfaceC19212c<T, ?> interfaceC19212c, InterfaceC15538d<T> interfaceC15538d) {
            this.f85763b.add(C20238t.m95628a(interfaceC19212c, interfaceC15538d));
            return this;
        }

        /* JADX INFO: renamed from: j */
        public final a m82595j(InterfaceC16556a<? extends List<? extends InterfaceC16670j.a>> interfaceC16556a) {
            this.f85766e.add(interfaceC16556a);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public final a m82596k(InterfaceC16556a<? extends List<? extends C20232n<? extends InterfaceC17610l.a<? extends Object>, ? extends InterfaceC15538d<? extends Object>>>> interfaceC16556a) {
            this.f85765d.add(interfaceC16556a);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final C16411h m82597l() {
            return new C16411h(C13875c.m73620c(this.f85762a), C13875c.m73620c(this.f85763b), C13875c.m73620c(this.f85764c), C13875c.m73620c(this.f85765d), C13875c.m73620c(this.f85766e), null);
        }

        /* JADX INFO: renamed from: m */
        public final List<InterfaceC16556a<List<InterfaceC16670j.a>>> m82598m() {
            return this.f85766e;
        }

        /* JADX INFO: renamed from: n */
        public final List<InterfaceC16556a<List<C20232n<InterfaceC17610l.a<? extends Object>, InterfaceC15538d<? extends Object>>>>> m82599n() {
            return this.f85765d;
        }

        public a() {
            this.f85762a = new ArrayList();
            this.f85763b = new ArrayList();
            this.f85764c = new ArrayList();
            this.f85765d = new ArrayList();
            this.f85766e = new ArrayList();
        }
    }
}
