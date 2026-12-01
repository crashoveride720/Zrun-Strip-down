package com.baidu.navisdk.p159ui.routeguide.model;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.entity.p068pb.UgcEventDynamicInfo;
import com.baidu.entity.pb.UgcEventInquiryConfig;
import com.baidu.entity.pb.UgcEventPanelButtonConfig;
import com.baidu.entity.pb.UgcEventPanelConfig;
import com.baidu.entity.pb.UgcEventVoiceConfig;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4350h;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.asr.query.C4355a;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.module.asr.C4978h;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i;
import com.baidu.navisdk.p159ui.routeguide.utils.C7051c;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.C6218a;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.C6221d;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.InterfaceC6219b;
import com.baidu.navisdk.ugc.report.voice.C6605c;
import com.baidu.navisdk.ugc.report.voice.InterfaceC6604b;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.platform.comjni.tools.ProtobufUtils;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.protobuf.micro.MessageMicro;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.o */
/* JADX INFO: loaded from: classes3.dex */
public class C6944o {

    /* JADX INFO: renamed from: f */
    private static final String f33732f = "o";

    /* JADX INFO: renamed from: a */
    public boolean f33733a;

    /* JADX INFO: renamed from: b */
    private boolean f33734b;

    /* JADX INFO: renamed from: c */
    private boolean f33735c;

    /* JADX INFO: renamed from: d */
    public List<C6888i.k> f33736d;

