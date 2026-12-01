package com.efs.sdk.memleaksdk.monitor.internal;

import ao.C1301a;
import com.baidu.p057b.C3582i;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p508o6.C16666h;
import p687vo.C19606c0;
import p739xn.C20232n;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20803r;
import p765yn.C20804s;
import p765yn.C20807v;
import to.C18912h;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.co */
/* JADX INFO: loaded from: classes3.dex */
public final class C8417co {

    /* JADX INFO: renamed from: a */
    private final Map<String, Map<String, AbstractC8398bw>> f40998a;

    /* JADX INFO: renamed from: b */
    private final Map<String, Map<String, AbstractC8398bw>> f40999b;

    /* JADX INFO: renamed from: c */
    private final Map<String, AbstractC8398bw> f41000c;

    /* JADX INFO: renamed from: d */
    private final Map<String, AbstractC8398bw> f41001d;

    /* JADX INFO: renamed from: e */
    private final int f41002e;

    /* JADX INFO: renamed from: f */
    private Map<Long, Short> f41003f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC8368au f41004g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC8391bp f41005h;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        final long f41006a;

        /* JADX INFO: renamed from: b */
        final long f41007b;

        /* JADX INFO: renamed from: c */
        final String f41008c;

        public a(long j10, long j11, String str) {
            str.getClass();
            this.f41006a = j10;
            this.f41007b = j11;
            this.f41008c = str;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<AbstractC8419cq> f41009a;

        /* JADX INFO: renamed from: b */
        public final C8409cg f41010b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends AbstractC8419cq> list, C8409cg c8409cg) {
            list.getClass();
            this.f41009a = list;
            this.f41010b = c8409cg;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        final Deque<AbstractC8419cq> f41011a;

        /* JADX INFO: renamed from: b */
        final Deque<AbstractC8419cq> f41012b;

        /* JADX INFO: renamed from: c */
        final C8433dd f41013c;

        /* JADX INFO: renamed from: d */
        final C8433dd f41014d;

        /* JADX INFO: renamed from: e */
        final d f41015e;

        /* JADX INFO: renamed from: f */
        boolean f41016f;

        /* JADX INFO: renamed from: g */
        final C8433dd f41017g;

        /* JADX INFO: renamed from: h */
        final int f41018h;

        /* JADX INFO: renamed from: i */
        final boolean f41019i;

        /* JADX INFO: renamed from: j */
        final long f41020j;

        public c(C8433dd c8433dd, int i10, boolean z10, long j10, int i11) {
            c8433dd.getClass();
            this.f41017g = c8433dd;
            this.f41018h = i10;
            this.f41019i = z10;
            this.f41020j = j10;
            this.f41011a = new ArrayDeque();
            this.f41012b = new ArrayDeque();
            this.f41013c = new C8433dd(0, 1);
            this.f41014d = new C8433dd(0, 1);
            this.f41015e = z10 ? new d.a(i11) : new d.b(i11);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m44513a() {
            return (this.f41011a.isEmpty() && this.f41012b.isEmpty()) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC8369av.c f41023a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C8417co f41024b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ c f41025c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Map f41026d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Map f41027e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC8369av.c cVar, C8417co c8417co, c cVar2, Map map, Map map2) {
            super(0);
            this.f41023a = cVar;
            this.f41024b = c8417co;
            this.f41025c = cVar2;
            this.f41026d = map;
            this.f41027e = map2;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String strM44307g;
            C8370aw c8370aw;
            C8367at c8367atM44283b = this.f41023a.m44283b(C15512k0.m79893b(Thread.class), "name");
            if (c8367atM44283b == null || (c8370aw = c8367atM44283b.f40591c) == null || (strM44307g = c8370aw.m44307g()) == null) {
                strM44307g = "";
            }
            this.f41027e.put(this.f41023a, strM44307g);
            return strM44307g;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$f */
    public static final class f<T> implements Comparator<C20232n<? extends AbstractC8369av, ? extends AbstractC8363ap>> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC16567l f41028a;

        public f(InterfaceC16567l interfaceC16567l) {
            this.f41028a = interfaceC16567l;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compare(C20232n<? extends AbstractC8369av, ? extends AbstractC8363ap> c20232n, C20232n<? extends AbstractC8369av, ? extends AbstractC8363ap> c20232n2) {
            AbstractC8369av abstractC8369avM95606a = c20232n.m95606a();
            AbstractC8363ap abstractC8363apM95607b = c20232n.m95607b();
            AbstractC8369av abstractC8369avM95606a2 = c20232n2.m95606a();
            int iCompareTo = c20232n2.m95607b().getClass().getName().compareTo(abstractC8363apM95607b.getClass().getName());
            return iCompareTo != 0 ? iCompareTo : ((String) this.f41028a.invoke(abstractC8369avM95606a)).compareTo((String) this.f41028a.invoke(abstractC8369avM95606a2));
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$g */
    public static final class g extends AbstractC15528u implements InterfaceC16567l<AbstractC8369av, String> {

        /* JADX INFO: renamed from: a */
        public static final g f41029a = new g();

        public g() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(AbstractC8369av abstractC8369av) {
            abstractC8369av.getClass();
            if (abstractC8369av instanceof AbstractC8369av.b) {
                return ((AbstractC8369av.b) abstractC8369av).m44264f();
            }
            if (abstractC8369av instanceof AbstractC8369av.c) {
                return ((AbstractC8369av.c) abstractC8369av).m44286h();
            }
            if (abstractC8369av instanceof AbstractC8369av.d) {
                return ((AbstractC8369av.d) abstractC8369av).m44295f();
            }
            if (abstractC8369av instanceof AbstractC8369av.e) {
                return ((AbstractC8369av.e) abstractC8369av).m44299g();
            }
            C16666h.m83504a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$h */
    public static final class h<T> implements Comparator<T> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return C1301a.m6936a(((a) t10).f41008c, ((a) t11).f41008c);
        }
    }

    public C8417co(InterfaceC8368au interfaceC8368au, InterfaceC8391bp interfaceC8391bp, List<? extends AbstractC8398bw> list) {
        interfaceC8368au.getClass();
        interfaceC8391bp.getClass();
        list.getClass();
        this.f41004g = interfaceC8368au;
        this.f41005h = interfaceC8391bp;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        ArrayList<AbstractC8398bw> arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC8398bw abstractC8398bw = (AbstractC8398bw) obj;
            if ((abstractC8398bw instanceof C8380be) || ((abstractC8398bw instanceof C8389bn) && ((C8389bn) abstractC8398bw).f40820b.invoke(this.f41004g).booleanValue())) {
                arrayList.add(obj);
            }
        }
        for (AbstractC8398bw abstractC8398bw2 : arrayList) {
            AbstractC8399bx abstractC8399bxMo44397a = abstractC8398bw2.mo44397a();
            if (abstractC8399bxMo44397a instanceof AbstractC8399bx.c) {
                linkedHashMap3.put(((AbstractC8399bx.c) abstractC8399bxMo44397a).f40867b, abstractC8398bw2);
            } else if (abstractC8399bxMo44397a instanceof AbstractC8399bx.e) {
                AbstractC8399bx.e eVar = (AbstractC8399bx.e) abstractC8399bxMo44397a;
                Map linkedHashMap5 = (Map) linkedHashMap2.get(eVar.f40871b);
                if (linkedHashMap5 == null) {
                    linkedHashMap5 = new LinkedHashMap();
                    linkedHashMap2.put(eVar.f40871b, linkedHashMap5);
                }
                linkedHashMap5.put(eVar.f40872c, abstractC8398bw2);
            } else if (abstractC8399bxMo44397a instanceof AbstractC8399bx.b) {
                AbstractC8399bx.b bVar = (AbstractC8399bx.b) abstractC8399bxMo44397a;
                Map linkedHashMap6 = (Map) linkedHashMap.get(bVar.f40864b);
                if (linkedHashMap6 == null) {
                    linkedHashMap6 = new LinkedHashMap();
                    linkedHashMap.put(bVar.f40864b, linkedHashMap6);
                }
                linkedHashMap6.put(bVar.f40865c, abstractC8398bw2);
            } else if (abstractC8399bxMo44397a instanceof AbstractC8399bx.d) {
                linkedHashMap4.put(((AbstractC8399bx.d) abstractC8399bxMo44397a).f40869b, abstractC8398bw2);
            }
        }
        this.f40998a = linkedHashMap;
        this.f40999b = linkedHashMap2;
        this.f41000c = linkedHashMap3;
        this.f41001d = linkedHashMap4;
        this.f41002e = 1024;
        this.f41003f = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX INFO: renamed from: a */
    private final void m44508a(c cVar, AbstractC8419cq abstractC8419cq) {
        boolean z10;
        if (abstractC8419cq.mo44519a() == 0) {
            return;
        }
        if (cVar.f41016f || (abstractC8419cq instanceof AbstractC8419cq.b) || ((abstractC8419cq instanceof AbstractC8419cq.c) && (((AbstractC8419cq.c) abstractC8419cq).mo44525b() instanceof AbstractC8363ap.m))) {
            z10 = true;
        } else {
            if (abstractC8419cq instanceof AbstractC8419cq.a.b) {
                AbstractC8419cq.a.b bVar = (AbstractC8419cq.a.b) abstractC8419cq;
                if ((bVar.mo44520b() instanceof AbstractC8419cq.c) && (((AbstractC8419cq.c) bVar.mo44520b()).mo44525b() instanceof AbstractC8363ap.d)) {
                    z10 = true;
                }
            }
            z10 = false;
        }
        boolean zMo44514a = cVar.f41015e.mo44514a(abstractC8419cq.mo44519a(), abstractC8419cq instanceof AbstractC8419cq.c ? 0L : ((AbstractC8419cq.a) abstractC8419cq).mo44520b().mo44519a());
        if (zMo44514a && (z10 || cVar.f41013c.m44609b(abstractC8419cq.mo44519a()) || !cVar.f41014d.m44609b(abstractC8419cq.mo44519a()))) {
            return;
        }
        if (zMo44514a) {
            cVar.f41011a.add(abstractC8419cq);
            cVar.f41013c.m44608a(abstractC8419cq.mo44519a());
            for (AbstractC8419cq abstractC8419cq2 : cVar.f41012b) {
                if (abstractC8419cq2.mo44519a() == abstractC8419cq.mo44519a()) {
                    cVar.f41012b.remove(abstractC8419cq2);
                    cVar.f41014d.m44610c(abstractC8419cq.mo44519a());
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (!cVar.f41017g.m44609b(abstractC8419cq.mo44519a())) {
            AbstractC8369av abstractC8369avMo44248a = this.f41004g.mo44248a(abstractC8419cq.mo44519a());
            if (!(abstractC8369avMo44248a instanceof AbstractC8369av.b)) {
                if (abstractC8369avMo44248a instanceof AbstractC8369av.c) {
                    AbstractC8369av.c cVar2 = (AbstractC8369av.c) abstractC8369avMo44248a;
                    if (cVar2.m44284f() || C15526s.m79938b(cVar2.m44286h(), "java.lang.String") || cVar2.m44287i().m44265g() <= cVar.f41018h) {
                        return;
                    }
                    for (AbstractC8369av.b bVar2 : cVar2.m44287i().m44269k()) {
                        if (bVar2.mo44255a() != cVar.f41020j && bVar2.m44266h()) {
                            if (m44509a(cVar2)) {
                                return;
                            }
                        }
                    }
                    return;
                }
                if (!(abstractC8369avMo44248a instanceof AbstractC8369av.d)) {
                    if (abstractC8369avMo44248a instanceof AbstractC8369av.e) {
                        return;
                    }
                    C16666h.m83504a();
                    return;
                } else if (C8418cp.m44518a((AbstractC8369av.d) abstractC8369avMo44248a)) {
                    return;
                }
            }
        }
        if (z10) {
            cVar.f41012b.add(abstractC8419cq);
            cVar.f41014d.m44608a(abstractC8419cq.mo44519a());
        } else {
            cVar.f41011a.add(abstractC8419cq);
            cVar.f41013c.m44608a(abstractC8419cq.mo44519a());
        }
    }

    /* JADX INFO: renamed from: b */
    private final AbstractC8419cq m44510b(c cVar) {
        if (!cVar.f41016f && !cVar.f41011a.isEmpty()) {
            AbstractC8419cq abstractC8419cqPoll = cVar.f41011a.poll();
            cVar.f41013c.m44610c(abstractC8419cqPoll.mo44519a());
            return abstractC8419cqPoll;
        }
        cVar.f41016f = true;
        AbstractC8419cq abstractC8419cqPoll2 = cVar.f41012b.poll();
        cVar.f41014d.m44610c(abstractC8419cqPoll2.mo44519a());
        return abstractC8419cqPoll2;
    }

    /* JADX INFO: renamed from: c */
    private final void m44511c(c cVar) {
        AbstractC8398bw abstractC8398bw;
        List<C20232n<AbstractC8369av, AbstractC8363ap>> listM44502a = m44502a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<T> it = listM44502a.iterator();
        while (it.hasNext()) {
            C20232n c20232n = (C20232n) it.next();
            AbstractC8369av abstractC8369av = (AbstractC8369av) c20232n.m95606a();
            AbstractC8363ap abstractC8363ap = (AbstractC8363ap) c20232n.m95607b();
            if (abstractC8363ap instanceof AbstractC8363ap.m) {
                Integer numValueOf = Integer.valueOf(((AbstractC8363ap.m) abstractC8363ap).f40554a);
                AbstractC8369av.c cVarM44259e = abstractC8369av.m44259e();
                cVarM44259e.getClass();
                linkedHashMap2.put(numValueOf, C20238t.m95628a(cVarM44259e, abstractC8363ap));
                m44508a(cVar, new AbstractC8419cq.c.b(abstractC8363ap.mo44225a(), abstractC8363ap));
            } else if (abstractC8363ap instanceof AbstractC8363ap.d) {
                C20232n c20232n2 = (C20232n) linkedHashMap2.get(Integer.valueOf(((AbstractC8363ap.d) abstractC8363ap).f40536a));
                if (c20232n2 == null) {
                    m44508a(cVar, new AbstractC8419cq.c.b(abstractC8363ap.mo44225a(), abstractC8363ap));
                } else {
                    AbstractC8369av.c cVar2 = (AbstractC8369av.c) c20232n2.m95606a();
                    AbstractC8363ap.m mVar = (AbstractC8363ap.m) c20232n2.m95607b();
                    String strInvoke = (String) linkedHashMap.get(cVar2);
                    if (strInvoke == null) {
                        strInvoke = new e(cVar2, this, cVar, linkedHashMap2, linkedHashMap).invoke();
                    }
                    AbstractC8398bw abstractC8398bw2 = this.f41000c.get(strInvoke);
                    if (!(abstractC8398bw2 instanceof C8380be)) {
                        AbstractC8419cq.c.b bVar = new AbstractC8419cq.c.b(mVar.mo44225a(), abstractC8363ap);
                        C8386bk.b bVar2 = C8386bk.b.LOCAL;
                        m44508a(cVar, abstractC8398bw2 instanceof C8389bn ? new AbstractC8419cq.a.C21555a(abstractC8363ap.mo44225a(), bVar, bVar2, "", (C8389bn) abstractC8398bw2, 0L, 32) : new AbstractC8419cq.a.b(abstractC8363ap.mo44225a(), bVar, bVar2, "", 0L, 16));
                    }
                }
            } else if (abstractC8363ap instanceof AbstractC8363ap.e) {
                if (abstractC8369av instanceof AbstractC8369av.b) {
                    abstractC8398bw = this.f41001d.get(((AbstractC8369av.b) abstractC8369av).m44264f());
                } else if (abstractC8369av instanceof AbstractC8369av.c) {
                    abstractC8398bw = this.f41001d.get(((AbstractC8369av.c) abstractC8369av).m44286h());
                } else if (abstractC8369av instanceof AbstractC8369av.d) {
                    abstractC8398bw = this.f41001d.get(((AbstractC8369av.d) abstractC8369av).m44295f());
                } else {
                    if (!(abstractC8369av instanceof AbstractC8369av.e)) {
                        C16666h.m83504a();
                        return;
                    }
                    abstractC8398bw = this.f41001d.get(((AbstractC8369av.e) abstractC8369av).m44299g());
                }
                if (!(abstractC8398bw instanceof C8380be)) {
                    if (abstractC8398bw instanceof C8389bn) {
                        m44508a(cVar, new AbstractC8419cq.c.a(abstractC8363ap.mo44225a(), abstractC8363ap, (C8389bn) abstractC8398bw));
                    } else {
                        m44508a(cVar, new AbstractC8419cq.c.b(abstractC8363ap.mo44225a(), abstractC8363ap));
                    }
                }
            } else {
                m44508a(cVar, new AbstractC8419cq.c.b(abstractC8363ap.mo44225a(), abstractC8363ap));
            }
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$d */
    public static abstract class d {

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$d$a */
        public static final class a extends d {

            /* JADX INFO: renamed from: a */
            final C8409cg f41021a;

            public a(int i10) {
                super((byte) 0);
                this.f41021a = new C8409cg(i10);
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.C8417co.d
            /* JADX INFO: renamed from: a */
            public boolean mo44514a(long j10, long j11) {
                return this.f41021a.m44456a(j10, j11);
            }
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.co$d$b */
        public static final class b extends d {

            /* JADX INFO: renamed from: a */
            private final C8433dd f41022a;

            public b(int i10) {
                super((byte) 0);
                this.f41022a = new C8433dd(i10);
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.C8417co.d
            /* JADX INFO: renamed from: a */
            public boolean mo44514a(long j10, long j11) {
                return !this.f41022a.m44608a(j10);
            }
        }

        private d() {
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo44514a(long j10, long j11);

        public /* synthetic */ d(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    private final int m44499a(AbstractC8369av.b bVar, InterfaceC8368au interfaceC8368au) {
        if (bVar != null) {
            int iM44267i = bVar.m44267i();
            int iMo44246a = interfaceC8368au.mo44246a() + EnumC8393br.INT.f40856j;
            if (iM44267i == iMo44246a) {
                return iMo44246a;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private final C8433dd m44501a(Set<Long> set) {
        C8433dd c8433dd = new C8433dd(0, 1);
        c8433dd.m44607a(set.size());
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            c8433dd.m44608a(((Number) it.next()).longValue());
        }
        return c8433dd;
    }

    /* JADX INFO: renamed from: a */
    private final b m44500a(c cVar) {
        m44511c(cVar);
        ArrayList arrayList = new ArrayList();
        while (cVar.m44513a()) {
            AbstractC8419cq abstractC8419cqM44510b = m44510b(cVar);
            if (cVar.f41017g.m44609b(abstractC8419cqM44510b.mo44519a())) {
                arrayList.add(abstractC8419cqM44510b);
                if (arrayList.size() == cVar.f41017g.m44606a()) {
                    if (!cVar.f41019i) {
                        break;
                    }
                    this.f41005h.mo44113a(InterfaceC8391bp.b.FINDING_DOMINATORS);
                }
            }
            AbstractC8369av abstractC8369avMo44248a = this.f41004g.mo44248a(abstractC8419cqM44510b.mo44519a());
            if (abstractC8369avMo44248a instanceof AbstractC8369av.b) {
                m44505a(cVar, (AbstractC8369av.b) abstractC8369avMo44248a, abstractC8419cqM44510b);
            } else if (abstractC8369avMo44248a instanceof AbstractC8369av.c) {
                m44506a(cVar, (AbstractC8369av.c) abstractC8369avMo44248a, abstractC8419cqM44510b);
            } else if (abstractC8369avMo44248a instanceof AbstractC8369av.d) {
                m44507a(cVar, (AbstractC8369av.d) abstractC8369avMo44248a, abstractC8419cqM44510b);
            }
        }
        d dVar = cVar.f41015e;
        return new b(arrayList, dVar instanceof d.a ? ((d.a) dVar).f41021a : null);
    }

    /* JADX INFO: renamed from: a */
    private final List<C20232n<AbstractC8369av, AbstractC8363ap>> m44502a() {
        g gVar = g.f41029a;
        List<AbstractC8363ap> listMo44253d = this.f41004g.mo44253d();
        ArrayList<AbstractC8363ap> arrayList = new ArrayList();
        for (Object obj : listMo44253d) {
            if (this.f41004g.mo44252c(((AbstractC8363ap) obj).mo44225a())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C20804s.m97735v(arrayList, 10));
        for (AbstractC8363ap abstractC8363ap : arrayList) {
            arrayList2.add(C20238t.m95628a(this.f41004g.mo44248a(abstractC8363ap.mo44225a()), abstractC8363ap));
        }
        return C20771a0.m97555u0(arrayList2, new f(gVar));
    }

    /* JADX INFO: renamed from: a */
    private final void m44505a(c cVar, AbstractC8369av.b bVar, AbstractC8419cq abstractC8419cq) {
        AbstractC8419cq c21555a;
        Map<String, AbstractC8398bw> mapM97642h = this.f40999b.get(bVar.m44264f());
        if (mapM97642h == null) {
            mapM97642h = C20795m0.m97642h();
        }
        for (C8367at c8367at : bVar.m44274p()) {
            if (c8367at.f40591c.m44305e()) {
                String str = c8367at.f40590b;
                if (!C15526s.m79938b(str, "$staticOverhead") && !C15526s.m79938b(str, "$classOverhead")) {
                    AbstractC8404cb abstractC8404cb = c8367at.f40591c.f40621a;
                    if (abstractC8404cb != null) {
                        long j10 = ((AbstractC8404cb.i) abstractC8404cb).f40892b;
                        AbstractC8398bw abstractC8398bw = mapM97642h.get(str);
                        if (abstractC8398bw == null) {
                            c21555a = new AbstractC8419cq.a.b(j10, abstractC8419cq, C8386bk.b.STATIC_FIELD, str, 0L, 16);
                        } else if (abstractC8398bw instanceof C8389bn) {
                            c21555a = new AbstractC8419cq.a.C21555a(j10, abstractC8419cq, C8386bk.b.STATIC_FIELD, str, (C8389bn) abstractC8398bw, 0L, 32);
                        } else {
                            if (!(abstractC8398bw instanceof C8380be)) {
                                C16666h.m83504a();
                                return;
                            }
                            c21555a = null;
                        }
                        if (c21555a != null) {
                            m44508a(cVar, c21555a);
                        }
                    } else {
                        C3582i.m15514a("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.ValueHolder.ReferenceHolder");
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m44506a(c cVar, AbstractC8369av.c cVar2, AbstractC8419cq abstractC8419cq) {
        AbstractC8419cq c21555a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<AbstractC8369av.b> it = cVar2.m44287i().m44269k().iterator();
        while (it.hasNext()) {
            Map<String, AbstractC8398bw> map = this.f40998a.get(it.next().m44264f());
            if (map != null) {
                for (Map.Entry<String, AbstractC8398bw> entry : map.entrySet()) {
                    String key = entry.getKey();
                    AbstractC8398bw value = entry.getValue();
                    if (!linkedHashMap.containsKey(key)) {
                        linkedHashMap.put(key, value);
                    }
                }
            }
        }
        List<a> listM44504a = m44504a(cVar2, m44503a(cVar2.m44287i(), cVar.f41020j));
        if (listM44504a.size() > 1) {
            C20807v.m97739z(listM44504a, new h());
        }
        for (a aVar : listM44504a) {
            AbstractC8398bw abstractC8398bw = (AbstractC8398bw) linkedHashMap.get(aVar.f41008c);
            if (abstractC8398bw == null) {
                c21555a = new AbstractC8419cq.a.b(aVar.f41007b, abstractC8419cq, C8386bk.b.INSTANCE_FIELD, aVar.f41008c, aVar.f41006a);
            } else if (abstractC8398bw instanceof C8389bn) {
                c21555a = new AbstractC8419cq.a.C21555a(aVar.f41007b, abstractC8419cq, C8386bk.b.INSTANCE_FIELD, aVar.f41008c, (C8389bn) abstractC8398bw, aVar.f41006a);
            } else {
                if (!(abstractC8398bw instanceof C8380be)) {
                    C16666h.m83504a();
                    return;
                }
                c21555a = null;
            }
            if (c21555a != null) {
                m44508a(cVar, c21555a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final List<a> m44504a(AbstractC8369av.c cVar, List<AbstractC8369av.b> list) {
        InterfaceC8368au interfaceC8368auM44285g = cVar.m44285g();
        ArrayList arrayList = new ArrayList();
        C8410ch c8410ch = null;
        int iM44498a = 0;
        for (AbstractC8369av.b bVar : list) {
            for (AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a c21551a : bVar.m44273o()) {
                if (c21551a.f40663b != 2) {
                    iM44498a += m44498a(interfaceC8368auM44285g, c21551a);
                } else {
                    if (c8410ch == null) {
                        c8410ch = new C8410ch(cVar.mo44256b(), interfaceC8368auM44285g.mo44246a());
                    }
                    c8410ch.m44462a(iM44498a);
                    long jM44461a = c8410ch.m44461a();
                    if (jM44461a != 0) {
                        arrayList.add(new a(bVar.mo44255a(), jM44461a, bVar.m44262a(c21551a)));
                    }
                    iM44498a = 0;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private final List<AbstractC8369av.b> m44503a(AbstractC8369av.b bVar, long j10) {
        ArrayList arrayList = new ArrayList();
        while (bVar != null && bVar.mo44255a() != j10) {
            arrayList.add(bVar);
            bVar = bVar.m44268j();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private final void m44507a(c cVar, AbstractC8369av.d dVar, AbstractC8419cq abstractC8419cq) {
        long[] jArr = dVar.mo44256b().f40671a;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (long j10 : jArr) {
            if (j10 != 0 && this.f41004g.mo44252c(j10)) {
                arrayList.add(Long.valueOf(j10));
            }
        }
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            m44508a(cVar, new AbstractC8419cq.a.b(((Number) obj).longValue(), abstractC8419cq, C8386bk.b.ARRAY_ENTRY, String.valueOf(i10), 0L, 16));
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: a */
    private final boolean m44509a(AbstractC8369av.c cVar) {
        if (!C19606c0.m93828U(cVar.m44286h(), "java.util", false, 2, null) && !C19606c0.m93828U(cVar.m44286h(), "android.util", false, 2, null) && !C19606c0.m93828U(cVar.m44286h(), "java.lang.String", false, 2, null)) {
            Short sh2 = this.f41003f.get(Long.valueOf(cVar.m44288j()));
            if (sh2 == null) {
                sh2 = (short) 0;
            }
            if (sh2.shortValue() < this.f41002e) {
                this.f41003f.put(Long.valueOf(cVar.m44288j()), Short.valueOf((short) (sh2.shortValue() + 1)));
            }
            if (sh2.shortValue() >= this.f41002e) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final b m44512a(Set<Long> set, boolean z10) {
        set.getClass();
        this.f41005h.mo44113a(InterfaceC8391bp.b.FINDING_PATHS_TO_RETAINED_OBJECTS);
        AbstractC8369av.b bVarMo44247a = this.f41004g.mo44247a("java.lang.Object");
        return m44500a(new c(m44501a(set), m44499a(bVarMo44247a, this.f41004g), z10, bVarMo44247a != null ? bVarMo44247a.mo44255a() : -1L, C18912h.m91892d(this.f41004g.mo44251c() / 2, 4)));
    }

    /* JADX INFO: renamed from: a */
    private final int m44498a(InterfaceC8368au interfaceC8368au, AbstractC8376ba.a.AbstractC21549a.C21550a.C21551a c21551a) {
        int i10 = c21551a.f40663b;
        if (i10 == 2) {
            return interfaceC8368au.mo44246a();
        }
        if (i10 == EnumC8393br.BOOLEAN.f40855i) {
            return 1;
        }
        if (i10 == EnumC8393br.CHAR.f40855i) {
            return 2;
        }
        if (i10 == EnumC8393br.FLOAT.f40855i) {
            return 4;
        }
        if (i10 == EnumC8393br.DOUBLE.f40855i) {
            return 8;
        }
        if (i10 == EnumC8393br.BYTE.f40855i) {
            return 1;
        }
        if (i10 == EnumC8393br.SHORT.f40855i) {
            return 2;
        }
        if (i10 == EnumC8393br.INT.f40855i) {
            return 4;
        }
        if (i10 == EnumC8393br.LONG.f40855i) {
            return 8;
        }
        C8375b0.m44340a("Unknown type ", c21551a.f40663b);
        return 0;
    }
}
