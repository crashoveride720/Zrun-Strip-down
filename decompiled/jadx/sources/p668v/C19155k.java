package p668v;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import p022b0.AbstractC1426u2;
import p644u.C18916c;

/* JADX INFO: renamed from: v.k */
/* JADX INFO: loaded from: classes.dex */
public class C19155k {

    /* JADX INFO: renamed from: a */
    public final ExtraCroppingQuirk f96954a;

    public C19155k() {
        this((ExtraCroppingQuirk) C18916c.m91908b(ExtraCroppingQuirk.class));
    }

    /* JADX INFO: renamed from: a */
    public Size m92641a(Size size) {
        Size sizeM2905c;
        ExtraCroppingQuirk extraCroppingQuirk = this.f96954a;
        return (extraCroppingQuirk == null || (sizeM2905c = extraCroppingQuirk.m2905c(AbstractC1426u2.b.PRIV)) == null || sizeM2905c.getWidth() * sizeM2905c.getHeight() <= size.getWidth() * size.getHeight()) ? size : sizeM2905c;
    }

    public C19155k(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f96954a = extraCroppingQuirk;
    }
}
