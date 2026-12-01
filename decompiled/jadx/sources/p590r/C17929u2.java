package p590r;

import android.hardware.camera2.CameraCaptureSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p022b0.AbstractC1391m;
import p022b0.C1395n;

/* JADX INFO: renamed from: r.u2 */
/* JADX INFO: loaded from: classes.dex */
public final class C17929u2 {
    /* JADX INFO: renamed from: a */
    public static CameraCaptureSession.CaptureCallback m87485a(AbstractC1391m abstractC1391m) {
        if (abstractC1391m == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        m87486b(abstractC1391m, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : C17933v0.m87542a(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static void m87486b(AbstractC1391m abstractC1391m, List<CameraCaptureSession.CaptureCallback> list) {
        if (abstractC1391m instanceof C1395n.a) {
            Iterator<AbstractC1391m> it = ((C1395n.a) abstractC1391m).m7410f().iterator();
            while (it.hasNext()) {
                m87486b(it.next(), list);
            }
        } else if (abstractC1391m instanceof C17923t2) {
            list.add(((C17923t2) abstractC1391m).m87474g());
        } else {
            list.add(new C17917s2(abstractC1391m));
        }
    }
}
