package p668v;

import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import p564q.C17527a;
import p644u.C18916c;

/* JADX INFO: renamed from: v.j */
/* JADX INFO: loaded from: classes.dex */
public class C19154j {
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public void m92640a(int i10, C17527a.a aVar) {
        if (((ImageCapturePixelHDRPlusQuirk) C18916c.m91908b(ImageCapturePixelHDRPlusQuirk.class)) == null) {
            return;
        }
        if (i10 == 0) {
            aVar.m85557f(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
        } else {
            if (i10 != 1) {
                return;
            }
            aVar.m85557f(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
        }
    }
}
