package com.baidu.navisdk.pronavi.p154ui.newnavi.component;

import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.C4342i;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.module.routeresultbase.framework.utils.C5278b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.widget.BNVoiceBtn;
import com.baidu.navisdk.pronavi.data.model.C5483x;
import com.baidu.navisdk.pronavi.data.p138vm.C5603t;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5682a;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5684c;
import com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b;
import com.baidu.navisdk.pronavi.jmode.asr.view.RGJVoiceNormalBtn;
import com.baidu.navisdk.pronavi.jmode.asr.view.RGJVoiceYeYouYouBtn;
import com.baidu.navisdk.pronavi.jmode.asr.view.RGVoiceDigitalHumanBtn;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7287r0;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.base.MsgField;
import com.hjq.permissions.Permission;
import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewXDBtnComponent extends RGUiComponent<C5978b> implements InterfaceC4721a {

    /* JADX INFO: renamed from: s */
    private ViewGroup f29161s;

    /* JADX INFO: renamed from: t */
    private TextView f29162t;

    /* JADX INFO: renamed from: u */
    private InterfaceC5686b f29163u;

    /* JADX INFO: renamed from: v */
    private C5603t f29164v;

    /* JADX INFO: renamed from: w */
    private final BNVoiceBtn.XDVoiceBtnCallback f29165w;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.component.RGNewXDBtnComponent$a */
    public /* synthetic */ class C6267a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f29166a;

        static {
            int[] iArr = new int[EnumC5682a.values().length];
            iArr[EnumC5682a.YE_YOU_YOU.ordinal()] = 1;
            iArr[EnumC5682a.DIGITAL_HUMAN.ordinal()] = 2;
            f29166a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.component.RGNewXDBtnComponent$b */
    public static final class C6268b implements BNVoiceBtn.XDVoiceBtnCallback {
        @Override // com.baidu.navisdk.ui.widget.BNVoiceBtn.XDVoiceBtnCallback
        public boolean isAllowedBtnShow() {
            return true;
        }

        @Override // com.baidu.navisdk.ui.widget.BNVoiceBtn.XDVoiceBtnCallback
        public boolean isSwitchOn() {
            return C4338e.m19198E().m19262w() && C4342i.m19273b() && C6741d.m33915k().m33922a(1) && C6741d.m33915k().m33922a(9) && !C4338e.m19198E().m19257r();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewXDBtnComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f29165w = new C6268b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    private final void m30757K() {
        AbstractC1063x<EnumC5684c> abstractC1063xM27855f;
        C5483x c5483x;
        C4749c<C5483x.a> c4749cM26676c;
        C4749c<Integer> c4749cM27297d;
        C5603t c5603t = (C5603t) ((C5978b) m21129l()).mo25969c(C5603t.class);
        this.f29164v = c5603t;
        if (c5603t != null && (c4749cM27297d = c5603t.m27297d()) != null) {
            c4749cM27297d.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.p0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewXDBtnComponent.m30771a(this.f29200a, (Integer) obj);
                }
            });
        }
        if (!C4627a.m20760i().m20768c() && !C6784b.m34169g0().m34175E() && !C4820j.m21712g() && !C4820j.m21711f() && (c5483x = (C5483x) ((C5978b) this.f22320i).m25968b(C5483x.class)) != null && (c4749cM26676c = c5483x.m26676c()) != null) {
            c4749cM26676c.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.q0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewXDBtnComponent.m30769a(this.f29202a, (C5483x.a) obj);
                }
            });
        }
        C5701c c5701c = (C5701c) ((C5978b) this.f22320i).mo25969c(C5701c.class);
        if (c5701c == null || (abstractC1063xM27855f = c5701c.m27855f()) == null) {
            return;
        }
        abstractC1063xM27855f.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.r0
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGNewXDBtnComponent.m30770a(this.f29204a, (EnumC5684c) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /* JADX WARN: Code duplicated, block: B:25:0x0088  */
    /* JADX INFO: renamed from: L */
    private final void m30759L() {
        TextView textView;
        View viewFindViewById = this.f34645j.findViewById(C4662R.id.bn_rg_bottombar_new_left_ly);
        viewFindViewById.getClass();
        this.f29161s = (ViewGroup) viewFindViewById;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        ViewGroup viewGroup = null;
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("initLeftMoreBtn xdBtn width = ");
            ViewGroup viewGroup2 = this.f29161s;
            if (viewGroup2 == null) {
                C15526s.m79949m("mRootView");
                viewGroup2 = null;
            }
            sb2.append(Integer.valueOf(viewGroup2.getWidth()));
            sb2.append(' ');
            enumC7268i.m38122e(str, sb2.toString());
        }
        ViewGroup viewGroup3 = this.f29161s;
        if (viewGroup3 == null) {
            C15526s.m79949m("mRootView");
            viewGroup3 = null;
        }
        View viewFindViewById2 = viewGroup3.findViewById(C4662R.id.bnav_rg_bottombar_new_left_btn);
        viewFindViewById2.getClass();
        this.f29162t = (TextView) viewFindViewById2;
        C6378a c6378a = C6378a.f29433a;
        if (c6378a.m31108i()) {
            C5978b c5978b = (C5978b) this.f22320i;
            if ((c5978b != null ? Boolean.valueOf(c5978b.m26182G()) : null).booleanValue()) {
                textView = this.f29162t;
                if (textView == null) {
                    C15526s.m79949m("mMoreBtn");
                    textView = null;
                }
                textView.setVisibility(8);
            } else {
                TextView textView2 = this.f29162t;
                if (textView2 == null) {
                    C15526s.m79949m("mMoreBtn");
                    textView2 = null;
                }
                textView2.setVisibility(0);
            }
        } else {
            textView = this.f29162t;
            if (textView == null) {
                C15526s.m79949m("mMoreBtn");
                textView = null;
            }
            textView.setVisibility(8);
        }
        C5978b c5978b2 = (C5978b) this.f22320i;
        if ((c5978b2 != null ? Boolean.valueOf(c5978b2.m26182G()) : null).booleanValue() && c6378a.m31108i()) {
            ViewGroup viewGroup4 = this.f29161s;
            if (viewGroup4 == null) {
                C15526s.m79949m("mRootView");
                viewGroup4 = null;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup4.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = 1;
            }
            ViewGroup viewGroup5 = this.f29161s;
            if (viewGroup5 == null) {
                C15526s.m79949m("mRootView");
            } else {
                viewGroup = viewGroup5;
            }
            viewGroup.requestLayout();
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m30760M() {
        C4749c<C5483x.a> c4749cM26676c;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onBtnStatusChange: ");
        }
        InterfaceC5686b interfaceC5686b = this.f29163u;
        if (interfaceC5686b != null) {
            boolean zIsSwitchOn = this.f29165w.isSwitchOn();
            C5483x c5483x = (C5483x) ((C5978b) this.f22320i).m25968b(C5483x.class);
            interfaceC5686b.mo27711a(zIsSwitchOn, (c5483x == null || (c4749cM26676c = c5483x.m26676c()) == null) ? null : c4749cM26676c.getValue());
        }
    }

    /* JADX INFO: renamed from: N */
    private final void m30762N() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "wakeUpByClick: ");
        }
        if (C5278b.m25122a() != 0) {
            return;
        }
        C4338e.m19198E().m19217D();
    }

    /* JADX INFO: renamed from: O */
    private final void m30764O() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "wakeUpXD: " + Build.VERSION.SDK_INT);
        }
        if (C7287r0.m38267a(C4665a.m20958c().m20959a(), Permission.RECORD_AUDIO)) {
            m30762N();
        } else {
            C7289s0.m38274b().m38276a(2, new C7289s0.b() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.t0
                @Override // com.baidu.navisdk.util.common.C7289s0.b
                /* JADX INFO: renamed from: a */
                public final void mo30773a(int i10, boolean z10, ArrayList arrayList) {
                    RGNewXDBtnComponent.m30767a(this.f29208a, i10, z10, arrayList);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private final void m30766a(C5483x.a aVar) {
        InterfaceC5686b rGJVoiceYeYouYouBtn;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "addXDView: " + aVar);
        }
        ViewGroup viewGroup = this.f29161s;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            C15526s.m79949m("mRootView");
            viewGroup = null;
        }
        InterfaceC5686b interfaceC5686b = this.f29163u;
        viewGroup.removeView(interfaceC5686b != null ? interfaceC5686b.getView() : null);
        int i10 = C6267a.f29166a[aVar.m26679c().ordinal()];
        if (i10 != 1) {
            rGJVoiceYeYouYouBtn = i10 != 2 ? new RGJVoiceNormalBtn(((C5978b) m21129l()).mo20781e()) : new RGVoiceDigitalHumanBtn(((C5978b) m21129l()).mo20781e());
        } else {
            rGJVoiceYeYouYouBtn = new RGJVoiceYeYouYouBtn(((C5978b) m21129l()).mo20781e());
        }
        this.f29163u = rGJVoiceYeYouYouBtn;
        rGJVoiceYeYouYouBtn.mo27711a(this.f29165w.isSwitchOn(), aVar);
        ViewGroup viewGroup3 = this.f29161s;
        if (viewGroup3 == null) {
            C15526s.m79949m("mRootView");
            viewGroup3 = null;
        }
        InterfaceC5686b interfaceC5686b2 = this.f29163u;
        viewGroup3.addView(interfaceC5686b2 != null ? interfaceC5686b2.getView() : null, 0);
        ViewGroup viewGroup4 = this.f29161s;
        if (viewGroup4 == null) {
            C15526s.m79949m("mRootView");
        } else {
            viewGroup2 = viewGroup4;
        }
        viewGroup2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RGNewXDBtnComponent.m30768a(this.f29206a, view);
            }
        });
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo28925c(boolean z10) {
        InterfaceC5686b interfaceC5686b;
        if (!z10 || (interfaceC5686b = this.f29163u) == null) {
            return;
        }
        interfaceC5686b.mo27709a();
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        InterfaceC5686b interfaceC5686b = this.f29163u;
        if (interfaceC5686b != null) {
            interfaceC5686b.mo27710a(z10);
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNewXDBtnComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bn_rg_bottombar_new_ly;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: s */
    public String[] mo27970s() {
        return new String[]{"bottom_eta_init"};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30759L();
        m30757K();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        C4749c<Integer> c4749cM27297d;
        super.mo27504a(configuration);
        ViewGroup viewGroup = null;
        if (configuration != null && configuration.orientation == 2) {
            ViewGroup viewGroup2 = this.f29161s;
            if (viewGroup2 == null) {
                C15526s.m79949m("mRootView");
            } else {
                viewGroup = viewGroup2;
            }
            viewGroup.setVisibility(0);
            return;
        }
        if (configuration == null || configuration.orientation != 1) {
            return;
        }
        C5603t c5603t = this.f29164v;
        Integer value = (c5603t == null || (c4749cM27297d = c5603t.m27297d()) == null) ? null : c4749cM27297d.getValue();
        if (value != null) {
            int iIntValue = value.intValue();
            ViewGroup viewGroup3 = this.f29161s;
            if (viewGroup3 == null) {
                C15526s.m79949m("mRootView");
            } else {
                viewGroup = viewGroup3;
            }
            viewGroup.setVisibility(iIntValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30771a(RGNewXDBtnComponent rGNewXDBtnComponent, Integer num) {
        rGNewXDBtnComponent.getClass();
        ViewGroup viewGroup = rGNewXDBtnComponent.f29161s;
        if (viewGroup == null) {
            C15526s.m79949m("mRootView");
            viewGroup = null;
        }
        num.getClass();
        viewGroup.setVisibility(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30769a(RGNewXDBtnComponent rGNewXDBtnComponent, C5483x.a aVar) {
        rGNewXDBtnComponent.getClass();
        aVar.getClass();
        rGNewXDBtnComponent.m30766a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30770a(RGNewXDBtnComponent rGNewXDBtnComponent, EnumC5684c enumC5684c) {
        rGNewXDBtnComponent.getClass();
        if (enumC5684c == EnumC5684c.ONLY_ACTION) {
            InterfaceC5686b interfaceC5686b = rGNewXDBtnComponent.f29163u;
            if (interfaceC5686b instanceof RGJVoiceYeYouYouBtn) {
                ((RGJVoiceYeYouYouBtn) interfaceC5686b).setVisibility(8);
                return;
            }
            return;
        }
        InterfaceC5686b interfaceC5686b2 = rGNewXDBtnComponent.f29163u;
        if (interfaceC5686b2 instanceof RGJVoiceYeYouYouBtn) {
            ((RGJVoiceYeYouYouBtn) interfaceC5686b2).setVisibility(0);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 9001:
                ViewGroup viewGroup = this.f29161s;
                if (viewGroup == null) {
                    C15526s.m79949m("mRootView");
                    viewGroup = null;
                }
                viewGroup.setVisibility(0);
                return null;
            case 9002:
                ViewGroup viewGroup2 = this.f29161s;
                if (viewGroup2 == null) {
                    C15526s.m79949m("mRootView");
                    viewGroup2 = null;
                }
                viewGroup2.setVisibility(4);
                return null;
            case 9003:
                return C4330h.m19157a().m19159a(this);
            case MsgField.MSG_STAT_DOWNLOAD_3D_RES_SUCCESS /* 9004 */:
                m30760M();
                return null;
            default:
                return super.mo19154a(c4323a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30768a(RGNewXDBtnComponent rGNewXDBtnComponent, View view) {
        rGNewXDBtnComponent.getClass();
        rGNewXDBtnComponent.m30764O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30767a(RGNewXDBtnComponent rGNewXDBtnComponent, int i10, boolean z10, ArrayList arrayList) {
        rGNewXDBtnComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewXDBtnComponent.f22318g, "wakeUpXD: " + i10 + ", " + z10 + ", " + arrayList);
        }
        if (i10 == 2 && z10) {
            rGNewXDBtnComponent.m30760M();
        }
    }
}
