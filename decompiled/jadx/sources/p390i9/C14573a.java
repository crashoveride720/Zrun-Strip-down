package p390i9;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p630t1.C18593g;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: i9.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C14573a {

    /* JADX INFO: renamed from: a */
    public static final g<Object> f79773a = new a();

    /* JADX INFO: renamed from: i9.a$a */
    public class a implements g<Object> {
        @Override // p390i9.C14573a.g
        /* JADX INFO: renamed from: a */
        public void mo75875a(Object obj) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: i9.a$b */
    public class b<T> implements d<List<T>> {
        @Override // p390i9.C14573a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: i9.a$c */
    public class c<T> implements g<List<T>> {
        @Override // p390i9.C14573a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo75875a(List<T> list) {
            list.clear();
        }
    }

    /* JADX INFO: renamed from: i9.a$d */
    public interface d<T> {
        T create();
    }

    /* JADX INFO: renamed from: i9.a$e */
    public static final class e<T> implements InterfaceC18591e<T> {

        /* JADX INFO: renamed from: a */
        public final d<T> f79774a;

        /* JADX INFO: renamed from: b */
        public final g<T> f79775b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18591e<T> f79776c;

        public e(InterfaceC18591e<T> interfaceC18591e, d<T> dVar, g<T> gVar) {
            this.f79776c = interfaceC18591e;
            this.f79774a = dVar;
            this.f79775b = gVar;
        }

        @Override // p630t1.InterfaceC18591e
        /* JADX INFO: renamed from: a */
        public boolean mo75878a(T t10) {
            if (t10 instanceof f) {
                ((f) t10).mo75880d().mo75888b(true);
            }
            this.f79775b.mo75875a(t10);
            return this.f79776c.mo75878a(t10);
        }

        @Override // p630t1.InterfaceC18591e
        /* JADX INFO: renamed from: b */
        public T mo75879b() {
            T tMo75879b = this.f79776c.mo75879b();
            if (tMo75879b == null) {
                tMo75879b = this.f79774a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + tMo75879b.getClass());
                }
            }
            if (tMo75879b instanceof f) {
                ((f) tMo75879b).mo75880d().mo75888b(false);
            }
            return tMo75879b;
        }
    }

    /* JADX INFO: renamed from: i9.a$f */
    public interface f {
        /* JADX INFO: renamed from: d */
        AbstractC14575c mo75880d();
    }

    /* JADX INFO: renamed from: i9.a$g */
    public interface g<T> {
        /* JADX INFO: renamed from: a */
        void mo75875a(T t10);
    }

    /* JADX INFO: renamed from: a */
    public static <T extends f> InterfaceC18591e<T> m75869a(InterfaceC18591e<T> interfaceC18591e, d<T> dVar) {
        return m75870b(interfaceC18591e, dVar, m75871c());
    }

    /* JADX INFO: renamed from: b */
    public static <T> InterfaceC18591e<T> m75870b(InterfaceC18591e<T> interfaceC18591e, d<T> dVar, g<T> gVar) {
        return new e(interfaceC18591e, dVar, gVar);
    }

    /* JADX INFO: renamed from: c */
    public static <T> g<T> m75871c() {
        return (g<T>) f79773a;
    }

    /* JADX INFO: renamed from: d */
    public static <T extends f> InterfaceC18591e<T> m75872d(int i10, d<T> dVar) {
        return m75869a(new C18593g(i10), dVar);
    }

    /* JADX INFO: renamed from: e */
    public static <T> InterfaceC18591e<List<T>> m75873e() {
        return m75874f(20);
    }

    /* JADX INFO: renamed from: f */
    public static <T> InterfaceC18591e<List<T>> m75874f(int i10) {
        return m75870b(new C18593g(i10), new b(), new c());
    }
}
