package com.efs.sdk.base.core.p239a;

import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p244d.C8302b;
import com.efs.sdk.base.core.p244d.C8306f;
import com.efs.sdk.base.core.util.concurrent.InterfaceC8320c;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;
import java.util.Map;

/* JADX INFO: renamed from: com.efs.sdk.base.core.a.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8265b extends AbsHttpListener {

    /* JADX INFO: renamed from: com.efs.sdk.base.core.a.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C8265b f40058a = new C8265b(0);
    }

    public /* synthetic */ C8265b(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    private static void m43917a(HttpResponse httpResponse) {
        C8306f.a.f40205a.m44016a(String.valueOf(httpResponse.getHttpCode()), httpResponse.getBizCode(), httpResponse.getReqUrl());
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onError(HttpResponse httpResponse) {
        if (httpResponse == null) {
            return;
        }
        m43917a(httpResponse);
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onSuccess(HttpResponse httpResponse) {
        m43917a(httpResponse);
        if (((Map) httpResponse.extra).containsKey("cver")) {
            String str = (String) ((Map) httpResponse.extra).get("cver");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int i10 = Integer.parseInt(str);
            C8306f c8306f = C8306f.a.f40205a;
            if (c8306f.f40202b == null || !ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                return;
            }
            C8302b c8302b = new C8302b("efs_core", "config_coverage", c8306f.f40201a.f40195c);
            c8302b.put("cver", Integer.valueOf(i10));
            c8306f.f40202b.send(c8302b);
        }
    }

    private C8265b() {
    }

    /* JADX INFO: renamed from: a */
    public static C8265b m43916a() {
        return a.f40058a;
    }

    @Override // com.efs.sdk.base.core.util.concurrent.InterfaceC8319b
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo43918a(InterfaceC8320c<HttpResponse> interfaceC8320c, HttpResponse httpResponse) {
        HttpResponse httpResponse2 = httpResponse;
        if (httpResponse2 != null) {
            C8264a.m43909a();
            C8264a.m43911a(httpResponse2);
        }
    }
}
