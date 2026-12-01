package p279d9;

import java.util.ArrayList;
import java.util.List;
import p477m8.InterfaceC15922d;

/* JADX INFO: renamed from: d9.a */
/* JADX INFO: loaded from: classes3.dex */
public class C13042a {

    /* JADX INFO: renamed from: a */
    public final List<a<?>> f73511a = new ArrayList();

    /* JADX INFO: renamed from: d9.a$a */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public final Class<T> f73512a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC15922d<T> f73513b;

        public a(Class<T> cls, InterfaceC15922d<T> interfaceC15922d) {
            this.f73512a = cls;
            this.f73513b = interfaceC15922d;
        }

        /* JADX INFO: renamed from: a */
        public boolean m70216a(Class<?> cls) {
            return this.f73512a.isAssignableFrom(cls);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized <T> void m70214a(Class<T> cls, InterfaceC15922d<T> interfaceC15922d) {
        this.f73511a.add(new a<>(cls, interfaceC15922d));
    }

    /* JADX INFO: renamed from: b */
    public synchronized <T> InterfaceC15922d<T> m70215b(Class<T> cls) {
        for (a<?> aVar : this.f73511a) {
            if (aVar.m70216a(cls)) {
                return (InterfaceC15922d<T>) aVar.f73513b;
            }
        }
        return null;
    }
}
