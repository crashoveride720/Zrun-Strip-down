package androidx.camera.camera2.internal.compat.quirk;

import java.util.Iterator;
import p022b0.C1374h2;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public interface CaptureIntentPreviewQuirk extends InterfaceC1356d2 {
    /* JADX INFO: renamed from: b */
    static boolean m2882b(C1374h2 c1374h2) {
        Iterator it = c1374h2.m7335c(CaptureIntentPreviewQuirk.class).iterator();
        while (it.hasNext()) {
            if (((CaptureIntentPreviewQuirk) it.next()).mo2872a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    default boolean mo2872a() {
        return true;
    }
}
