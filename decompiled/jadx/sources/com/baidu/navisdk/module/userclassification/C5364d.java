package com.baidu.navisdk.module.userclassification;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5364d {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.d$a */
    public class a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC5362b f26211a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, InterfaceC5362b interfaceC5362b) {
            super(str);
            this.f26211a = interfaceC5362b;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5364d.this.m25716a(this.f26211a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25716a(InterfaceC5362b interfaceC5362b) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LocalUserClassConfigResource", "requestLocalInner --> callback = " + interfaceC5362b);
        }
        if (interfaceC5362b == null) {
            return;
        }
        JSONObject jSONObjectM25711d = C5363c.m25711d();
        if (jSONObjectM25711d == null) {
            C5363c.m25708b();
        }
        JSONObject jSONObjectM25710c = C5363c.m25710c();
        if (jSONObjectM25710c == null) {
            C5363c.m25703a();
            interfaceC5362b.mo25700a(10000, jSONObjectM25711d);
        } else if (!TextUtils.isEmpty(jSONObjectM25710c.optString("etag", ""))) {
            interfaceC5362b.mo25701a(jSONObjectM25710c, jSONObjectM25711d);
        } else {
            C5363c.m25703a();
            interfaceC5362b.mo25700a(20000, jSONObjectM25711d);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m25718a(Context context, String str, InterfaceC5362b interfaceC5362b) {
        C7424a.m39131a((AbstractRunnableC7425b) new a("LocalUserClassConfigResource::requestAllConfig", interfaceC5362b), 10002);
        return true;
    }
}
