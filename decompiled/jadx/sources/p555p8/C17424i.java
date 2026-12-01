package p555p8;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p365h9.C14196k;
import p490n6.C16412h0;

/* JADX INFO: renamed from: p8.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C17424i implements InterfaceC17417b {

    /* JADX INFO: renamed from: a */
    public final C17422g<a, Object> f88954a = new C17422g<>();

    /* JADX INFO: renamed from: b */
    public final b f88955b = new b();

    /* JADX INFO: renamed from: c */
    public final Map<Class<?>, NavigableMap<Integer, Integer>> f88956c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Map<Class<?>, InterfaceC17416a<?>> f88957d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final int f88958e;

    /* JADX INFO: renamed from: f */
    public int f88959f;

    /* JADX INFO: renamed from: p8.i$a */
    public static final class a implements InterfaceC17427l {

        /* JADX INFO: renamed from: a */
        public final b f88960a;

        /* JADX INFO: renamed from: b */
        public int f88961b;

        /* JADX INFO: renamed from: c */
        public Class<?> f88962c;

        public a(b bVar) {
            this.f88960a = bVar;
        }

        @Override // p555p8.InterfaceC17427l
        /* JADX INFO: renamed from: a */
        public void mo85210a() {
            this.f88960a.m85179c(this);
        }

        /* JADX INFO: renamed from: b */
        public void m85211b(int i10, Class<?> cls) {
            this.f88961b = i10;
            this.f88962c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f88961b == aVar.f88961b && this.f88962c == aVar.f88962c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f88961b * 31;
            Class<?> cls = this.f88962c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f88961b + "array=" + this.f88962c + '}';
        }
    }

    /* JADX INFO: renamed from: p8.i$b */
    public static final class b extends AbstractC17418c<a> {
        @Override // p555p8.AbstractC17418c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo85177a() {
            return new a(this);
        }

        /* JADX INFO: renamed from: e */
        public a m85213e(int i10, Class<?> cls) {
            a aVarM85178b = m85178b();
            aVarM85178b.m85211b(i10, cls);
            return aVarM85178b;
        }
    }

    public C17424i(int i10) {
        this.f88958e = i10;
    }

    @Override // p555p8.InterfaceC17417b
    /* JADX INFO: renamed from: a */
    public synchronized void mo85173a(int i10) {
        try {
            if (i10 >= 40) {
                mo85174b();
            } else if (i10 >= 20 || i10 == 15) {
                m85201g(this.f88958e / 2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p555p8.InterfaceC17417b
    /* JADX INFO: renamed from: b */
    public synchronized void mo85174b() {
        m85201g(0);
    }

    @Override // p555p8.InterfaceC17417b
    /* JADX INFO: renamed from: c */
    public synchronized <T> T mo85175c(int i10, Class<T> cls) {
        Integer numCeilingKey;
        boolean zM85209o;
        b bVar;
        try {
            numCeilingKey = m85206l(cls).ceilingKey(Integer.valueOf(i10));
            zM85209o = m85209o(i10, numCeilingKey);
            bVar = this.f88955b;
        } catch (Throwable th2) {
            throw th2;
        }
        return (T) m85205k(zM85209o ? bVar.m85213e(numCeilingKey.intValue(), cls) : bVar.m85213e(i10, cls), cls);
    }

    @Override // p555p8.InterfaceC17417b
    /* JADX INFO: renamed from: d */
    public synchronized <T> T mo85176d(int i10, Class<T> cls) {
        return (T) m85205k(this.f88955b.m85213e(i10, cls), cls);
    }

    /* JADX INFO: renamed from: e */
    public final void m85199e(int i10, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM85206l = m85206l(cls);
        Integer num = navigableMapM85206l.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM85206l.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapM85206l.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    /* JADX INFO: renamed from: f */
    public final void m85200f() {
        m85201g(this.f88958e);
    }

    /* JADX INFO: renamed from: g */
    public final void m85201g(int i10) {
        while (this.f88959f > i10) {
            Object objM85193f = this.f88954a.m85193f();
            C14196k.m74656d(objM85193f);
            InterfaceC17416a interfaceC17416aM85202h = m85202h(objM85193f);
            this.f88959f -= interfaceC17416aM85202h.mo85172c(objM85193f) * interfaceC17416aM85202h.mo85170a();
            m85199e(interfaceC17416aM85202h.mo85172c(objM85193f), objM85193f.getClass());
            if (Log.isLoggable(interfaceC17416aM85202h.mo85171b(), 2)) {
                Log.v(interfaceC17416aM85202h.mo85171b(), "evicted: " + interfaceC17416aM85202h.mo85172c(objM85193f));
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final <T> InterfaceC17416a<T> m85202h(T t10) {
        return m85203i(t10.getClass());
    }

    /* JADX INFO: renamed from: i */
    public final <T> InterfaceC17416a<T> m85203i(Class<T> cls) {
        InterfaceC17416a<T> c17421f;
        InterfaceC17416a<T> interfaceC17416a = (InterfaceC17416a) this.f88957d.get(cls);
        if (interfaceC17416a != null) {
            return interfaceC17416a;
        }
        if (cls.equals(int[].class)) {
            c17421f = new C17423h();
        } else {
            if (!cls.equals(byte[].class)) {
                C16412h0.m82600a("No array pool found for: ".concat(cls.getSimpleName()));
                return null;
            }
            c17421f = new C17421f();
        }
        this.f88957d.put(cls, c17421f);
        return c17421f;
    }

    /* JADX INFO: renamed from: j */
    public final <T> T m85204j(a aVar) {
        return (T) this.f88954a.m85189a(aVar);
    }

    /* JADX INFO: renamed from: k */
    public final <T> T m85205k(a aVar, Class<T> cls) {
        InterfaceC17416a<T> interfaceC17416aM85203i = m85203i(cls);
        T t10 = (T) m85204j(aVar);
        if (t10 != null) {
            this.f88959f -= interfaceC17416aM85203i.mo85172c(t10) * interfaceC17416aM85203i.mo85170a();
            m85199e(interfaceC17416aM85203i.mo85172c(t10), cls);
        }
        if (t10 != null) {
            return t10;
        }
        if (Log.isLoggable(interfaceC17416aM85203i.mo85171b(), 2)) {
            Log.v(interfaceC17416aM85203i.mo85171b(), "Allocated " + aVar.f88961b + " bytes");
        }
        return interfaceC17416aM85203i.newArray(aVar.f88961b);
    }

    /* JADX INFO: renamed from: l */
    public final NavigableMap<Integer, Integer> m85206l(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f88956c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f88956c.put(cls, treeMap);
        return treeMap;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m85207m() {
        int i10 = this.f88959f;
        return i10 == 0 || this.f88958e / i10 >= 2;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m85208n(int i10) {
        return i10 <= this.f88958e / 2;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m85209o(int i10, Integer num) {
        if (num != null) {
            return m85207m() || num.intValue() <= i10 * 8;
        }
        return false;
    }

    @Override // p555p8.InterfaceC17417b
    public synchronized <T> void put(T t10) {
        Class<?> cls = t10.getClass();
        InterfaceC17416a<T> interfaceC17416aM85203i = m85203i(cls);
        int iMo85172c = interfaceC17416aM85203i.mo85172c(t10);
        int iMo85170a = interfaceC17416aM85203i.mo85170a() * iMo85172c;
        if (m85208n(iMo85170a)) {
            a aVarM85213e = this.f88955b.m85213e(iMo85172c, cls);
            this.f88954a.m85192d(aVarM85213e, t10);
            NavigableMap<Integer, Integer> navigableMapM85206l = m85206l(cls);
            Integer num = navigableMapM85206l.get(Integer.valueOf(aVarM85213e.f88961b));
            Integer numValueOf = Integer.valueOf(aVarM85213e.f88961b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM85206l.put(numValueOf, Integer.valueOf(iIntValue));
            this.f88959f += iMo85170a;
            m85200f();
        }
    }
}
