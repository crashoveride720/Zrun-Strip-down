package p668v;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import p022b0.C1374h2;
import p644u.C18916c;

/* JADX INFO: renamed from: v.b */
/* JADX INFO: loaded from: classes.dex */
public class C19145b {

    /* JADX INFO: renamed from: a */
    public final boolean f96944a;

    /* JADX INFO: renamed from: b */
    public final boolean f96945b;

    public C19145b(C1374h2 c1374h2) {
        this.f96944a = c1374h2.m7333a(ImageCaptureFailWithAutoFlashQuirk.class);
        this.f96945b = C18916c.m91908b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
    }

    /* JADX INFO: renamed from: a */
    public int m92627a(int i10) {
        if ((this.f96944a || this.f96945b) && i10 == 2) {
            return 1;
        }
        return i10;
    }
}
