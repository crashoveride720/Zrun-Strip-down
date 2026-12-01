package p022b0;

import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;
import p002a1.C0064c;
import p293e0.C13238n;
import p293e0.InterfaceC13227c;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;

/* JADX INFO: renamed from: b0.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1345b1 {

    /* JADX INFO: renamed from: b0.b1$a */
    public class a implements InterfaceC13227c<List<Surface>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f6254a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C0064c.a f6255b;

        public a(boolean z10, C0064c.a aVar) {
            this.f6254a = z10;
            this.f6255b = aVar;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            boolean z10 = th2 instanceof TimeoutException;
            C0064c.a aVar = this.f6255b;
            if (z10) {
                aVar.m267f(th2);
            } else {
                aVar.m264c(Collections.EMPTY_LIST);
            }
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<Surface> list) {
            C18595i.m90007g(list);
            ArrayList arrayList = new ArrayList(list);
            if (this.f6254a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.f6255b.m264c(arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m7187a(final InterfaceFutureC16850n interfaceFutureC16850n, Executor executor, boolean z10, Collection collection, C0064c.a aVar) {
        aVar.m262a(new Runnable() { // from class: b0.z0
            @Override // java.lang.Runnable
            public final void run() {
                interfaceFutureC16850n.cancel(true);
            }
        }, executor);
        C13238n.m71003j(interfaceFutureC16850n, new a(z10, aVar), executor);
        return "surfaceList[" + collection + "]";
    }

    /* JADX INFO: renamed from: c */
    public static void m7189c(List<AbstractC1440y0> list) {
        Iterator<AbstractC1440y0> it = list.iterator();
        while (it.hasNext()) {
            it.next().m7632e();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m7190d(List<AbstractC1440y0> list) throws AbstractC1440y0.a {
        if (list.isEmpty()) {
            return;
        }
        int i10 = 0;
        do {
            try {
                list.get(i10).m7639l();
                i10++;
            } catch (AbstractC1440y0.a e10) {
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    list.get(i11).m7632e();
                }
                throw e10;
            }
        } while (i10 < list.size());
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceFutureC16850n<List<Surface>> m7191e(final Collection<AbstractC1440y0> collection, final boolean z10, long j10, final Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC1440y0> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(C13238n.m71012s(it.next().m7637j()));
        }
        final InterfaceFutureC16850n interfaceFutureC16850nM71011r = C13238n.m71011r(j10, scheduledExecutorService, C13238n.m71016w(arrayList));
        return C0064c.m261a(new C0064c.c() { // from class: b0.a1
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C1345b1.m7187a(interfaceFutureC16850nM71011r, executor, z10, collection, aVar);
            }
        });
    }
}
