package p376hl;

import java.util.ArrayList;
import java.util.Iterator;
import p525ol.InterfaceC16898a;

/* JADX INFO: renamed from: hl.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14381a {

    /* JADX INFO: renamed from: b */
    public static C14381a f79107b;

    /* JADX INFO: renamed from: a */
    public ArrayList<InterfaceC16898a> f79108a = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public static C14381a m75169c() {
        if (f79107b == null) {
            synchronized (C14381a.class) {
                try {
                    if (f79107b == null) {
                        f79107b = new C14381a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f79107b;
    }

    /* JADX INFO: renamed from: a */
    public void m75170a(byte b10, Object obj) {
        if (this.f79108a.isEmpty()) {
            return;
        }
        Iterator<InterfaceC16898a> it = this.f79108a.iterator();
        while (it.hasNext()) {
            it.next().mo75260b(b10, obj);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m75171b(byte b10) {
        if (this.f79108a.isEmpty()) {
            return;
        }
        Iterator<InterfaceC16898a> it = this.f79108a.iterator();
        while (it.hasNext()) {
            it.next().mo75259a(b10);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m75172d(InterfaceC16898a interfaceC16898a) {
        if (interfaceC16898a == null || this.f79108a.contains(interfaceC16898a)) {
            return;
        }
        this.f79108a.add(interfaceC16898a);
    }

    /* JADX INFO: renamed from: e */
    public void m75173e(InterfaceC16898a interfaceC16898a) {
        if (this.f79108a.isEmpty()) {
            return;
        }
        this.f79108a.remove(interfaceC16898a);
    }
}
