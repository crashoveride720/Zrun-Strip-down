package com.baidu.navisdk.pronavi.p154ui.guidepanel.component;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.subviews.guides.C5186h;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5587c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class RGGuidePanel2DComponent extends RGUiModuleGroup<C5978b> {

    /* JADX INFO: renamed from: r */
    private InterfaceC6153b f28704r;

    /* JADX INFO: renamed from: s */
    private C5186h f28705s;

    /* JADX INFO: renamed from: t */
    private boolean f28706t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC1017b0<C5587c> f28707u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGGuidePanel2DComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f28707u = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.component.b
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGGuidePanel2DComponent.m30040a(this.f28719a, (C5587c) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30040a(RGGuidePanel2DComponent rGGuidePanel2DComponent, C5587c c5587c) {
        rGGuidePanel2DComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGGuidePanel2DComponent.f22318g + ':', "getGuideViewLiveData: model = " + c5587c);
        }
        rGGuidePanel2DComponent.f28706t = c5587c.m27256u() == 2;
        InterfaceC6153b interfaceC6153b = rGGuidePanel2DComponent.f28704r;
        if (interfaceC6153b != null) {
            interfaceC6153b.mo30006a(c5587c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30042b(View view) {
    }

    /* JADX INFO: renamed from: L */
    public final InterfaceC1017b0<C5587c> m30046L() {
        return this.f28707u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    public void mo30047M() {
        InterfaceC6153b interfaceC6153b = this.f28704r;
        if (interfaceC6153b != null) {
            interfaceC6153b.mo30003a(LlmConfig.TEMPERATURE_MIN);
        }
        this.f28705s = new C5186h(((C5978b) m21129l()).mo20774a(), this.f34645j, ((C5978b) m21129l()).m26210z());
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.component.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RGGuidePanel2DComponent.m30039a(view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: N */
    public final boolean m30048N() {
        return this.f28706t;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        mo30047M();
    }

    /* JADX INFO: renamed from: e */
    public final void m30051e(boolean z10) {
        this.f28706t = z10;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "GuidePanelCarLife";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        C5543m c5543m = (C5543m) ((C5978b) m21129l()).mo25969c(C5543m.class);
        if (c5543m != null) {
            c5543m.m27005h().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.component.a
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGGuidePanel2DComponent.m30041a(this.f28718a, (Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: J */
    public final C5186h m30044J() {
        return this.f28705s;
    }

    /* JADX INFO: renamed from: K */
    public final InterfaceC6153b m30045K() {
        return this.f28704r;
    }

    /* JADX INFO: renamed from: a */
    public final void m30050a(InterfaceC6153b interfaceC6153b) {
        this.f28704r = interfaceC6153b;
    }

    /* JADX INFO: renamed from: a */
    public final void m30049a(C5186h c5186h) {
        this.f28705s = c5186h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30039a(View view) {
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        ViewGroup viewGroup = view != null ? (ViewGroup) view.findViewById(C4662R.id.bnav_rg_2d_panel) : null;
        this.f34645j = viewGroup;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.component.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RGGuidePanel2DComponent.m30042b(view2);
                }
            });
        }
        return this.f34645j;
    }

    @Override // com.baidu.navisdk.uiframe.state.UiStateModuleGroup, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30041a(RGGuidePanel2DComponent rGGuidePanel2DComponent, Boolean bool) {
        InterfaceC6153b interfaceC6153b;
        rGGuidePanel2DComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGGuidePanel2DComponent.f22318g + ':', "mLaneLineDisplayState: state = " + bool);
        }
        if (rGGuidePanel2DComponent.f28706t || (interfaceC6153b = rGGuidePanel2DComponent.f28704r) == null) {
            return;
        }
        bool.getClass();
        interfaceC6153b.mo30010a(bool.booleanValue());
    }
}
