package p406j5;

import ao.C1301a;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15526s;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p465lo.C15829a;
import p687vo.C19614g0;
import p765yn.C20771a0;
import p765yn.C20793l0;
import p765yn.C20795m0;
import p765yn.C20797n0;
import p765yn.C20802q;
import p765yn.C20804s;

/* JADX INFO: renamed from: j5.n */
/* JADX INFO: loaded from: classes.dex */
public final class C14770n {

    /* JADX INFO: renamed from: a */
    public static final String[] f80477a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* JADX INFO: renamed from: j5.n$a */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return C1301a.m6936a((Integer) ((Map.Entry) t10).getKey(), (Integer) ((Map.Entry) t11).getKey());
        }
    }

    /* JADX INFO: renamed from: j5.n$b */
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return C1301a.m6936a((Integer) ((Map.Entry) t10).getKey(), (Integer) ((Map.Entry) t11).getKey());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m76550a(String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        if (C19614g0.m93895a0(upperCase, "INT", false, 2, null)) {
            return 3;
        }
        if (C19614g0.m93895a0(upperCase, "CHAR", false, 2, null) || C19614g0.m93895a0(upperCase, "CLOB", false, 2, null) || C19614g0.m93895a0(upperCase, "TEXT", false, 2, null)) {
            return 2;
        }
        if (C19614g0.m93895a0(upperCase, "BLOB", false, 2, null)) {
            return 5;
        }
        return (C19614g0.m93895a0(upperCase, "REAL", false, 2, null) || C19614g0.m93895a0(upperCase, "FLOA", false, 2, null) || C19614g0.m93895a0(upperCase, "DOUB", false, 2, null)) ? 4 : 1;
    }

    /* JADX INFO: renamed from: b */
    public static final Map<String, C14772p.a> m76551b(InterfaceC15633b interfaceC15633b, String str) throws Exception {
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("PRAGMA table_info(`" + str + "`)");
        try {
            if (!interfaceC15635dMo73562t1.mo73568r1()) {
                Map<String, C14772p.a> mapM97642h = C20795m0.m97642h();
                C15829a.m80880a(interfaceC15635dMo73562t1, null);
                return mapM97642h;
            }
            int iM76543a = C14767k.m76543a(interfaceC15635dMo73562t1, "name");
            int iM76543a2 = C14767k.m76543a(interfaceC15635dMo73562t1, "type");
            int iM76543a3 = C14767k.m76543a(interfaceC15635dMo73562t1, "notnull");
            int iM76543a4 = C14767k.m76543a(interfaceC15635dMo73562t1, C11869f.f67392S);
            int iM76543a5 = C14767k.m76543a(interfaceC15635dMo73562t1, "dflt_value");
            Map mapM97637c = C20793l0.m97637c();
            do {
                String strMo73565a1 = interfaceC15635dMo73562t1.mo73565a1(iM76543a);
                mapM97637c.put(strMo73565a1, new C14772p.a(strMo73565a1, interfaceC15635dMo73562t1.mo73565a1(iM76543a2), interfaceC15635dMo73562t1.getLong(iM76543a3) != 0, (int) interfaceC15635dMo73562t1.getLong(iM76543a4), interfaceC15635dMo73562t1.isNull(iM76543a5) ? null : interfaceC15635dMo73562t1.mo73565a1(iM76543a5), 2));
            } while (interfaceC15635dMo73562t1.mo73568r1());
            Map<String, C14772p.a> mapM97636b = C20793l0.m97636b(mapM97637c);
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            return mapM97636b;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final List<C14762f> m76552c(InterfaceC15635d interfaceC15635d) {
        int iM76543a = C14767k.m76543a(interfaceC15635d, "id");
        int iM76543a2 = C14767k.m76543a(interfaceC15635d, "seq");
        int iM76543a3 = C14767k.m76543a(interfaceC15635d, "from");
        int iM76543a4 = C14767k.m76543a(interfaceC15635d, "to");
        List listM97716c = C20802q.m97716c();
        while (interfaceC15635d.mo73568r1()) {
            listM97716c.add(new C14762f((int) interfaceC15635d.getLong(iM76543a), (int) interfaceC15635d.getLong(iM76543a2), interfaceC15635d.mo73565a1(iM76543a3), interfaceC15635d.mo73565a1(iM76543a4)));
        }
        return C20771a0.m97554t0(C20802q.m97714a(listM97716c));
    }

    /* JADX INFO: renamed from: d */
    public static final Set<C14772p.c> m76553d(InterfaceC15633b interfaceC15633b, String str) throws Exception {
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int iM76543a = C14767k.m76543a(interfaceC15635dMo73562t1, "id");
            int iM76543a2 = C14767k.m76543a(interfaceC15635dMo73562t1, "seq");
            int iM76543a3 = C14767k.m76543a(interfaceC15635dMo73562t1, "table");
            int iM76543a4 = C14767k.m76543a(interfaceC15635dMo73562t1, "on_delete");
            int iM76543a5 = C14767k.m76543a(interfaceC15635dMo73562t1, "on_update");
            List<C14762f> listM76552c = m76552c(interfaceC15635dMo73562t1);
            interfaceC15635dMo73562t1.reset();
            Set setM97706b = C20797n0.m97706b();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                if (interfaceC15635dMo73562t1.getLong(iM76543a2) == 0) {
                    int i10 = (int) interfaceC15635dMo73562t1.getLong(iM76543a);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<C14762f> arrayList3 = new ArrayList();
                    for (Object obj : listM76552c) {
                        if (((C14762f) obj).m76533c() == i10) {
                            arrayList3.add(obj);
                        }
                    }
                    for (C14762f c14762f : arrayList3) {
                        arrayList.add(c14762f.m76532b());
                        arrayList2.add(c14762f.m76534d());
                    }
                    setM97706b.add(new C14772p.c(interfaceC15635dMo73562t1.mo73565a1(iM76543a3), interfaceC15635dMo73562t1.mo73565a1(iM76543a4), interfaceC15635dMo73562t1.mo73565a1(iM76543a5), arrayList, arrayList2));
                }
            }
            Set<C14772p.c> setM97705a = C20797n0.m97705a(setM97706b);
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            return setM97705a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final C14772p.d m76554e(InterfaceC15633b interfaceC15633b, String str, boolean z10) throws Exception {
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iM76543a = C14767k.m76543a(interfaceC15635dMo73562t1, "seqno");
            int iM76543a2 = C14767k.m76543a(interfaceC15635dMo73562t1, "cid");
            int iM76543a3 = C14767k.m76543a(interfaceC15635dMo73562t1, "name");
            int iM76543a4 = C14767k.m76543a(interfaceC15635dMo73562t1, MapParams.PanoramaKeys.DESC);
            if (iM76543a != -1 && iM76543a2 != -1 && iM76543a3 != -1 && iM76543a4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (interfaceC15635dMo73562t1.mo73568r1()) {
                    if (((int) interfaceC15635dMo73562t1.getLong(iM76543a2)) >= 0) {
                        int i10 = (int) interfaceC15635dMo73562t1.getLong(iM76543a);
                        String strMo73565a1 = interfaceC15635dMo73562t1.mo73565a1(iM76543a3);
                        String str2 = interfaceC15635dMo73562t1.getLong(iM76543a4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i10), strMo73565a1);
                        linkedHashMap2.put(Integer.valueOf(i10), str2);
                    }
                }
                List listM97555u0 = C20771a0.m97555u0(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(C20804s.m97735v(listM97555u0, 10));
                Iterator it = listM97555u0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listM97515D0 = C20771a0.m97515D0(arrayList);
                List listM97555u1 = C20771a0.m97555u0(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(C20804s.m97735v(listM97555u1, 10));
                Iterator it2 = listM97555u1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                C14772p.d dVar = new C14772p.d(str, z10, listM97515D0, C20771a0.m97515D0(arrayList2));
                C15829a.m80880a(interfaceC15635dMo73562t1, null);
                return dVar;
            }
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final Set<C14772p.d> m76555f(InterfaceC15633b interfaceC15633b, String str) throws Exception {
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("PRAGMA index_list(`" + str + "`)");
        try {
            int iM76543a = C14767k.m76543a(interfaceC15635dMo73562t1, "name");
            int iM76543a2 = C14767k.m76543a(interfaceC15635dMo73562t1, "origin");
            int iM76543a3 = C14767k.m76543a(interfaceC15635dMo73562t1, "unique");
            if (iM76543a != -1 && iM76543a2 != -1 && iM76543a3 != -1) {
                Set setM97706b = C20797n0.m97706b();
                while (interfaceC15635dMo73562t1.mo73568r1()) {
                    if (C15526s.m79938b(C11807bt.f67028aL, interfaceC15635dMo73562t1.mo73565a1(iM76543a2))) {
                        C14772p.d dVarM76554e = m76554e(interfaceC15633b, interfaceC15635dMo73562t1.mo73565a1(iM76543a), interfaceC15635dMo73562t1.getLong(iM76543a3) == 1);
                        if (dVarM76554e == null) {
                            C15829a.m80880a(interfaceC15635dMo73562t1, null);
                            return null;
                        }
                        setM97706b.add(dVarM76554e);
                    }
                }
                Set<C14772p.d> setM97705a = C20797n0.m97705a(setM97706b);
                C15829a.m80880a(interfaceC15635dMo73562t1, null);
                return setM97705a;
            }
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final C14772p m76556g(InterfaceC15633b interfaceC15633b, String str) {
        interfaceC15633b.getClass();
        str.getClass();
        return new C14772p(str, m76551b(interfaceC15633b, str), m76553d(interfaceC15633b, str), m76555f(interfaceC15633b, str));
    }
}
