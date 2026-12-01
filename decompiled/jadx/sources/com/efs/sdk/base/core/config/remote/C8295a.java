package com.efs.sdk.base.core.config.remote;

import android.text.TextUtils;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p239a.C8264a;
import com.efs.sdk.base.core.p239a.C8265b;
import com.efs.sdk.base.core.p239a.C8266c;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.p245a.C8314c;
import com.efs.sdk.base.core.util.p245a.C8315d;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

/* JADX INFO: renamed from: com.efs.sdk.base.core.config.remote.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8295a implements IConfigRefreshAction {

    /* JADX INFO: renamed from: com.efs.sdk.base.core.config.remote.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C8295a f40156a = new C8295a();
    }

    /* JADX INFO: renamed from: a */
    public static C8295a m43974a() {
        return a.f40156a;
    }

    @Override // com.efs.sdk.base.IConfigRefreshAction
    public final String refresh() {
        String str = "";
        if (!NetworkUtil.isConnected(ControllerCenter.getGlobalEnvStruct().mAppContext)) {
            Log.m44029i("efs.config", "Config refresh fail, network is disconnected.");
            return "";
        }
        String strM43991a = C8296b.m43978a().m43991a(true);
        C8266c c8266cM43920a = C8266c.m43920a();
        for (int i10 = 0; i10 < 3; i10++) {
            C8264a c8264aM43909a = C8264a.m43909a();
            String strM43922b = c8266cM43920a.m43922b();
            if (c8264aM43909a.f40056a) {
                Log.m44029i("efs.px.api", "get config from server, wpkHeader is ".concat(String.valueOf(strM43922b)));
            }
            String str2 = strM43991a + "/apm_cc";
            if (c8264aM43909a.f40056a) {
                Log.m44029i("efs.px.api", "get config from server, url is ".concat(str2));
            }
            HashMap map = new HashMap(1);
            map.put("wpk-header", strM43922b);
            C8314c c8314cM44060a = new C8315d(str2).m44063a(map).m44061a(C8265b.m43916a()).m44060a();
            c8314cM44060a.f40243a.f40240e = "get";
            HttpResponse httpResponseM44068a = c8314cM44060a.m44068a();
            if (httpResponseM44068a.succ) {
                str = httpResponseM44068a.data;
                break;
            }
            if (TextUtils.isEmpty(httpResponseM44068a.getBizCode()) || !"1000".equals(httpResponseM44068a.getBizCode())) {
                return "";
            }
        }
        Log.m44029i("efs.config", "config request succ, config is:\n ".concat(String.valueOf(str)));
        return str;
    }
}
