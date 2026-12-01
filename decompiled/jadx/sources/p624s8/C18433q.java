package p624s8;

import com.bumptech.glide.C8206h;
import com.google.gson.C10591b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: s8.q */
/* JADX INFO: loaded from: classes3.dex */
public class C18433q {

    /* JADX INFO: renamed from: a */
    public final C18435s f94021a;

    /* JADX INFO: renamed from: b */
    public final a f94022b;

    /* JADX INFO: renamed from: s8.q$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Map<Class<?>, C21776a<?>> f94023a = new HashMap();

        /* JADX INFO: renamed from: s8.q$a$a, reason: collision with other inner class name */
        public static class C21776a<Model> {

            /* JADX INFO: renamed from: a */
            public final List<InterfaceC18431o<Model, ?>> f94024a;

            public C21776a(List<InterfaceC18431o<Model, ?>> list) {
                this.f94024a = list;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m89435a() {
            this.f94023a.clear();
        }

        /* JADX INFO: renamed from: b */
        public <Model> List<InterfaceC18431o<Model, ?>> m89436b(Class<Model> cls) {
            C21776a<?> c21776a = this.f94023a.get(cls);
            if (c21776a == null) {
                return null;
            }
            return (List<InterfaceC18431o<Model, ?>>) c21776a.f94024a;
        }

        /* JADX INFO: renamed from: c */
        public <Model> void m89437c(Class<Model> cls, List<InterfaceC18431o<Model, ?>> list) {
            if (this.f94023a.put(cls, new C21776a<>(list)) == null) {
                return;
            }
            C10591b.m61653a("Already cached loaders for model: ", cls);
        }
    }

    public C18433q(C18435s c18435s) {
        this.f94022b = new a();
        this.f94021a = c18435s;
    }

    /* JADX INFO: renamed from: b */
    public static <A> Class<A> m89430b(A a10) {
        return (Class<A>) a10.getClass();
    }

    /* JADX INFO: renamed from: a */
    public synchronized <Model, Data> void m89431a(Class<Model> cls, Class<Data> cls2, InterfaceC18432p<? extends Model, ? extends Data> interfaceC18432p) {
        this.f94021a.m89441b(cls, cls2, interfaceC18432p);
        this.f94022b.m89435a();
    }

    /* JADX INFO: renamed from: c */
    public synchronized List<Class<?>> m89432c(Class<?> cls) {
        return this.f94021a.m89445g(cls);
    }

    /* JADX INFO: renamed from: d */
    public <A> List<InterfaceC18431o<A, ?>> m89433d(A a10) {
        List<InterfaceC18431o<A, ?>> listM89434e = m89434e(m89430b(a10));
        if (listM89434e.isEmpty()) {
            throw new C8206h.c(a10);
        }
        int size = listM89434e.size();
        List<InterfaceC18431o<A, ?>> arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC18431o<A, ?> interfaceC18431o = listM89434e.get(i10);
            if (interfaceC18431o.mo89366a(a10)) {
                if (z10) {
                    arrayList = new ArrayList<>(size - i10);
                    z10 = false;
                }
                arrayList.add(interfaceC18431o);
            }
        }
        if (arrayList.isEmpty()) {
            throw new C8206h.c(a10, listM89434e);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized <A> List<InterfaceC18431o<A, ?>> m89434e(Class<A> cls) {
        List<InterfaceC18431o<A, ?>> listM89436b;
        listM89436b = this.f94022b.m89436b(cls);
        if (listM89436b == null) {
            listM89436b = Collections.unmodifiableList(this.f94021a.m89442c(cls));
            this.f94022b.m89437c(cls, listM89436b);
        }
        return listM89436b;
    }

    public C18433q(InterfaceC18591e<List<Throwable>> interfaceC18591e) {
        this(new C18435s(interfaceC18591e));
    }
}
