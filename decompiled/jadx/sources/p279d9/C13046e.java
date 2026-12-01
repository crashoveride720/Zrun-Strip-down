package p279d9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p477m8.InterfaceC15929k;

/* JADX INFO: renamed from: d9.e */
/* JADX INFO: loaded from: classes3.dex */
public class C13046e {

    /* JADX INFO: renamed from: a */
    public final List<String> f73520a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final Map<String, List<a<?, ?>>> f73521b = new HashMap();

    /* JADX INFO: renamed from: d9.e$a */
    public static class a<T, R> {

        /* JADX INFO: renamed from: a */
        public final Class<T> f73522a;

        /* JADX INFO: renamed from: b */
        public final Class<R> f73523b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC15929k<T, R> f73524c;

        public a(Class<T> cls, Class<R> cls2, InterfaceC15929k<T, R> interfaceC15929k) {
            this.f73522a = cls;
            this.f73523b = cls2;
            this.f73524c = interfaceC15929k;
        }

        /* JADX INFO: renamed from: a */
        public boolean m70230a(Class<?> cls, Class<?> cls2) {
            return this.f73522a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f73523b);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized <T, R> void m70225a(String str, InterfaceC15929k<T, R> interfaceC15929k, Class<T> cls, Class<R> cls2) {
        m70227c(str).add(new a<>(cls, cls2, interfaceC15929k));
    }

    /* JADX INFO: renamed from: b */
    public synchronized <T, R> List<InterfaceC15929k<T, R>> m70226b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f73520a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f73521b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.m70230a(cls, cls2)) {
                        arrayList.add(aVar.f73524c);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized List<a<?, ?>> m70227c(String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f73520a.contains(str)) {
                this.f73520a.add(str);
            }
            arrayList = this.f73521b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f73521b.put(str, arrayList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public synchronized <T, R> List<Class<R>> m70228d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f73520a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f73521b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.m70230a(cls, cls2) && !arrayList.contains(aVar.f73523b)) {
                        arrayList.add(aVar.f73523b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m70229e(List<String> list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f73520a);
            this.f73520a.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f73520a.add(it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f73520a.add(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
