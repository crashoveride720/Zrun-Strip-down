package com.baidu.mshield.p088b.p093e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.sec.privacy.p230e.C7969c;

/* JADX INFO: renamed from: com.baidu.mshield.b.e.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4141c {
    /* JADX INFO: renamed from: a */
    public static PackageInfo m17999a(Context context, String str, int i10) {
        try {
            C4134a.m17965a("---privacy getPackageInfo---" + System.currentTimeMillis());
            return C7969c.m42749a(context).m42750a(str, i10);
        } catch (PackageManager.NameNotFoundException e10) {
            C4134a.m17966a(e10);
            return null;
        }
    }
}
