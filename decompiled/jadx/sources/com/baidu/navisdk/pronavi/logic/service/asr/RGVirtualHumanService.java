package com.baidu.navisdk.pronavi.logic.service.asr;

import android.os.Message;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.digital.C4552a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.tts.C4623e;
import com.baidu.navisdk.comapi.tts.InterfaceC4620b;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.pronavi.data.model.C5483x;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5682a;
import com.baidu.navisdk.pronavi.jmode.panel.C5699a;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;

/* JADX INFO: loaded from: classes2.dex */
public final class RGVirtualHumanService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final C5483x f27807q;

    /* JADX INFO: renamed from: r */
    private final C5801b f27808r;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.asr.RGVirtualHumanService$b */
    public static final class C5801b implements InterfaceC4620b {
        public C5801b(RGVirtualHumanService<C> rGVirtualHumanService) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGVirtualHumanService(C c10) {
        super(c10);
        c10.getClass();
        this.f27808r = new C5801b(this);
        this.f27807q = (C5483x) c10.m25951b(C5483x.class);
    }

    /* JADX INFO: renamed from: a */
    private final C5483x.a m28302a(String str, boolean z10) {
        String strM20176c;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "getVoicePacketMode: " + str + ", " + z10);
        }
        if (z10) {
            return new C5483x.a(str == null ? "" : str, EnumC5682a.YE_YOU_YOU, null, null, 12, null);
        }
        Object objM21084o = C4666b.m21084o();
        C4552a c4552a = (objM21084o == null || !(objM21084o instanceof C4552a)) ? null : (C4552a) objM21084o;
        if (enumC7268i.m38120d()) {
            String str2 = this.f22318g;
            StringBuilder sb2 = new StringBuilder("getVoicePacketMode: voiceId=");
            sb2.append(str);
            sb2.append(", appearanceInfo{id:");
            sb2.append(c4552a != null ? c4552a.m20174a() : null);
            sb2.append(", voiceId:");
            sb2.append(c4552a != null ? c4552a.m20177d() : null);
            sb2.append(", name:");
            sb2.append(c4552a != null ? c4552a.m20175b() : null);
            sb2.append(", type:");
            sb2.append(c4552a != null ? c4552a.m20176c() : null);
            sb2.append('}');
            enumC7268i.m38122e(str2, sb2.toString());
        }
        if (c4552a == null || (strM20176c = c4552a.m20176c()) == null) {
            strM20176c = "4";
        }
        if (C15526s.m79938b(strM20176c, "4")) {
            return new C5483x.a(str == null ? "" : str, EnumC5682a.NORMAL, null, null, 12, null);
        }
        if (C15526s.m79938b(strM20176c, "5")) {
            return new C5483x.a(str == null ? "" : str, EnumC5682a.YE_YOU_YOU, null, null, 12, null);
        }
        if (C4627a.m20760i().m20768c()) {
            return new C5483x.a(str == null ? "" : str, EnumC5682a.NORMAL, null, null, 12, null);
        }
        if (str == null) {
            str = "";
        }
        EnumC5682a enumC5682a = EnumC5682a.DIGITAL_HUMAN;
        String strM20174a = c4552a != null ? c4552a.m20174a() : null;
        c4552a.getClass();
        String strM20176c2 = c4552a.m20176c();
        return new C5483x.a(str, enumC5682a, strM20174a, strM20176c2 != null ? strM20176c2 : "4");
    }

    /* JADX INFO: renamed from: e */
    private final void m28304e(String str) {
        EnumC5682a enumC5682aM26679c;
        EnumC5682a enumC5682a;
        boolean zM20751a = C4623e.f22099f.m20753a().m20751a();
        boolean zM34182L = C6784b.m34169g0().m34182L();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onVoicePacketUpdate: voiceId=" + str + ", isTTSVirtualHumanMode=" + zM34182L);
        }
        BNRouteGuider.getInstance().setJMode(zM34182L, zM20751a, BNSettingManager.getJStyle(), BNSettingManager.getJCall());
        C7411b.m39083r().m39087a("31.0.16.1614", String.valueOf(zM34182L ? 1 : 0), String.valueOf(zM20751a ? 1 : 0), BNSettingManager.getJCall());
        C5483x.a aVarM28302a = m28302a(str, zM34182L);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onVoicePacketUpdate: voicePacketMode=" + aVarM28302a);
        }
        C5483x.a value = this.f27807q.m26676c().getValue();
        if (value == null || (enumC5682aM26679c = value.m26679c()) == null) {
            enumC5682aM26679c = EnumC5682a.NORMAL;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onVoicePacketUpdate: curHumanType=" + enumC5682aM26679c);
        }
        boolean z10 = enumC5682aM26679c != aVarM28302a.m26679c() && (enumC5682aM26679c == (enumC5682a = EnumC5682a.YE_YOU_YOU) || aVarM28302a.m26679c() == enumC5682a);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onVoicePacketUpdate: isNeedRestartXiaoDu=" + z10);
        }
        this.f27807q.m26676c().setValue(aVarM28302a);
        if (z10) {
            C6741d.m33915k().m33923b(11, false);
            C6741d.m33915k().m33923b(11, true);
        }
    }

    /* JADX INFO: renamed from: z */
    private final void m28305z() {
        boolean zM34182L = C6784b.m34169g0().m34182L();
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        Object currentVoice = voiceInterfaceImplProxyM21165o != null ? voiceInterfaceImplProxyM21165o.getCurrentVoice() : null;
        if (currentVoice == null) {
            currentVoice = C5800a.f27809a;
        }
        C7411b.m39083r().m39086a("31.0.31.1612", String.valueOf(zM34182L ? 1 : 0), String.valueOf(currentVoice));
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        m28304e(voiceInterfaceImplProxyM21165o != null ? voiceInterfaceImplProxyM21165o.getCurrentVoice() : null);
        m28305z();
        C4623e.f22099f.m20753a().m20750a(this.f27808r);
    }

    @Override // com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
        super.mo19428h();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGVirtualHumanService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4171};
    }

    /* JADX INFO: renamed from: y */
    public final void m28307y() {
        m28303a((String) null, C5699a.a.STOP);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.asr.RGVirtualHumanService$a */
    public static final class C5800a extends AbstractC15528u implements InterfaceC16556a<String> {

        /* JADX INFO: renamed from: a */
        public static final C5800a f27809a = new C5800a();

        public C5800a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final String invoke() {
            return "-1";
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m28306d(String str) {
        str.getClass();
        m28303a(str, C5699a.a.DO);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C4623e.f22099f.m20753a().m20752b(this.f27808r);
    }

    /* JADX INFO: renamed from: a */
    private final void m28303a(String str, C5699a.a aVar) {
        C5699a c5699a = new C5699a();
        c5699a.m27830a(str);
        c5699a.m27829a(aVar);
        this.f27807q.m26675b().setValue(c5699a);
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        String str;
        c4323a.getClass();
        if (c4323a.m19143f() == 1 && (str = (String) c4323a.m19127a("paramA")) != null) {
            EnumC7268i enumC7268i = EnumC7268i.JARVIS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "service show action = ".concat(str));
            }
            m28306d(str);
        }
        return null;
    }
}
