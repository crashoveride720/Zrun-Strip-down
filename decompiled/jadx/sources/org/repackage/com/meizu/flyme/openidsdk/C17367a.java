package org.repackage.com.meizu.flyme.openidsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: org.repackage.com.meizu.flyme.openidsdk.a */
/* JADX INFO: loaded from: classes6.dex */
final class C17367a extends BroadcastReceiver {
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        OpenId openId;
        if (context == null || intent == null) {
            return;
        }
        boolean zContains = false;
        int intExtra = intent.getIntExtra("openIdNotifyFlag", 0);
        C17368b.m84846a("shouldUpdateId, notifyFlag : ".concat(String.valueOf(intExtra)));
        if (intExtra == 1) {
            if (TextUtils.equals(intent.getStringExtra("openIdPackage"), context.getPackageName())) {
                zContains = true;
            }
        } else if (intExtra == 2) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("openIdPackageList");
            if (stringArrayListExtra != null) {
                zContains = stringArrayListExtra.contains(context.getPackageName());
            }
        } else if (intExtra == 0) {
            zContains = true;
        }
        if (zContains) {
            String stringExtra = intent.getStringExtra("openIdType");
            C17368b c17368bM84845a = C17368b.m84845a();
            if ("oaid".equals(stringExtra)) {
                openId = c17368bM84845a.f88629b;
            } else if ("vaid".equals(stringExtra)) {
                openId = c17368bM84845a.f88631d;
            } else if ("aaid".equals(stringExtra)) {
                openId = c17368bM84845a.f88630c;
            } else {
                openId = "udid".equals(stringExtra) ? c17368bM84845a.f88628a : null;
            }
            if (openId == null) {
                return;
            }
            openId.m84831b();
        }
    }
}
