package com.efs.sdk.memleaksdk.monitor.internal;

import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15506h0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p508o6.C16666h;
import p614rp.C18248r0;
import p666uo.C19134r;
import p739xn.C20232n;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20801p0;
import p765yn.C20802q;
import p765yn.C20803r;
import p765yn.C20804s;
import p765yn.C20808w;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar */
/* JADX INFO: loaded from: classes3.dex */
public final class C8365ar {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8391bp f40561a;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        final InterfaceC8368au f40562a;

        /* JADX INFO: renamed from: b */
        final List<AbstractC8398bw> f40563b;

        /* JADX INFO: renamed from: c */
        final boolean f40564c;

        /* JADX INFO: renamed from: d */
        final List<Object> f40565d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC8368au interfaceC8368au, List<? extends AbstractC8398bw> list, boolean z10, List<? extends Object> list2) {
            interfaceC8368au.getClass();
            list.getClass();
            list2.getClass();
            this.f40562a = interfaceC8368au;
            this.f40563b = list;
            this.f40564c = z10;
            this.f40565d = list2;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        final AbstractC8369av f40566a;

        /* JADX INFO: renamed from: b */
        final C8384bi.b f40567b;

        /* JADX INFO: renamed from: c */
        final String f40568c;

        /* JADX INFO: renamed from: d */
        final Set<String> f40569d;

        public b(AbstractC8369av abstractC8369av, C8384bi.b bVar, String str, Set<String> set) {
            abstractC8369av.getClass();
            bVar.getClass();
            str.getClass();
            set.getClass();
            this.f40566a = abstractC8369av;
            this.f40567b = bVar;
            this.f40568c = str;
            this.f40569d = set;
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final List<C8359al> f40570a;

        /* JADX INFO: renamed from: b */
        private final List<C8388bm> f40571b;

        /* JADX INFO: renamed from: c */
        private final List<C8384bi> f40572c;

        public c(List<C8359al> list, List<C8388bm> list2, List<C8384bi> list3) {
            list.getClass();
            list2.getClass();
            list3.getClass();
            this.f40570a = list;
            this.f40571b = list2;
            this.f40572c = list3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C15526s.m79938b(this.f40570a, cVar.f40570a) && C15526s.m79938b(this.f40571b, cVar.f40571b) && C15526s.m79938b(this.f40572c, cVar.f40572c);
        }

        public int hashCode() {
            List<C8359al> list = this.f40570a;
            int iHashCode = (list != null ? list.hashCode() : 0) * 31;
            List<C8388bm> list2 = this.f40571b;
            int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
            List<C8384bi> list3 = this.f40572c;
            return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
        }

        public String toString() {
            return "LeaksAndUnreachableObjects(applicationLeaks=" + this.f40570a + ", libraryLeaks=" + this.f40571b + ", unreachableObjects=" + this.f40572c + ")";
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        final AbstractC8419cq.c f40573a;

        /* JADX INFO: renamed from: b */
        final List<AbstractC8419cq.a> f40574b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC8419cq.c cVar, List<? extends AbstractC8419cq.a> list) {
            cVar.getClass();
            list.getClass();
            this.f40573a = cVar;
            this.f40574b = list;
        }

        /* JADX INFO: renamed from: a */
        public final List<AbstractC8419cq> m44240a() {
            return C20771a0.m97548n0(C20802q.m97718e(this.f40573a), this.f40574b);
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$f */
    public static final class f extends AbstractC15528u implements InterfaceC16567l<Integer, Integer> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C15506h0 f40579a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C15506h0 c15506h0) {
            super(1);
            this.f40579a = c15506h0;
        }

        /* JADX INFO: renamed from: a */
        public final Integer m44242a(int i10) {
            if (i10 < this.f40579a.f83332a) {
                return Integer.valueOf(i10 + 1);
            }
            return null;
        }

        @Override // no.InterfaceC16567l
        public /* synthetic */ Integer invoke(Integer num) {
            return m44242a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$g */
    public static final class g extends AbstractC15528u implements InterfaceC16567l<Integer, Integer> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C15506h0 f40580a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C15506h0 c15506h0) {
            super(1);
            this.f40580a = c15506h0;
        }

        /* JADX INFO: renamed from: a */
        public final Integer m44243a(int i10) {
            if (i10 > this.f40580a.f83332a) {
                return Integer.valueOf(i10 - 1);
            }
            return null;
        }

        @Override // no.InterfaceC16567l
        public /* synthetic */ Integer invoke(Integer num) {
            return m44243a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$h */
    public static final class h extends AbstractC15528u implements InterfaceC16567l<Long, Integer> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f40581a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C8420cr f40582b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Map map, C8420cr c8420cr) {
            super(1);
            this.f40581a = map;
            this.f40582b = c8420cr;
        }

        /* JADX INFO: renamed from: a */
        public final int m44244a(long j10) {
            Integer num = (Integer) this.f40581a.get(Long.valueOf(j10));
            return (num != null ? num.intValue() : 0) + this.f40582b.m44526a(j10);
        }

        @Override // no.InterfaceC16567l
        public /* synthetic */ Integer invoke(Long l10) {
            return Integer.valueOf(m44244a(l10.longValue()));
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a<e.b> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f40583a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ e.b f40584b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(long j10, e.b bVar) {
            super(0);
            this.f40583a = j10;
            this.f40584b = bVar;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e.b invoke() {
            e.b bVar = new e.b(this.f40583a);
            this.f40584b.f40577a.put(Long.valueOf(this.f40583a), bVar);
            return bVar;
        }
    }

    public C8365ar(InterfaceC8391bp interfaceC8391bp) {
        interfaceC8391bp.getClass();
        this.f40561a = interfaceC8391bp;
    }

    /* JADX INFO: renamed from: a */
    private final C20232n<List<C8359al>, List<C8388bm>> m44234a(a aVar, List<d> list, List<? extends List<b>> list2, Map<Long, C20232n<Integer, Integer>> map) {
        Object next;
        AbstractC8419cq.b bVar;
        this.f40561a.mo44113a(InterfaceC8391bp.b.BUILDING_LEAK_TRACES);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            d dVar = (d) obj;
            List<C8384bi> listM44232a = m44232a(list2.get(i10), map);
            C8382bg c8382bg = new C8382bg(C8382bg.b.f40779k.m44406a(dVar.f40573a.mo44525b()), m44230a(aVar, dVar.f40574b, listM44232a), (C8384bi) C20771a0.m97544j0(listM44232a));
            Object obj2 = dVar.f40573a;
            if (obj2 instanceof AbstractC8419cq.b) {
                bVar = (AbstractC8419cq.b) obj2;
            } else {
                Iterator<T> it = dVar.f40574b.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((AbstractC8419cq.a) next) instanceof AbstractC8419cq.b));
                bVar = (AbstractC8419cq.b) next;
            }
            if (bVar != null) {
                C8389bn c8389bnMo44524f = bVar.mo44524f();
                String strM44533a = C8422ct.m44533a(c8389bnMo44524f.mo44397a().toString());
                Object objM95628a = linkedHashMap2.get(strM44533a);
                if (objM95628a == null) {
                    objM95628a = C20238t.m95628a(c8389bnMo44524f, new ArrayList());
                    linkedHashMap2.put(strM44533a, objM95628a);
                }
                ((List) ((C20232n) objM95628a).m95609d()).add(c8382bg);
            } else {
                String strM44403c = c8382bg.m44403c();
                Object arrayList = linkedHashMap.get(strM44403c);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(strM44403c, arrayList);
                }
                ((List) arrayList).add(c8382bg);
            }
            i10 = i11;
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C8359al((List) ((Map.Entry) it2.next()).getValue()));
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap2.size());
        Iterator it3 = linkedHashMap2.entrySet().iterator();
        while (it3.hasNext()) {
            C20232n c20232n = (C20232n) ((Map.Entry) it3.next()).getValue();
            C8389bn c8389bn = (C8389bn) c20232n.m95606a();
            arrayList3.add(new C8388bm((List) c20232n.m95607b(), c8389bn.mo44397a(), c8389bn.f40819a));
        }
        return C20238t.m95628a(arrayList2, arrayList3);
    }

    /* JADX INFO: renamed from: b */
    private final List<b> m44238b(List<C8390bo> list) {
        int i10;
        Number number;
        C8384bi.b bVar;
        C8384bi.b bVar2;
        C20232n c20232nM95628a;
        Number number2;
        C8384bi.b bVar3;
        C8384bi.b bVar4;
        C20232n c20232nM95628a2;
        int size = list.size();
        int i11 = size - 1;
        C15506h0 c15506h0 = new C15506h0();
        c15506h0.f83332a = -1;
        C15506h0 c15506h1 = new C15506h0();
        c15506h1.f83332a = i11;
        ArrayList arrayList = new ArrayList();
        List<C8390bo> list2 = list;
        Iterator<T> it = list2.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            C20232n<C8384bi.b, String> c20232nM44235a = m44235a((C8390bo) it.next(), i12 == i11);
            if (i12 == i11) {
                int i13 = C8366as.f40586b[c20232nM44235a.m95608c().ordinal()];
                if (i13 != 1) {
                    if (i13 == 2) {
                        c20232nM44235a = C20238t.m95628a(C8384bi.b.LEAKING, "This is the leaking object");
                    } else {
                        if (i13 != 3) {
                            C16666h.m83504a();
                            return null;
                        }
                        c20232nM44235a = C20238t.m95628a(C8384bi.b.LEAKING, "This is the leaking object. Conflicts with " + c20232nM44235a.m95609d());
                    }
                }
            }
            arrayList.add(c20232nM44235a);
            C8384bi.b bVarM95606a = c20232nM44235a.m95606a();
            if (bVarM95606a == C8384bi.b.NOT_LEAKING) {
                c15506h0.f83332a = i12;
                c15506h1.f83332a = i11;
            } else if (bVarM95606a == C8384bi.b.LEAKING && c15506h1.f83332a == i11) {
                c15506h1.f83332a = i12;
            }
            i12++;
        }
        ArrayList arrayList2 = new ArrayList(C20804s.m97735v(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(C8422ct.m44534a(m44227a(((C8390bo) it2.next()).f40825d), '.'));
        }
        int i14 = c15506h0.f83332a;
        int i15 = 0;
        while (i15 < i14) {
            C20232n c20232n = (C20232n) arrayList.get(i15);
            C8384bi.b bVar5 = (C8384bi.b) c20232n.m95606a();
            String str = (String) c20232n.m95607b();
            int i16 = i15 + 1;
            Iterator it3 = C19134r.m92588n(Integer.valueOf(i16), new f(c15506h0)).iterator();
            do {
                if (!it3.hasNext()) {
                    throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                }
                number2 = (Number) it3.next();
                bVar3 = (C8384bi.b) ((C20232n) arrayList.get(number2.intValue())).m95608c();
                bVar4 = C8384bi.b.NOT_LEAKING;
            } while (bVar3 != bVar4);
            String str2 = (String) arrayList2.get(number2.intValue());
            int i17 = C8366as.f40587c[bVar5.ordinal()];
            if (i17 == 1) {
                c20232nM95628a2 = C20238t.m95628a(bVar4, str2 + "↓ is not leaking");
            } else if (i17 == 2) {
                c20232nM95628a2 = C20238t.m95628a(bVar4, str2 + "↓ is not leaking and " + str);
            } else {
                if (i17 != 3) {
                    C16666h.m83504a();
                    return null;
                }
                c20232nM95628a2 = C20238t.m95628a(bVar4, str2 + "↓ is not leaking. Conflicts with " + str);
            }
            arrayList.set(i15, c20232nM95628a2);
            i15 = i16;
        }
        int i18 = c15506h1.f83332a;
        int i19 = size - 2;
        if (i18 < i19 && i19 >= (i10 = i18 + 1)) {
            while (true) {
                C20232n c20232n2 = (C20232n) arrayList.get(i19);
                C8384bi.b bVar6 = (C8384bi.b) c20232n2.m95606a();
                String str3 = (String) c20232n2.m95607b();
                Iterator it4 = C19134r.m92588n(Integer.valueOf(i19 - 1), new g(c15506h1)).iterator();
                do {
                    if (!it4.hasNext()) {
                        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                    }
                    number = (Number) it4.next();
                    bVar = (C8384bi.b) ((C20232n) arrayList.get(number.intValue())).m95608c();
                    bVar2 = C8384bi.b.LEAKING;
                } while (bVar != bVar2);
                String str4 = (String) arrayList2.get(number.intValue());
                int i20 = C8366as.f40588d[bVar6.ordinal()];
                if (i20 == 1) {
                    c20232nM95628a = C20238t.m95628a(bVar2, str4 + "↑ is leaking");
                } else {
                    if (i20 != 2) {
                        if (i20 != 3) {
                            C16666h.m83504a();
                            return null;
                        }
                        C18248r0.m88772a("Should never happen");
                        return null;
                    }
                    c20232nM95628a = C20238t.m95628a(bVar2, str4 + "↑ is leaking and " + str3);
                }
                arrayList.set(i19, c20232nM95628a);
                if (i19 == i10) {
                    break;
                }
                i19--;
            }
        }
        ArrayList arrayList3 = new ArrayList(C20804s.m97735v(list2, 10));
        int i21 = 0;
        for (Object obj : list2) {
            int i22 = i21 + 1;
            if (i21 < 0) {
                C20803r.m97734u();
            }
            C8390bo c8390bo = (C8390bo) obj;
            C20232n c20232n3 = (C20232n) arrayList.get(i21);
            arrayList3.add(new b(c8390bo.f40825d, (C8384bi.b) c20232n3.m95606a(), (String) c20232n3.m95607b(), c8390bo.f40822a));
            i21 = i22;
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$e */
    public static abstract class e {

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$e$a */
        public static final class a extends e {

            /* JADX INFO: renamed from: a */
            final AbstractC8419cq f40575a;

            /* JADX INFO: renamed from: b */
            private final long f40576b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, AbstractC8419cq abstractC8419cq) {
                super((byte) 0);
                abstractC8419cq.getClass();
                this.f40576b = j10;
                this.f40575a = abstractC8419cq;
            }
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ar$e$b */
        public static final class b extends e {

            /* JADX INFO: renamed from: a */
            final Map<Long, e> f40577a;

            /* JADX INFO: renamed from: b */
            private final long f40578b;

            public b(long j10) {
                super((byte) 0);
                this.f40578b = j10;
                this.f40577a = new LinkedHashMap();
            }

            /* JADX INFO: renamed from: a */
            public long m44241a() {
                return this.f40578b;
            }

            public String toString() {
                return "ParentNode(objectId=" + m44241a() + ", children=" + this.f40577a + ')';
            }
        }

        private e() {
        }

        public /* synthetic */ e(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    private final List<d> m44231a(List<? extends AbstractC8419cq> list) {
        e.b bVar = new e.b(0L);
        for (AbstractC8419cq abstractC8419cq : list) {
            ArrayList arrayList = new ArrayList();
            AbstractC8419cq abstractC8419cqMo44520b = abstractC8419cq;
            while (abstractC8419cqMo44520b instanceof AbstractC8419cq.a) {
                arrayList.add(0, Long.valueOf(abstractC8419cqMo44520b.mo44519a()));
                abstractC8419cqMo44520b = ((AbstractC8419cq.a) abstractC8419cqMo44520b).mo44520b();
            }
            arrayList.add(0, Long.valueOf(abstractC8419cqMo44520b.mo44519a()));
            m44237a(abstractC8419cq, arrayList, 0, bVar);
        }
        ArrayList<AbstractC8419cq> arrayList2 = new ArrayList();
        m44236a(bVar, arrayList2);
        if (arrayList2.size() != list.size()) {
            C8400by.a aVar = C8400by.f40873a;
            if (C8400by.f40873a != null) {
                list.size();
                arrayList2.size();
            }
        } else {
            C8400by.a aVar2 = C8400by.f40873a;
            if (C8400by.f40873a != null) {
                arrayList2.size();
            }
        }
        ArrayList arrayList3 = new ArrayList(C20804s.m97735v(arrayList2, 10));
        for (AbstractC8419cq abstractC8419cqMo44520b2 : arrayList2) {
            ArrayList arrayList4 = new ArrayList();
            while (abstractC8419cqMo44520b2 instanceof AbstractC8419cq.a) {
                arrayList4.add(0, abstractC8419cqMo44520b2);
                abstractC8419cqMo44520b2 = ((AbstractC8419cq.a) abstractC8419cqMo44520b2).mo44520b();
            }
            if (abstractC8419cqMo44520b2 != null) {
                arrayList3.add(new d((AbstractC8419cq.c) abstractC8419cqMo44520b2, arrayList4));
            } else {
                C3582i.m15514a("null cannot be cast to non-null type com.efs.sdk.memleaksdk.monitor.shark.internal.ReferencePathNode.RootNode");
                return null;
            }
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: a */
    private final void m44237a(AbstractC8419cq abstractC8419cq, List<Long> list, int i10, e.b bVar) {
        while (true) {
            long jLongValue = list.get(i10).longValue();
            if (i10 == C20803r.m97727n(list)) {
                bVar.f40577a.put(Long.valueOf(jLongValue), new e.a(jLongValue, abstractC8419cq));
                return;
            }
            e.b bVarInvoke = bVar.f40577a.get(Long.valueOf(jLongValue));
            if (bVarInvoke == null) {
                bVarInvoke = new i(jLongValue, bVar).invoke();
            }
            if (!(bVarInvoke instanceof e.b)) {
                return;
            }
            i10++;
            bVar = (e.b) bVarInvoke;
        }
    }

    /* JADX INFO: renamed from: a */
    public final c m44239a(a aVar, Set<Long> set) {
        aVar.getClass();
        set.getClass();
        C8417co.b bVarM44512a = new C8417co(aVar.f40562a, this.f40561a, aVar.f40563b).m44512a(set, aVar.f40564c);
        List<C8384bi> listM44228a = m44228a(aVar, bVarM44512a, set);
        List<d> listM44231a = m44231a(bVarM44512a.f41009a);
        List<List<b>> listM44229a = m44229a(aVar, listM44231a);
        C8409cg c8409cg = bVarM44512a.f41010b;
        C20232n<List<C8359al>, List<C8388bm>> c20232nM44234a = m44234a(aVar, listM44231a, listM44229a, c8409cg != null ? m44233a(aVar, listM44229a, c8409cg) : null);
        return new c(c20232nM44234a.m95606a(), c20232nM44234a.m95607b(), listM44228a);
    }

    /* JADX INFO: renamed from: a */
    private final List<List<b>> m44229a(a aVar, List<d> list) {
        this.f40561a.mo44113a(InterfaceC8391bp.b.INSPECTING_OBJECTS);
        List<d> list2 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List<AbstractC8419cq> listM44240a = ((d) it.next()).m44240a();
            List<AbstractC8419cq> list3 = listM44240a;
            ArrayList arrayList2 = new ArrayList(C20804s.m97735v(list3, 10));
            int i10 = 0;
            for (Object obj : list3) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C20803r.m97734u();
                }
                C8390bo c8390bo = new C8390bo(aVar.f40562a.mo44248a(((AbstractC8419cq) obj).mo44519a()));
                Object obj2 = i11 < listM44240a.size() ? (AbstractC8419cq) listM44240a.get(i11) : null;
                if (obj2 instanceof AbstractC8419cq.b) {
                    c8390bo.f40822a.add("Library leak match: " + ((AbstractC8419cq.b) obj2).mo44524f().mo44397a());
                }
                arrayList2.add(c8390bo);
                i10 = i11;
            }
            arrayList.add(arrayList2);
        }
        Iterator<T> it2 = aVar.f40565d.iterator();
        while (it2.hasNext()) {
            it2.next();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Iterator it4 = ((List) it3.next()).iterator();
                while (it4.hasNext()) {
                    it4.next();
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(C20804s.m97735v(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList3.add(m44238b((List) it5.next()));
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: a */
    private final Map<Long, C20232n<Integer, Integer>> m44233a(a aVar, List<? extends List<b>> list, C8409cg c8409cg) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                C8384bi.b bVar = ((b) obj).f40567b;
                if (bVar == C8384bi.b.UNKNOWN || bVar == C8384bi.b.LEAKING) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(C20804s.m97735v(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Long.valueOf(((b) it2.next()).f40566a.mo44255a()));
            }
            C20808w.m97740A(arrayList, arrayList3);
        }
        Set<Long> setM97519H0 = C20771a0.m97519H0(arrayList);
        this.f40561a.mo44113a(InterfaceC8391bp.b.COMPUTING_NATIVE_RETAINED_SIZE);
        Map<Long, Integer> mapM44432a = new C8405cc(aVar.f40562a).m44432a();
        this.f40561a.mo44113a(InterfaceC8391bp.b.COMPUTING_RETAINED_SIZE);
        return c8409cg.m44455a(setM97519H0, new h(mapM44432a, new C8420cr(aVar.f40562a)));
    }

    /* JADX INFO: renamed from: a */
    private final List<C8384bi> m44232a(List<b> list, Map<Long, C20232n<Integer, Integer>> map) {
        C8384bi.c cVar;
        C20232n<Integer, Integer> c20232n;
        Integer num;
        List<b> list2 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
        for (b bVar : list2) {
            AbstractC8369av abstractC8369av = bVar.f40566a;
            String strM44227a = m44227a(abstractC8369av);
            if (abstractC8369av instanceof AbstractC8369av.b) {
                cVar = C8384bi.c.CLASS;
            } else if (!(abstractC8369av instanceof AbstractC8369av.d) && !(abstractC8369av instanceof AbstractC8369av.e)) {
                cVar = C8384bi.c.INSTANCE;
            } else {
                cVar = C8384bi.c.ARRAY;
            }
            C8384bi.c cVar2 = cVar;
            if (map != null) {
                c20232n = map.get(Long.valueOf(bVar.f40566a.mo44255a()));
                num = null;
            } else {
                c20232n = null;
                num = null;
            }
            long jMo44255a = abstractC8369av.mo44255a();
            C20232n<Integer, Integer> c20232n2 = c20232n;
            Integer num2 = num;
            arrayList.add(new C8384bi(jMo44255a, cVar2, strM44227a, bVar.f40569d, bVar.f40567b, bVar.f40568c, c20232n2 != null ? c20232n2.m95608c() : num2, c20232n2 != null ? c20232n2.m95609d() : num2));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private final List<C8386bk> m44230a(a aVar, List<? extends AbstractC8419cq.a> list, List<C8384bi> list2) {
        String strM44264f;
        List<? extends AbstractC8419cq.a> list3 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list3, 10));
        int i10 = 0;
        for (Object obj : list3) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            AbstractC8419cq.a aVar2 = (AbstractC8419cq.a) obj;
            C8384bi c8384bi = list2.get(i10);
            C8386bk.b bVarMo44521c = aVar2.mo44521c();
            if (aVar2.mo44523e() != 0) {
                AbstractC8369av.b bVarM44258d = aVar.f40562a.mo44248a(aVar2.mo44523e()).m44258d();
                bVarM44258d.getClass();
                strM44264f = bVarM44258d.m44264f();
            } else {
                strM44264f = list2.get(i10).f40787b;
            }
            arrayList.add(new C8386bk(c8384bi, bVarMo44521c, strM44264f, aVar2.mo44522d()));
            i10 = i11;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private final C20232n<C8384bi.b, String> m44235a(C8390bo c8390bo, boolean z10) {
        String strM97542h0;
        C8384bi.b bVar = C8384bi.b.UNKNOWN;
        if (!c8390bo.f40824c.isEmpty()) {
            bVar = C8384bi.b.NOT_LEAKING;
            strM97542h0 = C20771a0.m97542h0(c8390bo.f40824c, " and ", null, null, 0, null, null, 62, null);
        } else {
            strM97542h0 = "";
        }
        Set<String> set = c8390bo.f40823b;
        if (!set.isEmpty()) {
            String strM97542h1 = C20771a0.m97542h0(set, " and ", null, null, 0, null, null, 62, null);
            if (bVar != C8384bi.b.NOT_LEAKING) {
                bVar = C8384bi.b.LEAKING;
                strM97542h0 = strM97542h1;
            } else if (z10) {
                bVar = C8384bi.b.LEAKING;
                strM97542h0 = strM97542h1 + ". Conflicts with " + strM97542h0;
            } else {
                strM97542h0 = strM97542h0 + ". Conflicts with " + strM97542h1;
            }
        }
        return C20238t.m95628a(bVar, strM97542h0);
    }

    /* JADX INFO: renamed from: a */
    private final String m44227a(AbstractC8369av abstractC8369av) {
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

    /* JADX INFO: renamed from: a */
    private final List<C8384bi> m44228a(a aVar, C8417co.b bVar, Set<Long> set) {
        List<AbstractC8419cq> list = bVar.f41009a;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((AbstractC8419cq) it.next()).mo44519a()));
        }
        Set setM97712g = C20801p0.m97712g(set, C20771a0.m97519H0(arrayList));
        ArrayList<C8390bo> arrayList2 = new ArrayList(C20804s.m97735v(setM97712g, 10));
        Iterator it2 = setM97712g.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C8390bo(aVar.f40562a.mo44248a(((Number) it2.next()).longValue())));
        }
        Iterator<T> it3 = aVar.f40565d.iterator();
        while (it3.hasNext()) {
            it3.next();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                it4.next();
            }
        }
        ArrayList arrayList3 = new ArrayList(C20804s.m97735v(arrayList2, 10));
        for (C8390bo c8390bo : arrayList2) {
            C20232n<C8384bi.b, String> c20232nM44235a = m44235a(c8390bo, true);
            C8384bi.b bVarM95606a = c20232nM44235a.m95606a();
            String strM95607b = c20232nM44235a.m95607b();
            int i10 = C8366as.f40585a[bVarM95606a.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    strM95607b = "This is a leaking object";
                } else {
                    if (i10 != 3) {
                        C16666h.m83504a();
                        return null;
                    }
                    strM95607b = "This is a leaking object. Conflicts with " + strM95607b;
                }
            }
            arrayList3.add(new b(c8390bo.f40825d, C8384bi.b.LEAKING, strM95607b, c8390bo.f40822a));
        }
        return m44232a(arrayList3, (Map<Long, C20232n<Integer, Integer>>) null);
    }

    /* JADX INFO: renamed from: a */
    private final void m44236a(e.b bVar, List<AbstractC8419cq> list) {
        for (e eVar : bVar.f40577a.values()) {
            if (eVar instanceof e.b) {
                m44236a((e.b) eVar, list);
            } else if (eVar instanceof e.a) {
                list.add(((e.a) eVar).f40575a);
            }
        }
    }
}
