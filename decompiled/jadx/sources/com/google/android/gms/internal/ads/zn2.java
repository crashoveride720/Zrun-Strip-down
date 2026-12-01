package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.List;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class zn2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final Context f61181a;

    /* JADX INFO: renamed from: b */
    public final zzr f61182b;

    /* JADX INFO: renamed from: c */
    public final List f61183c;

    public zn2(Context context, zzr zzrVar, List list) {
        this.f61181a = context;
        this.f61182b = zzrVar;
        this.f61183c = list;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        Bundle bundle = (Bundle) obj;
        if (((Boolean) h60.f49111a.m53280e()).booleanValue()) {
            Bundle bundle2 = new Bundle();
            C19070s.m92441g();
            String className = null;
            try {
                ActivityManager activityManager = (ActivityManager) this.f61181a.getSystemService("activity");
                if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (runningTaskInfo = runningTasks.get(0)) != null && runningTaskInfo.topActivity != null) {
                    className = runningTaskInfo.topActivity.getClassName();
                }
            } catch (Exception unused) {
            }
            bundle2.putString("activity", className);
            Bundle bundle3 = new Bundle();
            zzr zzrVar = this.f61182b;
            bundle3.putInt("width", zzrVar.zze);
            bundle3.putInt("height", zzrVar.zzb);
            bundle2.putBundle(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, bundle3);
            List list = this.f61183c;
            if (!list.isEmpty()) {
                bundle2.putParcelableArray("parents", (Parcelable[]) list.toArray(new Parcelable[list.size()]));
            }
            bundle.putBundle("view_hierarchy", bundle2);
        }
    }
}
