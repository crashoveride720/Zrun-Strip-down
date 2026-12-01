package p381i0;

import androidx.camera.core.InterfaceC0667d;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import p022b0.C1412r0;
import p356h0.C14085b;
import p401j0.C14711b;

/* JADX INFO: renamed from: i0.b */
/* JADX INFO: loaded from: classes.dex */
public class C14430b {
    /* JADX INFO: renamed from: a */
    public boolean m75364a() {
        ImageCaptureRotationOptionQuirk imageCaptureRotationOptionQuirk = (ImageCaptureRotationOptionQuirk) C14085b.m74071b(ImageCaptureRotationOptionQuirk.class);
        return imageCaptureRotationOptionQuirk == null || imageCaptureRotationOptionQuirk.m3124g(C1412r0.f6487i);
    }

    /* JADX INFO: renamed from: b */
    public boolean m75365b(InterfaceC0667d interfaceC0667d) {
        return m75364a() && C14711b.m76408j(interfaceC0667d.getFormat());
    }
}
