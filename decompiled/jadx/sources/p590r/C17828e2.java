package p590r;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p022b0.AbstractC1418s2;
import p022b0.AbstractC1440y0;
import p022b0.C1412r0;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1431w;
import p490n6.C16412h0;
import p668v.C19169y;
import p715x.C19816j;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.e2 */
/* JADX INFO: loaded from: classes.dex */
public class C17828e2 {

    /* JADX INFO: renamed from: r.e2$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static CaptureRequest.Builder m87172a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) throws CameraAccessException {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m87165a(C1412r0 c1412r0, CaptureRequest.Builder builder) {
        if (c1412r0.m7518e().equals(AbstractC1418s2.f6537a)) {
            return;
        }
        builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, c1412r0.m7518e());
    }

    /* JADX INFO: renamed from: b */
    public static void m87166b(CaptureRequest.Builder builder, InterfaceC1420t0 interfaceC1420t0) {
        C19816j c19816jM94461d = C19816j.a.m94460e(interfaceC1420t0).m94461d();
        for (InterfaceC1420t0.a<?> aVar : c19816jM94461d.mo7347a()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.mo7243d();
            try {
                builder.set(key, c19816jM94461d.mo7351f(aVar));
            } catch (IllegalArgumentException unused) {
                C20303h1.m95786c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m87167c(CaptureRequest.Builder builder, int i10, C19169y c19169y) {
        for (Map.Entry<CaptureRequest.Key<?>, Object> entry : c19169y.m92664a(i10).entrySet()) {
            builder.set(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m87168d(C1412r0 c1412r0, CaptureRequest.Builder builder) {
        if (c1412r0.m7521h() == 1 || c1412r0.m7525l() == 1) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
        } else if (c1412r0.m7521h() == 2) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        } else if (c1412r0.m7525l() == 2) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
        }
    }

    /* JADX INFO: renamed from: e */
    public static CaptureRequest m87169e(C1412r0 c1412r0, CameraDevice cameraDevice, Map<AbstractC1440y0, Surface> map, boolean z10, C19169y c19169y) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List<Surface> listM87171g = m87171g(c1412r0.m7522i(), map);
        if (listM87171g.isEmpty()) {
            return null;
        }
        InterfaceC1431w interfaceC1431wM7517d = c1412r0.m7517d();
        if (c1412r0.m7524k() == 5 && interfaceC1431wM7517d != null && (interfaceC1431wM7517d.mo3169e() instanceof TotalCaptureResult)) {
            C20303h1.m95784a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builderCreateCaptureRequest = a.m87172a(cameraDevice, (TotalCaptureResult) interfaceC1431wM7517d.mo3169e());
        } else {
            C20303h1.m95784a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (c1412r0.m7524k() == 5) {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z10 ? 1 : 2);
            } else {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(c1412r0.m7524k());
            }
        }
        m87167c(builderCreateCaptureRequest, c1412r0.m7524k(), c19169y);
        m87165a(c1412r0, builderCreateCaptureRequest);
        m87168d(c1412r0, builderCreateCaptureRequest);
        InterfaceC1420t0 interfaceC1420t0M7520g = c1412r0.m7520g();
        InterfaceC1420t0.a<Integer> aVar = C1412r0.f6487i;
        if (interfaceC1420t0M7520g.mo7350e(aVar)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) c1412r0.m7520g().mo7351f(aVar));
        }
        InterfaceC1420t0 interfaceC1420t0M7520g2 = c1412r0.m7520g();
        InterfaceC1420t0.a<Integer> aVar2 = C1412r0.f6488j;
        if (interfaceC1420t0M7520g2.mo7350e(aVar2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) c1412r0.m7520g().mo7351f(aVar2)).byteValue()));
        }
        m87166b(builderCreateCaptureRequest, c1412r0.m7520g());
        Iterator<Surface> it = listM87171g.iterator();
        while (it.hasNext()) {
            builderCreateCaptureRequest.addTarget(it.next());
        }
        builderCreateCaptureRequest.setTag(c1412r0.m7523j());
        return builderCreateCaptureRequest.build();
    }

    /* JADX INFO: renamed from: f */
    public static CaptureRequest m87170f(C1412r0 c1412r0, CameraDevice cameraDevice, C19169y c19169y) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        C20303h1.m95784a("Camera2CaptureRequestBuilder", "template type = " + c1412r0.m7524k());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(c1412r0.m7524k());
        m87167c(builderCreateCaptureRequest, c1412r0.m7524k(), c19169y);
        m87166b(builderCreateCaptureRequest, c1412r0.m7520g());
        return builderCreateCaptureRequest.build();
    }

    /* JADX INFO: renamed from: g */
    public static List<Surface> m87171g(List<AbstractC1440y0> list, Map<AbstractC1440y0, Surface> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC1440y0> it = list.iterator();
        while (it.hasNext()) {
            Surface surface = map.get(it.next());
            if (surface == null) {
                C16412h0.m82600a("DeferrableSurface not in configuredSurfaceMap");
                return null;
            }
            arrayList.add(surface);
        }
        return arrayList;
    }
}
