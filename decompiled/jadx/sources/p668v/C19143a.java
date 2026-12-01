package p668v;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import p022b0.C1374h2;
import p022b0.InterfaceC1420t0;
import p564q.C17527a;

/* JADX INFO: renamed from: v.a */
/* JADX INFO: loaded from: classes.dex */
public class C19143a {

    /* JADX INFO: renamed from: a */
    public final Range<Integer> f96942a;

    public C19143a(C1374h2 c1374h2) {
        AeFpsRangeLegacyQuirk aeFpsRangeLegacyQuirk = (AeFpsRangeLegacyQuirk) c1374h2.m7334b(AeFpsRangeLegacyQuirk.class);
        if (aeFpsRangeLegacyQuirk == null) {
            this.f96942a = null;
        } else {
            this.f96942a = aeFpsRangeLegacyQuirk.m2875d();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m92625a(C17527a.a aVar) {
        Range<Integer> range = this.f96942a;
        if (range != null) {
            aVar.m85558g(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range, InterfaceC1420t0.c.REQUIRED);
        }
    }
}
