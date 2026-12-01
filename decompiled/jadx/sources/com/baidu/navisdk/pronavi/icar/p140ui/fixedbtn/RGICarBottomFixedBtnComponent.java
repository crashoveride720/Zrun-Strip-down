package com.baidu.navisdk.pronavi.icar.p140ui.fixedbtn;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.icar.p140ui.fixedbtn.view.C5647a;
import com.baidu.navisdk.pronavi.icar.p140ui.fixedbtn.view.RGBottomFixedBtnLayout;
import com.baidu.navisdk.pronavi.icar.p140ui.fixedbtn.view.RGBottomSubScriptView;
import com.baidu.navisdk.pronavi.icar.viewmodel.C5676a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.C7266h;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGICarBottomFixedBtnComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private final InterfaceC20227i f27290s;

    /* JADX INFO: renamed from: t */
    private RGBottomFixedBtnLayout f27291t;

    /* JADX INFO: renamed from: u */
    private RGBottomSubScriptView f27292u;

    /* JADX INFO: renamed from: v */
    private FrameLayout f27293v;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.RGICarBottomFixedBtnComponent$a */
    public static final class C5636a extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f27294a;

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.RGICarBottomFixedBtnComponent$a$a */
        public static final class a implements RGBottomFixedBtnLayout.InterfaceC5640b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C5978b f27295a;

            public a(C5978b c5978b) {
                this.f27295a = c5978b;
            }

            @Override // com.baidu.navisdk.pronavi.icar.p140ui.fixedbtn.view.RGBottomFixedBtnLayout.InterfaceC5640b
            public void onClickItem(int i10, View view) {
                view.getClass();
                C5676a c5676a = (C5676a) this.f27295a.mo25969c(C5676a.class);
                if (c5676a != null) {
                    c5676a.m27687a(i10, view);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5636a(C5978b c5978b) {
            super(0);
            this.f27294a = c5978b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(this.f27294a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGICarBottomFixedBtnComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f27290s = C20228j.m95603a(new C5636a(c5978b));
    }

    /* JADX INFO: renamed from: K */
    private final RGBottomFixedBtnLayout.InterfaceC5640b m27494K() {
        return (RGBottomFixedBtnLayout.InterfaceC5640b) this.f27290s.getValue();
    }

    /* JADX INFO: renamed from: L */
    private final View m27496L() {
        RGBottomFixedBtnLayout rGBottomFixedBtnLayout = this.f27291t;
        if (rGBottomFixedBtnLayout != null) {
            return rGBottomFixedBtnLayout.m27510a(4);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private final View m27497a(Context context) {
        if (context == null) {
            return null;
        }
        RGBottomFixedBtnLayout rGBottomFixedBtnLayout = new RGBottomFixedBtnLayout(context, null, 0, 0, 14, null);
        this.f27291t = rGBottomFixedBtnLayout;
        rGBottomFixedBtnLayout.setOnClickItem(m27494K());
        rGBottomFixedBtnLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        RGBottomSubScriptView rGBottomSubScriptView = new RGBottomSubScriptView(context, null, 0, 6, null);
        this.f27292u = rGBottomSubScriptView;
        rGBottomSubScriptView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f27293v = frameLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.bottomMargin = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_land_bottom_fixed_btn_margin_bottom);
        frameLayout.setLayoutParams(marginLayoutParams);
        frameLayout.addView(this.f27291t);
        frameLayout.addView(this.f27292u);
        return this.f27293v;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        super.mo27505b(i10, view);
        if (i10 == 2) {
            return m27497a(view != null ? view.getContext() : null);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        C5676a c5676a = (C5676a) ((C5978b) m21129l()).mo25969c(C5676a.class);
        if (c5676a != null) {
            c5676a.m27689e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.a
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGICarBottomFixedBtnComponent.m27499a(this.f27296a, (ArrayList) obj);
                }
            });
            c5676a.m27690f().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.b
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGICarBottomFixedBtnComponent.m27498a(this.f27297a, (C5647a) obj);
                }
            });
        }
        RGBottomSubScriptView rGBottomSubScriptView = this.f27292u;
        if (rGBottomSubScriptView != null) {
            rGBottomSubScriptView.setUiContext((C5978b) m21129l());
        }
        RGBottomSubScriptView rGBottomSubScriptView2 = this.f27292u;
        if (rGBottomSubScriptView2 != null) {
            rGBottomSubScriptView2.setOwner(this);
        }
        RGBottomSubScriptView rGBottomSubScriptView3 = this.f27292u;
        if (rGBottomSubScriptView3 != null) {
            rGBottomSubScriptView3.m27525a();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        RGBottomSubScriptView rGBottomSubScriptView = this.f27292u;
        if (rGBottomSubScriptView != null) {
            rGBottomSubScriptView.m27528c();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGICarBottomFixedBtnComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        AbstractC1063x<ArrayList<C5647a>> abstractC1063xM27689e;
        super.mo27506d(z10);
        C5676a c5676a = (C5676a) ((C5978b) m21129l()).mo25969c(C5676a.class);
        m27501a((c5676a == null || (abstractC1063xM27689e = c5676a.m27689e()) == null) ? null : abstractC1063xM27689e.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27498a(RGICarBottomFixedBtnComponent rGICarBottomFixedBtnComponent, C5647a c5647a) {
        rGICarBottomFixedBtnComponent.getClass();
        c5647a.getClass();
        rGICarBottomFixedBtnComponent.m27500a(c5647a);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        if (i10 != 2 || view == null) {
            return null;
        }
        return (ViewGroup) view.findViewById(C4662R.id.bnav_rg_bottom_btn_collect_view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27499a(RGICarBottomFixedBtnComponent rGICarBottomFixedBtnComponent, ArrayList arrayList) {
        rGICarBottomFixedBtnComponent.getClass();
        rGICarBottomFixedBtnComponent.m27501a((ArrayList<C5647a>) arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        int i10 = this.f34650o;
        RGBottomFixedBtnLayout rGBottomFixedBtnLayout = this.f27291t;
        if (i10 == 2) {
            if (rGBottomFixedBtnLayout != null) {
                C5676a c5676a = (C5676a) ((C5978b) m21129l()).mo25969c(C5676a.class);
                rGBottomFixedBtnLayout.m27512a(c5676a != null ? c5676a.m27688d() : null);
            }
            RGBottomSubScriptView rGBottomSubScriptView = this.f27292u;
            if (rGBottomSubScriptView != null) {
                rGBottomSubScriptView.setUiContext((C5978b) m21129l());
            }
            RGBottomSubScriptView rGBottomSubScriptView2 = this.f27292u;
            if (rGBottomSubScriptView2 != null) {
                rGBottomSubScriptView2.setOwner(this);
            }
            RGBottomSubScriptView rGBottomSubScriptView3 = this.f27292u;
            if (rGBottomSubScriptView3 != null) {
                rGBottomSubScriptView3.m27525a();
                return;
            }
            return;
        }
        if (rGBottomFixedBtnLayout != null) {
            C7266h.m38094a(rGBottomFixedBtnLayout);
        }
        this.f27291t = null;
        RGBottomSubScriptView rGBottomSubScriptView4 = this.f27292u;
        if (rGBottomSubScriptView4 != null) {
            rGBottomSubScriptView4.m27528c();
        }
        RGBottomSubScriptView rGBottomSubScriptView5 = this.f27292u;
        if (rGBottomSubScriptView5 != null) {
            C7266h.m38094a(rGBottomSubScriptView5);
        }
        this.f27292u = null;
    }

    /* JADX INFO: renamed from: a */
    private final void m27501a(ArrayList<C5647a> arrayList) {
        RGBottomFixedBtnLayout rGBottomFixedBtnLayout;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateAllItem: " + arrayList);
        }
        if (arrayList == null || (rGBottomFixedBtnLayout = this.f27291t) == null) {
            return;
        }
        rGBottomFixedBtnLayout.m27512a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private final void m27500a(C5647a c5647a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateItem: " + c5647a);
        }
        RGBottomFixedBtnLayout rGBottomFixedBtnLayout = this.f27291t;
        if (rGBottomFixedBtnLayout != null) {
            rGBottomFixedBtnLayout.m27511a(c5647a);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() == 40100) {
            return C4330h.m19157a().m19159a(m27496L());
        }
        return super.mo19154a(c4323a);
    }
}
