package com.baidu.navisdk.pronavi.logic.service.voice;

import android.content.Context;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.module.diyspeak.C6961e;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pageframe.logic.BNLogicService;
import com.baidu.navisdk.pronavi.data.model.C5484y;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.util.common.C7258d;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.volume.BNVolumeChangeObserver;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class BNVoiceService extends BNLogicService {

    /* JADX INFO: renamed from: l */
    private BNVolumeChangeObserver f28007l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC20227i f28008m;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.voice.BNVoiceService$a */
    public static final class C5878a extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.voice.BNVoiceService$a$a */
        public static final class a implements BNVolumeChangeObserver.InterfaceC7441b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ BNVoiceService f28010a;

            public a(BNVoiceService bNVoiceService) {
                this.f28010a = bNVoiceService;
            }

            @Override // com.baidu.navisdk.volume.BNVolumeChangeObserver.InterfaceC7441b
            /* JADX INFO: renamed from: a */
            public void mo28598a(int i10) {
                this.f28010a.m28593f(i10);
            }
        }

        public C5878a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(BNVoiceService.this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNVoiceService(C5758a c5758a) {
        super(c5758a);
        c5758a.getClass();
        this.f28008m = C20228j.m95603a(new C5878a());
    }

    /* JADX INFO: renamed from: b */
    private final void m28589b(int i10, boolean z10) {
        m28594t().m26681c().setValue(Integer.valueOf(i10));
        if (m28590c(i10)) {
            BNCommSettingManager.getInstance().setVoiceMode(i10);
            BNCommSettingManager.getInstance().setLastQuietMode(i10);
        } else {
            BNCommSettingManager.getInstance().setVoiceMode(0);
        }
        m28596v();
    }

    /* JADX INFO: renamed from: c */
    private final boolean m28590c(int i10) {
        return i10 == 2 || i10 == 3;
    }

    /* JADX INFO: renamed from: e */
    private final void m28592e(int i10) {
        if (i10 == 2) {
            TTSPlayerControl.playXDTTSText(C7080b.m37807g(C4662R.string.nsdk_string_rg_common_notification_open_quiet_mode_voice), 1);
        } else if (i10 != 3) {
            TTSPlayerControl.playXDTTSText(C7080b.m37807g(C4662R.string.nsdk_string_rg_common_notification_close_quiet_voice), 1);
        } else {
            TTSPlayerControl.playXDTTSText(C7080b.m37807g(C4662R.string.f22276xcd5f37b7), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m28593f(int i10) {
        Integer value = m28594t().m26680b().getValue();
        if (value != null && value.intValue() == i10) {
            return;
        }
        m28594t().m26680b().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: t */
    private final C5484y m28594t() {
        return (C5484y) ((C5758a) this.f22320i).m25951b(C5484y.class);
    }

    /* JADX INFO: renamed from: u */
    private final BNVolumeChangeObserver.InterfaceC7441b m28595u() {
        return (BNVolumeChangeObserver.InterfaceC7441b) this.f28008m.getValue();
    }

    /* JADX INFO: renamed from: v */
    private final void m28596v() {
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        if (voiceMode == 2) {
            C6961e.f33903f.m36930b(voiceMode);
            return;
        }
        if (voiceMode == 3) {
            C6961e.f33903f.m36930b(voiceMode);
            return;
        }
        C6961e c6961e = C6961e.f33903f;
        int iMo21175b = c6961e.mo21175b();
        if (iMo21175b == 6) {
            c6961e.m36929a(iMo21175b, BNCommSettingManager.getInstance().getDiyCustomModeValue());
        } else {
            c6961e.m36930b(iMo21175b);
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() != 1) {
            return null;
        }
        m28597a(c4323a.m19135c("paramA"), c4323a.m19130a("paramB", true));
        return null;
    }

    @Override // com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        int iM38023c = C7258d.m38023c(((C5758a) this.f22320i).mo20774a());
        m28593f(iM38023c);
        Context contextMo20774a = ((C5758a) this.f22320i).mo20774a();
        contextMo20774a.getClass();
        BNVolumeChangeObserver bNVolumeChangeObserver = new BNVolumeChangeObserver(contextMo20774a);
        this.f28007l = bNVolumeChangeObserver;
        bNVolumeChangeObserver.m39165a(m28595u());
        C7411b.m39083r().m39086a("11.0.11.6", "0", String.valueOf(iM38023c));
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNVoiceService";
    }

    /* JADX INFO: renamed from: a */
    public void m28597a(int i10, boolean z10) {
        boolean zM28591d = m28591d(i10);
        m28589b(i10, z10);
        if (zM28591d && z10) {
            m28592e(i10);
        }
    }

    @Override // com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        BNVolumeChangeObserver bNVolumeChangeObserver = this.f28007l;
        if (bNVolumeChangeObserver != null) {
            bNVolumeChangeObserver.m39166b();
        }
    }

    /* JADX INFO: renamed from: d */
    private final boolean m28591d(int i10) {
        int voiceMode = BNCommSettingManager.getInstance().getVoiceMode();
        if (voiceMode == i10) {
            return false;
        }
        if (!m28590c(voiceMode) || m28590c(i10)) {
            return m28590c(i10);
        }
        return true;
    }
}
