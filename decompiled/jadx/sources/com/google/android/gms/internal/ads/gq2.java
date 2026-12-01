package com.google.android.gms.internal.ads;

import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.p259uc.crashsdk.export.CrashStatKey;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class gq2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final Integer f48470a;

    public gq2(Integer num) {
        this.f48470a = num;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ gq2 m49836b(VersionInfoParcel versionInfoParcel) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43617Pb)).booleanValue()) {
            return new gq2(null);
        }
        C19070s.m92441g();
        int extensionVersion = 0;
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43668Sb)).booleanValue()) {
                    if (versionInfoParcel.clientJarVersion >= ((Integer) C19327a0.m93451c().m58502d(b40.f43651Rb)).intValue() && i10 >= 31 && SdkExtensions.getExtensionVersion(31) >= 9) {
                        extensionVersion = SdkExtensions.getExtensionVersion(31);
                    }
                }
            } else {
                extensionVersion = SdkExtensions.getExtensionVersion(CrashStatKey.STATS_REPORT_FINISHED);
            }
        } catch (Exception e10) {
            C19070s.m92446l().m57511l(e10, "AdUtil.getAdServicesExtensionVersion");
        }
        return new gq2(Integer.valueOf(extensionVersion));
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Integer num = this.f48470a;
        Bundle bundle = (Bundle) obj;
        if (num != null) {
            bundle.putInt("aos", num.intValue());
        }
    }
}
