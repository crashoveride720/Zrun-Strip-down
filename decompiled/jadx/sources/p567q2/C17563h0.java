package p567q2;

import java.util.Collections;
import java.util.PriorityQueue;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C17563h0 {

    /* JADX INFO: renamed from: a */
    public final Object f89476a = new Object();

    /* JADX INFO: renamed from: b */
    public final PriorityQueue<Integer> f89477b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c */
    public int f89478c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: a */
    public void m85707a(int i10) {
        synchronized (this.f89476a) {
            this.f89477b.add(Integer.valueOf(i10));
            this.f89478c = Math.max(this.f89478c, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m85708b(int i10) {
        synchronized (this.f89476a) {
            this.f89477b.remove(Integer.valueOf(i10));
            this.f89478c = this.f89477b.isEmpty() ? Integer.MIN_VALUE : ((Integer) C18643w0.m90423h(this.f89477b.peek())).intValue();
            this.f89476a.notifyAll();
        }
    }
}
