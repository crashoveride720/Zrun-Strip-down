package p696w6;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import p490n6.InterfaceC16420n;
import p765yn.C20771a0;

/* JADX INFO: renamed from: w6.h */
/* JADX INFO: loaded from: classes.dex */
public final class C19674h implements InterfaceC19676j {

    /* JADX INFO: renamed from: c */
    public static final a f98306c = new a(null);

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap<InterfaceC19670d.b, ArrayList<b>> f98307a = new LinkedHashMap<>();

    /* JADX INFO: renamed from: b */
    public int f98308b;

    /* JADX INFO: renamed from: w6.h$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final WeakReference<InterfaceC16420n> f98309a;

        /* JADX INFO: renamed from: b */
        public final Map<String, Object> f98310b;

        /* JADX INFO: renamed from: c */
        public final long f98311c;

        public b(WeakReference<InterfaceC16420n> weakReference, Map<String, ? extends Object> map, long j10) {
            this.f98309a = weakReference;
            this.f98310b = map;
            this.f98311c = j10;
        }

        /* JADX INFO: renamed from: a */
        public final Map<String, Object> m94132a() {
            return this.f98310b;
        }

        /* JADX INFO: renamed from: b */
        public final WeakReference<InterfaceC16420n> m94133b() {
            return this.f98309a;
        }

        /* JADX INFO: renamed from: c */
        public final long m94134c() {
            return this.f98311c;
        }
    }

    @Override // p696w6.InterfaceC19676j
    /* JADX INFO: renamed from: a */
    public InterfaceC19670d.c mo94101a(InterfaceC19670d.b bVar) {
        ArrayList<b> arrayList = this.f98307a.get(bVar);
        InterfaceC19670d.c cVar = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar2 = arrayList.get(i10);
            InterfaceC16420n interfaceC16420n = bVar2.m94133b().get();
            InterfaceC19670d.c cVar2 = interfaceC16420n != null ? new InterfaceC19670d.c(interfaceC16420n, bVar2.m94132a()) : null;
            if (cVar2 != null) {
                cVar = cVar2;
                break;
            }
        }
        m94131e();
        return cVar;
    }

    @Override // p696w6.InterfaceC19676j
    /* JADX INFO: renamed from: b */
    public boolean mo94102b(InterfaceC19670d.b bVar) {
        return this.f98307a.remove(bVar) != null;
    }

    /* JADX INFO: renamed from: c */
    public final void m94130c() {
        WeakReference<InterfaceC16420n> weakReferenceM94133b;
        this.f98308b = 0;
        Iterator<ArrayList<b>> it = this.f98307a.values().iterator();
        while (it.hasNext()) {
            ArrayList<b> next = it.next();
            if (next.size() <= 1) {
                b bVar = (b) C20771a0.m97534Z(next);
                if (((bVar == null || (weakReferenceM94133b = bVar.m94133b()) == null) ? null : weakReferenceM94133b.get()) == null) {
                    it.remove();
                }
            } else {
                int size = next.size();
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    int i12 = i11 - i10;
                    if (next.get(i12).m94133b().get() == null) {
                        next.remove(i12);
                        i10++;
                    }
                }
                if (next.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    @Override // p696w6.InterfaceC19676j
    public void clear() {
        this.f98308b = 0;
        this.f98307a.clear();
    }

    @Override // p696w6.InterfaceC19676j
    /* JADX INFO: renamed from: d */
    public void mo94103d(InterfaceC19670d.b bVar, InterfaceC16420n interfaceC16420n, Map<String, ? extends Object> map, long j10) {
        LinkedHashMap<InterfaceC19670d.b, ArrayList<b>> linkedHashMap = this.f98307a;
        ArrayList<b> arrayList = linkedHashMap.get(bVar);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            linkedHashMap.put(bVar, arrayList);
        }
        ArrayList<b> arrayList2 = arrayList;
        b bVar2 = new b(new WeakReference(interfaceC16420n), map, j10);
        if (arrayList2.isEmpty()) {
            arrayList2.add(bVar2);
        } else {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                b bVar3 = arrayList2.get(i10);
                if (j10 >= bVar3.m94134c()) {
                    if (bVar3.m94133b().get() == interfaceC16420n) {
                        arrayList2.set(i10, bVar2);
                        break;
                    } else {
                        arrayList2.add(i10, bVar2);
                        break;
                    }
                }
            }
        }
        m94131e();
    }

    /* JADX INFO: renamed from: e */
    public final void m94131e() {
        int i10 = this.f98308b;
        this.f98308b = i10 + 1;
        if (i10 >= 10) {
            m94130c();
        }
    }

    /* JADX INFO: renamed from: w6.h$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
