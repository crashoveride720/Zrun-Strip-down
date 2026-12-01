package com.baidu.navisdk.p159ui.routeguide.control;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.entity.p068pb.UgcEventDynamicInfo;
import com.baidu.entity.pb.UgcEventInquiryConfig;
import com.baidu.entity.pb.UgcEventPanelButtonConfig;
import com.baidu.entity.pb.UgcEventPanelConfig;
import com.baidu.entity.pb.UgcEventVoiceConfig;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4346d;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.asr.query.C4355a;
import com.baidu.navisdk.bluetooth.C4518b;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6738a;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i;
import com.baidu.navisdk.p159ui.routeguide.model.C6934e;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.utils.C7055g;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.ugc.eventdetails.control.C6485d;
import com.baidu.navisdk.ugc.eventdetails.model.C6494d;
import com.baidu.navisdk.ugc.https.C6520e;
import com.baidu.navisdk.ugc.https.InterfaceC6515c;
import com.baidu.navisdk.ugc.replenishdetails.C6553f;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a;
import com.baidu.navisdk.ugc.utils.C6610a;
import com.baidu.navisdk.ugc.utils.C6616g;
import com.baidu.navisdk.ugc.utils.C6617h;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.InterfaceC7338l;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comjni.tools.ProtobufUtils;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.protobuf.micro.MessageMicro;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6801b {

    /* JADX INFO: renamed from: o */
    private static C6801b f32203o;

    /* JADX INFO: renamed from: a */
    private WeakReference<List<String>> f32204a;

    /* JADX INFO: renamed from: b */
    private List<String> f32205b;

    /* JADX INFO: renamed from: c */
    private boolean f32206c;

    /* JADX INFO: renamed from: j */
    UgcEventDynamicInfo f32213j;

    /* JADX INFO: renamed from: k */
    public C1014a0<C6494d> f32214k;

    /* JADX INFO: renamed from: l */
    public InterfaceC1017b0<C6494d> f32215l;

    /* JADX INFO: renamed from: m */
    public InterfaceC1017b0<C6494d> f32216m;

    /* JADX INFO: renamed from: d */
    private boolean f32207d = false;

    /* JADX INFO: renamed from: e */
    public int f32208e = 0;

    /* JADX INFO: renamed from: f */
    private final BNDynamicOverlay f32209f = BNMapController.getDynamicOverlay();

    /* JADX INFO: renamed from: g */
    C6569a f32210g = new C6569a();

    /* JADX INFO: renamed from: h */
    Bundle f32211h = new Bundle();

    /* JADX INFO: renamed from: i */
    HashMap<String, String> f32212i = new HashMap<>();

    /* JADX INFO: renamed from: n */
    public C6494d f32217n = new C6494d();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$h */
    public class h implements InterfaceC1017b0<C6494d> {
        public h() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C6494d c6494d) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "livedata : voice observer show and broadcast");
            }
            C6801b.this.m34368a(TextUtils.isEmpty(c6494d.f30161a) ? JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_event_verify_success) : c6494d.f30161a, TextUtils.isEmpty(c6494d.f30162b) ? JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_event_verify_success) : c6494d.f30162b, true);
            C6801b.this.f32214k.removeObserver(this);
            C6801b.this.f32214k = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$i */
    public class i implements InterfaceC1017b0<C6494d> {
        public i() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C6494d c6494d) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "livedata : panel observer show and broadcast");
            }
            C6801b.this.m34368a(TextUtils.isEmpty(c6494d.f30161a) ? JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_event_verify_success) : c6494d.f30161a, TextUtils.isEmpty(c6494d.f30162b) ? JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_event_verify_success) : c6494d.f30162b, false);
            C6801b.this.f32214k.removeObserver(this);
            C6801b.this.f32214k = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$m */
    public class m extends AbstractC6576a {
        public m(C6801b c6801b, int i10) {
            super(i10);
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a, com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31796a(String str) {
            super.mo31796a(str);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "reason = " + str);
            }
            TTSPlayerControl.playXDTTSText(JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_fail), 0);
        }
    }

    private C6801b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m34377b(int i10, String str) {
        ArrayList arrayList = new ArrayList();
        if (i10 == 5012) {
            String string = JarUtils.getResources().getString(C4662R.string.nsdk_ugc_internal_gate);
            String string2 = JarUtils.getResources().getString(C4662R.string.nsdk_ugc_closed_gate);
            String string3 = JarUtils.getResources().getString(C4662R.string.nsdk_ugc_unidirectional_gate);
            C6888i.k kVar = new C6888i.k(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_ugc_internal_gate), (String) null, string);
            C6888i.k kVar2 = new C6888i.k(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_ugc_closed_gate), (String) null, string2);
            C6888i.k kVar3 = new C6888i.k(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_ugc_unidirectional_gate), (String) null, string3);
            arrayList.add(kVar);
            arrayList.add(kVar2);
            arrayList.add(kVar3);
        } else if (i10 == 5015) {
            C6888i.k kVar4 = new C6888i.k(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_type_default_road_closed_v2), (String) null, "封路");
            C6888i.k kVar5 = new C6888i.k(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_type_default_road_build_v2), (String) null, "施工");
            C6888i.k kVar6 = new C6888i.k(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_ugc_guanzhi_new_v2), (String) null, "管制");
            arrayList.add(kVar4);
            arrayList.add(kVar5);
            arrayList.add(kVar6);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("封路");
            jSONArray.put("施工");
            jSONArray.put("管制");
            this.f32212i.put("panel_buttons_text", jSONArray.toString());
            this.f32212i.put("panel_content", "请问不可通行的原因是?");
        }
        C6888i c6888iM35222a = C6828x.m34987a().m35222a(new C6934e().m36502a(true).m36507c(2).m36501a(arrayList).m36497a(10000).m36508c("请问不可通行的原因是?").m36498a(new k(i10, str)));
        if (c6888iM35222a == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_Others", "showNextNotificationView: secondPanel == null");
                return;
            }
            return;
        }
        c6888iM35222a.mo35843a((AbstractC6919t.e) new l(this, i10));
        if (c6888iM35222a.mo23955g()) {
            TTSPlayerControl.playTTS("请问不可通行的原因是?", 1);
            C7411b.m39083r().m39087a("3.u.8", String.valueOf(i10), SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        } else {
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("UgcModule_Others", "showUGCEventVerifyNotificationView - secondPanel - show error!");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m34384c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_Others", "enterUgcEventVerify, params = " + i10);
        }
        try {
            Bundle bundle = new Bundle();
            BNRouteGuider.getInstance().getRouteInfoInUniform(12, i10, bundle);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "enterUgcEventVerify: " + bundle);
            }
            int i11 = bundle.getInt("enUgcType");
            String string = bundle.getString("usEncodeUgcID");
            String string2 = bundle.getString("enUgcVoiceText");
            if (m34374a(string, i11)) {
                if (i11 == 128) {
                    if (C4338e.m19198E().m19259t()) {
                        C7411b.m39083r().m39089b("8.0.8.44");
                        return;
                    } else {
                        C6800a.f32187a.m34339a(Integer.valueOf(i11), string, i10);
                        return;
                    }
                }
                if (i10 == -1 && i11 == 5015 && bundle.containsKey("needPanel") && !bundle.getBoolean("needPanel")) {
                    m34358a(bundle);
                    C7411b.m39083r().m39086a("8.0.15.3", String.valueOf(i11), string);
                    return;
                }
                if (C4338e.m19198E().m19259t()) {
                    C7411b.m39083r().m39089b("8.0.8.44");
                    return;
                }
                if (m34390e().f32208e != 1 || m34405b(string) || C7283p0.m38228d(string) || i11 <= 0) {
                    return;
                }
                if (i11 != 127) {
                    m34399a(i11, string, i10);
                } else if (C4338e.m19198E().m19254o()) {
                    m34356a(i10, -1, true);
                    m34367a(string2, string, i11);
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("UgcModule_Others", e10.toString());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private UgcEventDynamicInfo m34387d(int i10) {
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getUgcDynamicVerifyConfig(bundle, i10);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Others", "getPBData: " + i10 + SystemInfoUtil.COMMA + bundle);
        }
        if (!bundle.containsKey("pb_data")) {
            return null;
        }
        MessageMicro messageLite = ProtobufUtils.getMessageLite(UgcEventDynamicInfo.class.getSimpleName(), bundle.getByteArray("pb_data"));
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UgcModule_Others", "getPBData: " + messageLite);
        }
        if (messageLite instanceof UgcEventDynamicInfo) {
            return (UgcEventDynamicInfo) messageLite;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private boolean m34392e(String str) {
        boolean z10 = false;
        if (BNSettingManager.getBoolean(SettingParams.DebugKey.CLOSE_INQUIRY_FREQUENCY_LIMIT, false)) {
            return true;
        }
        int i10 = C5044f.m23195c().f24112X.f24393b;
        C6610a c6610a = C6610a.f31289a;
        if (!c6610a.m33236c(str) || (c6610a.m33236c(str) && (System.currentTimeMillis() - c6610a.m33232a(str)) / 1000 > i10)) {
            z10 = true;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Others", "eventId Freq btnVerify = " + z10);
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public String m34393f(int i10) {
        if (i10 == 110) {
            return "ugc_construct_verify";
        }
        if (i10 == 127) {
            return "ugc_verify_sample_without_ui";
        }
        if (i10 != 5012) {
            return i10 != 5015 ? "ugc_event_verify" : "ugc_doubt_break_verify";
        }
        return "ugc_door_yaw_verify";
    }

    /* JADX INFO: renamed from: g */
    private void m34396g() {
        C1014a0<C6494d> c1014a0 = new C1014a0<>();
        this.f32214k = c1014a0;
        if (c1014a0.hasObservers()) {
            this.f32214k.removeObserver(this.f32215l);
            this.f32214k.removeObserver(this.f32216m);
        }
        this.f32215l = new h();
        this.f32216m = new i();
    }

    /* JADX INFO: renamed from: h */
    private boolean m34397h() {
        C4330h c4330hM19126a;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c4330hM19126a = c5978bM34245v.m20786j().m19141e("RGUgcComponent").m19123a(10002).m19126a()) == null) {
            return false;
        }
        return c4330hM19126a.m19162a("resultA", false);
    }

    /* JADX INFO: renamed from: a */
    public void m34399a(int i10, String str, int i11) {
        UgcEventVoiceConfig voiceInfo;
        UgcEventPanelConfig panelConfig;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        UgcEventInquiryConfig inquiryConfig;
        if (!C6823s.m34780f0().m34878b(112)) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "showUGCEventVerifyNotificationView allowOperableNotificationShow return false!");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UgcModule_Others", "going to show ugcVerifyNotificationtype == " + i10);
        }
        this.f32213j = m34387d(i11);
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UgcModule_Others", "going to show ugcVerifyNotificationugcConfig == " + this.f32213j);
        }
        UgcEventDynamicInfo ugcEventDynamicInfo = this.f32213j;
        if (ugcEventDynamicInfo == null || (inquiryConfig = ugcEventDynamicInfo.getInquiryConfig()) == null) {
            voiceInfo = null;
            panelConfig = null;
        } else {
            panelConfig = inquiryConfig.getPanelConfig();
            voiceInfo = inquiryConfig.getVoiceInfo();
        }
        StringBuilder sb2 = new StringBuilder("ugc_");
        sb2.append(i10);
        sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
        UgcEventDynamicInfo ugcEventDynamicInfo2 = this.f32213j;
        sb2.append(ugcEventDynamicInfo2 != null ? Integer.valueOf(ugcEventDynamicInfo2.getSubType()) : "");
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i10);
        sb3.append(JNISearchConst.LAYER_ID_DIVIDER);
        UgcEventDynamicInfo ugcEventDynamicInfo3 = this.f32213j;
        sb3.append(ugcEventDynamicInfo3 != null ? Integer.valueOf(ugcEventDynamicInfo3.getSubType()) : "0");
        String string2 = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        sb4.append(JNISearchConst.LAYER_ID_DIVIDER);
        if (this.f32213j != null) {
            str2 = this.f32213j.getInquiryConfigId() + "";
        } else {
            str2 = "";
        }
        sb4.append(str2);
        String string3 = sb4.toString();
        boolean zM34395f = m34395f(string);
        boolean zM34392e = m34392e(str);
        boolean zM34389d = m34389d(string3);
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UgcModule_Others", "freq type match = " + zM34395f);
        }
        if (!zM34395f || !zM34389d || !zM34392e) {
            if (!zM34395f) {
                C7411b.m39083r().m39087a("8.0.3.1547", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, string2, str);
            }
            if (!zM34392e) {
                C7411b.m39083r().m39087a("8.0.3.1551", "1", string2, str);
            }
            if (zM34389d) {
                return;
            }
            C7411b.m39083r().m39087a("8.0.3.1551", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, string2, str);
            return;
        }
        boolean z10 = BNSettingManager.getBoolean(SettingParams.DebugKey.CLOSE_INQUIRY_FREQUENCY_LIMIT, false);
        UgcEventPanelConfig ugcEventPanelConfig = panelConfig;
        C6616g c6616gM37685a = C7055g.f34367a.m37685a(str, Integer.valueOf(i10), this.f32213j);
        if (!z10 && !C6617h.f31302a.m33274c(c6616gM37685a)) {
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("UgcModule_Others", "[startNormalVerify] event inquiry stop by hourly frequency limit");
            }
            C7411b.m39083r().m39087a("8.0.3.1551", "3", string2, str);
            return;
        }
        if (enumC7268i2.m38114b()) {
            StringBuilder sb5 = new StringBuilder("panelConfig = ");
            sb5.append(ugcEventPanelConfig != null ? ugcEventPanelConfig.toString() : "");
            sb5.append("voiceConfig = ");
            sb5.append(voiceInfo != 0 ? voiceInfo.toString() : "");
            enumC7268i2.m38113b("UgcModule_Others", sb5.toString());
        }
        C6610a.f31289a.m33239f(string3);
        m34396g();
        this.f32214k.observeForever(this.f32216m);
        if (this.f32213j != null) {
            str3 = this.f32213j.getInquiryConfigId() + "";
        } else {
            str3 = "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i10);
        sb6.append(JNISearchConst.LAYER_ID_DIVIDER);
        UgcEventDynamicInfo ugcEventDynamicInfo4 = this.f32213j;
        sb6.append(ugcEventDynamicInfo4 != null ? ugcEventDynamicInfo4.getSubType() : 0);
        sb6.append(JNISearchConst.LAYER_ID_DIVIDER);
        sb6.append(str);
        String string4 = sb6.toString();
        String content = (ugcEventPanelConfig == null || TextUtils.isEmpty(ugcEventPanelConfig.getContent())) ? null : ugcEventPanelConfig.getContent();
        List<C6888i.k> listM34354a = m34354a((ugcEventPanelConfig == null || ugcEventPanelConfig.getButtonsList() == null) ? null : ugcEventPanelConfig.getButtonsList());
        int displayDuration = ugcEventPanelConfig != null ? ugcEventPanelConfig.getDisplayDuration() * 1000 : 10000;
        String str10 = str3;
        String content2 = (voiceInfo == 0 || TextUtils.isEmpty(voiceInfo.getContent())) ? null : voiceInfo.getContent();
        if (i10 == 5015) {
            m34356a(i11, i10, false);
            HashMap<String, String> map = this.f32212i;
            str4 = "UgcModule_Others";
            if (this.f32213j != null) {
                str8 = this.f32213j.getType() + "";
            } else {
                str8 = "";
            }
            map.put("broker_type", str8);
            HashMap<String, String> map2 = this.f32212i;
            if (this.f32213j != null) {
                str9 = this.f32213j.getSubType() + "";
            } else {
                str9 = "";
            }
            map2.put("broker_sub_type", str9);
            HashMap<String, String> map3 = this.f32212i;
            UgcEventDynamicInfo ugcEventDynamicInfo5 = this.f32213j;
            map3.put("address", (ugcEventDynamicInfo5 == null || ugcEventDynamicInfo5.getUgcExtInfo() == null) ? "" : this.f32213j.getUgcExtInfo().getPoiName());
            this.f32212i.put("point", m34352a(this.f32213j));
            this.f32212i.put("panel_content", content);
            this.f32212i.put("panel_buttons_text", m34375b(listM34354a));
        } else {
            str4 = "UgcModule_Others";
            enumC7268i2 = enumC7268i2;
            if (i10 == 5012) {
                m34356a(i11, i10, false);
            } else {
                HashMap<String, String> map4 = this.f32212i;
                if (this.f32213j != null) {
                    str5 = this.f32213j.getType() + "";
                } else {
                    str5 = "";
                }
                map4.put("broker_type", str5);
                HashMap<String, String> map5 = this.f32212i;
                if (this.f32213j != null) {
                    str6 = this.f32213j.getSubType() + "";
                } else {
                    str6 = "";
                }
                map5.put("broker_sub_type", str6);
                HashMap<String, String> map6 = this.f32212i;
                UgcEventDynamicInfo ugcEventDynamicInfo6 = this.f32213j;
                map6.put("address", (ugcEventDynamicInfo6 == null || ugcEventDynamicInfo6.getUgcExtInfo() == null) ? "" : this.f32213j.getUgcExtInfo().getPoiName());
                this.f32212i.put("point", m34352a(this.f32213j));
                this.f32212i.put("panel_content", content);
                this.f32212i.put("panel_buttons_text", m34375b(listM34354a));
            }
        }
        C6888i c6888iM35222a = C6828x.m34987a().m35222a(new C6934e().m36507c(2).m36503b(i10).m36497a(displayDuration).m36502a(i10 == 5012 || i10 == 5015 || i10 == 110).m36508c(content).m36501a(listM34354a).m36498a(new f(i10, str, str10, string4)));
        if (c6888iM35222a == null) {
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c(str4, "showUGCEventVerifyNotificationView - view == null");
                return;
            }
            return;
        }
        String str11 = str4;
        EnumC7268i enumC7268i3 = enumC7268i2;
        c6888iM35222a.mo35843a((AbstractC6919t.e) new g(i10, i11));
        this.f32206c = false;
        if (!c6888iM35222a.mo23955g()) {
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e(str11, "showUGCEventVerifyNotificationView - show error!");
                return;
            }
            return;
        }
        m34390e().f32208e = 2;
        C7411b c7411bM39083r = C7411b.m39083r();
        if (this.f32213j != null) {
            str7 = this.f32213j.getInquiryConfigId() + "";
        } else {
            str7 = "";
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(i10);
        sb7.append(JNISearchConst.LAYER_ID_DIVIDER);
        UgcEventDynamicInfo ugcEventDynamicInfo7 = this.f32213j;
        sb7.append(ugcEventDynamicInfo7 != null ? ugcEventDynamicInfo7.getSubType() : 0);
        sb7.append(str);
        c7411bM39083r.m39086a("8.0.2.1498", str7, sb7.toString());
        C7411b.m39083r().m39087a("3.u.8", String.valueOf(i10), "1", null);
        if (!C4518b.m19928i().m19944f()) {
            m34402a(content2, str, i10, c6888iM35222a);
            C7411b.m39083r().m39086a("8.0.15.3", String.valueOf(i10), str);
        }
        C4355a c4355aM19359a = C4355a.m19359a(C4665a.m20958c().m20959a());
        c4355aM19359a.m19362a(string);
        C6617h.f31302a.m33273b(c6616gM37685a);
        StringBuilder sb8 = new StringBuilder();
        sb8.append(i10);
        sb8.append(JNISearchConst.LAYER_ID_DIVIDER);
        sb8.append(this.f32213j);
        C7411b.m39083r().m39087a("8.8.8.21", this.f32213j.getSubType() + "", c4355aM19359a.m19364b(string), c4355aM19359a.m19365c(string));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$g */
    public class g extends AbstractC6919t.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32231a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f32232b;

        public g(int i10, int i11) {
            this.f32231a = i10;
            this.f32232b = i11;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34347a(boolean z10) {
            C6801b.this.f32207d = true;
            if (this.f32231a == 5015) {
                C6801b.this.m34376b(this.f32232b);
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            if (!C6801b.this.f32206c) {
                C6801b.this.f32206c = true;
                C7411b.m39083r().m39087a("3.u.8.1", "1", "3", String.valueOf(this.f32231a));
            }
            if (C6801b.this.f32209f != null) {
                C6801b.this.f32209f.hideAll(BNDynamicOverlay.Key.NAVI_MAY_STOP_BUBBLE_LAYER);
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
            if (C6801b.this.f32206c) {
                return;
            }
            C6801b.this.f32206c = true;
            C7411b.m39083r().m39087a("3.u.8.1", "1", "3", String.valueOf(this.f32231a));
            C4338e.m19198E().m19241d();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34348b(boolean z10) {
            C6801b.this.f32207d = false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$l */
    public class l implements AbstractC6919t.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32240a;

        public l(C6801b c6801b, int i10) {
            this.f32240a = i10;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34347a(boolean z10) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            C7411b.m39083r().m39087a("3.u.8.1", "1", "3", String.valueOf(this.f32240a));
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
            C7411b.m39083r().m39087a("3.u.8.1", "1", "3", String.valueOf(this.f32240a));
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34348b(boolean z10) {
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m34395f(String str) {
        if (BNSettingManager.getBoolean(SettingParams.DebugKey.CLOSE_INQUIRY_FREQUENCY_LIMIT, false)) {
            return true;
        }
        return C4355a.m19359a(C4665a.m20958c().m20959a()).m19366d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m34394f() {
        m34370a(true);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$k */
    public class k implements C6888i.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32237a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f32238b;

        public k(int i10, String str) {
            this.f32237a = i10;
            this.f32238b = str;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: a */
        public void mo34345a(int i10, C6888i.k kVar) {
            String strM35850a = kVar.m35850a();
            if (!TextUtils.isEmpty(strM35850a)) {
                int i11 = this.f32237a;
                if (i11 == 5012) {
                    C6801b.this.m34382b(strM35850a, false);
                    C6801b.this.m34385c(strM35850a);
                } else if (i11 == 5015) {
                    C6801b.this.m34366a(strM35850a, this.f32238b);
                }
            }
            C6823s.m34780f0().m34886c(2);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: b */
        public void mo34346b() {
            int i10 = this.f32237a;
            if (i10 == 5015) {
                C6801b.this.m34366a((String) null, this.f32238b);
            } else if (i10 == 5012) {
                C6801b.this.m34382b((String) null, false);
            }
            C6823s.m34780f0().m34886c(2);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: a */
        public void mo34344a() {
            C7411b.m39083r().mo21702a("8.0.15.4", "1");
            C6823s.m34780f0().m34886c(2);
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m34391e(int i10) {
        if (!C7055g.f34367a.m37686a(i10) || BNSettingManager.isOpenInquiryEventSwitch()) {
            return true;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (!enumC7268i.m38120d()) {
            return false;
        }
        enumC7268i.m38122e("UgcModule_Others", "[isHandleUgcEvent]: event inquiry switch is close");
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static C6801b m34390e() {
        if (f32203o == null) {
            f32203o = new C6801b();
        }
        return f32203o;
    }

    /* JADX INFO: renamed from: d */
    private boolean m34389d(String str) {
        boolean z10 = false;
        if (BNSettingManager.getBoolean(SettingParams.DebugKey.CLOSE_INQUIRY_FREQUENCY_LIMIT, false)) {
            return true;
        }
        int i10 = C5044f.m23195c().f24112X.f24392a;
        C6610a c6610a = C6610a.f31289a;
        if (!c6610a.m33237d(str) || (c6610a.m33237d(str) && (System.currentTimeMillis() - c6610a.m33235b(str)) / 1000 > i10)) {
            z10 = true;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Others", "eventId Freq = verify = " + z10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    private C7505c m34388d() {
        GeoPoint geoPointM38716b = C7366h.m38716b();
        Bundle bundleM38262c = C7286r.m38262c(geoPointM38716b.getLongitudeE6(), geoPointM38716b.getLatitudeE6());
        return new C7505c(bundleM38262c.getInt("MCx"), bundleM38262c.getInt("MCy"));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$b */
    public class b extends AbstractC4346d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f32219c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f32220d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f32221e;

        public b(int i10, String str, String str2) {
            this.f32219c = i10;
            this.f32220d = str;
            this.f32221e = str2;
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4346d
        /* JADX INFO: renamed from: a */
        public void mo19280a(String str, boolean z10) {
            super.mo19280a(str, z10);
            C7411b.m39083r().m39086a("8.0.2.1502", C6801b.this.f32213j.getInquiryConfigId() + "", this.f32219c + JNISearchConst.LAYER_ID_DIVIDER + C6801b.this.f32213j.getSubType() + JNISearchConst.LAYER_ID_DIVIDER + this.f32220d);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "showUGCEventVerifyNotificationView - voiceCallback-confirm, intention :" + str + ", result : " + z10);
            }
            int i10 = this.f32219c;
            if (i10 == 5012) {
                C6801b.this.m34394f();
                C6801b c6801b = C6801b.this;
                if (z10) {
                    c6801b.m34371a(false, false);
                    return;
                } else {
                    c6801b.m34382b((String) null, true);
                    return;
                }
            }
            if (i10 == 5015) {
                C6801b.this.m34394f();
                C6801b.this.m34403a(this.f32220d, z10);
                return;
            }
            C7411b.m39083r().m39087a("3.c.k.3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            C6801b.this.f32206c = true;
            C6801b.this.f32212i.put("click_button", z10 ? "可以" : "不可以");
            C6823s.m34780f0().m34941u();
            C6741d.m33915k().m33933i();
            C6801b.this.m34357a(C6801b.this.m34350a(z10, this.f32219c), this.f32220d);
            C7411b.m39083r().m39087a("3.u.8.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, z10 ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON, String.valueOf(this.f32219c));
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "showUGCEventVerifyNotificationView-voiceCallback-stop");
            }
            if (!m19313b()) {
                C7411b.m39083r().mo21702a("8.0.15.4", "0");
            }
            C6801b.this.m34370a(false);
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(C11807bt.f67054al, C4666b.m20974L());
                jSONObject.put(MapItem.KEY_ITEM_SID, 1);
                jSONObject.put("event_id", this.f32220d);
                jSONObject.put("groupid", "0");
                jSONObject.put("sub_type", C6801b.this.f32211h.getString("reason"));
                jSONObject.put("action_type", C6801b.this.f32211h.getInt("actionType"));
                jSONObject.put("action_speed", C6801b.this.f32211h.getString("yawSpeed"));
                jSONObject.put("yaw_point", C6801b.this.f32211h.getString("yawPoint"));
                jSONObject.put("yaw_linkid", C6801b.this.f32211h.getString("yawLink"));
                jSONObject.put("st", String.valueOf(System.currentTimeMillis() / 1000));
                jSONObject.put("vote_way", 0);
                jSONObject.put("business_trigger", 1);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            return C6738a.m33897c().m19344c((Object) C6801b.this.m34393f(this.f32219c)).m19338a(jSONObject).m19336a(this.f32221e);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34406c() {
        if (this.f32207d) {
            m34370a(false);
        }
        C6800a c6800a = C6800a.f32187a;
        if (c6800a.m34343d()) {
            c6800a.m34342c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m34385c(String str) {
        if (JarUtils.getResources().getString(C4662R.string.nsdk_ugc_internal_gate).equals(str)) {
            C7411b.m39083r().m39087a("3.u.8.1", "1", "4", String.valueOf(5012));
        } else if (JarUtils.getResources().getString(C4662R.string.nsdk_ugc_closed_gate).equals(str)) {
            C7411b.m39083r().m39087a("3.u.8.1", "1", "5", String.valueOf(5012));
        } else if (JarUtils.getResources().getString(C4662R.string.nsdk_ugc_unidirectional_gate).equals(str)) {
            C7411b.m39083r().m39087a("3.u.8.1", "1", "6", String.valueOf(5012));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$a */
    public class a extends AbstractC7333g {
        public a() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt(C11869f.f67394U) != 0) {
                    C6494d c6494d = C6801b.this.f32217n;
                    if (c6494d != null) {
                        c6494d.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b c6801b = C6801b.this;
                        C1014a0<C6494d> c1014a0 = c6801b.f32214k;
                        if (c1014a0 != null) {
                            c1014a0.setValue(c6801b.f32217n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject == null) {
                    C6494d c6494d2 = C6801b.this.f32217n;
                    if (c6494d2 != null) {
                        c6494d2.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b c6801b2 = C6801b.this;
                        C1014a0<C6494d> c1014a1 = c6801b2.f32214k;
                        if (c1014a1 != null) {
                            c1014a1.setValue(c6801b2.f32217n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("help_info");
                C6801b c6801b3 = C6801b.this;
                if (jSONObjectOptJSONObject2 != null) {
                    c6801b3.f32217n.f30161a = jSONObjectOptJSONObject2.optString("show_copy");
                    C6801b.this.f32217n.f30162b = jSONObjectOptJSONObject2.optString("broadcast_copy");
                    C6801b.this.f32217n.f30163c = jSONObjectOptJSONObject2.optString("help_num");
                    C6801b c6801b4 = C6801b.this;
                    c6801b4.f32214k.setValue(c6801b4.f32217n);
                    return;
                }
                C6494d c6494d3 = c6801b3.f32217n;
                if (c6494d3 != null) {
                    c6494d3.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b c6801b5 = C6801b.this;
                    C1014a0<C6494d> c1014a2 = c6801b5.f32214k;
                    if (c1014a2 != null) {
                        c1014a2.setValue(c6801b5.f32217n);
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                C6494d c6494d4 = C6801b.this.f32217n;
                if (c6494d4 != null) {
                    c6494d4.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b c6801b6 = C6801b.this;
                    C1014a0<C6494d> c1014a3 = c6801b6.f32214k;
                    if (c1014a3 != null) {
                        c1014a3.setValue(c6801b6.f32217n);
                    }
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            C6494d c6494d = C6801b.this.f32217n;
            if (c6494d != null) {
                c6494d.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                C6801b c6801b = C6801b.this;
                C1014a0<C6494d> c1014a0 = c6801b.f32214k;
                if (c1014a0 != null) {
                    c1014a0.setValue(c6801b.f32217n);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$d */
    public class d extends AbstractC7333g {
        public d() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt(C11869f.f67394U) != 0) {
                    C6494d c6494d = C6801b.this.f32217n;
                    if (c6494d != null) {
                        c6494d.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b c6801b = C6801b.this;
                        C1014a0<C6494d> c1014a0 = c6801b.f32214k;
                        if (c1014a0 != null) {
                            c1014a0.setValue(c6801b.f32217n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject == null) {
                    C6494d c6494d2 = C6801b.this.f32217n;
                    if (c6494d2 != null) {
                        c6494d2.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b c6801b2 = C6801b.this;
                        C1014a0<C6494d> c1014a1 = c6801b2.f32214k;
                        if (c1014a1 != null) {
                            c1014a1.setValue(c6801b2.f32217n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("help_info");
                C6801b c6801b3 = C6801b.this;
                if (jSONObjectOptJSONObject2 != null) {
                    c6801b3.f32217n.f30161a = jSONObjectOptJSONObject2.optString("show_copy");
                    C6801b.this.f32217n.f30162b = jSONObjectOptJSONObject2.optString("broadcast_copy");
                    C6801b.this.f32217n.f30163c = jSONObjectOptJSONObject2.optString("help_num");
                    C6801b c6801b4 = C6801b.this;
                    c6801b4.f32214k.setValue(c6801b4.f32217n);
                    return;
                }
                C6494d c6494d3 = c6801b3.f32217n;
                if (c6494d3 != null) {
                    c6494d3.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b c6801b5 = C6801b.this;
                    C1014a0<C6494d> c1014a2 = c6801b5.f32214k;
                    if (c1014a2 != null) {
                        c1014a2.setValue(c6801b5.f32217n);
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                C6494d c6494d4 = C6801b.this.f32217n;
                if (c6494d4 != null) {
                    c6494d4.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b c6801b6 = C6801b.this;
                    C1014a0<C6494d> c1014a3 = c6801b6.f32214k;
                    if (c1014a3 != null) {
                        c1014a3.setValue(c6801b6.f32217n);
                    }
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            C6494d c6494d = C6801b.this.f32217n;
            if (c6494d != null) {
                c6494d.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                C6801b c6801b = C6801b.this;
                C1014a0<C6494d> c1014a0 = c6801b.f32214k;
                if (c1014a0 != null) {
                    c1014a0.setValue(c6801b.f32217n);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$j */
    public class j extends AbstractC7333g {
        public j() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt(C11869f.f67394U) != 0) {
                    C6494d c6494d = C6801b.this.f32217n;
                    if (c6494d != null) {
                        c6494d.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b c6801b = C6801b.this;
                        C1014a0<C6494d> c1014a0 = c6801b.f32214k;
                        if (c1014a0 != null) {
                            c1014a0.setValue(c6801b.f32217n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject == null) {
                    C6494d c6494d2 = C6801b.this.f32217n;
                    if (c6494d2 != null) {
                        c6494d2.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b c6801b2 = C6801b.this;
                        C1014a0<C6494d> c1014a1 = c6801b2.f32214k;
                        if (c1014a1 != null) {
                            c1014a1.setValue(c6801b2.f32217n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("help_info");
                C6801b c6801b3 = C6801b.this;
                if (jSONObjectOptJSONObject2 != null) {
                    c6801b3.f32217n.f30161a = jSONObjectOptJSONObject2.optString("show_copy");
                    C6801b.this.f32217n.f30162b = jSONObjectOptJSONObject2.optString("broadcast_copy");
                    C6801b.this.f32217n.f30163c = jSONObjectOptJSONObject2.optString("help_num");
                    C6801b c6801b4 = C6801b.this;
                    c6801b4.f32214k.setValue(c6801b4.f32217n);
                    return;
                }
                C6494d c6494d3 = c6801b3.f32217n;
                if (c6494d3 != null) {
                    c6494d3.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b c6801b5 = C6801b.this;
                    C1014a0<C6494d> c1014a2 = c6801b5.f32214k;
                    if (c1014a2 != null) {
                        c1014a2.setValue(c6801b5.f32217n);
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                C6494d c6494d4 = C6801b.this.f32217n;
                if (c6494d4 != null) {
                    c6494d4.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b c6801b6 = C6801b.this;
                    C1014a0<C6494d> c1014a3 = c6801b6.f32214k;
                    if (c1014a3 != null) {
                        c1014a3.setValue(c6801b6.f32217n);
                    }
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            C6494d c6494d = C6801b.this.f32217n;
            if (c6494d != null) {
                c6494d.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                C6801b c6801b = C6801b.this;
                C1014a0<C6494d> c1014a0 = c6801b.f32214k;
                if (c1014a0 != null) {
                    c1014a0.setValue(c6801b.f32217n);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$c */
    public class c extends AbstractC7333g {
        public c() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt(C11869f.f67394U) != 0) {
                    C6494d c6494d = C6801b.this.f32217n;
                    if (c6494d != null) {
                        c6494d.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b c6801b = C6801b.this;
                        C1014a0<C6494d> c1014a0 = c6801b.f32214k;
                        if (c1014a0 != null) {
                            c1014a0.setValue(c6801b.f32217n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject == null) {
                    C6494d c6494d2 = C6801b.this.f32217n;
                    if (c6494d2 != null) {
                        c6494d2.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b c6801b2 = C6801b.this;
                        C1014a0<C6494d> c1014a1 = c6801b2.f32214k;
                        if (c1014a1 != null) {
                            c1014a1.setValue(c6801b2.f32217n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("help_info");
                C6801b c6801b3 = C6801b.this;
                if (jSONObjectOptJSONObject2 != null) {
                    C6494d c6494d3 = c6801b3.f32217n;
                    if (c6494d3 != null) {
                        c6494d3.f30161a = jSONObjectOptJSONObject2.optString("show_copy");
                        C6801b.this.f32217n.f30162b = jSONObjectOptJSONObject2.optString("broadcast_copy");
                        C6801b.this.f32217n.f30163c = jSONObjectOptJSONObject2.optString("help_num");
                        C6801b c6801b4 = C6801b.this;
                        c6801b4.f32214k.setValue(c6801b4.f32217n);
                        return;
                    }
                    return;
                }
                C6494d c6494d4 = c6801b3.f32217n;
                if (c6494d4 != null) {
                    c6494d4.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b c6801b5 = C6801b.this;
                    C1014a0<C6494d> c1014a2 = c6801b5.f32214k;
                    if (c1014a2 != null) {
                        c1014a2.setValue(c6801b5.f32217n);
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                C6494d c6494d5 = C6801b.this.f32217n;
                if (c6494d5 != null) {
                    c6494d5.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b c6801b6 = C6801b.this;
                    C1014a0<C6494d> c1014a3 = c6801b6.f32214k;
                    if (c1014a3 != null) {
                        c1014a3.setValue(c6801b6.f32217n);
                    }
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            C6494d c6494d = C6801b.this.f32217n;
            if (c6494d != null) {
                c6494d.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                C6801b c6801b = C6801b.this;
                C1014a0<C6494d> c1014a0 = c6801b.f32214k;
                if (c1014a0 != null) {
                    c1014a0.setValue(c6801b.f32217n);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$e */
    public class e extends AbstractC7333g {
        public e() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt(C11869f.f67394U) != 0) {
                    C6494d c6494d = C6801b.this.f32217n;
                    if (c6494d != null) {
                        c6494d.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b c6801b = C6801b.this;
                        C1014a0<C6494d> c1014a0 = c6801b.f32214k;
                        if (c1014a0 != null) {
                            c1014a0.setValue(c6801b.f32217n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject == null) {
                    C6494d c6494d2 = C6801b.this.f32217n;
                    if (c6494d2 != null) {
                        c6494d2.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b c6801b2 = C6801b.this;
                        C1014a0<C6494d> c1014a1 = c6801b2.f32214k;
                        if (c1014a1 != null) {
                            c1014a1.setValue(c6801b2.f32217n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("help_info");
                C6801b c6801b3 = C6801b.this;
                if (jSONObjectOptJSONObject2 == null) {
                    C6494d c6494d3 = c6801b3.f32217n;
                    if (c6494d3 != null) {
                        c6494d3.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                        C6801b c6801b4 = C6801b.this;
                        C1014a0<C6494d> c1014a2 = c6801b4.f32214k;
                        if (c1014a2 != null) {
                            c1014a2.setValue(c6801b4.f32217n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C6494d c6494d4 = c6801b3.f32217n;
                if (c6494d4 != null) {
                    c6494d4.f30161a = jSONObjectOptJSONObject2.optString("show_copy");
                    C6801b.this.f32217n.f30162b = jSONObjectOptJSONObject2.optString("broadcast_copy");
                    C6801b.this.f32217n.f30163c = jSONObjectOptJSONObject2.optString("help_num");
                    C6801b c6801b5 = C6801b.this;
                    C1014a0<C6494d> c1014a3 = c6801b5.f32214k;
                    if (c1014a3 != null) {
                        c1014a3.setValue(c6801b5.f32217n);
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                C6494d c6494d5 = C6801b.this.f32217n;
                if (c6494d5 != null) {
                    c6494d5.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                    C6801b c6801b6 = C6801b.this;
                    C1014a0<C6494d> c1014a4 = c6801b6.f32214k;
                    if (c1014a4 != null) {
                        c1014a4.setValue(c6801b6.f32217n);
                    }
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            C6494d c6494d = C6801b.this.f32217n;
            if (c6494d != null) {
                c6494d.f30161a = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                C6801b.this.f32217n.f30162b = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_success);
                C6801b c6801b = C6801b.this;
                C1014a0<C6494d> c1014a0 = c6801b.f32214k;
                if (c1014a0 != null) {
                    c1014a0.setValue(c6801b.f32217n);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.b$f */
    public class f implements C6888i.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32226a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f32227b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f32228c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f32229d;

        public f(int i10, String str, String str2, String str3) {
            this.f32226a = i10;
            this.f32227b = str;
            this.f32228c = str2;
            this.f32229d = str3;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: a */
        public void mo34345a(int i10, C6888i.k kVar) {
            if (i10 == 0) {
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38123e()) {
                    enumC7268i.m38128g("UgcModule_Others", "showUGCEventVerifyNotificationView - onConfirmBtnClick");
                }
                int i11 = this.f32226a;
                if (i11 == 5012 || i11 == 5015) {
                    C6801b.this.f32206c = true;
                    C6801b.this.m34394f();
                    int i12 = this.f32226a;
                    C6801b c6801b = C6801b.this;
                    if (i12 == 5015) {
                        c6801b.m34369a(this.f32227b, true, kVar.m35850a());
                    } else {
                        c6801b.m34371a(false, false);
                    }
                    C7411b.m39083r().m39087a("3.u.8.1", "1", "1", String.valueOf(this.f32226a));
                    return;
                }
                C6801b.this.f32206c = true;
                C6801b.this.f32212i.put("click_button", kVar.m35850a());
                C6801b.this.m34394f();
                C6801b c6801b2 = C6801b.this;
                c6801b2.m34357a(c6801b2.m34350a(true, this.f32226a), this.f32227b);
                C6553f.m32663s().m32668a(this.f32227b);
                C7411b.m39083r().m39087a("3.u.8.1", "1", "1", String.valueOf(this.f32226a));
            } else if (i10 == 1) {
                EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                if (enumC7268i2.m38123e()) {
                    enumC7268i2.m38122e("UgcModule_Others", "showUGCEventVerifyNotificationView - onCancelBtnClick");
                }
                int i13 = this.f32226a;
                if (i13 == 5012 || i13 == 5015) {
                    C6801b.this.f32206c = true;
                    C6801b.this.m34394f();
                    C6801b.this.m34377b(this.f32226a, this.f32227b);
                    C7411b.m39083r().m39087a("3.u.8.1", "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, String.valueOf(this.f32226a));
                    return;
                }
                C6801b.this.f32206c = true;
                C6801b.this.f32212i.put("click_button", kVar.m35850a());
                C6801b.this.m34394f();
                C6801b c6801b3 = C6801b.this;
                c6801b3.m34357a(c6801b3.m34350a(false, this.f32226a), this.f32227b);
                C6553f.m32663s().m32668a(this.f32227b);
                C7411b.m39083r().m39087a("3.u.8.1", "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, String.valueOf(this.f32226a));
            }
            C7411b.m39083r().m39087a("8.0.2.30", this.f32228c, this.f32229d, (i10 + 1) + "");
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: b */
        public void mo34346b() {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_Others", "showUGCEventVerifyNotificationView - onAutoHide");
            }
            C6801b.this.f32206c = false;
            int i10 = this.f32226a;
            C6801b c6801b = C6801b.this;
            if (i10 == 5015) {
                c6801b.m34369a(this.f32227b, false, "");
            } else {
                c6801b.m34357a(5, this.f32227b);
            }
            C6801b.this.m34394f();
            C7411b.m39083r().m39087a("8.0.2.30", this.f32228c, this.f32229d, "6");
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: a */
        public void mo34344a() {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_Others", "showUGCEventVerifyNotificationView - clickCloseIcon");
            }
            C6801b.this.m34394f();
            C7411b.m39083r().m39087a("8.0.2.30", this.f32228c, this.f32229d, "5");
        }
    }

    /* JADX INFO: renamed from: b */
    private String m34375b(List<C6888i.k> list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null && list.size() > 0) {
            Iterator<C6888i.k> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m35850a());
            }
        }
        return jSONArray.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m34376b(int i10) {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getUgcInfoById(i10, bundle);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Others", "ugc info bundle =" + bundle);
        }
        String string = bundle.getString("bubbleTitle");
        int i11 = bundle.getInt("patternId");
        Bundle bundle2 = bundle.getBundle("point");
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("pointArray");
        C4873b c4873bM22040a = new C4873b().m22042b(i11).m22040a(string, "");
        if (bundle2 != null) {
            c4873bM22040a.m22037a(new C7505c(bundle2.getDouble("pointX"), bundle2.getDouble("pointY")));
        }
        C4873b c4873bM22042b = new C4873b().m22042b(1518);
        if (parcelableArrayList != null && parcelableArrayList.size() > 0) {
            for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                c4873bM22042b.m22037a(new C7505c(((Bundle) parcelableArrayList.get(i12)).getDouble("x"), ((Bundle) parcelableArrayList.get(i12)).getDouble("y")));
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c4873bM22040a);
        arrayList.add(c4873bM22042b);
        this.f32209f.setDataSet(BNDynamicOverlay.Key.NAVI_MAY_STOP_BUBBLE_LAYER, (List<C4873b>) arrayList);
        this.f32209f.showAll(BNDynamicOverlay.Key.NAVI_MAY_STOP_BUBBLE_LAYER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m34382b(String str, boolean z10) {
        if (this.f32210g == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "asyncGateFeedbackData: gateUploadData == null");
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        BNRoutePlaner.getInstance().m20357d(bundle);
        C6569a c6569a = this.f32210g;
        c6569a.f30940c0 = 2;
        c6569a.f30957t = bundle.getString(C11869f.f67403aC);
        this.f32210g.f30944g = JNITrajectoryControl.sInstance.getCurrentUUID();
        C6569a c6569a2 = this.f32210g;
        c6569a2.f30945h = str;
        c6569a2.f30942e = 13;
        c6569a2.f30943f = 204;
        if (z10) {
            c6569a2.f30941d = 30;
        } else {
            c6569a2.f30941d = 1;
        }
        C6520e.m32402a(c6569a2, (InterfaceC6515c) new m(this, 2), false, 2);
    }

    /* JADX INFO: renamed from: b */
    public List<String> m34404b() {
        WeakReference<List<String>> weakReference = this.f32204a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m34405b(String str) {
        List<String> listM34404b = m34404b();
        if (!C7283p0.m38228d(str) && listM34404b != null && listM34404b.size() > 0) {
            Iterator<String> it = listM34404b.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    EnumC7268i enumC7268i = EnumC7268i.UGC;
                    if (!enumC7268i.m38120d()) {
                        return true;
                    }
                    enumC7268i.m38122e("UgcModule_Others", "containEventIdFromCache, return = true, eventId = ".concat(str));
                    return true;
                }
            }
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("UgcModule_Others", "containEventIdFromCache, return = false, eventId = " + str);
            }
            return false;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.UGC;
        if (enumC7268i3.m38120d()) {
            StringBuilder sb2 = new StringBuilder("containEventIdFromCache, eventId = ");
            sb2.append(str);
            sb2.append(", list = ");
            sb2.append(listM34404b == null ? "null" : Integer.valueOf(listM34404b.size()));
            enumC7268i3.m38122e("UgcModule_Others", sb2.toString());
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m34400a(Message message) {
        int i10 = message.arg1;
        int i11 = message.arg2;
        if (m34391e(i10)) {
            if (i10 == 4) {
                m34384c(i11);
            } else {
                if (i10 != 5) {
                    return;
                }
                m34355a(i11);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m34355a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Others", "verify ugc_maybe_stop without window");
        }
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(12, i10, bundle);
        String string = bundle.getString("usEncodeUgcID");
        double d10 = bundle.getDouble(RouteGuideParams.RGKey.AssistInfo.Speed);
        this.f32212i.put("event_id", string);
        this.f32212i.put("action_type", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        this.f32212i.put("vote_type", "4");
        this.f32212i.put("vote_way", "1");
        this.f32212i.put("action_speed", d10 + "");
        C6485d.m31816a(this.f32212i, (InterfaceC7338l) null);
    }

    /* JADX INFO: renamed from: a */
    private void m34358a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Others", "ugc verify upload data without window" + bundle);
        }
        String string = bundle.getString("usEncodeUgcID", "");
        C6616g c6616g = new C6616g(string, String.valueOf(5015), "0");
        C6617h c6617h = C6617h.f31302a;
        if (!c6617h.m33274c(c6616g)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "event inquiry stop by hourly frequency limit");
            }
            C7411b.m39083r().m39087a("8.0.3.1551", "3", "5015_0", string);
            return;
        }
        c6617h.m33273b(c6616g);
        long j10 = bundle.getLong("nLinkID");
        double d10 = bundle.getDouble("gcjLongitude", -1.0d);
        double d11 = bundle.getDouble("gcjLatitude", -1.0d);
        double d12 = bundle.getDouble(RouteGuideParams.RGKey.AssistInfo.Speed, 0.0d);
        Bundle bundleM38260b = C7286r.m38260b(d10, d11);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Others", "墨卡托坐标为：" + bundleM38260b.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38260b.getInt("MCy"));
        }
        String str = bundleM38260b.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38260b.getInt("MCy");
        String strValueOf = String.valueOf(j10);
        String strValueOf2 = String.valueOf(d12);
        this.f32212i.put("yaw_linkid", strValueOf);
        this.f32212i.put("yaw_point", str);
        this.f32212i.put("action_speed", strValueOf2);
        this.f32212i.put("event_id", string);
        this.f32212i.put("vote_type", "3");
        this.f32212i.put("vote_way", "1");
        this.f32212i.put("action_type", "1");
        C6485d.m31816a(this.f32212i, new e());
    }

    /* JADX INFO: renamed from: a */
    private boolean m34374a(String str, int i10) {
        if (C6938i.m36542u().m36568l()) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "[canProceedEventInquiry] EnlargeRoadMap is showing");
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
            UgcEventDynamicInfo ugcEventDynamicInfo = this.f32213j;
            sb2.append(ugcEventDynamicInfo != null ? Integer.valueOf(ugcEventDynamicInfo.getSubType()) : "0");
            C7411b.m39083r().m39087a("8.0.3.1551", "4", sb2.toString(), str);
            return false;
        }
        if (!m34397h()) {
            return true;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UgcModule_Others", "[canProceedEventInquiry] EventVerifyPanel is showing");
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m34367a(String str, String str2, int i10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C11807bt.f67054al, C4666b.m20974L());
            jSONObject.put(MapItem.KEY_ITEM_SID, 1);
            jSONObject.put("event_id", str2);
            jSONObject.put("groupid", "0");
            jSONObject.put("action_type", this.f32212i.get("action_type"));
            jSONObject.put("action_speed", this.f32212i.get("action_speed"));
            jSONObject.put("yaw_point", this.f32212i.get("yaw_point"));
            jSONObject.put("yaw_linkid", this.f32212i.get("yaw_linkid"));
            jSONObject.put("st", String.valueOf(System.currentTimeMillis() / 1000));
            jSONObject.put("vote_way", 0);
            jSONObject.put("business_trigger", 1);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        String strM19339a = C6738a.m33897c().m19344c((Object) m34393f(i10)).m19338a(jSONObject).m19336a(str).m19339a();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("VerifyVoiceUpload", strM19339a);
        }
        C4338e.m19198E().m19236b(new C4675a.a().m21143c(true).m21145e(true).m21140b(str).m21142c(strM19339a).m21139a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m34350a(boolean z10, int i10) {
        if (i10 == 5015) {
            return z10 ? 4 : 3;
        }
        return z10 ? 3 : 4;
    }

    /* JADX INFO: renamed from: a */
    private String m34352a(UgcEventDynamicInfo ugcEventDynamicInfo) {
        if (ugcEventDynamicInfo == null || ugcEventDynamicInfo.getUgcExtInfo() == null || ugcEventDynamicInfo.getUgcExtInfo().getPos() == null) {
            return "";
        }
        Bundle bundleM38260b = C7286r.m38260b(ugcEventDynamicInfo.getUgcExtInfo().getPos().getX(), ugcEventDynamicInfo.getUgcExtInfo().getPos().getY());
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Others", "墨卡托坐标为：" + bundleM38260b.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38260b.getInt("MCy"));
        }
        return bundleM38260b.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38260b.getInt("MCy");
    }

    /* JADX INFO: renamed from: a */
    private List<C6888i.k> m34354a(List<UgcEventPanelButtonConfig> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                arrayList.add(new C6888i.k(list.get(i10).getText(), list.get(i10).getIcon(), list.get(i10).getAction()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m34356a(int i10, int i11, boolean z10) throws JSONException {
        String str;
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(12, i10, bundle);
        long j10 = bundle.getLong("nLinkID");
        double d10 = bundle.getDouble("gcjLongitude", -1.0d);
        double d11 = bundle.getDouble("gcjLatitude", -1.0d);
        double d12 = bundle.getDouble(RouteGuideParams.RGKey.AssistInfo.Speed, 0.0d);
        if (z10 || i11 == -1) {
            str = SystemInfoUtil.COMMA;
        } else {
            double d13 = bundle.getDouble("gcjYawLongitude", -1.0d);
            double d14 = bundle.getDouble("gcjYawLatitude", -1.0d);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(d13);
            str = SystemInfoUtil.COMMA;
            sb2.append(str);
            sb2.append(d14);
            String string = sb2.toString();
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "type = " + i11 + " yaw location = " + string);
            }
            C6610a.f31289a.m33234a(i11, string);
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UgcModule_Others", "引擎拿到的gcj坐标为：" + d10 + str + d11);
        }
        Bundle bundleM38260b = C7286r.m38260b(d10, d11);
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UgcModule_Others", "墨卡托坐标为：" + bundleM38260b.getInt("MCx") + str + bundleM38260b.getInt("MCy"));
        }
        String str2 = bundleM38260b.getInt("MCx") + str + bundleM38260b.getInt("MCy");
        String strValueOf = String.valueOf(j10);
        String strValueOf2 = String.valueOf(d12);
        if (i11 == 5012) {
            C6569a c6569a = this.f32210g;
            c6569a.f30930V = strValueOf;
            c6569a.f30939c = str2;
            C7505c c7505cM34388d = m34388d();
            this.f32210g.f30937b = c7505cM34388d.m39793a() + str + c7505cM34388d.m39798b();
        }
        this.f32212i.put("yaw_linkid", strValueOf);
        this.f32212i.put("yaw_point", str2);
        this.f32212i.put("action_speed", strValueOf2);
        this.f32212i.put("action_type", i10 == -1 ? "1" : "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34369a(String str, boolean z10, String str2) {
        this.f32212i.put("click_button", str2);
        this.f32212i.put("event_id", str);
        this.f32212i.put("vote_type", z10 ? "4" : "3");
        this.f32212i.put("vote_way", z10 ? "0" : "1");
        this.f32212i.put("action_type", "1");
        C6485d.m31816a(this.f32212i, new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34370a(boolean z10) {
        if (z10) {
            C4338e.m19198E().m19241d();
        }
        C6823s.m34780f0().m34886c(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34366a(String str, String str2) {
        this.f32212i.put("click_button", str);
        this.f32212i.put("event_id", str2);
        this.f32212i.put("vote_type", "3");
        this.f32212i.put("vote_way", "0");
        this.f32212i.put("sub_type", str);
        this.f32212i.put("action_type", "1");
        C6485d.m31816a(this.f32212i, new a());
    }

    /* JADX INFO: renamed from: a */
    public void m34402a(String str, String str2, int i10, C6888i c6888i) {
        if (TextUtils.isEmpty(str)) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Others", "voice text = null, no broadcast  --return");
                return;
            }
            return;
        }
        C7411b.m39083r().m39087a("3.c.k.3", "1", null, null);
        Context contextM20959a = C4665a.m20958c().m20959a();
        StringBuilder sb2 = new StringBuilder("ugc_");
        sb2.append(i10);
        sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
        UgcEventDynamicInfo ugcEventDynamicInfo = this.f32213j;
        sb2.append(ugcEventDynamicInfo != null ? Integer.valueOf(ugcEventDynamicInfo.getSubType()) : "");
        if (!C4355a.m19359a(contextM20959a).m19367e(sb2.toString())) {
            if (i10 != 127) {
                TTSPlayerControl.playTTS(str, 1);
                return;
            }
            return;
        }
        if (c6888i != null) {
            c6888i.mo30386K();
        }
        m34396g();
        this.f32214k.observeForever(this.f32215l);
        if (i10 == 127) {
            C7411b.m39083r().m39086a("8.0.15.3", String.valueOf(i10), str2);
        }
        C4338e.m19198E().m19222a(new C4343a(str, m34351a(str2, i10, str)));
    }

    /* JADX INFO: renamed from: a */
    private AbstractC4346d m34351a(String str, int i10, String str2) {
        return new b(i10, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34371a(boolean z10, boolean z11) {
        String string = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_event_verify_success);
        if (z11) {
            TTSPlayerControl.playXDTTSText(string, 1);
        } else {
            TTSPlayerControl.playTTS(string, 1);
        }
        if (z10) {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_event_verify_succeed);
        }
        C6823s.m34780f0().m34875b(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34368a(String str, String str2, boolean z10) {
        if (z10) {
            TTSPlayerControl.playXDTTSText(str2, 1);
        } else {
            TTSPlayerControl.playTTS(str2, 1);
        }
        C6823s.m34780f0().m34893c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34357a(int i10, String str) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Others", "asyncRCEventFeedback - voteType=" + i10 + ", eventId=" + str);
        }
        this.f32212i.put("event_id", str);
        this.f32212i.put("vote_type", i10 + "");
        this.f32212i.put("vote_way", "0");
        C6485d.m31816a(this.f32212i, new c());
    }

    /* JADX INFO: renamed from: a */
    public void m34403a(String str, boolean z10) {
        if (this.f32212i == null) {
            this.f32212i = new HashMap<>();
        }
        this.f32212i.put("click_button", z10 ? "可以" : "不可以");
        this.f32212i.put("event_id", str);
        this.f32212i.put("vote_type", z10 ? "4" : "3");
        this.f32212i.put("vote_way", "0");
        this.f32212i.put("action_type", "1");
        C6485d.m31816a(this.f32212i, new d());
    }

    /* JADX INFO: renamed from: a */
    public void m34401a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Others", "addUgcEventId - eventId = " + str);
        }
        if (this.f32204a == null || this.f32205b == null) {
            this.f32205b = new ArrayList();
            this.f32204a = new WeakReference<>(this.f32205b);
        }
        this.f32205b.add(str);
    }

    /* JADX INFO: renamed from: a */
    public void m34398a() {
        f32203o = null;
        this.f32205b = null;
        this.f32204a = null;
        this.f32208e = 0;
        this.f32211h = null;
        this.f32210g = null;
        this.f32216m = null;
        this.f32215l = null;
        this.f32217n = null;
    }
}
