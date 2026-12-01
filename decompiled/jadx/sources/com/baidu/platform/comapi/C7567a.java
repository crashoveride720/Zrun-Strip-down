package com.baidu.platform.comapi;

import android.content.Context;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4077a;
import com.baidu.platform.comapi.p176d.C7603a;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.engine.NAEngine;

/* JADX INFO: renamed from: com.baidu.platform.comapi.a */
/* JADX INFO: loaded from: classes3.dex */
class C7567a {

    /* JADX INFO: renamed from: a */
    static boolean f36410a = false;

    /* JADX INFO: renamed from: b */
    private NAEngine f36411b;

    /* JADX INFO: renamed from: a */
    public boolean m40217a(Context context) {
        f36410a = false;
        this.f36411b = new NAEngine();
        boolean zM42476a = NAEngine.m42476a(context, null);
        if (OpenLogUtil.isMapLogEnable()) {
            C4077a.m17512a().m17515a("initEngine isEngineSuccess = " + zM42476a);
        }
        if (zM42476a) {
            return zM42476a;
        }
        C7603a.m40652a().m40654a("engine_init_failed");
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m40219b(Context context) {
        boolean zInitLongLinkClient = NAEngine.initLongLinkClient();
        if (zInitLongLinkClient) {
            return zInitLongLinkClient;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m40218b() {
        f36410a = false;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m40216a() {
        if (f36410a) {
            m40218b();
        }
        MessageProxy.destroy();
        NAEngine.m42479c();
        if (this.f36411b != null) {
            this.f36411b = null;
        }
    }
}
