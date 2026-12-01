package p365h9;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: h9.h */
/* JADX INFO: loaded from: classes3.dex */
public class C14193h<T, Y> {

    /* JADX INFO: renamed from: a */
    public final Map<T, a<Y>> f78310a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b */
    public final long f78311b;

    /* JADX INFO: renamed from: c */
    public long f78312c;

    /* JADX INFO: renamed from: d */
    public long f78313d;

    /* JADX INFO: renamed from: h9.h$a */
    public static final class a<Y> {

        /* JADX INFO: renamed from: a */
        public final Y f78314a;

        /* JADX INFO: renamed from: b */
        public final int f78315b;

        public a(Y y10, int i10) {
            this.f78314a = y10;
            this.f78315b = i10;
        }
    }

    public C14193h(long j10) {
        this.f78311b = j10;
        this.f78312c = j10;
    }

    /* JADX INFO: renamed from: b */
    public void m74641b() {
        m74649m(0L);
    }

    /* JADX INFO: renamed from: f */
    public final void m74642f() {
        m74649m(this.f78312c);
    }

    /* JADX INFO: renamed from: g */
    public synchronized Y m74643g(T t10) {
        a<Y> aVar;
        aVar = this.f78310a.get(t10);
        return aVar != null ? aVar.f78314a : null;
    }

    /* JADX INFO: renamed from: h */
    public synchronized long m74644h() {
        return this.f78312c;
    }

    /* JADX INFO: renamed from: i */
    public int mo74645i(Y y10) {
        return 1;
    }

    /* JADX INFO: renamed from: j */
    public void mo74646j(T t10, Y y10) {
    }

    /* JADX INFO: renamed from: k */
    public synchronized Y m74647k(T t10, Y y10) {
        int iMo74645i = mo74645i(y10);
        long j10 = iMo74645i;
        if (j10 >= this.f78312c) {
            mo74646j(t10, y10);
            return null;
        }
        if (y10 != null) {
            this.f78313d += j10;
        }
        a<Y> aVarPut = this.f78310a.put(t10, y10 == null ? null : new a<>(y10, iMo74645i));
        if (aVarPut != null) {
            this.f78313d -= (long) aVarPut.f78315b;
            if (!aVarPut.f78314a.equals(y10)) {
                mo74646j(t10, aVarPut.f78314a);
            }
        }
        m74642f();
        return aVarPut != null ? aVarPut.f78314a : null;
    }

    /* JADX INFO: renamed from: l */
    public synchronized Y m74648l(T t10) {
        a<Y> aVarRemove = this.f78310a.remove(t10);
        if (aVarRemove == null) {
            return null;
        }
        this.f78313d -= (long) aVarRemove.f78315b;
        return aVarRemove.f78314a;
    }

    /* JADX INFO: renamed from: m */
    public synchronized void m74649m(long j10) {
        while (this.f78313d > j10) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f78310a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f78313d -= (long) value.f78315b;
            T key = next.getKey();
            it.remove();
            mo74646j(key, value.f78314a);
        }
    }
}
