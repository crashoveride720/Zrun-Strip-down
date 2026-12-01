package com.efs.sdk.base.core.p239a;

import android.os.Message;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.efs.sdk.base.core.config.remote.C8296b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p240b.HandlerC8270c;
import com.efs.sdk.base.core.p244d.C8306f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.InterfaceC8320c;
import com.efs.sdk.base.core.util.p245a.C8313b;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;
import java.util.Map;

/* JADX INFO: renamed from: com.efs.sdk.base.core.a.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C8267d extends AbsHttpListener {

    /* JADX INFO: renamed from: com.efs.sdk.base.core.a.d$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C8267d f40074a = new C8267d(0);
    }

    public /* synthetic */ C8267d(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    private static void m43924a(HttpResponse httpResponse) {
        String str;
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (httpResponse == null) {
                str = "upload result : false";
            } else {
                str = "upload result : " + httpResponse.succ + ", resp is " + httpResponse.toString();
            }
            Log.m44029i("efs.px.api", str);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m43925b(HttpResponse httpResponse) {
        C8306f.a.f40205a.m44016a(String.valueOf(httpResponse.getHttpCode()), httpResponse.getBizCode(), httpResponse.getReqUrl());
    }

    /* JADX INFO: renamed from: c */
    private static void m43926c(HttpResponse httpResponse) {
        int i10;
        if (((Map) httpResponse.extra).containsKey("cver")) {
            String str = (String) ((Map) httpResponse.extra).get("cver");
            if (!TextUtils.isEmpty(str) && (i10 = Integer.parseInt(str)) > C8296b.m43978a().f40160d.mConfigVersion) {
                C8296b.m43978a().m43992a(i10);
            }
        }
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onError(HttpResponse httpResponse) {
        m43924a(httpResponse);
        if (httpResponse == null) {
            return;
        }
        m43925b(httpResponse);
        m43926c(httpResponse);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onSuccess(HttpResponse httpResponse) {
        int i10;
        if (!((Map) httpResponse.extra).containsKey("flow_limit") || !Boolean.FALSE.toString().equals(((Map) httpResponse.extra).get("flow_limit"))) {
            String str = ((Map) httpResponse.extra).containsKey("type") ? (String) ((Map) httpResponse.extra).get("type") : "";
            if (((Map) httpResponse.extra).containsKey(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE)) {
                String str2 = (String) ((Map) httpResponse.extra).get(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
                if (TextUtils.isEmpty(str2)) {
                    i10 = 0;
                } else {
                    i10 = Integer.parseInt(str2);
                }
            } else {
                i10 = 0;
            }
            HandlerC8270c handlerC8270cM43930a = HandlerC8270c.m43930a();
            Message messageObtain = Message.obtain();
            messageObtain.what = 0;
            messageObtain.obj = str;
            messageObtain.arg1 = i10;
            handlerC8270cM43930a.sendMessage(messageObtain);
        }
        m43925b(httpResponse);
        C8306f.a.f40205a.f40203c.f40196b.incrementAndGet();
        m43926c(httpResponse);
        m43924a(httpResponse);
    }

    private C8267d() {
    }

    /* JADX INFO: renamed from: a */
    public static C8267d m43923a() {
        return a.f40074a;
    }

    @Override // com.efs.sdk.base.core.util.concurrent.InterfaceC8319b
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo43918a(InterfaceC8320c<HttpResponse> interfaceC8320c, HttpResponse httpResponse) {
        HttpResponse httpResponse2 = httpResponse;
        if (httpResponse2 != null) {
            C8313b c8313b = (C8313b) interfaceC8320c;
            ((Map) httpResponse2.extra).putAll(c8313b.f40241f);
            c8313b.f40241f.clear();
            C8264a.m43909a();
            C8264a.m43911a(httpResponse2);
        }
    }
}
