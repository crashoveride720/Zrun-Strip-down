package com.airbnb.lottie;

import android.annotation.SuppressLint;
import android.os.Build;
import java.util.HashSet;
import p676v7.C19220e;

/* JADX INFO: renamed from: com.airbnb.lottie.k0 */
/* JADX INFO: loaded from: classes.dex */
public class C2550k0 {

    /* JADX INFO: renamed from: a */
    public final HashSet<EnumC2548j0> f12030a = new HashSet<>();

    @SuppressLint({"DefaultLocale"})
    /* JADX INFO: renamed from: a */
    public boolean m10856a(EnumC2548j0 enumC2548j0, boolean z10) {
        if (!z10) {
            return this.f12030a.remove(enumC2548j0);
        }
        if (Build.VERSION.SDK_INT >= enumC2548j0.f12026a) {
            return this.f12030a.add(enumC2548j0);
        }
        C19220e.m92798c(String.format("%s is not supported pre SDK %d", enumC2548j0.name(), Integer.valueOf(enumC2548j0.f12026a)));
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m10857b(EnumC2548j0 enumC2548j0) {
        return this.f12030a.contains(enumC2548j0);
    }
}
