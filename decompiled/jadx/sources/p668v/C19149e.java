package p668v;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import java.util.ArrayList;
import java.util.List;
import p644u.C18916c;

/* JADX INFO: renamed from: v.e */
/* JADX INFO: loaded from: classes.dex */
public class C19149e {

    /* JADX INFO: renamed from: a */
    public final String f96948a;

    public C19149e(String str) {
        this.f96948a = str;
    }

    /* JADX INFO: renamed from: a */
    public List<Size> m92630a(int i10) {
        ExcludedSupportedSizesQuirk excludedSupportedSizesQuirk = (ExcludedSupportedSizesQuirk) C18916c.m91908b(ExcludedSupportedSizesQuirk.class);
        return excludedSupportedSizesQuirk == null ? new ArrayList() : excludedSupportedSizesQuirk.m2896c(this.f96948a, i10);
    }
}
