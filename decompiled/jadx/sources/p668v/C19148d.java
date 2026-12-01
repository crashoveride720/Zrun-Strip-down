package p668v;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import p644u.C18916c;

/* JADX INFO: renamed from: v.d */
/* JADX INFO: loaded from: classes.dex */
public class C19148d {

    /* JADX INFO: renamed from: a */
    public final SmallDisplaySizeQuirk f96947a = (SmallDisplaySizeQuirk) C18916c.m91908b(SmallDisplaySizeQuirk.class);

    /* JADX INFO: renamed from: a */
    public Size m92629a() {
        SmallDisplaySizeQuirk smallDisplaySizeQuirk = this.f96947a;
        if (smallDisplaySizeQuirk != null) {
            return smallDisplaySizeQuirk.m2974c();
        }
        return null;
    }
}
