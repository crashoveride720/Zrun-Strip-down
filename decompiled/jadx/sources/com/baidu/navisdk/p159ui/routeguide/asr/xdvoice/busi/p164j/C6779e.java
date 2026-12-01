package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j;

import android.text.Html;
import android.text.TextUtils;
import com.baidu.entity.pb.AsrInfo;
import com.baidu.entity.pb.ShowPoiInfo;
import com.baidu.entity.pb.VoiceEngineResponse;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.C4339f;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4349g;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.model.C6781a;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.model.C6782b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7284q;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.e */
/* JADX INFO: loaded from: classes3.dex */
public class C6779e {

    /* JADX INFO: renamed from: b */
    private final List<C6781a> f32098b;

    /* JADX INFO: renamed from: c */
    private final VoiceEngineResponse f32099c;

    /* JADX INFO: renamed from: d */
    private ShowPoiInfo f32100d;

    /* JADX INFO: renamed from: e */
    private int f32101e;

    /* JADX INFO: renamed from: f */
    private C6781a f32102f;

    /* JADX INFO: renamed from: g */
    private final AsrInfo f32103g;

    /* JADX INFO: renamed from: a */
    private C6775a f32097a = C6775a.m34123c();

    /* JADX INFO: renamed from: h */
    private List<Integer> f32104h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private List<Integer> f32105i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private boolean f32106j = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.e$a */
    public class a implements C6775a.b {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.C6775a.b
        /* JADX INFO: renamed from: a */
        public void mo34132a(String str) {
            if (C6784b.m34169g0().m34226e() == null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38108a("JAsrServerShowPoi", new Exception("onClick: context is null"));
                    return;
                }
                return;
            }
            C7411b.m39083r().m39086a("31.0.16.1414", C6779e.this.f32101e + "", "3");
            C6781a c6781aM34164a = C6781a.m34164a(C6779e.this.f32098b, str);
            C6779e.this.f32102f = c6781aM34164a;
            C6779e c6779e = C6779e.this;
            c6779e.m34151a(c6781aM34164a, c6779e.f32098b.indexOf(c6781aM34164a));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.e$b */
    public class b implements C6920u.j {
        public b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.j
        /* JADX INFO: renamed from: a */
        public void mo34161a() {
            C4338e.m19198E().m19233a(true);
            C7411b.m39083r().m39086a("31.0.16.1414", C6779e.this.f32101e + "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.e$c */
    public class c extends C6920u.l {
        public c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C6779e.this.m34152a(C6779e.this.f32100d.getLeftBtn().getAction().toStringUtf8());
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C6779e.this.m34152a(C6779e.this.f32100d.getRightBtn().getAction().toStringUtf8());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.e$d */
    public class d implements C4339f.a {
        public d(C6779e c6779e) {
        }
    }

    public C6779e(VoiceEngineResponse voiceEngineResponse, ShowPoiInfo showPoiInfo, C6782b c6782b, AsrInfo asrInfo) {
        EnumC7268i.ASR.m38106a("JAsrServerShowPoi", "", "", c6782b.f32137e);
        this.f32099c = voiceEngineResponse;
        this.f32100d = showPoiInfo;
        List<C6781a> list = c6782b.f32137e;
        this.f32098b = list;
        int iIntValue = c6782b.f32136d.intValue();
        this.f32101e = iIntValue;
        this.f32102f = list.get(iIntValue);
        this.f32103g = asrInfo;
        this.f32097a.m34128a(new a());
        m34154b(this.f32100d.getFocus().toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34151a(C6781a c6781a, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("JAsrServerShowPoi", "showUI(), model = " + c6781a + " index = " + i10);
        }
        this.f32101e = i10;
        String strM38214a = C7283p0.m38214a(c6781a.f32112a);
        int iLastIndexOf = c6781a.f32112a.lastIndexOf(strM38214a);
        String strM38214a2 = C7283p0.m38214a(c6781a.f32130s);
        C6920u c6920uM36275a = C6828x.m34987a().m35285f(140).m36311o(100).m36287c(this.f32100d.getRightBtn().getText().toStringUtf8()).m36283b(this.f32100d.getLeftBtn().getText().toStringUtf8()).m36289d(c6781a.f32131t).m36277a(c6781a.f32116e).m36282b(Html.fromHtml(C7080b.m37785a(C4662R.string.j_show_poi_subtitle, c6781a.f32130s.substring(0, c6781a.f32130s.lastIndexOf(strM38214a2)), strM38214a2))).m36286c(Html.fromHtml(C7080b.m37785a(C4662R.string.j_show_poi_subtitle, c6781a.f32112a.substring(0, iLastIndexOf), strM38214a))).m36276a(new c()).m36275a(new b());
        c6920uM36275a.mo30386K();
        c6920uM36275a.m36296g(false);
        c6920uM36275a.mo23955g();
        C7411b.m39083r().m39086a("31.0.16.1413", "" + (this.f32101e + 1), c6781a.f32131t);
    }

    /* JADX INFO: renamed from: b */
    private void m34154b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split("&")) {
            if (TextUtils.equals("startNode", str2)) {
                this.f32105i.add(2);
            } else if (TextUtils.equals("endNode", str2)) {
                this.f32105i.add(4);
            } else if (TextUtils.equals("route", str2)) {
                this.f32105i.add(5);
            } else if (TextUtils.equals("car", str2)) {
                this.f32105i.add(1);
            } else if (TextUtils.equals("viaNode", str2)) {
                this.f32105i.add(3);
            } else {
                try {
                    int iMin = Math.min(Integer.parseInt(str2), this.f32098b.size());
                    for (int i10 = 0; i10 < iMin; i10++) {
                        this.f32104h.add(Integer.valueOf(this.f32098b.get(i10).f32132u.f23040a));
                    }
                } catch (NumberFormatException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34159c() {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("JAsrServerShowPoi", "run()");
        }
        C7411b.m39083r().m39086a("31.0.16.1412", C4338e.m19198E().m19261v() ? "1" : "0", "" + this.f32098b.size());
        m34157a();
        m34160d();
        this.f32097a.m34127a(this.f32102f.f32132u);
    }

    /* JADX INFO: renamed from: d */
    public void m34160d() {
        this.f32097a.m34125a();
        ArrayList arrayList = new ArrayList();
        Iterator<C6781a> it = this.f32098b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f32132u);
        }
        this.f32097a.m34129a(arrayList);
        this.f32097a.m34130a(C7284q.m38233a(C7284q.m38232a(this.f32104h)), C7284q.m38232a(this.f32105i));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.j.e$e */
    public class e extends AbstractC4349g {
        public e() {
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            C6779e.this.f32097a.m34131b();
            C6823s.m34780f0().m34916f(140);
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return C6779e.this.m34158b();
        }
    }

    /* JADX INFO: renamed from: b */
    public C4354a m34158b() {
        try {
            C4354a c4354aMo19331b = C4338e.m19198E().m19251l().mo19331b();
            c4354aMo19331b.m19344c("query_server");
            c4354aMo19331b.m19341b(this.f32099c.getCxtSpeech().toStringUtf8());
            c4354aMo19331b.m19345c(this.f32099c.getRespNavi().toStringUtf8());
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("uid", this.f32102f.f32120i);
            jSONObject2.put("name", this.f32102f.f32116e);
            JSONArray jSONArray = new JSONArray();
            for (C6781a c6781a : this.f32098b) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("name", c6781a.f32116e);
                jSONObject3.put("uid", c6781a.f32120i);
                jSONArray.put(jSONObject3);
            }
            jSONObject.put("poi_list", jSONArray);
            jSONObject.put("selected_poi", jSONObject2);
            c4354aMo19331b.m19346c(jSONObject);
            return c4354aMo19331b;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34152a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("JAsrServerShowPoi", "onClickItem(), type = " + str);
        }
        if (TextUtils.equals(str, NavigationLuaField.NAVI_LUA_NPC_CLOSE)) {
            C6823s.m34780f0().m34916f(140);
            C4338e.m19198E().m19241d();
            if (C4338e.m19198E().m19255p() && TextUtils.equals(this.f32103g.getSpeak().toStringUtf8(), TTSPlayerControl.getTTSSpeech())) {
                TTSPlayerControl.stopVoiceTTSOutput();
            }
            C7411b.m39083r().m39086a("31.0.16.1414", this.f32101e + "", "1");
            return;
        }
        if (!TextUtils.equals(str, "toDM") || this.f32106j) {
            return;
        }
        C7411b.m39083r().m39086a("31.0.16.1414", this.f32101e + "", "0");
        C4338e.m19198E().m19221a(new C4339f("需要", m34158b().m19339a(), new d(this)));
        this.f32106j = true;
    }

    /* JADX INFO: renamed from: a */
    public void m34157a() {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("JAsrServerShowPoi", "asrResponse()");
        }
        if (this.f32103g.getNeedMultiSpeak()) {
            C4338e.m19198E().m19222a(new C4343a(this.f32103g.getSpeak().toStringUtf8(), new e()));
        } else {
            if (TextUtils.isEmpty(this.f32103g.getSpeak().toStringUtf8())) {
                return;
            }
            C4338e.m19198E().m19229a(this.f32103g.getSpeak().toStringUtf8());
        }
    }
}
