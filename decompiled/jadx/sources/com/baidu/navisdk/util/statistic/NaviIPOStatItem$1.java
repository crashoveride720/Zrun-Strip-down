package com.baidu.navisdk.util.statistic;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: loaded from: classes3.dex */
class NaviIPOStatItem$1 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C7399l f35311a;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            if (intent.getIntExtra("status", 1) == 2) {
                if (!this.f35311a.f35460b) {
                    this.f35311a.f35460b = true;
                }
                LogUtil.m37974e(C7399l.f35458c, "startStat battery has charge  :" + this.f35311a.f35460b);
            }
            C7399l c7399l = this.f35311a;
            c7399l.f35459a = c7399l.m38992a(intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0), intent.getIntExtra("scale", 100));
        }
    }
}
