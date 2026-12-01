package p668v;

import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import java.util.ArrayList;
import java.util.List;
import p022b0.C1422t2;
import p644u.C18916c;

/* JADX INFO: renamed from: v.f */
/* JADX INFO: loaded from: classes.dex */
public class C19150f {

    /* JADX INFO: renamed from: a */
    public final ExtraSupportedSurfaceCombinationsQuirk f96949a = (ExtraSupportedSurfaceCombinationsQuirk) C18916c.m91908b(ExtraSupportedSurfaceCombinationsQuirk.class);

    /* JADX INFO: renamed from: a */
    public List<C1422t2> m92631a(String str) {
        ExtraSupportedSurfaceCombinationsQuirk extraSupportedSurfaceCombinationsQuirk = this.f96949a;
        return extraSupportedSurfaceCombinationsQuirk == null ? new ArrayList() : extraSupportedSurfaceCombinationsQuirk.m2916e(str);
    }
}
