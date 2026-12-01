package p279d9;

import java.util.ArrayList;
import java.util.List;
import p477m8.InterfaceC15930l;

/* JADX INFO: renamed from: d9.f */
/* JADX INFO: loaded from: classes3.dex */
public class C13047f {

    /* JADX INFO: renamed from: a */
    public final List<a<?>> f73525a = new ArrayList();

    /* JADX INFO: renamed from: d9.f$a */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public final Class<T> f73526a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC15930l<T> f73527b;

        public a(Class<T> cls, InterfaceC15930l<T> interfaceC15930l) {
            this.f73526a = cls;
            this.f73527b = interfaceC15930l;
        }

        /* JADX INFO: renamed from: a */
        public boolean m70233a(Class<?> cls) {
            return this.f73526a.isAssignableFrom(cls);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized <Z> void m70231a(Class<Z> cls, InterfaceC15930l<Z> interfaceC15930l) {
        this.f73525a.add(new a<>(cls, interfaceC15930l));
    }

    /* JADX INFO: renamed from: b */
    public synchronized <Z> InterfaceC15930l<Z> m70232b(Class<Z> cls) {
        int size = this.f73525a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a<?> aVar = this.f73525a.get(i10);
            if (aVar.m70233a(cls)) {
                return (InterfaceC15930l<Z>) aVar.f73527b;
            }
        }
        return null;
    }
}
