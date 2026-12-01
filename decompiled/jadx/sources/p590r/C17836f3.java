package p590r;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: r.f3 */
/* JADX INFO: loaded from: classes.dex */
public class C17836f3 {

    /* JADX INFO: renamed from: a */
    public final Executor f91733a;

    /* JADX INFO: renamed from: b */
    public final Object f91734b = new Object();

    /* JADX INFO: renamed from: c */
    public final Set<InterfaceC17858i4> f91735c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    public final Set<InterfaceC17858i4> f91736d = new LinkedHashSet();

    /* JADX INFO: renamed from: e */
    public final Set<InterfaceC17858i4> f91737e = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    public final CameraDevice.StateCallback f91738f = new a();

    /* JADX INFO: renamed from: r.f3$a */
    public class a extends CameraDevice.StateCallback {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m87188a(LinkedHashSet linkedHashSet, int i10) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((InterfaceC17858i4) it.next()).mo87288f(i10);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m87190c() {
            List<InterfaceC17858i4> listM87182f;
            synchronized (C17836f3.this.f91734b) {
                listM87182f = C17836f3.this.m87182f();
                C17836f3.this.f91737e.clear();
                C17836f3.this.f91735c.clear();
                C17836f3.this.f91736d.clear();
            }
            Iterator<InterfaceC17858i4> it = listM87182f.iterator();
            while (it.hasNext()) {
                it.next().mo87287e();
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m87191d(final int i10) {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C17836f3.this.f91734b) {
                linkedHashSet.addAll(C17836f3.this.f91737e);
                linkedHashSet.addAll(C17836f3.this.f91735c);
            }
            C17836f3.this.f91733a.execute(new Runnable() { // from class: r.e3
                @Override // java.lang.Runnable
                public final void run() {
                    C17836f3.a.m87188a(linkedHashSet, i10);
                }
            });
        }

        /* JADX INFO: renamed from: e */
        public final void m87192e() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C17836f3.this.f91734b) {
                linkedHashSet.addAll(C17836f3.this.f91737e);
                linkedHashSet.addAll(C17836f3.this.f91735c);
            }
            C17836f3.this.f91733a.execute(new Runnable() { // from class: r.d3
                @Override // java.lang.Runnable
                public final void run() {
                    C17836f3.m87177b(linkedHashSet);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            m87192e();
            m87190c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            m87192e();
            m87190c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            m87192e();
            m87191d(i10);
            m87190c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }

    public C17836f3(Executor executor) {
        this.f91733a = executor;
    }

    /* JADX INFO: renamed from: b */
    public static void m87177b(Set<InterfaceC17858i4> set) {
        for (InterfaceC17858i4 interfaceC17858i4 : set) {
            interfaceC17858i4.mo87286d().mo87301q(interfaceC17858i4);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m87178a(InterfaceC17858i4 interfaceC17858i4) {
        InterfaceC17858i4 next;
        Iterator<InterfaceC17858i4> it = m87182f().iterator();
        while (it.hasNext() && (next = it.next()) != interfaceC17858i4) {
            next.mo87287e();
        }
    }

    /* JADX INFO: renamed from: c */
    public CameraDevice.StateCallback m87179c() {
        return this.f91738f;
    }

    /* JADX INFO: renamed from: d */
    public List<InterfaceC17858i4> m87180d() {
        ArrayList arrayList;
        synchronized (this.f91734b) {
            arrayList = new ArrayList(this.f91735c);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public List<InterfaceC17858i4> m87181e() {
        ArrayList arrayList;
        synchronized (this.f91734b) {
            arrayList = new ArrayList(this.f91737e);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public List<InterfaceC17858i4> m87182f() {
        ArrayList arrayList;
        synchronized (this.f91734b) {
            arrayList = new ArrayList();
            arrayList.addAll(m87180d());
            arrayList.addAll(m87181e());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public void m87183g(InterfaceC17858i4 interfaceC17858i4) {
        synchronized (this.f91734b) {
            this.f91735c.remove(interfaceC17858i4);
            this.f91736d.remove(interfaceC17858i4);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m87184h(InterfaceC17858i4 interfaceC17858i4) {
        synchronized (this.f91734b) {
            this.f91736d.add(interfaceC17858i4);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m87185i(InterfaceC17858i4 interfaceC17858i4) {
        m87178a(interfaceC17858i4);
        synchronized (this.f91734b) {
            this.f91737e.remove(interfaceC17858i4);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m87186j(InterfaceC17858i4 interfaceC17858i4) {
        synchronized (this.f91734b) {
            this.f91735c.add(interfaceC17858i4);
            this.f91737e.remove(interfaceC17858i4);
        }
        m87178a(interfaceC17858i4);
    }

    /* JADX INFO: renamed from: k */
    public void m87187k(InterfaceC17858i4 interfaceC17858i4) {
        synchronized (this.f91734b) {
            this.f91737e.add(interfaceC17858i4);
        }
    }
}
