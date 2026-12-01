package com.baidu.navisdk.p159ui.routeguide.control;

import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.voice.C5382a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.voice.C7097b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.y */
/* JADX INFO: loaded from: classes3.dex */
public class C6829y {

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.y$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f32426a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ VoiceInterfaceImplProxy f32427b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6829y c6829y, String str, String str2, String str3, VoiceInterfaceImplProxy voiceInterfaceImplProxy) {
            super(str, str2);
            this.f32426a = str3;
            this.f32427b = voiceInterfaceImplProxy;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("voice_page", "showSwitchCloudVoiceGuide()->");
            }
            if (C6828x.m34987a().m35278e(113).m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_asr_normal)).m35916c(this.f32426a).mo23955g()) {
                this.f32427b.setCloudDefaultTTSSwitchNotificationShow(true);
                return null;
            }
            if (!enumC7268i.m38120d()) {
                return null;
            }
            enumC7268i.m38122e("voice_page", "showSwitchCloudVoiceGuide()->result = false!");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m34988a() {
        boolean zM37881a = C7097b.m37881a(C7097b.m37880a());
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGVoiceController", "checkHasNewVoice-> hasNewVoice= " + zM37881a);
        }
        if (zM37881a) {
            C7411b.m39083r().m39087a("3.12.1.7", "1", null, null);
            BNCommSettingManager.getInstance().setVoiceBtnNeedNewTag(true);
            BNCommSettingManager.getInstance().setMoreBtnNeedNewTag(true);
        }
        return zM37881a;
    }

    /* JADX INFO: renamed from: b */
    public void m34989b() {
        C5382a c5382aM23198b = C5044f.m23195c().m23198b();
        if (c5382aM23198b == null || !c5382aM23198b.m25831a()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("showBusinessVoiceRecommend return false!mVoiceRecommendModel=");
                sb2.append(c5382aM23198b != null ? c5382aM23198b.toString() : null);
                enumC7268i.m38122e("voice_page", sb2.toString());
                return;
            }
            return;
        }
        if (!C6823s.m34780f0().m34878b(104)) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("voice_page", "showBusinessVoiceRecommend allowOperableNotificationShow return false!");
                return;
            }
            return;
        }
        if (!C6784b.m34169g0().m34171A()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("voice_page", "showBusinessVoiceRecommend !BNavigator.getInstance().hasCalcRouteOk() return false!");
                return;
            }
            return;
        }
        if (BNSettingManager.getHasVoiceRecommendClicked()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("voice_page", "showBusinessVoiceRecommend getHasVoiceRecommendClicked return false!");
                return;
            }
            return;
        }
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null && c4927f.m22505f() != 0) {
            EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e("voice_page", "showBusinessVoiceRecommend NE_Navi_Type_China return false!");
                return;
            }
            return;
        }
        if (BNSettingManager.getVoiceRecommendNotificationShowCnt() >= c5382aM23198b.m25847i()) {
            EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
            if (enumC7268i6.m38120d()) {
                enumC7268i6.m38122e("voice_page", "showBusinessVoiceRecommend mVoiceShowTime return false!");
                return;
            }
            return;
        }
        ArrayList<String> arrayList = new ArrayList();
        String strM25832b = c5382aM23198b.m25832b();
        if (!C7283p0.m38228d(strM25832b)) {
            String[] strArrSplit = strM25832b.split(SystemInfoUtil.COMMA);
            if (strArrSplit.length > 0) {
                arrayList.addAll(Arrays.asList(strArrSplit));
            }
        }
        if (!arrayList.contains(c5382aM23198b.m25849k())) {
            arrayList.add(c5382aM23198b.m25849k());
        }
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        for (String str : arrayList) {
            if (voiceInterfaceImplProxyM21165o != null && voiceInterfaceImplProxyM21165o.isTaskDownloadFinish(str)) {
                EnumC7268i enumC7268i7 = EnumC7268i.PRO_NAV;
                if (enumC7268i7.m38120d()) {
                    enumC7268i7.m38122e("voice_page", "showBusinessVoiceRecommend" + str + "已经下载, return false!");
                    return;
                }
                return;
            }
        }
        arrayList.clear();
        String strM25835c = c5382aM23198b.m25835c();
        if (!C7283p0.m38228d(strM25835c)) {
            String[] strArrSplit2 = strM25835c.split(SystemInfoUtil.COMMA);
            if (strArrSplit2.length > 0) {
                arrayList.addAll(Arrays.asList(strArrSplit2));
            }
        }
        String currentVoice = voiceInterfaceImplProxyM21165o != null ? voiceInterfaceImplProxyM21165o.getCurrentVoice() : null;
        if (!C7283p0.m38228d(currentVoice) && !arrayList.isEmpty()) {
            for (String str2 : arrayList) {
                if (currentVoice.equals(str2)) {
                    EnumC7268i enumC7268i8 = EnumC7268i.PRO_NAV;
                    if (enumC7268i8.m38120d()) {
                        enumC7268i8.m38122e("voice_page", "showBusinessVoiceRecommend" + str2 + "正在使用, return false!");
                        return;
                    }
                    return;
                }
            }
        }
        C6823s.m34780f0().m34837a(c5382aM23198b.m25837d(), c5382aM23198b.m25841f(), c5382aM23198b.m25843g(), c5382aM23198b.m25848j(), c5382aM23198b.m25849k(), c5382aM23198b.m25845h());
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m29104a(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34990c() {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o == null) {
            return;
        }
        String currentVoice = voiceInterfaceImplProxyM21165o.getCurrentVoice();
        if (voiceInterfaceImplProxyM21165o.isUsedNormalVoice()) {
            return;
        }
        String downloadedVoiceOuterBeanName = voiceInterfaceImplProxyM21165o.getDownloadedVoiceOuterBeanName(currentVoice);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("voice_page-BNVoiceManager", "showSwitchCloudVoiceGuide-> taskId= " + currentVoice + ", name= " + downloadedVoiceOuterBeanName);
        }
        if (C7283p0.m38228d(downloadedVoiceOuterBeanName)) {
            return;
        }
        C7418c.m39119a().mo39124a(new a(this, C6829y.class.getSimpleName(), null, downloadedVoiceOuterBeanName + "设置成功", voiceInterfaceImplProxyM21165o), new C7420e(99, 0), 5000L);
    }
}
