package p668v;

import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import p022b0.C1374h2;
import p742y.C20303h1;

/* JADX INFO: renamed from: v.a0 */
/* JADX INFO: loaded from: classes.dex */
public class C19144a0 {

    /* JADX INFO: renamed from: a */
    public final TorchFlashRequiredFor3aUpdateQuirk f96943a;

    public C19144a0(C1374h2 c1374h2) {
        this.f96943a = (TorchFlashRequiredFor3aUpdateQuirk) c1374h2.m7334b(TorchFlashRequiredFor3aUpdateQuirk.class);
    }

    /* JADX INFO: renamed from: a */
    public boolean m92626a() {
        TorchFlashRequiredFor3aUpdateQuirk torchFlashRequiredFor3aUpdateQuirk = this.f96943a;
        boolean z10 = torchFlashRequiredFor3aUpdateQuirk != null && torchFlashRequiredFor3aUpdateQuirk.m2984f();
        C20303h1.m95784a("UseFlashModeTorchFor3aUpdate", "shouldUseFlashModeTorch: " + z10);
        return z10;
    }
}
