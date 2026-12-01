package p624s8;

import com.bumptech.glide.C8206h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p365h9.C14196k;
import p477m8.C15927i;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: s8.s */
/* JADX INFO: loaded from: classes3.dex */
public class C18435s {

    /* JADX INFO: renamed from: e */
    public static final c f94034e = new c();

    /* JADX INFO: renamed from: f */
    public static final InterfaceC18431o<Object, Object> f94035f = new a();

    /* JADX INFO: renamed from: a */
    public final List<b<?, ?>> f94036a;

    /* JADX INFO: renamed from: b */
    public final c f94037b;

    /* JADX INFO: renamed from: c */
    public final Set<b<?, ?>> f94038c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18591e<List<Throwable>> f94039d;

    /* JADX INFO: renamed from: s8.s$a */
    public static class a implements InterfaceC18431o<Object, Object> {
        @Override // p624s8.InterfaceC18431o
        /* JADX INFO: renamed from: a */
        public boolean mo89366a(Object obj) {
            return false;
        }

        @Override // p624s8.InterfaceC18431o
        /* JADX INFO: renamed from: b */
        public InterfaceC18431o.a<Object> mo89367b(Object obj, int i10, int i11, C15927i c15927i) {
            return null;
        }
    }

    /* JADX INFO: renamed from: s8.s$b */
    public static class b<Model, Data> {

        /* JADX INFO: renamed from: a */
        public final Class<Model> f94040a;

        /* JADX INFO: renamed from: b */
        public final Class<Data> f94041b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18432p<? extends Model, ? extends Data> f94042c;

        public b(Class<Model> cls, Class<Data> cls2, InterfaceC18432p<? extends Model, ? extends Data> interfaceC18432p) {
            this.f94040a = cls;
            this.f94041b = cls2;
            this.f94042c = interfaceC18432p;
        }

        /* JADX INFO: renamed from: a */
        public boolean m89446a(Class<?> cls) {
            return this.f94040a.isAssignableFrom(cls);
        }

        /* JADX INFO: renamed from: b */
        public boolean m89447b(Class<?> cls, Class<?> cls2) {
            return m89446a(cls) && this.f94041b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: renamed from: s8.s$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public <Model, Data> C18434r<Model, Data> m89448a(List<InterfaceC18431o<Model, Data>> list, InterfaceC18591e<List<Throwable>> interfaceC18591e) {
            return new C18434r<>(list, interfaceC18591e);
        }
    }

    public C18435s(InterfaceC18591e<List<Throwable>> interfaceC18591e, c cVar) {
        this.f94036a = new ArrayList();
        this.f94038c = new HashSet();
        this.f94039d = interfaceC18591e;
        this.f94037b = cVar;
    }

    /* JADX INFO: renamed from: f */
    public static <Model, Data> InterfaceC18431o<Model, Data> m89439f() {
        return (InterfaceC18431o<Model, Data>) f94035f;
    }

    /* JADX INFO: renamed from: a */
    public final <Model, Data> void m89440a(Class<Model> cls, Class<Data> cls2, InterfaceC18432p<? extends Model, ? extends Data> interfaceC18432p, boolean z10) {
        b<?, ?> bVar = new b<>(cls, cls2, interfaceC18432p);
        List<b<?, ?>> list = this.f94036a;
        list.add(z10 ? list.size() : 0, bVar);
    }

    /* JADX INFO: renamed from: b */
    public synchronized <Model, Data> void m89441b(Class<Model> cls, Class<Data> cls2, InterfaceC18432p<? extends Model, ? extends Data> interfaceC18432p) {
        m89440a(cls, cls2, interfaceC18432p, true);
    }

    /* JADX INFO: renamed from: c */
    public synchronized <Model> List<InterfaceC18431o<Model, ?>> m89442c(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f94036a) {
                if (!this.f94038c.contains(bVar) && bVar.m89446a(cls)) {
                    this.f94038c.add(bVar);
                    arrayList.add(m89444e(bVar));
                    this.f94038c.remove(bVar);
                }
            }
        } catch (Throwable th2) {
            this.f94038c.clear();
            throw th2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public synchronized <Model, Data> InterfaceC18431o<Model, Data> m89443d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b<?, ?> bVar : this.f94036a) {
                if (this.f94038c.contains(bVar)) {
                    z10 = true;
                } else if (bVar.m89447b(cls, cls2)) {
                    this.f94038c.add(bVar);
                    arrayList.add(m89444e(bVar));
                    this.f94038c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f94037b.m89448a(arrayList, this.f94039d);
            }
            if (arrayList.size() == 1) {
                return (InterfaceC18431o) arrayList.get(0);
            }
            if (!z10) {
                throw new C8206h.c((Class<?>) cls, (Class<?>) cls2);
            }
            return m89439f();
        } catch (Throwable th2) {
            this.f94038c.clear();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final <Model, Data> InterfaceC18431o<Model, Data> m89444e(b<?, ?> bVar) {
        return (InterfaceC18431o) C14196k.m74656d(bVar.f94042c.mo89371d(this));
    }

    /* JADX INFO: renamed from: g */
    public synchronized List<Class<?>> m89445g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f94036a) {
            if (!arrayList.contains(bVar.f94041b) && bVar.m89446a(cls)) {
                arrayList.add(bVar.f94041b);
            }
        }
        return arrayList;
    }

    public C18435s(InterfaceC18591e<List<Throwable>> interfaceC18591e) {
        this(interfaceC18591e, f94034e);
    }
}
