package p668v;

import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import p615s.C18268b0;
import p644u.C18914a;
import p644u.C18916c;

/* JADX INFO: renamed from: v.x */
/* JADX INFO: loaded from: classes.dex */
public class C19168x {
    /* JADX INFO: renamed from: a */
    public int m92663a(String str, C18268b0 c18268b0) {
        Nexus4AndroidLTargetAspectRatioQuirk nexus4AndroidLTargetAspectRatioQuirk = (Nexus4AndroidLTargetAspectRatioQuirk) C18916c.m91908b(Nexus4AndroidLTargetAspectRatioQuirk.class);
        if (nexus4AndroidLTargetAspectRatioQuirk != null) {
            return nexus4AndroidLTargetAspectRatioQuirk.m2959c();
        }
        AspectRatioLegacyApi21Quirk aspectRatioLegacyApi21Quirk = (AspectRatioLegacyApi21Quirk) C18914a.m91906a(str, c18268b0).m7334b(AspectRatioLegacyApi21Quirk.class);
        if (aspectRatioLegacyApi21Quirk != null) {
            return aspectRatioLegacyApi21Quirk.m2879c();
        }
        return 3;
    }
}
