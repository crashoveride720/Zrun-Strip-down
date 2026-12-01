package com.baidu.navisdk.pronavi.icar.p140ui.multimap;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.C5568o;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed.C6092b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.multimapswitch.C6111a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.naviplay.RGNaviPlayView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGICar2D3DBtnComponent extends RGUiComponent<C5978b> implements RGNaviPlayView.InterfaceC6116b {

    /* JADX INFO: renamed from: s */
    private PopupWindow f27334s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC20227i f27335t;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.RGICar2D3DBtnComponent$a */
    public static final class C5658a extends AbstractC15528u implements InterfaceC16556a<InterfaceC1017b0<ArrayList<C6083a>>> {

        /* JADX INFO: renamed from: a */
        public static final C5658a f27336a = new C5658a();

        public C5658a() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m27568a(ArrayList arrayList) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final InterfaceC1017b0<ArrayList<C6083a>> invoke() {
            return new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.multimap.d
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGICar2D3DBtnComponent.C5658a.m27568a((ArrayList) obj);
                }
            };
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGICar2D3DBtnComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f27335t = C20228j.m95603a(C5658a.f27336a);
    }

    /* JADX INFO: renamed from: K */
    private final View m27557K() {
        C4330h c4330hM19126a = ((C5978b) this.f22320i).m20786j().m19141e("RGBucketGroupComponent").m19123a(2020).m19126a();
        if (c4330hM19126a != null) {
            return (View) c4330hM19126a.m19160a("resultA");
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    private final InterfaceC1017b0<ArrayList<C6083a>> m27559L() {
        return (InterfaceC1017b0) this.f27335t.getValue();
    }

    /* JADX INFO: renamed from: M */
    private final void m27560M() {
        PopupWindow popupWindow;
        PopupWindow popupWindow2 = this.f27334s;
        if (popupWindow2 == null || !popupWindow2.isShowing() || (popupWindow = this.f27334s) == null) {
            return;
        }
        popupWindow.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    private final void m27561N() {
        AbstractC1063x<ArrayList<C6083a>> abstractC1063xM29821d;
        View viewM27557K = m27557K();
        if (viewM27557K == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showNaviPlay: anchor view is null");
                return;
            }
            return;
        }
        Context contextMo20774a = ((C5978b) m21129l()).mo20774a();
        contextMo20774a.getClass();
        RGNaviPlayView rGNaviPlayView = new RGNaviPlayView(contextMo20774a, null, 0, 0, 14, null);
        C6111a c6111a = (C6111a) ((C5978b) this.f22320i).mo25969c(C6111a.class);
        ArrayList<C6083a> value = (c6111a == null || (abstractC1063xM29821d = c6111a.m29821d()) == null) ? null : abstractC1063xM29821d.getValue();
        rGNaviPlayView.setOrientation(1);
        C7080b.m37787a(rGNaviPlayView, C4662R.drawable.bnav_rg_btn_new_transparency_bg);
        rGNaviPlayView.m29831a(value, 2);
        rGNaviPlayView.setOnClickListener(this);
        Rect rectM27564f = m27564f(C4662R.drawable.bnav_rg_btn_new_transparency_bg);
        int iM29830a = rGNaviPlayView.m29830a(value != null ? value.size() : 0) + rectM27564f.top + rectM27564f.bottom;
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_land_btn_size);
        PopupWindow popupWindow = new PopupWindow((View) rGNaviPlayView, dimensionPixelSize, iM29830a, true);
        this.f27334s = popupWindow;
        popupWindow.setOutsideTouchable(true);
        PopupWindow popupWindow2 = this.f27334s;
        if (popupWindow2 != null) {
            popupWindow2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.baidu.navisdk.pronavi.icar.ui.multimap.b
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    RGICar2D3DBtnComponent.m27562a(this.f27368a);
                }
            });
        }
        PopupWindow popupWindow3 = this.f27334s;
        if (popupWindow3 != null) {
            popupWindow3.showAsDropDown(viewM27557K, (viewM27557K.getWidth() - dimensionPixelSize) / 2, 0);
        }
        m29083e(10000);
    }

    /* JADX INFO: renamed from: f */
    private final Rect m27564f(int i10) {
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
                enumC7268i.m38122e(this.f22318g, "portBgPaddingRect exception: " + e10);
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
        m27560M();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.naviplay.RGNaviPlayView.InterfaceC6116b
    /* JADX INFO: renamed from: a */
    public void mo27567a(C6083a c6083a, View view) {
        c6083a.getClass();
        view.getClass();
        String strM29605i = c6083a.m29605i();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onClickMultiMapSwitchBtn: " + c6083a + ", " + strM29605i);
        }
        C5568o c5568o = (C5568o) ((C5978b) this.f22320i).mo25969c(C5568o.class);
        if (c5568o != null) {
            C5568o.m27112a(c5568o, EnumC5850a.valueOf(strM29605i), false, 2, null);
        }
        C6111a c6111a = (C6111a) ((C5978b) this.f22320i).mo25969c(C6111a.class);
        if (c6111a != null) {
            c6111a.m29820a(EnumC5850a.valueOf(strM29605i));
        }
        m27560M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        AbstractC1063x<ArrayList<C6083a>> abstractC1063xM29821d;
        C4749c<Integer> c4749cM29739h;
        super.mo19426d();
        C6092b c6092b = (C6092b) ((C5978b) m21129l()).mo25969c(C6092b.class);
        if (c6092b != null && (c4749cM29739h = c6092b.m29739h()) != null) {
            c4749cM29739h.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.multimap.c
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGICar2D3DBtnComponent.m27563a(this.f27369a, (Integer) obj);
                }
            });
        }
        C6111a c6111a = (C6111a) ((C5978b) this.f22320i).mo25969c(C6111a.class);
        if (c6111a == null || (abstractC1063xM29821d = c6111a.m29821d()) == null) {
            return;
        }
        abstractC1063xM29821d.observe(this, m27559L());
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m27560M();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGICar2D3DBtnComponent";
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
                m27561N();
                return;
            }
            return;
        }
        m27560M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m27562a(RGICar2D3DBtnComponent rGICar2D3DBtnComponent) {
        rGICar2D3DBtnComponent.getClass();
        rGICar2D3DBtnComponent.m29078E();
        C6092b c6092b = (C6092b) ((C5978b) rGICar2D3DBtnComponent.m21129l()).mo25969c(C6092b.class);
        if (c6092b != null) {
            c6092b.m29721a(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27563a(RGICar2D3DBtnComponent rGICar2D3DBtnComponent, Integer num) {
        rGICar2D3DBtnComponent.getClass();
        if (num != null && num.intValue() == 0) {
            if (rGICar2D3DBtnComponent.f34650o == 2) {
                rGICar2D3DBtnComponent.m27561N();
                return;
            }
            return;
        }
        rGICar2D3DBtnComponent.m27560M();
    }
}
