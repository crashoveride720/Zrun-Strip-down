package com.baidu.navisdk.util.statistic;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: loaded from: classes3.dex */
class NaviStatItem$1 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C7400m f35312a;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            if (intent.getIntExtra("status", 1) == 2) {
                if (!this.f35312a.f35464b) {
                    this.f35312a.f35464b = true;
                }
                LogUtil.m37974e(C7400m.f35461c, "startStat battery has charge  :" + this.f35312a.f35464b);
            }
            C7400m c7400m = this.f35312a;
            c7400m.f35463a = c7400m.m38998a(intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0), intent.getIntExtra("scale", 100));
        }
    }
}
