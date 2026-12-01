package com.google.android.gms.internal.ads;

import ae.C0195o;
import com.umeng.analytics.pro.C11807bt;
import java.util.Map;
import p657ud.C19053b;
import p781zd.C21183m1;
import se.C18467f;

/* JADX INFO: loaded from: classes4.dex */
public final class lb0 implements eb0 {

    /* JADX INFO: renamed from: d */
    public static final Map f51917d = C18467f.m89630b(new String[]{"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"}, new Integer[]{1, 2, 3, 4, 5, 6, 7});

    /* JADX INFO: renamed from: a */
    public final C19053b f51918a;

    /* JADX INFO: renamed from: b */
    public final gj0 f51919b;

    /* JADX INFO: renamed from: c */
    public final nj0 f51920c;

    public lb0(C19053b c19053b, gj0 gj0Var, nj0 nj0Var) {
        this.f51918a = c19053b;
        this.f51919b = gj0Var;
        this.f51920c = nj0Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        sv0 sv0Var = (sv0) obj;
        int iIntValue = ((Integer) f51917d.get((String) map.get(C11807bt.f67018aB))).intValue();
        int i10 = 6;
        if (iIntValue != 5) {
            if (iIntValue != 7) {
                C19053b c19053b = this.f51918a;
                if (!c19053b.m92397b()) {
                    c19053b.m92398c(null);
                    return;
                }
                if (iIntValue == 1) {
                    this.f51919b.m49737h(map);
                    return;
                }
                if (iIntValue == 3) {
                    new jj0(sv0Var, map).m51370h();
                    return;
                }
                if (iIntValue == 4) {
                    new dj0(sv0Var, map).m48239h();
                    return;
                }
                if (iIntValue != 5) {
                    if (iIntValue == 6) {
                        this.f51919b.m49738i(true);
                        return;
                    } else if (iIntValue != 7) {
                        int i11 = C21183m1.f102850b;
                        C0195o.m906e("Unknown MRAID command called.");
                        return;
                    }
                }
            }
            this.f51920c.zzc();
            return;
        }
        String str = (String) map.get("forceOrientation");
        boolean z10 = map.containsKey("allowOrientationChange") ? Boolean.parseBoolean((String) map.get("allowOrientationChange")) : true;
        if (sv0Var == null) {
            int i12 = C21183m1.f102850b;
            C0195o.m907f("AdWebView is null");
            return;
        }
        if ("portrait".equalsIgnoreCase(str)) {
            i10 = 7;
        } else if (!"landscape".equalsIgnoreCase(str)) {
            i10 = z10 ? -1 : 14;
        }
        sv0Var.mo54411W0(i10);
    }
}
