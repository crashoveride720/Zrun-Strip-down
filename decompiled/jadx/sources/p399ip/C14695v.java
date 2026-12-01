package p399ip;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jp.C15114a;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.C15548n;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15539e;
import kotlin.reflect.InterfaceC15546l;
import mp.C16254b1;
import mp.C16255b2;
import mp.C16260c2;
import mp.C16264d1;
import mp.C16272f;
import mp.C16318o0;
import mp.C16325p2;
import mp.C16328q0;
import no.InterfaceC16556a;
import p563pp.AbstractC17522c;
import p687vo.C19620j0;
import p739xn.C20232n;
import p739xn.C20233o;
import p739xn.C20237s;
import p765yn.C20804s;

/* JADX INFO: renamed from: ip.v */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C14695v {
    /* JADX INFO: renamed from: b */
    public static final InterfaceC14675b<? extends Object> m76337b(InterfaceC15538d<Object> interfaceC15538d, List<? extends InterfaceC14675b<Object>> list, InterfaceC16556a<? extends InterfaceC15539e> interfaceC16556a) {
        if (C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(Collection.class)) || C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(List.class)) || C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(List.class)) || C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(ArrayList.class))) {
            return new C16272f(list.get(0));
        }
        if (C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(HashSet.class))) {
            return new C16328q0(list.get(0));
        }
        if (C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(Set.class)) || C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(Set.class)) || C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(LinkedHashSet.class))) {
            return new C16264d1(list.get(0));
        }
        if (C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(HashMap.class))) {
            return new C16318o0(list.get(0), list.get(1));
        }
        if (C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(Map.class)) || C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(Map.class)) || C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(LinkedHashMap.class))) {
            return new C16254b1(list.get(0), list.get(1));
        }
        if (C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(Map.Entry.class))) {
            return C15114a.m78163j(list.get(0), list.get(1));
        }
        if (C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(C20232n.class))) {
            return C15114a.m78166m(list.get(0), list.get(1));
        }
        if (C15526s.m79938b(interfaceC15538d, C15512k0.m79893b(C20237s.class))) {
            return C15114a.m78168o(list.get(0), list.get(1), list.get(2));
        }
        if (!C16255b2.m82218o(interfaceC15538d)) {
            return null;
        }
        InterfaceC15539e interfaceC15539eInvoke = interfaceC16556a.invoke();
        interfaceC15539eInvoke.getClass();
        return C15114a.m78154a((InterfaceC15538d) interfaceC15539eInvoke, list.get(0));
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC14675b<? extends Object> m76338c(InterfaceC15538d<Object> interfaceC15538d, List<? extends InterfaceC14675b<Object>> list) {
        InterfaceC14675b[] interfaceC14675bArr = (InterfaceC14675b[]) list.toArray(new InterfaceC14675b[0]);
        return C16255b2.m82207d(interfaceC15538d, (InterfaceC14675b[]) Arrays.copyOf(interfaceC14675bArr, interfaceC14675bArr.length));
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC14675b<?> m76339d(AbstractC17522c abstractC17522c, InterfaceC15538d<?> interfaceC15538d) {
        abstractC17522c.getClass();
        interfaceC15538d.getClass();
        InterfaceC14675b<?> interfaceC14675bM85542c = AbstractC17522c.m85542c(abstractC17522c, interfaceC15538d, null, 2, null);
        if (interfaceC14675bM85542c != null) {
            return interfaceC14675bM85542c;
        }
        C16260c2.m82230f(interfaceC15538d);
        C19620j0.m93943a();
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC14675b<T> m76340e(InterfaceC14675b<T> interfaceC14675b, boolean z10) {
        if (z10) {
            return C15114a.m78173t(interfaceC14675b);
        }
        interfaceC14675b.getClass();
        return interfaceC14675b;
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC14675b<? extends Object> m76341f(InterfaceC15538d<Object> interfaceC15538d, List<? extends InterfaceC14675b<Object>> list, InterfaceC16556a<? extends InterfaceC15539e> interfaceC16556a) {
        interfaceC15538d.getClass();
        list.getClass();
        interfaceC16556a.getClass();
        InterfaceC14675b<? extends Object> interfaceC14675bM76337b = m76337b(interfaceC15538d, list, interfaceC16556a);
        return interfaceC14675bM76337b == null ? m76338c(interfaceC15538d, list) : interfaceC14675bM76337b;
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC14675b<Object> m76342g(AbstractC17522c abstractC17522c, InterfaceC15546l interfaceC15546l) {
        abstractC17522c.getClass();
        interfaceC15546l.getClass();
        InterfaceC14675b<Object> interfaceC14675bM76343h = m76343h(abstractC17522c, interfaceC15546l, true);
        if (interfaceC14675bM76343h != null) {
            return interfaceC14675bM76343h;
        }
        C16255b2.m82219p(C16260c2.m82227c(interfaceC15546l));
        C19620j0.m93943a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX INFO: renamed from: h */
    public static final InterfaceC14675b<Object> m76343h(AbstractC17522c abstractC17522c, InterfaceC15546l interfaceC15546l, boolean z10) {
        InterfaceC14675b<Object> interfaceC14675bM76328g;
        InterfaceC14675b<? extends Object> interfaceC14675bMo85538b;
        C14680g c14680g;
        InterfaceC15538d<Object> interfaceC15538dM82227c = C16260c2.m82227c(interfaceC15546l);
        boolean zMo79932b = interfaceC15546l.mo79932b();
        List<C15548n> arguments = interfaceC15546l.getArguments();
        final ArrayList arrayList = new ArrayList(C20804s.m97735v(arguments, 10));
        Iterator<T> it = arguments.iterator();
        while (it.hasNext()) {
            arrayList.add(C16260c2.m82231g((C15548n) it.next()));
        }
        if (arrayList.isEmpty()) {
            if (!C16255b2.m82215l(interfaceC15538dM82227c) || AbstractC17522c.m85542c(abstractC17522c, interfaceC15538dM82227c, null, 2, null) == null) {
                interfaceC14675bM76328g = C14692s.m76328g(interfaceC15538dM82227c, zMo79932b);
            } else {
                interfaceC14675bM76328g = null;
            }
        } else if (abstractC17522c.mo85539d()) {
            interfaceC14675bM76328g = null;
        } else {
            Object objM76329h = C14692s.m76329h(interfaceC15538dM82227c, arrayList, zMo79932b);
            if (C20233o.m95616g(objM76329h)) {
                objM76329h = null;
            }
            interfaceC14675bM76328g = (InterfaceC14675b) objM76329h;
        }
        if (interfaceC14675bM76328g != null) {
            return interfaceC14675bM76328g;
        }
        if (arrayList.isEmpty()) {
            interfaceC14675bMo85538b = C14693t.m76333d(interfaceC15538dM82227c);
            if (interfaceC14675bMo85538b == null && (interfaceC14675bMo85538b = AbstractC17522c.m85542c(abstractC17522c, interfaceC15538dM82227c, null, 2, null)) == null) {
                if (C16255b2.m82215l(interfaceC15538dM82227c)) {
                    c14680g = new C14680g(interfaceC15538dM82227c);
                    interfaceC14675bMo85538b = c14680g;
                } else {
                    interfaceC14675bMo85538b = null;
                }
            }
        } else {
            List<InterfaceC14675b<Object>> listM76335f = C14693t.m76335f(abstractC17522c, arrayList, z10);
            if (listM76335f == null) {
                return null;
            }
            InterfaceC14675b<? extends Object> interfaceC14675bM76331b = C14693t.m76331b(interfaceC15538dM82227c, listM76335f, new InterfaceC16556a() { // from class: ip.u
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C14695v.m76344i(arrayList);
                }
            });
            if (interfaceC14675bM76331b == null) {
                interfaceC14675bMo85538b = abstractC17522c.mo85538b(interfaceC15538dM82227c, listM76335f);
                if (interfaceC14675bMo85538b == null) {
                    if (C16255b2.m82215l(interfaceC15538dM82227c)) {
                        c14680g = new C14680g(interfaceC15538dM82227c);
                        interfaceC14675bMo85538b = c14680g;
                    } else {
                        interfaceC14675bMo85538b = null;
                    }
                }
            } else {
                interfaceC14675bMo85538b = interfaceC14675bM76331b;
            }
        }
        if (interfaceC14675bMo85538b != null) {
            return m76340e(interfaceC14675bMo85538b, zMo79932b);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC15539e m76344i(List list) {
        return ((InterfaceC15546l) list.get(0)).mo79933e();
    }

    /* JADX INFO: renamed from: j */
    public static final <T> InterfaceC14675b<T> m76345j(InterfaceC15538d<T> interfaceC15538d) {
        interfaceC15538d.getClass();
        InterfaceC14675b<T> interfaceC14675bM82205b = C16255b2.m82205b(interfaceC15538d);
        return interfaceC14675bM82205b == null ? C16325p2.m82388b(interfaceC15538d) : interfaceC14675bM82205b;
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC14675b<Object> m76346k(AbstractC17522c abstractC17522c, InterfaceC15546l interfaceC15546l) {
        abstractC17522c.getClass();
        interfaceC15546l.getClass();
        return m76343h(abstractC17522c, interfaceC15546l, false);
    }

    /* JADX INFO: renamed from: l */
    public static final List<InterfaceC14675b<Object>> m76347l(AbstractC17522c abstractC17522c, List<? extends InterfaceC15546l> list, boolean z10) {
        abstractC17522c.getClass();
        list.getClass();
        if (z10) {
            List<? extends InterfaceC15546l> list2 = list;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(C14693t.m76332c(abstractC17522c, (InterfaceC15546l) it.next()));
            }
            return arrayList;
        }
        List<? extends InterfaceC15546l> list3 = list;
        ArrayList arrayList2 = new ArrayList(C20804s.m97735v(list3, 10));
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            InterfaceC14675b<Object> interfaceC14675bM76334e = C14693t.m76334e(abstractC17522c, (InterfaceC15546l) it2.next());
            if (interfaceC14675bM76334e == null) {
                return null;
            }
            arrayList2.add(interfaceC14675bM76334e);
        }
        return arrayList2;
    }
}
