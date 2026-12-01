package p590r;

import p615s.C18268b0;

/* JADX INFO: renamed from: r.k3 */
/* JADX INFO: loaded from: classes.dex */
public class C17870k3 {

    /* JADX INFO: renamed from: a */
    public final Object f91857a = new Object();

    /* JADX INFO: renamed from: b */
    public final C18268b0 f91858b;

    /* JADX INFO: renamed from: c */
    public int f91859c;

    public C17870k3(C18268b0 c18268b0, int i10) {
        this.f91858b = c18268b0;
        this.f91859c = i10;
    }

    /* JADX INFO: renamed from: a */
    public int m87307a() {
        int i10;
        synchronized (this.f91857a) {
            i10 = this.f91859c;
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public void m87308b(int i10) {
        synchronized (this.f91857a) {
            this.f91859c = i10;
        }
    }
}
