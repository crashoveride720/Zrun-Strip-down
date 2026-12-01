package p668v;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import java.util.Iterator;
import java.util.List;
import p022b0.AbstractC1440y0;
import p022b0.C1412r0;
import p564q.C17527a;
import p644u.C18916c;

/* JADX INFO: renamed from: v.z */
/* JADX INFO: loaded from: classes.dex */
public class C19170z {

    /* JADX INFO: renamed from: a */
    public final boolean f96978a;

    public C19170z() {
        this.f96978a = C18916c.m91908b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    /* JADX INFO: renamed from: a */
    public C1412r0 m92665a(C1412r0 c1412r0) {
        C1412r0.a aVar = new C1412r0.a();
        aVar.m7548u(c1412r0.m7524k());
        Iterator<AbstractC1440y0> it = c1412r0.m7522i().iterator();
        while (it.hasNext()) {
            aVar.m7535f(it.next());
        }
        aVar.m7534e(c1412r0.m7520g());
        C17527a.a aVar2 = new C17527a.a();
        aVar2.m85557f(CaptureRequest.FLASH_MODE, 0);
        aVar.m7534e(aVar2.m85554c());
        return aVar.m7537h();
    }

    /* JADX INFO: renamed from: b */
    public boolean m92666b(List<CaptureRequest> list, boolean z10) {
        if (!this.f96978a || !z10) {
            return false;
        }
        Iterator<CaptureRequest> it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next().get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}
