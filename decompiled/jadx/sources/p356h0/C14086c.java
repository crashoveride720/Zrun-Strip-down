package p356h0;

import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.ArrayList;
import java.util.List;
import p022b0.C1361e2;
import p022b0.InterfaceC1356d2;

/* JADX INFO: renamed from: h0.c */
/* JADX INFO: loaded from: classes.dex */
public class C14086c {
    /* JADX INFO: renamed from: a */
    public static List<InterfaceC1356d2> m74073a(C1361e2 c1361e2) {
        ArrayList arrayList = new ArrayList();
        if (c1361e2.m7268a(ImageCaptureRotationOptionQuirk.class, ImageCaptureRotationOptionQuirk.m3123h())) {
            arrayList.add(new ImageCaptureRotationOptionQuirk());
        }
        if (c1361e2.m7268a(SurfaceOrderQuirk.class, SurfaceOrderQuirk.m3136c())) {
            arrayList.add(new SurfaceOrderQuirk());
        }
        if (c1361e2.m7268a(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.m3117d())) {
            arrayList.add(new CaptureFailedRetryQuirk());
        }
        if (c1361e2.m7268a(LowMemoryQuirk.class, LowMemoryQuirk.m3135c())) {
            arrayList.add(new LowMemoryQuirk());
        }
        if (c1361e2.m7268a(LargeJpegImageQuirk.class, LargeJpegImageQuirk.m3133f())) {
            arrayList.add(new LargeJpegImageQuirk());
        }
        if (c1361e2.m7268a(IncorrectJpegMetadataQuirk.class, IncorrectJpegMetadataQuirk.m3126g())) {
            arrayList.add(new IncorrectJpegMetadataQuirk());
        }
        return arrayList;
    }
}
