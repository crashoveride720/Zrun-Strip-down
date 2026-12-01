package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import java.util.List;
import p022b0.InterfaceC1356d2;
import p615s.C18268b0;
import p615s.C18304t0;

/* JADX INFO: loaded from: classes.dex */
public class CamcorderProfileResolutionQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public final C18304t0 f2803a;

    /* JADX INFO: renamed from: b */
    public List<Size> f2804b = null;

    public CamcorderProfileResolutionQuirk(C18268b0 c18268b0) {
        this.f2803a = c18268b0.m88812b();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2880c(C18268b0 c18268b0) {
        Integer num = (Integer) c18268b0.m88811a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }
}
