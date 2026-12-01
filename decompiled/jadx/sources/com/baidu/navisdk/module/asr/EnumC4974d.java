package com.baidu.navisdk.module.asr;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.EnumC4344b;
import com.baidu.navisdk.asr.p123i.InterfaceC4351i;
import com.baidu.navisdk.asr.sceneguide.C4360a;
import com.baidu.navisdk.asr.sceneguide.C4362c;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.d */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC4974d implements InterfaceC4351i {
    INSTANCE;


    /* JADX INFO: renamed from: a */
    private boolean f23833a = false;

    /* JADX INFO: renamed from: b */
    private String f23834b = null;

    /* JADX INFO: renamed from: c */
    private boolean f23835c = false;

    /* JADX INFO: renamed from: d */
    private C4866b f23836d = null;

    /* JADX INFO: renamed from: e */
    private boolean f23837e = false;

    /* JADX INFO: renamed from: f */
    private String f23838f = null;

    /* JADX INFO: renamed from: g */
    private List<String> f23839g;

    EnumC4974d() {
        ArrayList arrayList = new ArrayList();
        this.f23839g = arrayList;
        arrayList.add("sel_via_node");
        this.f23839g.add("list_search");
        this.f23839g.add("lbs_search");
        this.f23839g.add("list_search_general");
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4351i
    /* JADX INFO: renamed from: a */
    public void mo19319a(C4866b c4866b) {
        String str;
        boolean zIsEmpty = TextUtils.isEmpty(c4866b.f23026z0);
        String str2 = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        if (!zIsEmpty && !TextUtils.isEmpty(c4866b.f22968T)) {
            C4360a c4360aM19396a = C4362c.m19395a().m19396a(c4866b.f23026z0);
            if (c4360aM19396a == null) {
                return;
            }
            String str3 = c4360aM19396a.m19390b().f22942D;
            C7411b c7411bM39083r = C7411b.m39083r();
            String str4 = c4866b.f23026z0;
            boolean zEquals = TextUtils.equals(c4866b.f22968T, "yes");
            String str5 = this.f23838f;
            if (zEquals) {
                str = "1" + str5;
            } else {
                str = SpeechSynthesizer.REQUEST_HTTP_DNS_ON + str5;
            }
            c7411bM39083r.m39087a("3.c.o.2", str4, str3, str);
            Bundle bundle = new Bundle();
            bundle.putString("scene_id", c4866b.f23026z0);
            bundle.putString("order", str3);
            bundle.putString("confirm", c4866b.f22968T);
            C4866b c4866b2 = this.f23836d;
            if (c4866b2 != null) {
                bundle.putString("voice_recinfo", c4866b2.f22941C0.f23035d);
            }
            m22777a("voiceRobotScene.confirm", bundle);
            return;
        }
        if (c4866b.f22943D0 && !TextUtils.isEmpty(c4866b.f23026z0)) {
            C7411b.m39083r().m39087a("3.c.o.3", c4866b.f23026z0, c4866b.f22942D, this.f23838f);
            Bundle bundle2 = new Bundle();
            bundle2.putString("scene_id", c4866b.f23026z0);
            C4866b c4866b3 = this.f23836d;
            if (c4866b3 != null) {
                bundle2.putString("voice_recinfo", c4866b3.f22941C0.f23035d);
            }
            bundle2.putString("order", c4866b.f22942D);
            m22777a("voiceRobotScene.ask", bundle2);
            return;
        }
        if (!TextUtils.isEmpty(c4866b.f22968T) && this.f23833a) {
            C7411b c7411bM39083r2 = C7411b.m39083r();
            String str6 = c4866b.f22996k0;
            if (TextUtils.equals(c4866b.f22968T, "yes")) {
                str2 = "1";
            }
            c7411bM39083r2.m39087a("3.c.z.6.1", str6, str2, "");
            Bundle bundle3 = new Bundle();
            bundle3.putString("intention", this.f23834b);
            bundle3.putString("confirm", c4866b.f22968T);
            m22777a("voiceRobot.confirm", bundle3);
            return;
        }
        if (!TextUtils.isEmpty(c4866b.f23026z0)) {
            C7411b.m39083r().m39087a("3.c.o.1", c4866b.f23026z0, c4866b.f22941C0.f23034c, this.f23838f);
            Bundle bundle4 = new Bundle();
            bundle4.putString("scene_id", c4866b.f23026z0);
            bundle4.putString("voice_recinfo", c4866b.f22941C0.f23035d);
            bundle4.putString("order", c4866b.f22941C0.f23034c);
            m22777a("voiceRobotScene.show", bundle4);
            this.f23835c = true;
            this.f23836d = c4866b;
            return;
        }
        if (TextUtils.equals(c4866b.f22942D, "common_speak_ask")) {
            this.f23837e = true;
            this.f23836d = c4866b;
            return;
        }
        if (this.f23839g.contains(c4866b.f22942D)) {
            int i10 = c4866b.f22971W;
            if (TextUtils.equals(c4866b.f22942D, "list_search") || TextUtils.equals(c4866b.f22942D, "lbs_search")) {
                i10 = c4866b.f23004o0 - 1;
            }
            C7411b.m39083r().m39087a("3.c.z.7.1", c4866b.f22996k0, i10 + "", "0");
        }
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4351i
    public void onStop() {
        C4343a c4343aM19247h = C4338e.m19198E().m19247h();
        if (c4343aM19247h != null) {
            EnumC4344b enumC4344b = c4343aM19247h.f21318d;
            if (enumC4344b == EnumC4344b.CONFIRM) {
                if (this.f23833a && !c4343aM19247h.f21317c.m19313b()) {
                    C7411b.m39083r().m39087a("3.c.z.6.1", this.f23834b, "3", "");
                }
            } else if (enumC4344b == EnumC4344b.SELECT && this.f23833a && !c4343aM19247h.f21317c.m19313b()) {
                C7411b.m39083r().m39087a("3.c.z.7.1", this.f23834b, "", "1");
            }
        }
        this.f23833a = false;
        this.f23834b = null;
        this.f23835c = false;
        this.f23836d = null;
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4351i
    /* JADX INFO: renamed from: a */
    public void mo19317a(C4343a c4343a) {
        EnumC4344b enumC4344b = c4343a.f21318d;
        if (enumC4344b == EnumC4344b.CONFIRM && !c4343a.f21316b) {
            String strM19343b = c4343a.f21317c.mo19308a(C4338e.m19198E().m19251l()).m19343b();
            C7411b.m39083r().mo21702a("3.c.z.6", strM19343b);
            Bundle bundle = new Bundle();
            bundle.putString("type", "business");
            bundle.putString("intention", strM19343b);
            m22777a("voiceRobot.Show", bundle);
            this.f23833a = true;
            this.f23834b = strM19343b;
            return;
        }
        if (enumC4344b == EnumC4344b.SELECT) {
            String strM19343b2 = c4343a.f21317c.mo19308a(C4338e.m19198E().m19251l()).m19343b();
            if (!c4343a.f21316b) {
                C7411b.m39083r().mo21702a("3.c.z.7", strM19343b2);
            }
            this.f23833a = true;
            this.f23834b = strM19343b2;
        }
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4351i
    /* JADX INFO: renamed from: a */
    public void mo19318a(C4675a c4675a) {
        if (c4675a == null) {
            return;
        }
        if (this.f23833a && !TextUtils.isEmpty(this.f23834b)) {
            Bundle bundle = new Bundle();
            bundle.putString("type", "business");
            bundle.putString("intention", this.f23834b);
            bundle.putString("playText", c4675a.f22325d);
            m22777a("voiceRobot.playText", bundle);
            return;
        }
        if ((this.f23835c || this.f23837e) && this.f23836d != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("type", C11902a.f67825j);
            bundle2.putString("scene_id", this.f23836d.f23026z0);
            bundle2.putString("playText", c4675a.f22325d);
            bundle2.putString("voice_recinfo", this.f23836d.f22941C0.f23035d);
            m22777a("voiceRobot.playText", bundle2);
            return;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putString("playText", c4675a.f22325d);
        m22777a("voiceRobot.playText", bundle3);
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4351i
    /* JADX INFO: renamed from: a */
    public void mo19316a() {
        Bundle bundle = new Bundle();
        bundle.putString("type", "click");
        m22777a("voiceRobot.Show", bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m22776a(String str) {
        this.f23838f = str;
    }

    /* JADX INFO: renamed from: a */
    public void m22777a(String str, Bundle bundle) {
        boolean zMo21252z0;
        boolean zMo21251y0;
        if (bundle == null) {
            try {
                bundle = new Bundle();
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.ASR;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGAsrStatistics", "addBaseLineStatics(), e = " + e10);
                    return;
                }
                return;
            }
        }
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        if (abstractC4714bM21157g != null) {
            zMo21252z0 = abstractC4714bM21157g.mo21252z0();
            zMo21251y0 = abstractC4714bM21157g.mo21251y0();
        } else {
            zMo21252z0 = true;
            zMo21251y0 = false;
        }
        bundle.putString("screen", zMo21252z0 ? "portrait" : "landscape");
        if (zMo21251y0) {
            bundle.putString("from", "fromNaviPage");
            bundle.putString("vehicle", C5369b.m25766i().mo21369b());
        } else if (C4678c.m21147p().m21154d().m21168a()) {
            bundle.putString("from", "fromCommuteScene");
        }
        C4338e.m19198E().m19230a(str, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m22778a(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("intention", "route_recommend_passively");
        bundle.putString("confirm", z10 ? "yes" : "no");
        m22777a("multiReply", bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m22775a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        C4866b c4866b = this.f23836d;
        if (c4866b != null && this.f23835c) {
            bundle.putString("scene_id", c4866b.f23026z0);
            bundle.putString("voice_recinfo", this.f23836d.f22941C0.f23035d);
            bundle.putString("order", this.f23836d.f22941C0.f23034c);
        }
        m22777a("voiceRobotScene.disappear", bundle);
    }
}
