package mp;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15546l;
import mo.C16245a;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p399ip.InterfaceC14675b;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20804s;

/* JADX INFO: renamed from: mp.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C16345u<T> implements InterfaceC16250a2<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16571p<InterfaceC15538d<Object>, List<? extends InterfaceC15546l>, InterfaceC14675b<T>> f85567a;

    /* JADX INFO: renamed from: b */
    public final C16349v<C16367z1<T>> f85568b;

    /* JADX INFO: renamed from: mp.u$a */
    public static final class a implements InterfaceC16556a<T> {
        @Override // no.InterfaceC16556a
        public final T invoke() {
            return (T) new C16367z1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C16345u(InterfaceC16571p<? super InterfaceC15538d<Object>, ? super List<? extends InterfaceC15546l>, ? extends InterfaceC14675b<T>> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f85567a = interfaceC16571p;
        this.f85568b = new C16349v<>();
    }

    @Override // mp.InterfaceC16250a2
    /* JADX INFO: renamed from: a */
    public Object mo82165a(InterfaceC15538d<Object> interfaceC15538d, List<? extends InterfaceC15546l> list) {
        Object objM95611b;
        interfaceC15538d.getClass();
        list.getClass();
        Object obj = this.f85568b.get(C16245a.m82145a(interfaceC15538d));
        obj.getClass();
        C16314n1 c16314n1 = (C16314n1) obj;
        T t10 = c16314n1.f85523a.get();
        if (t10 == null) {
            t10 = (T) c16314n1.m82356a(new a());
        }
        C16367z1 c16367z1 = t10;
        List<? extends InterfaceC15546l> list2 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new C16362y0((InterfaceC15546l) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = c16367z1.f85601a;
        Object obj2 = concurrentHashMap.get(arrayList);
        if (obj2 == null) {
            try {
                C20233o.a aVar = C20233o.f100018b;
                objM95611b = C20233o.m95611b(this.f85567a.invoke(interfaceC15538d, list));
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
            }
            C20233o c20233oM95610a = C20233o.m95610a(objM95611b);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList, c20233oM95610a);
            obj2 = objPutIfAbsent == null ? c20233oM95610a : objPutIfAbsent;
        }
        obj2.getClass();
        return ((C20233o) obj2).m95619j();
    }
}
