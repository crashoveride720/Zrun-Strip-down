package com.baidu.navisdk.module.cloudconfig;

import android.text.TextUtils;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.diyspeak.InterfaceC4686b;
import com.baidu.navisdk.framework.interfaces.locationshare.InterfaceC4706a;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.carlife.C5006a;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.module.routepreference.C5271i;
import com.baidu.navisdk.p159ui.voice.C7096a;
import com.baidu.navisdk.p159ui.widget.debug.BNDebugModelDialog;
import com.baidu.navisdk.poisearch.C5414e;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.skyeye.C6434b;
import com.baidu.navisdk.skyeye.event.C6436a;
import com.baidu.navisdk.ugc.report.data.datarepository.C6562d;
import com.baidu.navisdk.ugc.utils.C6619j;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.yellowtipdata.model.C7488a;
import com.baidu.navisdk.yellowtipdata.model.C7489b;
import com.baidu.navisdk.yellowtipdata.model.C7490c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5033b implements InterfaceC5046h {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.b$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C5033b.this.m23120c();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.b$b */
    public class b extends AbstractC7421f<String, String> {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C5033b.this.m23117a();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23117a() {
        if (!C5044f.m23195c().f24119c.f24264L) {
            BNDebugModelDialog.resetDebugStatus();
        }
        C5256l.m25012f().m25018e();
        C6562d.m32736h().m32747g();
        C7490c.m39542c().m39554b();
        C5231f.m24805o().mo24783b();
        LogUtil.m37974e(AbstractCallableC7422g.TAG, "informModulesAftUpdate-> mCommonConfig.engineStr= " + C5044f.m23195c().f24119c.f24299k);
        if (!TextUtils.isEmpty(C5044f.m23195c().f24119c.f24299k)) {
            JNIGuidanceControl.getInstance().setCloudControlCommand(C5044f.m23195c().f24119c.f24299k);
        }
        if (!BNSettingManager.hasDestParkClicked()) {
            BNSettingManager.setPrefParkSearch(C5044f.m23195c().f24119c.f24254B);
        }
        C5044f.r rVar = C5044f.m23195c().f24125f;
        if (rVar != null) {
            InterfaceC4686b interfaceC4686bM37989c = C7255b0.m37989c();
            if (interfaceC4686bM37989c != null) {
                interfaceC4686bM37989c.mo21174a(rVar.f24378c);
            } else {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("diySpeakManager", " cloud result diySpeakManager == null");
                }
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38108a("diySpeakManager null", new Exception());
                }
            }
        }
        InterfaceC4706a interfaceC4706aM21159i = C4678c.m21147p().m21159i();
        if (interfaceC4706aM21159i != null && BNSettingManager.isLocationShareUsing() && !interfaceC4706aM21159i.m21237f()) {
            interfaceC4706aM21159i.m21242k();
        }
        C4547a.getInstance().m20137b(C5044f.m23195c().f24119c.f24266N);
        C7096a.f34597a.m37879a(C5044f.m23195c().f24119c.f24273U);
        C6434b.m31382a().m21403a(new C6436a());
        C5006a.m22909d().m22912a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m23120c() {
        C6619j.m33288c();
        if (!C5044f.m23195c().f24119c.f24264L) {
            C5044f.m23195c().f24119c.f24324x = false;
        }
        C6433a.m31364m().m31370b();
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        InterfaceC4733n interfaceC4733nMo21250c0 = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21250c0() : null;
        if (interfaceC4733nMo21250c0 != null) {
            interfaceC4733nMo21250c0.mo21345b(C5044f.m23195c().f24119c.f24270R);
        }
    }

    @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5046h
    /* JADX INFO: renamed from: b */
    public void mo23122b() {
        C7418c.m39119a().mo18732a((AbstractC7421f) new a("onCloudConfigUpdate main", null), new C7420e(99, 1));
        C7418c.m39119a().mo39126c(new b("onCloudConfigUpdate thread", null), new C7420e(99, 1));
    }

    @Override // com.baidu.navisdk.module.cloudconfig.InterfaceC5046h
    /* JADX INFO: renamed from: a */
    public void mo23121a(JSONObject jSONObject) {
        C7490c.m39542c().m39551a(jSONObject);
        C7489b.f35884a.m39518a(jSONObject);
        C7488a.f35858a.m39509a(jSONObject);
        C5414e.m26032a(jSONObject);
        try {
            C6562d.m32736h().m32740a(jSONObject);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (C5271i.m25081i().m25086a(jSONObject)) {
            C5271i.m25081i().m25085a();
        }
        try {
            C5271i.m25081i().m25089b(jSONObject);
        } catch (Exception e11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "driving habit," + e11);
                e11.printStackTrace();
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("statistics_config");
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(AbstractCallableC7422g.TAG, "parseUgcDataJSON statisticsConfigJson: " + jSONObjectOptJSONObject.toString());
        }
        C4591b.m20535f().m20546a(jSONObjectOptJSONObject);
    }
}
