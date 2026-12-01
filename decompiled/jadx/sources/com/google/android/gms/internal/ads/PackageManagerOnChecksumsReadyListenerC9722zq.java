package com.google.android.gms.internal.ads;

import android.content.p017pm.PackageManager$OnChecksumsReadyListener;
import android.content.pm.ApkChecksum;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zq */
/* JADX INFO: loaded from: classes4.dex */
public final class PackageManagerOnChecksumsReadyListenerC9722zq implements PackageManager$OnChecksumsReadyListener {

    /* JADX INFO: renamed from: a */
    public final gg4 f61207a = gg4.m49718C();

    public final void onChecksumsReady(List list) {
        if (list == null) {
            this.f61207a.mo49719k("");
            return;
        }
        try {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ApkChecksum apkChecksumM57530a = C9611wq.m57530a(list.get(i10));
                if (apkChecksumM57530a.getType() == 8) {
                    gg4 gg4Var = this.f61207a;
                    jc4 jc4VarMo50673g = jc4.m51257l().mo50673g();
                    byte[] value = apkChecksumM57530a.getValue();
                    gg4Var.mo49719k(jc4VarMo50673g.m51258h(value, 0, value.length));
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        this.f61207a.mo49719k("");
    }
}
