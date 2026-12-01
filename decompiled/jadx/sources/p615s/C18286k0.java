package p615s;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p490n6.C16412h0;
import p628t.C18557k;
import p628t.C18563q;
import p630t1.C18595i;
import p742y.C20303h1;

/* JADX INFO: renamed from: s.k0 */
/* JADX INFO: loaded from: classes.dex */
public class C18286k0 implements C18270c0.a {

    /* JADX INFO: renamed from: a */
    public final CameraDevice f93459a;

    /* JADX INFO: renamed from: b */
    public final Object f93460b;

    /* JADX INFO: renamed from: s.k0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Handler f93461a;

        public a(Handler handler) {
            this.f93461a = handler;
        }
    }

    public C18286k0(CameraDevice cameraDevice, Object obj) {
        this.f93459a = (CameraDevice) C18595i.m90007g(cameraDevice);
        this.f93460b = obj;
    }

    /* JADX INFO: renamed from: b */
    public static void m88854b(CameraDevice cameraDevice, List<C18557k> list) {
        String id2 = cameraDevice.getId();
        Iterator<C18557k> it = list.iterator();
        while (it.hasNext()) {
            String strM89947c = it.next().m89947c();
            if (strM89947c != null && !strM89947c.isEmpty()) {
                C20303h1.m95795l("CameraDeviceCompat", "Camera " + id2 + ": Camera doesn't support physicalCameraId " + strM89947c + ". Ignoring.");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m88855c(CameraDevice cameraDevice, C18563q c18563q) {
        C18595i.m90007g(cameraDevice);
        C18595i.m90007g(c18563q);
        C18595i.m90007g(c18563q.m89971e());
        List<C18557k> listM89969c = c18563q.m89969c();
        if (listM89969c == null) {
            C16412h0.m82600a("Invalid output configurations");
        } else if (c18563q.m89967a() != null) {
            m88854b(cameraDevice, listM89969c);
        } else {
            C16412h0.m82600a("Invalid executor");
        }
    }

    /* JADX INFO: renamed from: d */
    public static List<Surface> m88856d(List<C18557k> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C18557k> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m89948d());
        }
        return arrayList;
    }
}
