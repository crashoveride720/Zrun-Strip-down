package com.baidu.navisdk.ugc.https;

import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.umeng.analytics.pro.C11791bd;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6513a {

    /* JADX INFO: renamed from: a */
    public static final C6513a f30593a = new C6513a();

    private C6513a() {
    }

    /* JADX INFO: renamed from: a */
    public final void m32353a(String str, InterfaceC6515c interfaceC6515c) {
        str.getClass();
        interfaceC6515c.getClass();
        C6521f c6521fM32421f = C6521f.m32421f();
        c6521fM32421f.m32449j(1);
        c6521fM32421f.m32440e(str);
        C7328b.m38537a().mo18694b(C7326b.m38528d().m38534b("getVideoInfo"), c6521fM32421f.m32429a(C11791bd.f66937j, "68abf9193052dd98481f3b7ab84317c4"), new a(interfaceC6515c), null);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.a$a */
    public static final class a extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6515c f30594a;

        public a(InterfaceC6515c interfaceC6515c) {
            this.f30594a = interfaceC6515c;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            JSONObject jSONObjectOptJSONObject;
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetailsHttp", "live request onSuccess,statusCode = " + i10 + ", responseString = " + str);
            }
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errno")) {
                if (jSONObject.optInt("errno") != 0) {
                    this.f30594a.mo31796a(str);
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "网络请求成功，返回失败");
                } else {
                    if (!jSONObject.has("data") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
                        return;
                    }
                    this.f30594a.mo31797a(jSONObjectOptJSONObject);
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetailsHttp", "live request onFailure,statusCode = " + i10 + ", responseString = " + str);
            }
            this.f30594a.mo31796a(str);
        }
    }
}
