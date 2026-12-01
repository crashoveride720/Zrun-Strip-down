package p456ld;

import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: ld.d0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15685d0 {

    /* JADX INFO: renamed from: a */
    public final Object f83779a = new Object();

    /* JADX INFO: renamed from: b */
    public final PriorityQueue<Integer> f83780b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c */
    public int f83781c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: a */
    public void m80484a(int i10) {
        synchronized (this.f83779a) {
            this.f83780b.add(Integer.valueOf(i10));
            this.f83781c = Math.max(this.f83781c, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m80485b(int i10) {
        synchronized (this.f83779a) {
            this.f83780b.remove(Integer.valueOf(i10));
            this.f83781c = this.f83780b.isEmpty() ? Integer.MIN_VALUE : ((Integer) C15703m0.m80634j(this.f83780b.peek())).intValue();
            this.f83779a.notifyAll();
        }
    }
}
