package com.baidu.navisdk.pronavi.icar.p140ui.multimap;

import android.content.Context;
import android.content.res.Configuration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5780c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.helper.InterfaceC6175a;
import com.baidu.navisdk.pronavi.p154ui.multimap.RGMultiMapComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGICarMultiMapComponent extends RGMultiMapComponent {

    /* JADX INFO: renamed from: D */
    private boolean f27337D;

    /* JADX INFO: renamed from: E */
    private int f27338E;

    /* JADX INFO: renamed from: F */
    private final InterfaceC20227i f27339F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RGICarMultiMapComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f27337D = true;
        this.f27339F = C20228j.m95603a(new C5659a());
        Context contextMo20774a = ((C5978b) m21129l()).mo20774a();
        contextMo20774a.getClass();
        m30492a(new C5660a(c5978b, contextMo20774a, C4662R.drawable.nsdk_rg_hd_view_shadow, C4662R.drawable.bnav_icar_map_view_land_bg));
    }

    /* JADX INFO: renamed from: O */
    private final InterfaceC6175a m27570O() {
        return (InterfaceC6175a) this.f27339F.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m27572a(int i10, int i11, int i12, boolean z10) {
        ViewGroup viewGroupM30491M = m30491M();
        if (viewGroupM30491M != null) {
            if (!this.f27337D) {
                viewGroupM30491M = null;
            }
            if (viewGroupM30491M != null) {
                ViewGroup.LayoutParams layoutParams = viewGroupM30491M.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    int i13 = z10 ? i10 + i12 : i11 + i12;
                    layoutParams2.height = m30490L().mo27602a(false, i13);
                    layoutParams2.topMargin = m30490L().mo27600a(i13);
                    ViewGroup viewGroupM30491M2 = m30491M();
                    if (viewGroupM30491M2 != null) {
                        viewGroupM30491M2.requestLayout();
                    }
                }
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: J */
    public boolean mo27578J() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.RGMultiMapComponent
    /* JADX INFO: renamed from: K */
    public C5780c mo27579K() {
        return new C5780c(m30490L().mo27611g(), m30490L().mo27599a());
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.RGMultiMapComponent
    /* JADX INFO: renamed from: N */
    public void mo26221N() {
        ViewGroup viewGroupM30491M = m30491M();
        ViewGroup.LayoutParams layoutParams = viewGroupM30491M != null ? viewGroupM30491M.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.width = m30490L().mo27608d(false);
            int iMo27601a = m30490L().mo27601a(false);
            layoutParams2.height = iMo27601a;
            this.f27338E = iMo27601a;
            layoutParams2.gravity = 8388659;
            layoutParams2.bottomMargin = 0;
            layoutParams2.topMargin = m30490L().mo27605c();
            layoutParams2.leftMargin = m30490L().mo27607d();
            if (m30491M() != null) {
                C7080b.m37787a(m30491M(), m30490L().mo27606c(false));
            }
            int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_7dp);
            ViewGroup viewGroupM30491M2 = m30491M();
            if (viewGroupM30491M2 != null) {
                viewGroupM30491M2.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            }
            ViewGroup viewGroupM30491M3 = m30491M();
            if (viewGroupM30491M3 != null) {
                viewGroupM30491M3.requestLayout();
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "setLandSecondMapLayout: " + this.f27338E);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.RGMultiMapComponent, com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() == 30001) {
            return C4330h.m19157a().m19159a(m27570O());
        }
        return super.mo19154a(c4323a);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.RGICarMultiMapComponent$a */
    public static final class C5659a extends AbstractC15528u implements InterfaceC16556a<a> {
        public C5659a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(RGICarMultiMapComponent.this);
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.RGICarMultiMapComponent$a$a */
        public static final class a implements InterfaceC6175a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RGICarMultiMapComponent f27341a;

            public a(RGICarMultiMapComponent rGICarMultiMapComponent) {
                this.f27341a = rGICarMultiMapComponent;
            }

            @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.helper.InterfaceC6175a
            /* JADX INFO: renamed from: a */
            public void mo27580a(int i10, int i11, int i12, boolean z10) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) this.f27341a).f22318g, "changeSecondMapViewContainerHeight: " + i12 + ", " + z10 + ", " + this.f27341a.f27337D + ", " + ((RGUiComponent) this.f27341a).f28203q);
                }
                if (((RGUiComponent) this.f27341a).f28203q == 2) {
                    this.f27341a.m27572a(i10, i11, i12, z10);
                }
            }

            @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.helper.InterfaceC6175a
            /* JADX INFO: renamed from: b */
            public void mo27582b(boolean z10) {
                InterfaceC6175a.a.m30148a(this, z10);
            }

            @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.helper.InterfaceC6175a
            /* JADX INFO: renamed from: c */
            public void mo27583c(boolean z10) {
                InterfaceC6175a.a.m30149b(this, z10);
            }

            @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.helper.InterfaceC6175a
            /* JADX INFO: renamed from: a */
            public void mo27581a(boolean z10) {
                InterfaceC6175a.a.m30150c(this, z10);
                RGICarMultiMapComponent rGICarMultiMapComponent = this.f27341a;
                ViewGroup viewGroupM30491M = rGICarMultiMapComponent.m30491M();
                rGICarMultiMapComponent.f27337D = viewGroupM30491M != null && viewGroupM30491M.getVisibility() == 0;
            }
        }
    }
}
