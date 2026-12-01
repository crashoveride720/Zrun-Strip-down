package p528op;

import java.util.Map;
import kp.InterfaceC15559f;
import no.InterfaceC16556a;

/* JADX INFO: renamed from: op.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C17030n {

    /* JADX INFO: renamed from: a */
    public final Map<InterfaceC15559f, Map<a<Object>, Object>> f87648a = C17028m.m84600a(16);

    /* JADX INFO: renamed from: op.n$a */
    public static final class a<T> {
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m84601a(InterfaceC15559f interfaceC15559f, a<T> aVar) {
        interfaceC15559f.getClass();
        aVar.getClass();
        Map<a<Object>, Object> map = this.f87648a.get(interfaceC15559f);
        T t10 = map != null ? (T) map.get(aVar) : null;
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    /* JADX INFO: renamed from: b */
    public final <T> T m84602b(InterfaceC15559f interfaceC15559f, a<T> aVar, InterfaceC16556a<? extends T> interfaceC16556a) {
        interfaceC15559f.getClass();
        aVar.getClass();
        interfaceC16556a.getClass();
        T t10 = (T) m84601a(interfaceC15559f, aVar);
        if (t10 != null) {
            return t10;
        }
        T tInvoke = interfaceC16556a.invoke();
        m84603c(interfaceC15559f, aVar, tInvoke);
        return tInvoke;
    }

    /* JADX INFO: renamed from: c */
    public final <T> void m84603c(InterfaceC15559f interfaceC15559f, a<T> aVar, T t10) {
        interfaceC15559f.getClass();
        aVar.getClass();
        t10.getClass();
        Map<InterfaceC15559f, Map<a<Object>, Object>> map = this.f87648a;
        Map<a<Object>, Object> mapM84600a = map.get(interfaceC15559f);
        if (mapM84600a == null) {
            mapM84600a = C17028m.m84600a(2);
            map.put(interfaceC15559f, mapM84600a);
        }
        mapM84600a.put(aVar, t10);
    }
}
