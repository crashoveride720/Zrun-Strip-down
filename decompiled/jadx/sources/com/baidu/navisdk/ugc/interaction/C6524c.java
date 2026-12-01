package com.baidu.navisdk.ugc.interaction;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.cmdrequest.C4526b;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.InterfaceC4527c;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.module.longlink.InterfaceC5107a;
import com.baidu.navisdk.module.longlink.JNILonglinkControl;
import com.baidu.navisdk.module.ugc.eventdetails.control.C5360a;
import com.baidu.navisdk.ugc.report.data.datarepository.C6561c;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.interaction.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6524c implements InterfaceC5107a {

    /* JADX INFO: renamed from: a */
    private final C6522a f30638a;

    /* JADX INFO: renamed from: b */
    private Handler f30639b;

    /* JADX INFO: renamed from: c */
    private int f30640c;

    /* JADX INFO: renamed from: d */
    private String f30641d;

    /* JADX INFO: renamed from: e */
    private d f30642e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6523b f30643f;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.interaction.c$a */
    public class a implements CmdGeneralHttpRequestFunc.InterfaceC4532b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f30644a;

        public a(int i10) {
            this.f30644a = i10;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        /* JADX INFO: renamed from: a */
        public void mo20083a(byte[] bArr) {
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public List<InterfaceC7339m> getRequestParams() {
            return C6524c.this.m32497d(this.f30644a);
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public int getRequestType() {
            return 1;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7326b.m38528d().m38534b("ugcInteractionClick");
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public boolean parseResponseJSON(JSONObject jSONObject) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.interaction.c$b */
    public class b extends HandlerC7426a {
        public b(C6524c c6524c, String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Interaction", "onMessage msg:" + message.toString());
            }
            if (message.what == 1 && message.arg1 == 0) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_Interaction", "click report callback success");
                } else {
                    enumC7268i.m38122e("UgcModule_Interaction", "click report callback failed");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.interaction.c$c */
    public class c implements InterfaceC6523b {
        public c() {
        }

        @Override // com.baidu.navisdk.ugc.interaction.InterfaceC6523b
        /* JADX INFO: renamed from: a */
        public void mo32480a(int i10) {
            if (i10 == 1) {
                C6524c.this.m32499e();
            } else if (i10 == 3) {
                C6524c.this.m32503g();
            }
            C6524c.this.m32500e(2);
        }

        @Override // com.baidu.navisdk.ugc.interaction.InterfaceC6523b
        /* JADX INFO: renamed from: b */
        public void mo32481b(int i10) {
            C6524c.this.m32489b(2);
            C6524c.this.m32500e(1);
        }

        @Override // com.baidu.navisdk.ugc.interaction.InterfaceC6523b
        /* JADX INFO: renamed from: c */
        public void mo32482c(int i10) {
            C6524c.this.m32489b(0);
            C6524c.this.m32500e(3);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.interaction.c$d */
    public static abstract class d {
        /* JADX INFO: renamed from: a */
        public abstract void mo32506a(String str, Bundle bundle);

        /* JADX INFO: renamed from: a */
        public abstract boolean mo32507a();

        /* JADX INFO: renamed from: a */
        public abstract boolean mo32508a(String str, String str2, int i10, InterfaceC6523b interfaceC6523b);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.interaction.c$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        private static final C6524c f30647a = new C6524c(null);
    }

    private C6524c() {
        this.f30640c = 0;
        this.f30638a = new C6522a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m32489b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Interaction", "asyncReportUserClickTipsStatus clickStatus:" + i10 + ",isReportServer: " + this.f30638a.f30636f);
        }
        C6522a c6522a = this.f30638a;
        if (c6522a.f30636f) {
            return;
        }
        c6522a.f30636f = true;
        m32488b();
        C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC, 7, this.f30639b, 1, 2000);
        CmdGeneralHttpRequestFunc.m20079a(c4538i, new a(i10));
        C4526b.m20057a().m20064a(c4538i);
    }

    /* JADX INFO: renamed from: c */
    private void m32496c(String str) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Interaction", "unregisterPushListener --1 moduleName: " + str + ",mPage:" + this.f30640c + ",mCurrentModuleName: " + this.f30641d);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JNILonglinkControl.getInstance().unRegisterLongLink(new JNILonglinkControl.C5106c(1, str));
        this.f30642e = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public List<InterfaceC7339m> m32497d(int i10) {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(new C7336j("cuid", C7261e0.m38054e()));
        arrayList.add(new C7336j("sv", C7261e0.m38065k()));
        arrayList.add(new C7336j(C11807bt.f67116x, String.valueOf(0)));
        arrayList.add(new C7336j("event_id", this.f30638a.f30632b));
        arrayList.add(new C7336j("flag", String.valueOf(i10)));
        C7325a.m38526a(arrayList);
        arrayList.add(new C7336j(HttpConstants.SIGN, JNITrajectoryControl.sInstance.getUrlParamsSign(C5042d.m23170a(arrayList))));
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Interaction", "reportUserClickTipsStatus request params: " + Arrays.toString(arrayList.toArray()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m32499e() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Interaction", "showNavingDetailView mPage: " + C5360a.m25693a(this.f30640c));
        }
        Bundle bundleM32483a = m32483a(this.f30638a);
        d dVar = this.f30642e;
        if (dVar != null) {
            dVar.mo32506a(this.f30638a.f30631a, bundleM32483a);
        }
        m32489b(1);
    }

    /* JADX INFO: renamed from: f */
    private void m32502f() {
        boolean zMo32508a;
        EnumC7268i.UGC.m38120d();
        if (this.f30642e != null) {
            m32494c();
            d dVar = this.f30642e;
            C6522a c6522a = this.f30638a;
            zMo32508a = dVar.mo32508a(null, c6522a.f30635e, C6561c.m32720a(c6522a.f30633c, true), this.f30643f);
        } else {
            zMo32508a = false;
        }
        if (zMo32508a) {
            C7411b.m39083r().m39087a("3.u.b.1", "1", null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m32503g() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Interaction", "showRouteResultDetailView mPage: " + C5360a.m25693a(this.f30640c));
        }
        Bundle bundleM32483a = m32483a(this.f30638a);
        d dVar = this.f30642e;
        if (dVar != null) {
            dVar.mo32506a(this.f30638a.f30631a, bundleM32483a);
        }
        m32489b(1);
    }

    @Override // com.baidu.navisdk.module.longlink.InterfaceC5107a
    /* JADX INFO: renamed from: a */
    public void mo23445a(String str, int i10, boolean z10, String str2) {
        d dVar;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Interaction", "onSuccess moduleName: " + str + ",content:" + str2 + ", msgID:" + i10 + ", isPush:" + z10 + ",mPage:" + this.f30640c + ",mCurrentModuleName: " + this.f30641d);
        }
        if (!TextUtils.isEmpty(str) && str.equals(this.f30641d) && (dVar = this.f30642e) != null && dVar.mo32507a()) {
            this.f30638a.m32478a(str2);
            C6522a c6522a = this.f30638a;
            c6522a.f30637g = m32501f(c6522a.f30637g);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Interaction", "Push data: " + this.f30638a + ", mPage: " + this.f30640c);
            }
            if (this.f30638a.m32479b() && this.f30638a.f30637g == this.f30640c) {
                m32487a(str2);
            }
        }
        C7411b.m39083r().m39087a("3.u.b.3", "" + this.f30640c, null, null);
    }

    public /* synthetic */ C6524c(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: f */
    private int m32501f(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 != 2) {
            return i10 != 3 ? -1 : 2;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m32500e(int i10) {
        int i11 = this.f30640c;
        if (i11 != 0) {
            C7411b.m39083r().m39087a("3.u.b.2", "" + i11, "" + i10, null);
        }
    }

    /* JADX INFO: renamed from: c */
    private String m32493c(int i10) {
        if (i10 == 1) {
            return "Naving";
        }
        if (i10 == 2) {
            return "LightNav";
        }
        if (i10 != 3) {
            return null;
        }
        return "RouteResult";
    }

    /* JADX INFO: renamed from: c */
    private void m32494c() {
        if (this.f30643f == null) {
            this.f30643f = new c();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m32488b() {
        if (this.f30639b == null) {
            this.f30639b = new b(this, "UgcInteraction");
        }
    }

    @Override // com.baidu.navisdk.module.longlink.InterfaceC5107a
    /* JADX INFO: renamed from: b */
    public void mo23446b(String str, int i10, boolean z10, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Interaction", "onSuccess moduleName: " + str + ",content:" + str2 + ", msgID:" + i10 + ", isPush:" + z10 + ",mPage:" + this.f30640c + ",mCurrentModuleName: " + this.f30641d);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m32492b(String str) {
        d dVar = this.f30642e;
        boolean zMo32508a = false;
        if (dVar != null && dVar.mo32507a()) {
            m32494c();
            d dVar2 = this.f30642e;
            C6522a c6522a = this.f30638a;
            zMo32508a = dVar2.mo32508a(str, c6522a.f30635e, C6561c.m32720a(c6522a.f30633c, false), this.f30643f);
        }
        if (zMo32508a) {
            C7411b.m39083r().m39087a("3.u.b.1", "3", null, null);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m32498d() {
        C7411b.m39083r().m39087a("3.u.b.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static C6524c m32484a() {
        return e.f30647a;
    }

    /* JADX INFO: renamed from: a */
    private Bundle m32483a(C6522a c6522a) {
        Bundle bundle = new Bundle();
        bundle.putInt(MapParams.PanoramaKeys.EVENT_TYPE, c6522a.f30633c);
        bundle.putInt("page", this.f30640c);
        bundle.putInt("source", 7);
        bundle.putInt("inter_role", c6522a.f30634d);
        bundle.putInt("onroute", c6522a.f30634d != 2 ? 0 : 2);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public void m32505a(int i10, d dVar) {
        int iM32501f = m32501f(i10);
        this.f30640c = iM32501f;
        String strM32493c = m32493c(iM32501f);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Interaction", "registerPushListener moduleName: " + strM32493c + ",mPage:" + this.f30640c + ",mCurrentModuleName: " + this.f30641d);
        }
        JNILonglinkControl.getInstance().registerLongLink(new JNILonglinkControl.C5106c(1, strM32493c), this);
        this.f30641d = strM32493c;
        this.f30642e = dVar;
    }

    /* JADX INFO: renamed from: a */
    public void m32504a(int i10) {
        String strM32493c = m32493c(m32501f(i10));
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Interaction", "unregisterPushListener --0 moduleName: " + strM32493c + ",mPage:" + this.f30640c + ",mCurrentModuleName: " + this.f30641d);
        }
        m32496c(strM32493c);
    }

    /* JADX INFO: renamed from: a */
    private void m32487a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Interaction", "showNoticeTipsView mPage: " + C5360a.m25693a(this.f30640c));
        }
        int i10 = this.f30640c;
        if (i10 == 1) {
            m32502f();
        } else if (i10 == 2) {
            m32498d();
        } else {
            if (i10 != 3) {
                return;
            }
            m32492b(str);
        }
    }
}
