package p590r;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p615s.C18269c;

/* JADX INFO: renamed from: r.l2 */
/* JADX INFO: loaded from: classes.dex */
public class C17875l2 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: b */
    public a f91871b = null;

    /* JADX INFO: renamed from: a */
    public final Map<CaptureRequest, List<CameraCaptureSession.CaptureCallback>> f91870a = new HashMap();

    /* JADX INFO: renamed from: r.l2$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo87076a(CameraCaptureSession cameraCaptureSession, int i10, boolean z10);
    }

    /* JADX INFO: renamed from: a */
    public void m87309a(CaptureRequest captureRequest, List<CameraCaptureSession.CaptureCallback> list) {
        List<CameraCaptureSession.CaptureCallback> list2 = this.f91870a.get(captureRequest);
        if (list2 == null) {
            this.f91870a.put(captureRequest, list);
            return;
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        arrayList.addAll(list);
        arrayList.addAll(list2);
        this.f91870a.put(captureRequest, arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final List<CameraCaptureSession.CaptureCallback> m87310b(CaptureRequest captureRequest) {
        List<CameraCaptureSession.CaptureCallback> list = this.f91870a.get(captureRequest);
        return list != null ? list : Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: c */
    public void m87311c(a aVar) {
        this.f91871b = aVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
        Iterator<CameraCaptureSession.CaptureCallback> it = m87310b(captureRequest).iterator();
        while (it.hasNext()) {
            C18269c.m88816a(it.next(), cameraCaptureSession, captureRequest, surface, j10);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        Iterator<CameraCaptureSession.CaptureCallback> it = m87310b(captureRequest).iterator();
        while (it.hasNext()) {
            it.next().onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        Iterator<CameraCaptureSession.CaptureCallback> it = m87310b(captureRequest).iterator();
        while (it.hasNext()) {
            it.next().onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        Iterator<CameraCaptureSession.CaptureCallback> it = m87310b(captureRequest).iterator();
        while (it.hasNext()) {
            it.next().onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
        Iterator<List<CameraCaptureSession.CaptureCallback>> it = this.f91870a.values().iterator();
        while (it.hasNext()) {
            Iterator<CameraCaptureSession.CaptureCallback> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().onCaptureSequenceAborted(cameraCaptureSession, i10);
            }
        }
        a aVar = this.f91871b;
        if (aVar != null) {
            aVar.mo87076a(cameraCaptureSession, i10, true);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        Iterator<List<CameraCaptureSession.CaptureCallback>> it = this.f91870a.values().iterator();
        while (it.hasNext()) {
            Iterator<CameraCaptureSession.CaptureCallback> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().onCaptureSequenceCompleted(cameraCaptureSession, i10, j10);
            }
        }
        a aVar = this.f91871b;
        if (aVar != null) {
            aVar.mo87076a(cameraCaptureSession, i10, false);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
        Iterator<CameraCaptureSession.CaptureCallback> it = m87310b(captureRequest).iterator();
        while (it.hasNext()) {
            it.next().onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        }
    }
}
