package mp;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15546l;
import mo.C16245a;
import no.InterfaceC16571p;
import p399ip.InterfaceC14675b;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20804s;

/* JADX INFO: renamed from: mp.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C16365z<T> implements InterfaceC16250a2<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16571p<InterfaceC15538d<Object>, List<? extends InterfaceC15546l>, InterfaceC14675b<T>> f85597a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap<Class<?>, C16367z1<T>> f85598b;

    /* JADX WARN: Multi-variable type inference failed */
    public C16365z(InterfaceC16571p<? super InterfaceC15538d<Object>, ? super List<? extends InterfaceC15546l>, ? extends InterfaceC14675b<T>> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f85597a = interfaceC16571p;
        this.f85598b = new ConcurrentHashMap<>();
    }

    @Override // mp.InterfaceC16250a2
    /* JADX INFO: renamed from: a */
    public Object mo82165a(InterfaceC15538d<Object> interfaceC15538d, List<? extends InterfaceC15546l> list) {
        Object objM95611b;
        C16367z1<T> c16367z1PutIfAbsent;
        interfaceC15538d.getClass();
        list.getClass();
        ConcurrentHashMap<Class<?>, C16367z1<T>> concurrentHashMap = this.f85598b;
        Class<?> clsM82145a = C16245a.m82145a(interfaceC15538d);
        C16367z1<T> c16367z1 = concurrentHashMap.get(clsM82145a);
        if (c16367z1 == null && (c16367z1PutIfAbsent = concurrentHashMap.putIfAbsent(clsM82145a, (c16367z1 = new C16367z1<>()))) != null) {
            c16367z1 = c16367z1PutIfAbsent;
        }
        C16367z1<T> c16367z2 = c16367z1;
        List<? extends InterfaceC15546l> list2 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new C16362y0((InterfaceC15546l) it.next()));
        }
        ConcurrentHashMap concurrentHashMap2 = c16367z2.f85601a;
        Object obj = concurrentHashMap2.get(arrayList);
        if (obj == null) {
            try {
                C20233o.a aVar = C20233o.f100018b;
                objM95611b = C20233o.m95611b(this.f85597a.invoke(interfaceC15538d, list));
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
            }
            C20233o c20233oM95610a = C20233o.m95610a(objM95611b);
            Object objPutIfAbsent = concurrentHashMap2.putIfAbsent(arrayList, c20233oM95610a);
            obj = objPutIfAbsent == null ? c20233oM95610a : objPutIfAbsent;
        }
        obj.getClass();
        return ((C20233o) obj).m95619j();
    }
}
