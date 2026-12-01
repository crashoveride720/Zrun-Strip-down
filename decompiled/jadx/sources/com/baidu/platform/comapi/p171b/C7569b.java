package com.baidu.platform.comapi.p171b;

import android.util.Log;
import com.baidu.mapsdkplatform.comapi.map.C4086e;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.NetworkUtil;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.base.networkdetect.NANetworkDetect;

/* JADX INFO: renamed from: com.baidu.platform.comapi.b.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7569b {

    /* JADX INFO: renamed from: a */
    private NANetworkDetect f36412a;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.b.b$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7569b.this.m40222a("netchanged");
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.b.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C7569b f36414a = new C7569b(null);
    }

    public /* synthetic */ C7569b(RunnableC7568a runnableC7568a) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m40222a(String str) {
        if (C4086e.m17735b() <= 0) {
            return;
        }
        Log.d("NetworkLogic", "NetworkDetect");
        if (this.f36412a == null) {
            this.f36412a = new NANetworkDetect();
        }
        String currentNetMode = NetworkUtil.getCurrentNetMode(JNIInitializer.getCachedContext());
        SysOSUtil.getInstance().updateNetType(currentNetMode);
        if (this.f36412a != null) {
            try {
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.object();
                try {
                    jsonBuilder.key("nettype").value(Integer.parseInt(currentNetMode));
                } catch (NumberFormatException unused) {
                    jsonBuilder.key("nettype").value(-1);
                }
                jsonBuilder.key("telecomtype").value(NetworkUtil.getNetworkOperatorType(JNIInitializer.getCachedContext()));
                jsonBuilder.key("triggerType").value(str);
                jsonBuilder.endObject();
                this.f36412a.m42467a(jsonBuilder.toString());
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40223b(String str) {
        Log.d("NetworkLogic", "onNetWorkChanged-" + str);
        SysOSUtil.getInstance().getNetType();
        if (str == null || str.equals(SysOSUtil.getInstance().getNetType())) {
            return;
        }
        MapTaskManager.getSingleThreadPool().submit(new a());
    }

    private C7569b() {
    }

    /* JADX INFO: renamed from: a */
    public static C7569b m40220a() {
        return b.f36414a;
    }
}
