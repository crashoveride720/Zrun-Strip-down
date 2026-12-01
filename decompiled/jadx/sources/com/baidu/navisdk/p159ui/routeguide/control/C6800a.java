package com.baidu.navisdk.p159ui.routeguide.control;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.entity.p068pb.UgcEventDynamicInfo;
import com.baidu.entity.pb.UgcEventInquiryConfig;
import com.baidu.entity.pb.UgcEventPanelButtonConfig;
import com.baidu.entity.pb.UgcEventPanelConfig;
import com.baidu.entity.pb.UgcEventVoiceConfig;
import com.baidu.entity.pb.UgcExtInfo;
import com.baidu.entity.pb.UgcPoint;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.C4342i;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4346d;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.asr.query.C4355a;
import com.baidu.navisdk.bluetooth.C4518b;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i;
import com.baidu.navisdk.p159ui.routeguide.model.C6934e;
import com.baidu.navisdk.p159ui.routeguide.utils.C7055g;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.C6218a;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.C6221d;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.InterfaceC6219b;
import com.baidu.navisdk.ugc.https.C6516d;
import com.baidu.navisdk.ugc.utils.C6610a;
import com.baidu.navisdk.ugc.utils.C6616g;
import com.baidu.navisdk.ugc.utils.C6617h;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7338l;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.platform.comjni.tools.ProtobufUtils;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.protobuf.micro.MessageMicro;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15512k0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p687vo.C19614g0;
import p765yn.C20803r;
import p765yn.C20804s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6800a {

    /* JADX INFO: renamed from: a */
    public static final C6800a f32187a = new C6800a();

    /* JADX INFO: renamed from: b */
    private static String f32188b = "";

    /* JADX INFO: renamed from: c */
    private static int f32189c = -111;

    /* JADX INFO: renamed from: d */
    private static UgcEventDynamicInfo f32190d;

    /* JADX INFO: renamed from: e */
    private static UgcEventPanelConfig f32191e;

    /* JADX INFO: renamed from: f */
    private static UgcEventVoiceConfig f32192f;

    /* JADX INFO: renamed from: g */
    private static boolean f32193g;

    /* JADX INFO: renamed from: h */
    private static boolean f32194h;

    /* JADX INFO: renamed from: i */
    private static boolean f32195i;

    /* JADX INFO: renamed from: j */
    private static long f32196j;

    /* JADX INFO: renamed from: k */
    private static long f32197k;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.a$d */
    public static final class d extends AbstractC6919t.f {
        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34347a(boolean z10) {
            C6800a.f32195i = true;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34348b(boolean z10) {
            C6800a.f32195i = false;
        }
    }

    private C6800a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m34323b(Integer num) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavCommonVerifyController", "[handlerAutoHideWithoutClick]");
        }
        m34337l();
        C7411b c7411bM39083r = C7411b.m39083r();
        UgcEventDynamicInfo ugcEventDynamicInfo = f32190d;
        String strValueOf = String.valueOf(ugcEventDynamicInfo != null ? Integer.valueOf(ugcEventDynamicInfo.getInquiryConfigId()) : null);
        UgcEventDynamicInfo ugcEventDynamicInfo2 = f32190d;
        c7411bM39083r.m39087a("8.0.1.1499", strValueOf, String.valueOf(ugcEventDynamicInfo2 != null ? Integer.valueOf(ugcEventDynamicInfo2.getSubType()) : null), f32188b);
        C4338e.m19198E().m19241d();
        m34342c();
        f32193g = false;
        C7411b c7411bM39083r2 = C7411b.m39083r();
        UgcEventDynamicInfo ugcEventDynamicInfo3 = f32190d;
        String strValueOf2 = String.valueOf(ugcEventDynamicInfo3 != null ? Integer.valueOf(ugcEventDynamicInfo3.getInquiryConfigId()) : null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(num);
        sb2.append('_');
        UgcEventDynamicInfo ugcEventDynamicInfo4 = f32190d;
        sb2.append(ugcEventDynamicInfo4 != null ? Integer.valueOf(ugcEventDynamicInfo4.getSubType()) : null);
        sb2.append('_');
        sb2.append(f32188b);
        c7411bM39083r2.m39087a("8.0.2.30", strValueOf2, sb2.toString(), "6");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m34329d(String str) {
        C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("UgcEventFeedback"), m34309a(this, str, false, null, 6, null), m34327c(false), null);
    }

    /* JADX INFO: renamed from: e */
    private final void m34330e() {
        f32188b = "";
        f32189c = -111;
        f32196j = 0L;
        f32197k = 0L;
        f32194h = false;
        f32193g = false;
        f32190d = null;
        f32191e = null;
        f32192f = null;
    }

    /* JADX INFO: renamed from: f */
    private final HashMap<String, String> m34331f() {
        HashMap<String, String> map = new HashMap<>();
        map.put("cuid", C7261e0.m38054e());
        map.put(MapItem.KEY_ITEM_SID, "1");
        map.put("sv", C7261e0.m38065k());
        map.put("groupid", "0");
        map.put(C11807bt.f67116x, "0");
        map.put("osv", String.valueOf(C7261e0.m38062i()));
        map.put("vote_way", "0");
        String strM32357a = C6516d.m32357a(true);
        if (TextUtils.isEmpty(strM32357a)) {
            strM32357a = "";
        }
        map.put("user_point", strM32357a);
        map.put("st", String.valueOf(System.currentTimeMillis() / ((long) 1000)));
        map.put("business_trigger", "1");
        map.put("event_id", f32188b);
        map.put("sub_type", "");
        return map;
    }

    /* JADX INFO: renamed from: g */
    private final String m34332g() {
        List buttonsList;
        UgcEventPanelButtonConfig ugcEventPanelButtonConfig;
        List buttonsList2;
        JSONArray jSONArray = new JSONArray();
        UgcEventPanelConfig ugcEventPanelConfig = f32191e;
        Integer numValueOf = (ugcEventPanelConfig == null || (buttonsList2 = ugcEventPanelConfig.getButtonsList()) == null) ? null : Integer.valueOf(buttonsList2.size());
        if (numValueOf == null || numValueOf.intValue() == 0) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        for (int i10 = 0; i10 < iIntValue; i10++) {
            UgcEventPanelConfig ugcEventPanelConfig2 = f32191e;
            jSONArray.put((ugcEventPanelConfig2 == null || (buttonsList = ugcEventPanelConfig2.getButtonsList()) == null || (ugcEventPanelButtonConfig = (UgcEventPanelButtonConfig) buttonsList.get(i10)) == null) ? null : ugcEventPanelButtonConfig.getText());
        }
        return jSONArray.toString();
    }

    /* JADX INFO: renamed from: h */
    private final String m34333h() {
        UgcExtInfo ugcExtInfo;
        UgcPoint pos;
        UgcExtInfo ugcExtInfo2;
        UgcPoint pos2;
        UgcEventDynamicInfo ugcEventDynamicInfo = f32190d;
        Double dValueOf = null;
        Double dValueOf2 = (ugcEventDynamicInfo == null || (ugcExtInfo2 = ugcEventDynamicInfo.getUgcExtInfo()) == null || (pos2 = ugcExtInfo2.getPos()) == null) ? null : Double.valueOf(pos2.getX());
        UgcEventDynamicInfo ugcEventDynamicInfo2 = f32190d;
        if (ugcEventDynamicInfo2 != null && (ugcExtInfo = ugcEventDynamicInfo2.getUgcExtInfo()) != null && (pos = ugcExtInfo.getPos()) != null) {
            dValueOf = Double.valueOf(pos.getY());
        }
        if (dValueOf2 == null || dValueOf == null) {
            return "";
        }
        Bundle bundleM38260b = C7286r.m38260b(dValueOf2.doubleValue(), dValueOf.doubleValue());
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavCommonVerifyController", "墨卡托坐标为：" + bundleM38260b.getInt("MCx") + ',' + bundleM38260b.getInt("MCy"));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(bundleM38260b.getInt("MCx"));
        sb2.append(',');
        sb2.append(bundleM38260b.getInt("MCy"));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    private final boolean m34334i() {
        UgcEventPanelConfig ugcEventPanelConfig = f32191e;
        String content = ugcEventPanelConfig != null ? ugcEventPanelConfig.getContent() : null;
        return !(content == null || content.length() == 0);
    }

    /* JADX INFO: renamed from: j */
    private final boolean m34335j() {
        UgcEventVoiceConfig ugcEventVoiceConfig = f32192f;
        String content = ugcEventVoiceConfig != null ? ugcEventVoiceConfig.getContent() : null;
        return !(content == null || content.length() == 0);
    }

    /* JADX INFO: renamed from: k */
    private final void m34336k() {
        String content;
        UgcEventPanelConfig ugcEventPanelConfig = f32191e;
        if (ugcEventPanelConfig != null && ugcEventPanelConfig.getPattern() == 3) {
            TTSPlayerControl.playTTS("嗷嗷嗷", 1);
            return;
        }
        if (f32193g) {
            return;
        }
        UgcEventVoiceConfig ugcEventVoiceConfig = f32192f;
        if (ugcEventVoiceConfig == null || (content = ugcEventVoiceConfig.getContent()) == null) {
            UgcEventPanelConfig ugcEventPanelConfig2 = f32191e;
            content = ugcEventPanelConfig2 != null ? ugcEventPanelConfig2.getContent() : null;
        }
        TTSPlayerControl.playTTS(content, 1);
    }

    /* JADX INFO: renamed from: l */
    private final void m34337l() {
        C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("UgcEventFeedback"), m34310a("", true, ""), m34327c(true), null);
    }

    /* JADX INFO: renamed from: a */
    public final void m34339a(Integer num, String str, int i10) {
        String str2;
        UgcEventInquiryConfig inquiryConfig;
        UgcEventInquiryConfig inquiryConfig2;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavCommonVerifyController", "common verify go");
        }
        m34330e();
        UgcEventDynamicInfo ugcEventDynamicInfoM34307a = m34307a(i10);
        f32190d = ugcEventDynamicInfoM34307a;
        f32191e = (ugcEventDynamicInfoM34307a == null || (inquiryConfig2 = ugcEventDynamicInfoM34307a.getInquiryConfig()) == null) ? null : inquiryConfig2.getPanelConfig();
        UgcEventDynamicInfo ugcEventDynamicInfo = f32190d;
        f32192f = (ugcEventDynamicInfo == null || (inquiryConfig = ugcEventDynamicInfo.getInquiryConfig()) == null) ? null : inquiryConfig.getVoiceInfo();
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("panelConfig = ");
            UgcEventPanelConfig ugcEventPanelConfig = f32191e;
            sb2.append(ugcEventPanelConfig != null ? C6802c.m34412a(ugcEventPanelConfig) : null);
            sb2.append(" + voiceConfig = ");
            UgcEventVoiceConfig ugcEventVoiceConfig = f32192f;
            sb2.append(ugcEventVoiceConfig != null ? C6802c.m34413a(ugcEventVoiceConfig) : null);
            enumC7268i.m38122e("BNavCommonVerifyController", sb2.toString());
        }
        UgcEventPanelConfig ugcEventPanelConfig2 = f32191e;
        if (ugcEventPanelConfig2 != null) {
            ugcEventPanelConfig2.getPattern();
        }
        f32189c = i10;
        f32188b = str == null ? "" : str;
        StringBuilder sb3 = new StringBuilder("{");
        sb3.append(str);
        sb3.append("}_");
        UgcEventDynamicInfo ugcEventDynamicInfo2 = f32190d;
        sb3.append(ugcEventDynamicInfo2 != null ? Integer.valueOf(ugcEventDynamicInfo2.getInquiryConfigId()) : null);
        String string = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(num);
        sb4.append('_');
        UgcEventDynamicInfo ugcEventDynamicInfo3 = f32190d;
        sb4.append(ugcEventDynamicInfo3 != null ? ugcEventDynamicInfo3.getSubType() : 0);
        String string2 = sb4.toString();
        if (!m34318a(str)) {
            C7411b.m39083r().m39087a("8.0.3.1551", "1", string2, str);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavCommonVerifyController", "[startVerify] common verify stop by btn freq limit");
                return;
            }
            return;
        }
        if (!m34325b(string)) {
            C7411b.m39083r().m39087a("8.0.3.1551", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, string2, str);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavCommonVerifyController", "[startVerify] common verify stop by eventId freq limit");
                return;
            }
            return;
        }
        StringBuilder sb5 = new StringBuilder("ugc_");
        sb5.append(num);
        sb5.append('_');
        UgcEventDynamicInfo ugcEventDynamicInfo4 = f32190d;
        sb5.append(ugcEventDynamicInfo4 != null ? Integer.valueOf(ugcEventDynamicInfo4.getSubType()) : null);
        String string3 = sb5.toString();
        C6610a.f31289a.m33239f(string);
        boolean z10 = BNSettingManager.getBoolean(SettingParams.DebugKey.CLOSE_INQUIRY_FREQUENCY_LIMIT, false);
        boolean zM19366d = C4355a.m19359a(C4665a.m20958c().m20959a()).m19366d(string3);
        C6616g c6616gM37685a = C7055g.f34367a.m37685a(str, num, f32190d);
        C6617h c6617h = C6617h.f31302a;
        boolean zM33274c = c6617h.m33274c(c6616gM37685a);
        boolean z11 = z10 || (zM19366d && zM33274c);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavCommonVerifyController", "[startVerify] Bluetooth.isConnect = " + C4518b.m19928i().m19944f() + ", voiceValid = " + m34335j() + ", isAsrWork = " + C4342i.m19272a() + ", matchEventTypeLevelFreq = " + zM19366d + ", matchEventHourLevelFreq = " + zM33274c);
        }
        if (!C4518b.m19928i().m19944f() && m34335j() && C4342i.m19272a() && z11) {
            C7411b c7411bM39083r = C7411b.m39083r();
            UgcEventDynamicInfo ugcEventDynamicInfo5 = f32190d;
            String strValueOf = String.valueOf(ugcEventDynamicInfo5 != null ? Integer.valueOf(ugcEventDynamicInfo5.getInquiryConfigId()) : null);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(num);
            sb6.append('_');
            UgcEventDynamicInfo ugcEventDynamicInfo6 = f32190d;
            sb6.append(ugcEventDynamicInfo6 != null ? Integer.valueOf(ugcEventDynamicInfo6.getSubType()) : null);
            sb6.append('_');
            sb6.append(str);
            c7411bM39083r.m39086a("8.0.3.1499", strValueOf, sb6.toString());
            f32193g = true;
            e eVar = new e(num, str);
            C4338e c4338eM19198E = C4338e.m19198E();
            UgcEventVoiceConfig ugcEventVoiceConfig2 = f32192f;
            c4338eM19198E.m19222a(new C4343a(ugcEventVoiceConfig2 != null ? ugcEventVoiceConfig2.getContent() : null, eVar));
            C7411b c7411bM39083r2 = C7411b.m39083r();
            UgcEventDynamicInfo ugcEventDynamicInfo7 = f32190d;
            String strValueOf2 = String.valueOf(ugcEventDynamicInfo7 != null ? Integer.valueOf(ugcEventDynamicInfo7.getInquiryConfigId()) : null);
            StringBuilder sb7 = new StringBuilder();
            sb7.append(num);
            sb7.append('_');
            UgcEventDynamicInfo ugcEventDynamicInfo8 = f32190d;
            sb7.append(ugcEventDynamicInfo8 != null ? Integer.valueOf(ugcEventDynamicInfo8.getSubType()) : null);
            sb7.append('_');
            sb7.append(str);
            c7411bM39083r2.m39086a("8.0.2.1499", strValueOf2, sb7.toString());
        } else {
            zM19366d = zM19366d;
        }
        if (m34334i() && z11) {
            UgcEventPanelConfig ugcEventPanelConfig3 = f32191e;
            AbstractC6919t abstractC6919tM34326c = ugcEventPanelConfig3 != null ? f32187a.m34326c(num, ugcEventPanelConfig3, f32193g) : null;
            if (abstractC6919tM34326c != null) {
                abstractC6919tM34326c.mo35843a(new d());
            }
            boolean zMo23955g = abstractC6919tM34326c != null ? abstractC6919tM34326c.mo23955g() : false;
            f32194h = zMo23955g;
            if (zMo23955g) {
                m34336k();
                f32196j = System.currentTimeMillis();
                C4355a.m19359a(C4665a.m20958c().m20959a()).m19362a(string3);
                if (f32193g) {
                    C7411b c7411bM39083r3 = C7411b.m39083r();
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(num);
                    sb8.append('_');
                    UgcEventDynamicInfo ugcEventDynamicInfo9 = f32190d;
                    sb8.append(ugcEventDynamicInfo9 != null ? Integer.valueOf(ugcEventDynamicInfo9.getSubType()) : null);
                    c7411bM39083r3.m39087a("8.0.3.1548", "3", sb8.toString(), str);
                } else {
                    C7411b c7411bM39083r4 = C7411b.m39083r();
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append(num);
                    sb9.append('_');
                    UgcEventDynamicInfo ugcEventDynamicInfo10 = f32190d;
                    sb9.append(ugcEventDynamicInfo10 != null ? Integer.valueOf(ugcEventDynamicInfo10.getSubType()) : null);
                    c7411bM39083r4.m39087a("8.0.3.1548", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, sb9.toString(), str);
                }
            } else if (f32193g) {
                C4355a.m19359a(C4665a.m20958c().m20959a()).m19362a(string3);
            }
            C7411b c7411bM39083r5 = C7411b.m39083r();
            UgcEventDynamicInfo ugcEventDynamicInfo11 = f32190d;
            String strValueOf3 = String.valueOf(ugcEventDynamicInfo11 != null ? Integer.valueOf(ugcEventDynamicInfo11.getInquiryConfigId()) : null);
            StringBuilder sb10 = new StringBuilder();
            sb10.append(num);
            str2 = string3;
            sb10.append('_');
            UgcEventDynamicInfo ugcEventDynamicInfo12 = f32190d;
            sb10.append(ugcEventDynamicInfo12 != null ? Integer.valueOf(ugcEventDynamicInfo12.getSubType()) : null);
            sb10.append('_');
            sb10.append(str);
            c7411bM39083r5.m39086a("8.0.2.1498", strValueOf3, sb10.toString());
        } else {
            c6616gM37685a = c6616gM37685a;
            str2 = string3;
            if (enumC7268i.m38120d()) {
                StringBuilder sb11 = new StringBuilder("panel data not valid ");
                UgcEventPanelConfig ugcEventPanelConfig4 = f32191e;
                sb11.append(ugcEventPanelConfig4 != null ? ugcEventPanelConfig4.getContent() : null);
                enumC7268i.m38122e("BNavCommonVerifyController", sb11.toString());
            }
        }
        if (!f32194h && f32193g) {
            C7411b c7411bM39083r6 = C7411b.m39083r();
            StringBuilder sb12 = new StringBuilder();
            sb12.append(num);
            sb12.append('_');
            UgcEventDynamicInfo ugcEventDynamicInfo13 = f32190d;
            sb12.append(ugcEventDynamicInfo13 != null ? Integer.valueOf(ugcEventDynamicInfo13.getSubType()) : null);
            c7411bM39083r6.m39087a("8.0.3.1548", "1", sb12.toString(), str);
        }
        StringBuilder sb13 = new StringBuilder();
        sb13.append(num);
        sb13.append('_');
        UgcEventDynamicInfo ugcEventDynamicInfo14 = f32190d;
        sb13.append(ugcEventDynamicInfo14 != null ? Integer.valueOf(ugcEventDynamicInfo14.getSubType()) : null);
        String string4 = sb13.toString();
        if (f32194h || f32193g) {
            c6617h.m33273b(c6616gM37685a);
            C4355a c4355aM19359a = C4355a.m19359a(C4665a.m20958c().m20959a());
            String str3 = str2;
            String strM19364b = c4355aM19359a.m19364b(str3);
            strM19364b.getClass();
            String strM19365c = c4355aM19359a.m19365c(str3);
            strM19365c.getClass();
            C7411b.m39083r().m39087a("8.8.8.21", string4, strM19364b, strM19365c);
            return;
        }
        if (!zM19366d) {
            C7411b.m39083r().m39087a("8.0.3.1547", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, string4, str);
        } else {
            if (zM33274c) {
                return;
            }
            C7411b.m39083r().m39087a("8.0.3.1551", "3", string2, str);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavCommonVerifyController", "[startVerify] event inquiry stop by hourly frequency limit");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m34342c() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("[hidePanel] pattern=");
            UgcEventPanelConfig ugcEventPanelConfig = f32191e;
            sb2.append(ugcEventPanelConfig != null ? Integer.valueOf(ugcEventPanelConfig.getPattern()) : null);
            enumC7268i.m38122e("BNavCommonVerifyController", sb2.toString());
        }
        UgcEventPanelConfig ugcEventPanelConfig2 = f32191e;
        if (ugcEventPanelConfig2 != null) {
            f32187a.m34321b(ugcEventPanelConfig2.getPattern());
        }
        if (f32194h) {
            f32197k = System.currentTimeMillis();
        }
        C7411b c7411bM39083r = C7411b.m39083r();
        UgcEventDynamicInfo ugcEventDynamicInfo = f32190d;
        String strValueOf = String.valueOf(ugcEventDynamicInfo != null ? Integer.valueOf(ugcEventDynamicInfo.getInquiryConfigId()) : null);
        StringBuilder sb3 = new StringBuilder();
        UgcEventDynamicInfo ugcEventDynamicInfo2 = f32190d;
        sb3.append(ugcEventDynamicInfo2 != null ? Integer.valueOf(ugcEventDynamicInfo2.getType()) : null);
        sb3.append('_');
        UgcEventDynamicInfo ugcEventDynamicInfo3 = f32190d;
        sb3.append(ugcEventDynamicInfo3 != null ? Integer.valueOf(ugcEventDynamicInfo3.getSubType()) : null);
        sb3.append('_');
        sb3.append(f32188b);
        c7411bM39083r.m39087a("8.0.2.7", strValueOf, sb3.toString(), String.valueOf((f32197k - f32196j) / ((long) 1000)));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.a$b */
    public static final class b implements InterfaceC6219b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Integer f32199a;

        public b(Integer num) {
            this.f32199a = num;
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.lightfeedback.InterfaceC6219b
        /* JADX INFO: renamed from: a */
        public void mo30350a(int i10, C6218a c6218a) {
            c6218a.getClass();
            C6800a.f32187a.m34312a(i10, c6218a.m30348b(), this.f32199a);
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.lightfeedback.InterfaceC6219b
        /* JADX INFO: renamed from: b */
        public void mo30351b() {
            C6800a.f32187a.m34316a(this.f32199a);
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.lightfeedback.InterfaceC6219b
        /* JADX INFO: renamed from: a */
        public void mo30349a() {
            C6800a.f32187a.m34323b(this.f32199a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.a$a */
    public static final class a implements C6888i.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Integer f32198a;

        public a(Integer num) {
            this.f32198a = num;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: a */
        public void mo34345a(int i10, C6888i.k kVar) {
            C6800a c6800a = C6800a.f32187a;
            String strM35850a = kVar != null ? kVar.m35850a() : null;
            if (strM35850a == null) {
                strM35850a = "";
            }
            c6800a.m34312a(i10, strM35850a, this.f32198a);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: b */
        public void mo34346b() {
            C6800a.f32187a.m34323b(this.f32198a);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: a */
        public void mo34344a() {
            C6800a.f32187a.m34316a(this.f32198a);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m34343d() {
        return f32195i;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.a$e */
    public static final class e extends AbstractC4346d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Integer f32201c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f32202d;

        public e(Integer num, String str) {
            this.f32201c = num;
            this.f32202d = str;
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4346d
        /* JADX INFO: renamed from: a */
        public void mo19280a(String str, boolean z10) {
            super.mo19280a(str, z10);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavCommonVerifyController", "common verify voiceResult " + m19309a());
            }
            C7411b c7411bM39083r = C7411b.m39083r();
            C6800a c6800a = C6800a.f32187a;
            UgcEventDynamicInfo ugcEventDynamicInfoM34338a = c6800a.m34338a();
            String strValueOf = String.valueOf(ugcEventDynamicInfoM34338a != null ? Integer.valueOf(ugcEventDynamicInfoM34338a.getInquiryConfigId()) : null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f32201c);
            sb2.append('_');
            UgcEventDynamicInfo ugcEventDynamicInfoM34338a2 = c6800a.m34338a();
            sb2.append(ugcEventDynamicInfoM34338a2 != null ? Integer.valueOf(ugcEventDynamicInfoM34338a2.getSubType()) : null);
            sb2.append('_');
            sb2.append(this.f32202d);
            c7411bM39083r.m39086a("8.0.2.1502", strValueOf, sb2.toString());
            C4866b c4866bM19309a = m19309a();
            c6800a.m34329d(c4866bM19309a != null ? c4866bM19309a.f22957K0 : null);
            C6741d.m33915k().m33933i();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            C6800a c6800a = C6800a.f32187a;
            c6800a.m34342c();
            c6800a.m34340a(false);
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            C6800a c6800a = C6800a.f32187a;
            UgcEventVoiceConfig ugcEventVoiceConfigM34341b = c6800a.m34341b();
            jSONObject.put("voice_recogition_opt", ugcEventVoiceConfigM34341b != null ? ugcEventVoiceConfigM34341b.getVoiceRecogitionOpt() : null);
            interfaceC4353k.getClass();
            C4354a c4354aM19344c = interfaceC4353k.mo19331b().m19344c("ugc_verify_common");
            UgcEventVoiceConfig ugcEventVoiceConfigM34341b2 = c6800a.m34341b();
            C4354a c4354aM19338a = c4354aM19344c.m19336a(ugcEventVoiceConfigM34341b2 != null ? ugcEventVoiceConfigM34341b2.getContent() : null).m19338a(jSONObject);
            c4354aM19338a.getClass();
            return c4354aM19338a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final UgcEventVoiceConfig m34341b() {
        return f32192f;
    }

    /* JADX INFO: renamed from: b */
    private final List<C6888i.k> m34320b(List<UgcEventPanelButtonConfig> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavCommonVerifyController", String.valueOf(arrayList));
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(new C6888i.k(list.get(i10).getText(), list.get(i10).getIcon(), list.get(i10).getAction()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m34325b(String str) {
        boolean z10 = false;
        if (BNSettingManager.getBoolean(SettingParams.DebugKey.CLOSE_INQUIRY_FREQUENCY_LIMIT, false)) {
            return true;
        }
        if (str != null && str.length() != 0) {
            int i10 = C5044f.m23195c().f24112X.f24392a;
            C6610a c6610a = C6610a.f31289a;
            if (!c6610a.m33237d(f32188b) || (c6610a.m33237d(f32188b) && (System.currentTimeMillis() - c6610a.m33235b(f32188b)) / ((long) 1000) > i10)) {
                z10 = true;
            }
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavCommonVerifyController", "verify = " + z10 + ' ');
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.a$c */
    public static final class c extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f32200a;

        public c(boolean z10) {
            this.f32200a = z10;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavCommonVerifyController", "common verify request on success,statusCode = " + i10 + "json = " + str);
            }
            if (str == null || str.length() == 0) {
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("help_info") : null;
                String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("show_copy") : null;
                String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("broadcast_copy") : null;
                if (jSONObjectOptJSONObject2 != null) {
                    jSONObjectOptJSONObject2.optString("help_num");
                }
                if (this.f32200a) {
                    return;
                }
                if (strOptString2 == null || C19614g0.m93923o0(strOptString2)) {
                    strOptString2 = C7080b.m37807g(C4662R.string.ugc_string_rg_common_notification_report_success_content);
                }
                if (C4338e.m19198E().m19259t()) {
                    C4338e.m19198E().m19229a(strOptString2);
                } else {
                    TTSPlayerControl.playTTS(strOptString2, 1);
                }
                C6823s c6823sM34780f0 = C6823s.m34780f0();
                if (strOptString == null) {
                    strOptString = C7080b.m37807g(C4662R.string.ugc_string_rg_common_notification_report_success_content);
                }
                c6823sM34780f0.m34893c(strOptString);
            } catch (Exception unused) {
                EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38124f();
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavCommonVerifyController", "common verify request on failure,statusCode = " + i10 + "json = " + str);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m34328c(String str) {
        C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("UgcEventFeedback"), m34310a("", false, str), m34327c(false), null);
    }

    /* JADX INFO: renamed from: c */
    private final InterfaceC7338l m34327c(boolean z10) {
        return new c(z10);
    }

    /* JADX INFO: renamed from: c */
    private final AbstractC6919t m34326c(Integer num, UgcEventPanelConfig ugcEventPanelConfig, boolean z10) {
        if (ugcEventPanelConfig.getPattern() == 3) {
            return m34319b(num, ugcEventPanelConfig, z10);
        }
        return m34308a(num, ugcEventPanelConfig, z10);
    }

    /* JADX INFO: renamed from: b */
    private final void m34321b(int i10) {
        if (i10 == 3) {
            C6823s.m34780f0().m34910e(1);
        } else {
            C6823s.m34780f0().m34886c(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    private final AbstractC6919t m34319b(Integer num, UgcEventPanelConfig ugcEventPanelConfig, boolean z10) {
        C6221d c6221d = new C6221d(null, null, null, 0, false, null, null, 0, 255, null);
        c6221d.m30373b(1);
        c6221d.m30371a(!z10);
        c6221d.m30366a(ugcEventPanelConfig.getDisplayDuration() * 1000);
        String content = ugcEventPanelConfig.getContent();
        if (content == null) {
            content = "";
        }
        c6221d.m30369a(content);
        c6221d.m30370a(f32187a.m34311a(ugcEventPanelConfig.getButtonsList()));
        c6221d.m30367a(new b(num));
        return C6828x.m34987a().m35221a(c6221d);
    }

    /* JADX INFO: renamed from: a */
    public final UgcEventDynamicInfo m34338a() {
        return f32190d;
    }

    /* JADX INFO: renamed from: a */
    public final void m34340a(boolean z10) {
        f32193g = z10;
    }

    /* JADX INFO: renamed from: a */
    private final UgcEventDynamicInfo m34307a(int i10) {
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getUgcDynamicVerifyConfig(bundle, i10);
        if (!bundle.containsKey("pb_data")) {
            return null;
        }
        MessageMicro messageLite = ProtobufUtils.getMessageLite(C15512k0.m79893b(UgcEventDynamicInfo.class).mo79884h(), bundle.getByteArray("pb_data"));
        messageLite.getClass();
        if (messageLite instanceof UgcEventDynamicInfo) {
            return (UgcEventDynamicInfo) messageLite;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ HashMap m34309a(C6800a c6800a, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        return c6800a.m34310a(str, z10, str2);
    }

    /* JADX INFO: renamed from: a */
    private final HashMap<String, String> m34310a(String str, boolean z10, String str2) {
        String strM23170a;
        UgcExtInfo ugcExtInfo;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavCommonVerifyController", "common verify getParams : isByClose " + z10 + " clickButton " + str2 + " dialogue " + str + ' ');
        }
        HashMap<String, String> mapM34331f = m34331f();
        UgcEventDynamicInfo ugcEventDynamicInfo = f32190d;
        String poiName = null;
        mapM34331f.put("inquiry_config_id", String.valueOf(ugcEventDynamicInfo != null ? Integer.valueOf(ugcEventDynamicInfo.getInquiryConfigId()) : null));
        UgcEventDynamicInfo ugcEventDynamicInfo2 = f32190d;
        mapM34331f.put("meta", ugcEventDynamicInfo2 != null ? ugcEventDynamicInfo2.getMeta() : null);
        UgcEventPanelConfig ugcEventPanelConfig = f32191e;
        String content = ugcEventPanelConfig != null ? ugcEventPanelConfig.getContent() : null;
        if (content == null) {
            content = "";
        }
        mapM34331f.put("panel_content", content);
        String strM34332g = m34332g();
        if (strM34332g == null) {
            strM34332g = "";
        }
        mapM34331f.put("panel_buttons_text", strM34332g);
        UgcEventDynamicInfo ugcEventDynamicInfo3 = f32190d;
        mapM34331f.put("broker_type", String.valueOf(ugcEventDynamicInfo3 != null ? Integer.valueOf(ugcEventDynamicInfo3.getType()) : null));
        UgcEventDynamicInfo ugcEventDynamicInfo4 = f32190d;
        mapM34331f.put("broker_sub_type", String.valueOf(ugcEventDynamicInfo4 != null ? Integer.valueOf(ugcEventDynamicInfo4.getSubType()) : null));
        UgcEventDynamicInfo ugcEventDynamicInfo5 = f32190d;
        if (ugcEventDynamicInfo5 != null && (ugcExtInfo = ugcEventDynamicInfo5.getUgcExtInfo()) != null) {
            poiName = ugcExtInfo.getPoiName();
        }
        mapM34331f.put("address", poiName);
        mapM34331f.put("point", m34333h());
        mapM34331f.put("dialogue", str);
        mapM34331f.put("intention", "ugc_verify_common");
        mapM34331f.put("vote_type", z10 ? "5" : "7");
        mapM34331f.put("click_button", str2);
        m34317a(mapM34331f);
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getUgcTollInfo(bundle);
        if (!C7283p0.m38228d(bundle.getString("ext_info"))) {
            mapM34331f.put("ext_info", bundle.getString("ext_info"));
        }
        mapM34331f.put("broker_sub_type", String.valueOf(bundle.getInt("broker_sub_type")));
        mapM34331f.put("broker_type", String.valueOf(bundle.getInt("broker_type")));
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : mapM34331f.entrySet()) {
            arrayList.add(new C7336j(entry.getKey(), entry.getValue()));
        }
        try {
            strM23170a = C5042d.m23170a(arrayList);
            strM23170a.getClass();
        } catch (Exception e10) {
            EnumC7268i.UGC.m38108a("BNavCommonVerifyController", e10);
            strM23170a = "";
        }
        mapM34331f.put(HttpConstants.SIGN, JNITrajectoryControl.sInstance.getUrlParamsSign(strM23170a));
        for (Map.Entry<String, String> entry2 : mapM34331f.entrySet()) {
            String key = entry2.getKey();
            if (entry2.getValue() == null) {
                mapM34331f.put(key, "");
            }
        }
        return mapM34331f;
    }

    /* JADX INFO: renamed from: a */
    private final void m34317a(HashMap<String, String> map) {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(12, f32189c, bundle);
        long j10 = bundle.getLong("nLinkID");
        double d10 = bundle.getDouble("gcjLongitude", -1.0d);
        double d11 = bundle.getDouble("gcjLatitude", -1.0d);
        double d12 = bundle.getDouble(RouteGuideParams.RGKey.AssistInfo.Speed, 0.0d);
        Bundle bundleM38260b = C7286r.m38260b(d10, d11);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavCommonVerifyController", "墨卡托坐标为：" + bundleM38260b.getInt("MCx") + ',' + bundleM38260b.getInt("MCy"));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(bundleM38260b.getInt("MCx"));
        sb2.append(',');
        sb2.append(bundleM38260b.getInt("MCy"));
        String string = sb2.toString();
        String strValueOf = String.valueOf(j10);
        String strValueOf2 = String.valueOf(d12);
        map.put("yaw_linkid", strValueOf);
        map.put("yaw_point", string);
        map.put("action_speed", strValueOf2);
        map.put("action_type", f32189c == -1 ? "1" : "0");
    }

    /* JADX INFO: renamed from: a */
    private final boolean m34318a(String str) {
        boolean z10 = false;
        if (BNSettingManager.getBoolean(SettingParams.DebugKey.CLOSE_INQUIRY_FREQUENCY_LIMIT, false)) {
            return true;
        }
        if (str != null && str.length() != 0) {
            int i10 = C5044f.m23195c().f24112X.f24393b;
            C6610a c6610a = C6610a.f31289a;
            if (!c6610a.m33236c(str) || (c6610a.m33236c(str) && (System.currentTimeMillis() - c6610a.m33232a(str)) / ((long) 1000) > i10)) {
                z10 = true;
            }
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNavCommonVerifyController", "btnVerify = " + z10);
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    private final AbstractC6919t m34308a(Integer num, UgcEventPanelConfig ugcEventPanelConfig, boolean z10) {
        return C6828x.m34987a().m35222a(new C6934e().m36507c(ugcEventPanelConfig.getPattern()).m36505b(!z10).m36497a(ugcEventPanelConfig.getDisplayDuration() * 1000).m36502a(true).m36508c(ugcEventPanelConfig.getContent()).m36500a(ugcEventPanelConfig.getSubContent()).m36501a(m34320b(ugcEventPanelConfig.getButtonsList())).m36498a(new a(num)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m34312a(int i10, String str, Integer num) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavCommonVerifyController", "[handleButtonClick] index=" + i10 + ",buttonName=" + str + ",eventType:" + num);
        }
        m34328c(str);
        C7411b c7411bM39083r = C7411b.m39083r();
        UgcEventDynamicInfo ugcEventDynamicInfo = f32190d;
        String strValueOf = String.valueOf(ugcEventDynamicInfo != null ? Integer.valueOf(ugcEventDynamicInfo.getInquiryConfigId()) : null);
        UgcEventDynamicInfo ugcEventDynamicInfo2 = f32190d;
        c7411bM39083r.m39087a("8.0.1.1499", strValueOf, String.valueOf(ugcEventDynamicInfo2 != null ? Integer.valueOf(ugcEventDynamicInfo2.getSubType()) : null), f32188b);
        C4338e.m19198E().m19241d();
        m34342c();
        f32193g = false;
        C7411b c7411bM39083r2 = C7411b.m39083r();
        UgcEventDynamicInfo ugcEventDynamicInfo3 = f32190d;
        String strValueOf2 = String.valueOf(ugcEventDynamicInfo3 != null ? Integer.valueOf(ugcEventDynamicInfo3.getInquiryConfigId()) : null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(num);
        sb2.append('_');
        UgcEventDynamicInfo ugcEventDynamicInfo4 = f32190d;
        sb2.append(ugcEventDynamicInfo4 != null ? Integer.valueOf(ugcEventDynamicInfo4.getSubType()) : null);
        sb2.append('_');
        sb2.append(f32188b);
        c7411bM39083r2.m39087a("8.0.2.30", strValueOf2, sb2.toString(), String.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m34316a(Integer num) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNavCommonVerifyController", "[handleCloseClick] eventType:" + num);
        }
        m34337l();
        C7411b c7411bM39083r = C7411b.m39083r();
        UgcEventDynamicInfo ugcEventDynamicInfo = f32190d;
        String strValueOf = String.valueOf(ugcEventDynamicInfo != null ? Integer.valueOf(ugcEventDynamicInfo.getInquiryConfigId()) : null);
        UgcEventDynamicInfo ugcEventDynamicInfo2 = f32190d;
        c7411bM39083r.m39087a("8.0.1.1499", strValueOf, String.valueOf(ugcEventDynamicInfo2 != null ? Integer.valueOf(ugcEventDynamicInfo2.getSubType()) : null), f32188b);
        C4338e.m19198E().m19241d();
        m34342c();
        f32193g = false;
        C7411b c7411bM39083r2 = C7411b.m39083r();
        UgcEventDynamicInfo ugcEventDynamicInfo3 = f32190d;
        String strValueOf2 = String.valueOf(ugcEventDynamicInfo3 != null ? Integer.valueOf(ugcEventDynamicInfo3.getInquiryConfigId()) : null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(num);
        sb2.append('_');
        UgcEventDynamicInfo ugcEventDynamicInfo4 = f32190d;
        sb2.append(ugcEventDynamicInfo4 != null ? Integer.valueOf(ugcEventDynamicInfo4.getSubType()) : null);
        sb2.append('_');
        sb2.append(f32188b);
        c7411bM39083r2.m39087a("8.0.2.30", strValueOf2, sb2.toString(), "5");
    }

    /* JADX INFO: renamed from: a */
    private final List<C6218a> m34311a(List<UgcEventPanelButtonConfig> list) {
        if (list == null) {
            return C20803r.m97725l();
        }
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String text = ((UgcEventPanelButtonConfig) it.next()).getText();
            text.getClass();
            arrayList.add(new C6218a(text, null, 2, null));
        }
        return arrayList;
    }
}
