package p668v;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p022b0.C1374h2;

/* JADX INFO: renamed from: v.y */
/* JADX INFO: loaded from: classes.dex */
public class C19169y {

    /* JADX INFO: renamed from: a */
    public final boolean f96976a;

    /* JADX INFO: renamed from: b */
    public final boolean f96977b;

    public C19169y(C1374h2 c1374h2) {
        this.f96976a = CaptureIntentPreviewQuirk.m2882b(c1374h2);
        this.f96977b = c1374h2.m7333a(ImageCaptureFailedForVideoSnapshotQuirk.class);
    }

    /* JADX INFO: renamed from: a */
    public Map<CaptureRequest.Key<?>, Object> m92664a(int i10) {
        if (i10 == 3 && this.f96976a) {
            HashMap map = new HashMap();
            map.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            return Collections.unmodifiableMap(map);
        }
        if (i10 != 4 || !this.f96977b) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap();
        map2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
        return Collections.unmodifiableMap(map2);
    }
}
