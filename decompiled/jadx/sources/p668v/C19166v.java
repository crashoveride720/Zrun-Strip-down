package p668v;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import java.util.Iterator;
import java.util.List;
import p644u.C18916c;

/* JADX INFO: renamed from: v.v */
/* JADX INFO: loaded from: classes.dex */
public class C19166v {

    /* JADX INFO: renamed from: a */
    public final boolean f96972a;

    public C19166v() {
        this.f96972a = ((StillCaptureFlashStopRepeatingQuirk) C18916c.m91908b(StillCaptureFlashStopRepeatingQuirk.class)) != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m92661a(List<CaptureRequest> list, boolean z10) {
        if (this.f96972a && z10) {
            Iterator<CaptureRequest> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next().get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }
}
