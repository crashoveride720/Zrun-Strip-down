package com.baidu.navisdk.pronavi.icar.p140ui.naviplay;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNSafePopupWindow;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed.C6092b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.naviplay.C6117a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.naviplay.RGNaviPlayView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGICarNaviPlayComponent extends RGUiComponent<C5978b> implements RGNaviPlayView.InterfaceC6116b {

    /* JADX INFO: renamed from: s */
    private PopupWindow f27370s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC20227i f27371t;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.naviplay.RGICarNaviPlayComponent$a */
    public static final class C5664a extends AbstractC15528u implements InterfaceC16556a<InterfaceC1017b0<ArrayList<C6083a>>> {

        /* JADX INFO: renamed from: a */
        public static final C5664a f27372a = new C5664a();

        public C5664a() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m27621a(ArrayList arrayList) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final InterfaceC1017b0<ArrayList<C6083a>> invoke() {
            return new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.naviplay.c
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGICarNaviPlayComponent.C5664a.m27621a((ArrayList) obj);
                }
            };
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGICarNaviPlayComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f27371t = C20228j.m95603a(C5664a.f27372a);
    }

    /* JADX INFO: renamed from: K */
    private final InterfaceC1017b0<ArrayList<C6083a>> m27612K() {
        return (InterfaceC1017b0) this.f27371t.getValue();
    }

    /* JADX INFO: renamed from: L */
    private final View m27614L() {
        C4330h c4330hM19126a = ((C5978b) this.f22320i).m20786j().m19141e("RGICarBottomFixedBtnComponent").m19123a(40100).m19126a();
        if (c4330hM19126a != null) {
            return (View) c4330hM19126a.m19160a("resultA");
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    private final void m27615M() {
        PopupWindow popupWindow;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideNaviPlay: ");
        }
        PopupWindow popupWindow2 = this.f27370s;
        if (popupWindow2 == null || !popupWindow2.isShowing() || (popupWindow = this.f27370s) == null) {
            return;
        }
        popupWindow.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    private final void m27616N() {
        AbstractC1063x<ArrayList<C6083a>> abstractC1063xM29845d;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showNaviPlay: ");
        }
        View viewM27614L = m27614L();
        if (viewM27614L == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showNaviPlay: anchor view is null");
                return;
            }
            return;
        }
        Context contextMo20774a = ((C5978b) m21129l()).mo20774a();
        contextMo20774a.getClass();
        RGNaviPlayView rGNaviPlayView = new RGNaviPlayView(contextMo20774a, null, 0, 0, 14, null);
        C6117a c6117a = (C6117a) ((C5978b) this.f22320i).mo25969c(C6117a.class);
        ArrayList<C6083a> value = (c6117a == null || (abstractC1063xM29845d = c6117a.m29845d()) == null) ? null : abstractC1063xM29845d.getValue();
        rGNaviPlayView.setOrientation(1);
        C7080b.m37787a(rGNaviPlayView, C4662R.drawable.bnav_rg_btn_new_transparency_bg);
        rGNaviPlayView.m29831a(value, 2);
        rGNaviPlayView.setOnClickListener(this);
        Rect rectM27619f = m27619f(C4662R.drawable.bnav_rg_btn_new_transparency_bg);
        int iM29830a = rGNaviPlayView.m29830a(value != null ? value.size() : 0) + rectM27619f.top + rectM27619f.bottom;
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_land_btn_size);
        BNSafePopupWindow bNSafePopupWindow = new BNSafePopupWindow(rGNaviPlayView, dimensionPixelSize, iM29830a, true);
        this.f27370s = bNSafePopupWindow;
        bNSafePopupWindow.setOutsideTouchable(true);
        PopupWindow popupWindow = this.f27370s;
        if (popupWindow != null) {
            popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.baidu.navisdk.pronavi.icar.ui.naviplay.a
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    RGICarNaviPlayComponent.m27617a(this.f27373a);
                }
            });
        }
        try {
            PopupWindow popupWindow2 = this.f27370s;
            if (popupWindow2 != null) {
                popupWindow2.showAsDropDown(viewM27614L, (viewM27614L.getWidth() - dimensionPixelSize) / 2, 0);
            }
            m29083e(10000);
        } catch (Throwable th2) {
            m27615M();
            m29078E();
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38111a()) {
                enumC7268i2.m38105a(this.f22318g, "showNaviPlay: mPopupWindow show failed, e:" + th2);
            }
        }
        C7411b.m39083r().m39089b("3.5.7.1");
    }

    /* JADX INFO: renamed from: f */
    private final Rect m27619f(int i10) {
        Rect rect = new Rect();
        try {
            Drawable drawable = JarUtils.getResources().getDrawable(i10);
            if (drawable != null) {
                drawable.getPadding(rect);
                return rect;
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNormalHDSize", "portBgPaddingRect exception: " + e10);
            }
        }
        return rect;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: I */
    public void mo27566I() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideByTimeOut: ");
        }
        m27615M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.naviplay.RGNaviPlayView.InterfaceC6116b
    /* JADX INFO: renamed from: a */
    public void mo27567a(C6083a c6083a, View view) {
        c6083a.getClass();
        view.getClass();
        int i10 = Integer.parseInt(view.getTag().toString());
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onClickNaviPlayView: " + c6083a + ", " + i10);
        }
        InterfaceC7030a interfaceC7030aM26210z = ((C5978b) m21129l()).m26210z();
        if (interfaceC7030aM26210z != null) {
            interfaceC7030aM26210z.mo37326a(6, 0, i10, null);
            if (i10 == 0 || i10 == 1) {
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_play"));
            } else if (i10 == 2) {
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_quiet"));
            } else if (i10 == 3) {
                C4505a.m19873a().m19879a(new C4488b("asr_e_c_voice_mode_justwarning"));
            }
            C7411b.m39083r().m39087a("3.5.7.2", C7054f.f34366a.m37684b(i10), null, "3");
        }
        m27615M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        AbstractC1063x<ArrayList<C6083a>> abstractC1063xM29845d;
        C4749c<Integer> c4749cM29740i;
        super.mo19426d();
        C6092b c6092b = (C6092b) ((C5978b) m21129l()).mo25969c(C6092b.class);
        if (c6092b != null && (c4749cM29740i = c6092b.m29740i()) != null) {
            c4749cM29740i.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.naviplay.b
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGICarNaviPlayComponent.m27618a(this.f27374a, (Integer) obj);
                }
            });
        }
        C6117a c6117a = (C6117a) ((C5978b) this.f22320i).mo25969c(C6117a.class);
        if (c6117a == null || (abstractC1063xM29845d = c6117a.m29845d()) == null) {
            return;
        }
        abstractC1063xM29845d.observe(this, m27612K());
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m27615M();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGICarNaviPlayComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        Integer value;
        C4749c<Integer> c4749cM29740i;
        super.mo27504a(configuration);
        if (this.f34650o == 2) {
            C6092b c6092b = (C6092b) ((C5978b) m21129l()).mo25969c(C6092b.class);
            if (c6092b == null || (c4749cM29740i = c6092b.m29740i()) == null || (value = c4749cM29740i.getValue()) == null) {
                value = 8;
            }
            if (value.intValue() == 0) {
                m27616N();
                return;
            }
            return;
        }
        m27615M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m27617a(RGICarNaviPlayComponent rGICarNaviPlayComponent) {
        rGICarNaviPlayComponent.getClass();
        rGICarNaviPlayComponent.m29078E();
        C6092b c6092b = (C6092b) ((C5978b) rGICarNaviPlayComponent.m21129l()).mo25969c(C6092b.class);
        if (c6092b != null) {
            c6092b.m29731b(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27618a(RGICarNaviPlayComponent rGICarNaviPlayComponent, Integer num) {
        rGICarNaviPlayComponent.getClass();
        if (num != null && num.intValue() == 0) {
            if (rGICarNaviPlayComponent.f34650o == 2) {
                rGICarNaviPlayComponent.m27616N();
                return;
            }
            return;
        }
        rGICarNaviPlayComponent.m27615M();
    }
}