    /* JADX INFO: renamed from: e */
    private int f33737e;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.o$b */
    public class b extends AbstractC6919t.f {
        public b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            C6944o c6944o = C6944o.this;
            if (c6944o.f33733a) {
                c6944o.f33733a = false;
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.o$e */
    public class e implements InterfaceC6604b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f33743a;

        public e(C6944o c6944o, boolean z10) {
            this.f33743a = z10;
        }

        @Override // com.baidu.navisdk.ugc.report.voice.InterfaceC6604b
        /* JADX INFO: renamed from: a */
        public void mo33194a() {
        }

        @Override // com.baidu.navisdk.ugc.report.voice.InterfaceC6604b
        /* JADX INFO: renamed from: b */
        public void mo33195b() {
            String string = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_fail);
            if (this.f33743a) {
                C4978h.m22787b(string);
            } else {
                TTSPlayerControl.playTTS(string, 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.o$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        private static final C6944o f33744a = new C6944o(null);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.o$g */
    public enum g {
        ACCIDENT(1),
        ROAD_BUILD(2),
        ROAD_CLOSED(3),
        JAM(4),
        NOTIFICATION_CLOSE(5);


        /* JADX INFO: renamed from: a */
        private int f33751a;

        g(int i10) {
            this.f33751a = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m36726a() {
            return this.f33751a;
        }
    }

    private C6944o() {
        this.f33733a = false;
        this.f33734b = false;
        this.f33735c = false;
        this.f33736d = new ArrayList();
        this.f33737e = -1;
    }

    /* JADX INFO: renamed from: a */
    private void m36705a(AbstractC6919t abstractC6919t, UgcEventVoiceConfig ugcEventVoiceConfig) {
        String content = (ugcEventVoiceConfig == null || TextUtils.isEmpty(ugcEventVoiceConfig.getContent())) ? "" : ugcEventVoiceConfig.getContent();
        JSONArray jSONArray = new JSONArray();
        try {
            for (C6888i.k kVar : this.f33736d) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", kVar.m35850a());
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        if (TextUtils.isEmpty(content)) {
            content = JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_jam_report_notication_title);
        }
        C7411b.m39083r().m39087a("3.c.k.2", "1", null, null);
        if (!C4355a.m19359a(C4665a.m20958c().m20959a()).m19367e("ugc_cause_2")) {
            TTSPlayerControl.playTTS(content, 1);
            return;
        }
        if (abstractC6919t != null) {
            abstractC6919t.mo30386K();
        }
        C4355a.m19359a(C4665a.m20958c().m20959a()).m19362a("ugc_cause_2");
        C4338e.m19198E().m19222a(new C4343a(content, new a(jSONArray), false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m36712b(String str) {
        int iM36701a;
        m36716f();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f33732f, "jsonString = " + str);
        }
        if (!TextUtils.isEmpty(str) && (iM36701a = m36701a(str)) >= 0 && m36708a(iM36701a, false)) {
            int iM36726a = g.NOTIFICATION_CLOSE.m36726a();
            if (iM36701a == 4) {
                iM36726a = g.JAM.m36726a();
            } else if (iM36701a == 5) {
                iM36726a = g.ACCIDENT.m36726a();
            } else if (iM36701a == 6) {
                iM36726a = g.ROAD_BUILD.m36726a();
            } else if (iM36701a == 7) {
                iM36726a = g.ROAD_CLOSED.m36726a();
            }
            C7411b.m39083r().m39087a("3.u.6.1", "1", iM36726a + "", null);
        }
    }

    /* JADX INFO: renamed from: c */
    private AbstractC6919t m36713c(UgcEventPanelConfig ugcEventPanelConfig) {
        return ugcEventPanelConfig.getPattern() == 3 ? m36709b(ugcEventPanelConfig) : m36703a(ugcEventPanelConfig);
    }

    /* JADX INFO: renamed from: e */
    public static C6944o m36715e() {
        return f.f33744a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m36716f() {
        int i10 = this.f33737e;
        if (i10 == -1) {
            return;
        }
        if (i10 == 3) {
            C6823s.m34780f0().m34910e(1);
        } else {
            C6823s.m34780f0().m34886c(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m36717g() {
        C6828x.m34987a().m35278e(4).m35925k(100).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_notification_fail)).m35916c(C7080b.m37807g(C4662R.string.nsdk_string_ugc_cancel_jam_report_title)).mo23955g();
    }

    /* JADX INFO: renamed from: d */
    public boolean m36724d() {
        UgcEventVoiceConfig voiceInfo;
        UgcEventPanelConfig panelConfig;
        UgcEventInquiryConfig inquiryConfig;
        UgcEventDynamicInfo ugcEventDynamicInfoM36702a = m36702a(-3);
        if (ugcEventDynamicInfoM36702a == null || (inquiryConfig = ugcEventDynamicInfoM36702a.getInquiryConfig()) == null) {
            voiceInfo = null;
            panelConfig = null;
        } else {
            panelConfig = inquiryConfig.getPanelConfig();
            voiceInfo = inquiryConfig.getVoiceInfo();
        }
        if (panelConfig != null) {
            this.f33736d = m36710b(panelConfig.getButtonsList());
            this.f33737e = panelConfig.getPattern();
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            String str = f33732f;
            StringBuilder sb2 = new StringBuilder("panelConfig = ");
            sb2.append(panelConfig != null ? panelConfig.toString() : "");
            sb2.append("voiceConfig = ");
            sb2.append(voiceInfo != null ? voiceInfo.toString() : "");
            enumC7268i.m38122e(str, sb2.toString());
        }
        AbstractC6919t abstractC6919tM36714d = m36714d(panelConfig);
        boolean zMo23955g = abstractC6919tM36714d != null ? abstractC6919tM36714d.mo23955g() : false;
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(f33732f, "showJamReportNotificationView, result = " + zMo23955g);
        }
        if (zMo23955g) {
            if (panelConfig != null && panelConfig.getPattern() == 3) {
                TTSPlayerControl.playTTS("嗷嗷嗷", 1);
            }
            C7411b.m39083r().m39087a("3.u.6", null, null, null);
            m36705a(abstractC6919tM36714d, voiceInfo);
        }
        return zMo23955g;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.o$d */
    public class d implements C6888i.l {
        public d() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: a */
        public void mo34345a(int i10, C6888i.k kVar) {
            C6944o.this.m36712b(kVar.m35851b());
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: b */
        public void mo34346b() {
            C6944o c6944o = C6944o.this;
            if (c6944o.f33733a) {
                c6944o.f33733a = false;
            }
            C6741d.m33915k().m33933i();
            C6944o.this.m36716f();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6888i.l
        /* JADX INFO: renamed from: a */
        public void mo34344a() {
            C6944o.this.m36716f();
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m36723c() {
        return this.f33734b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.o$c */
    public class c implements InterfaceC6219b {
        public c() {
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.lightfeedback.InterfaceC6219b
        /* JADX INFO: renamed from: a */
        public void mo30349a() {
            C6944o c6944o = C6944o.this;
            if (c6944o.f33733a) {
                c6944o.f33733a = false;
            }
            C6741d.m33915k().m33933i();
            C6944o.this.m36716f();
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.lightfeedback.InterfaceC6219b
        /* JADX INFO: renamed from: b */
        public void mo30351b() {
            C6944o.this.m36716f();
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.lightfeedback.InterfaceC6219b
        /* JADX INFO: renamed from: a */
        public void mo30350a(int i10, C6218a c6218a) {
            C6944o.this.m36712b(c6218a.m30347a());
        }
    }

    public /* synthetic */ C6944o(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.o$a */
    public class a extends AbstractC4350h {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ JSONArray f33738c;

        public a(JSONArray jSONArray) {
            this.f33738c = jSONArray;
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4350h
        /* JADX INFO: renamed from: a */
        public void mo19314a(String str, int i10) {
            super.mo19314a(str, i10);
            C7411b.m39083r().m39087a("3.c.k.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            C7411b.m39083r().m39087a("3.u.6.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, (i10 + 1) + "", null);
            C6944o c6944o = C6944o.this;
            c6944o.m36712b(c6944o.f33736d.get(i10).m35851b());
            C4338e.m19198E().m19241d();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4350h
        /* JADX INFO: renamed from: c */
        public void mo19315c() {
            C7411b.m39083r().m39087a("3.c.k.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            C6944o c6944o = C6944o.this;
            if (c6944o.f33733a) {
                c6944o.f33733a = false;
                C4338e.m19198E().m19241d();
                C6944o.this.m36717g();
            }
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            C6823s.m34780f0().m34886c(2);
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return interfaceC4353k.mo19329a("ugc_cause_2", this.f33738c);
        }
    }

    /* JADX INFO: renamed from: b */
    private AbstractC6919t m36709b(UgcEventPanelConfig ugcEventPanelConfig) {
        List<C6888i.k> list;
        String content = ugcEventPanelConfig.getContent();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38117c() && LogUtil.LOGGABLE && (list = this.f33736d) != null && list.isEmpty() && content == null) {
            content = C7051c.m37638b(this.f33736d);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(f33732f, "getNotificationView: add test data");
            }
        }
        C6221d c6221d = new C6221d();
        c6221d.m30366a(ugcEventPanelConfig.getDisplayDuration() * 1000);
        if (content == null) {
            content = "";
        }
        c6221d.m30369a(content);
        c6221d.m30373b(1);
        c6221d.m30370a(m36704a(ugcEventPanelConfig.getButtonsList()));
        c6221d.m30367a(new c());
        return C6828x.m34987a().m35221a(c6221d);
    }

    /* JADX INFO: renamed from: b */
    private List<C6888i.k> m36710b(List<UgcEventPanelButtonConfig> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                arrayList.add(new C6888i.k(list.get(i10).getText(), list.get(i10).getIcon(), list.get(i10).getAction()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public void m36721b(boolean z10) {
        this.f33734b = z10;
    }

    /* JADX INFO: renamed from: b */
    public boolean m36722b() {
        return this.f33735c;
    }

    /* JADX INFO: renamed from: a */
    public boolean m36720a(float f10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f33732f, "speedCheck: speed --> " + (((double) f10) * 3.6d));
        }
        return ((double) f10) * 3.6d < 20.0d;
    }

    /* JADX INFO: renamed from: a */
    public void m36718a() {
        if (this.f33733a) {
            this.f33733a = false;
            C4338e.m19198E().m19241d();
        }
    }

    /* JADX INFO: renamed from: a */
    private AbstractC6919t m36703a(UgcEventPanelConfig ugcEventPanelConfig) {
        List<C6888i.k> list;
        String content = ugcEventPanelConfig.getContent();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38117c() && LogUtil.LOGGABLE && (list = this.f33736d) != null && list.isEmpty() && content == null) {
            content = C7051c.m37638b(this.f33736d);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(f33732f, "getNotificationView: add test data");
            }
        }
        return C6828x.m34987a().m35222a(new C6934e().m36507c(2).m36497a(ugcEventPanelConfig.getDisplayDuration() * 1000).m36508c(content).m36501a(m36710b(ugcEventPanelConfig.getButtonsList())).m36498a(new d()));
    }

    /* JADX INFO: renamed from: d */
    private AbstractC6919t m36714d(UgcEventPanelConfig ugcEventPanelConfig) {
        if (ugcEventPanelConfig == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(f33732f, "getNotificationView: panelConfig is null");
            }
            return null;
        }
        AbstractC6919t abstractC6919tM36713c = m36713c(ugcEventPanelConfig);
        if (abstractC6919tM36713c == null) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c(f33732f, "getNotificationView: view == null");
            }
            return null;
        }
        abstractC6919tM36713c.mo35843a(new b());
        return abstractC6919tM36713c;
    }

    /* JADX INFO: renamed from: a */
    private boolean m36708a(int i10, boolean z10) {
        C6741d.m33915k().m33933i();
        if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            C4978h.m22787b(JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_error));
            return false;
        }
        C4906l c4906lM38709d = C7365g.m38703j().m38709d();
        if (c4906lM38709d != null && c4906lM38709d.f23359b > 0.0d && c4906lM38709d.f23358a > 0.0d) {
            C6605c.m33205c().mo33193a(i10, 20, new e(this, z10), 2, 2);
            return true;
        }
        String string = JarUtils.getResources().getString(C4662R.string.asr_rg_ugc_report_error);
        if (z10) {
            TTSPlayerControl.playXDTTSText(string, 1);
        } else {
            TTSPlayerControl.playTTS(string, 1);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private int m36701a(String str) {
        int iOptInt;
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                iOptInt = -1;
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i10);
                        if (jSONObject != null && jSONObject.optString("key", "").equals("parent_type") && jSONObject.optInt("value") > 0) {
                            iOptInt = jSONObject.optInt("value");
                        }
                    } catch (JSONException e10) {
                        e = e10;
                        e.printStackTrace();
                    }
                }
            } else {
                iOptInt = -1;
            }
        } catch (JSONException e11) {
            e = e11;
            iOptInt = -1;
        }
        if (iOptInt > 0) {
            return iOptInt;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private List<C6218a> m36704a(List<UgcEventPanelButtonConfig> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                arrayList.add(new C6218a(list.get(i10).getText(), list.get(i10).getAction()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private UgcEventDynamicInfo m36702a(int i10) {
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getUgcDynamicVerifyConfig(bundle, i10);
        if (!bundle.containsKey("pb_data")) {
            return null;
        }
        MessageMicro messageLite = ProtobufUtils.getMessageLite(UgcEventDynamicInfo.class.getSimpleName(), bundle.getByteArray("pb_data"));
        if (messageLite instanceof UgcEventDynamicInfo) {
            return (UgcEventDynamicInfo) messageLite;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m36719a(boolean z10) {
        this.f33735c = z10;
    }
}
