package p609rj;

import ao.C1301a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p583qj.C17709h;
import p765yn.C20807v;

/* JADX INFO: renamed from: rj.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C18151b {

    /* JADX INFO: renamed from: a */
    public static final C18151b f93248a = new C18151b();

    /* JADX INFO: renamed from: b */
    public static final HashMap<String, ArrayList<C18150a<?>>> f93249b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public static final HashMap<String, HashMap<String, Class<?>>> f93250c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    public static final HashMap<String, HashMap<String, ArrayList<C18150a<?>>>> f93251d = new HashMap<>();

    /* JADX INFO: renamed from: rj.b$a */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return C1301a.m6936a(Integer.valueOf(((C18150a) t10).m88462d()), Integer.valueOf(((C18150a) t11).m88462d()));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m88465a() {
        Set<String> setKeySet;
        Set<String> setKeySet2 = f93249b.keySet();
        setKeySet2.getClass();
        Iterator<T> it = setKeySet2.iterator();
        while (it.hasNext()) {
            f93251d.put((String) it.next(), new HashMap<>());
        }
        Set<String> setKeySet3 = f93250c.keySet();
        setKeySet3.getClass();
        Iterator<T> it2 = setKeySet3.iterator();
        while (it2.hasNext()) {
            f93251d.put((String) it2.next(), new HashMap<>());
        }
        Set<String> setKeySet4 = f93251d.keySet();
        setKeySet4.getClass();
        for (String str : setKeySet4) {
            ArrayList<C18150a<?>> arrayList = f93249b.get(str);
            HashMap<String, Class<?>> map = f93250c.get(str);
            HashMap<String, ArrayList<C18150a<?>>> map2 = f93251d.get(str);
            if (map2 == null) {
                map2 = new HashMap<>();
            }
            if (arrayList != null) {
                for (C18150a<?> c18150a : arrayList) {
                    ArrayList<C18150a<?>> arrayList2 = map2.get(c18150a.m88461c());
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    Class<?> cls = map != null ? map.get(c18150a.m88461c()) : null;
                    if (cls != null && c18150a.m88463e().isAssignableFrom(cls)) {
                        arrayList2.add(c18150a);
                    } else if (map == null || (setKeySet = map.keySet()) == null || setKeySet.size() != 1) {
                        C17709h.m86338f().invoke("TheRouter::Brick", c18150a.m88463e().getName() + " is not " + (cls != null ? cls.getName() : null));
                    } else {
                        Set<String> setKeySet5 = map.keySet();
                        setKeySet5.getClass();
                        for (String str2 : setKeySet5) {
                            Class<?> cls2 = map.get(str2);
                            if (cls2 != null && c18150a.m88463e().isAssignableFrom(cls2)) {
                                str2.getClass();
                                c18150a.m88464f(str2);
                                arrayList2.add(c18150a);
                            }
                        }
                    }
                    ArrayList<C18150a<?>> arrayList3 = arrayList2;
                    if (arrayList3.size() > 1) {
                        C20807v.m97739z(arrayList3, new a());
                    }
                    map2.put(c18150a.m88461c(), arrayList2);
                }
            }
            HashMap<String, HashMap<String, ArrayList<C18150a<?>>>> map3 = f93251d;
            str.getClass();
            map3.put(str, map2);
        }
        f93249b.clear();
        f93250c.clear();
    }
}
