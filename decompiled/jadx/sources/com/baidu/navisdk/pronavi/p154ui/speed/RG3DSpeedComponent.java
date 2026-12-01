package com.baidu.navisdk.pronavi.p154ui.speed;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.p159ui.routeguide.ace.C6725c;
import com.baidu.navisdk.p159ui.routeguide.ace.C6726d;
import com.baidu.navisdk.pronavi.data.model.C5458a;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes2.dex */
public final class RG3DSpeedComponent extends RGUiModuleGroup<C5978b> {

    /* JADX INFO: renamed from: r */
    private RG3DSpeedView f29294r;

    /* JADX INFO: renamed from: s */
    private boolean f29295s;

    /* JADX INFO: renamed from: t */
    private int f29296t;

    /* JADX INFO: renamed from: u */
    private int f29297u;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.RG3DSpeedComponent$a */
    public static final class C6352a implements InterfaceC1017b0<C6726d> {
        public C6352a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C6726d c6726d) {
            EnumC7268i enumC7268i = EnumC7268i.ACE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) RG3DSpeedComponent.this).f22318g, "status livedata apply " + c6726d);
            }
            if (c6726d == null) {
                RG3DSpeedComponent.this.f29295s = false;
            } else if (c6726d.m33837a() || !c6726d.m33841c()) {
                RG3DSpeedComponent.this.f29295s = false;
            } else {
                RG3DSpeedComponent.this.f29295s = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.speed.RG3DSpeedComponent$b */
    public static final class C6353b implements InterfaceC1017b0<C6725c> {
        public C6353b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C6725c c6725c) {
            C1014a0<C6726d> c1014a0M26399f;
            C6726d value;
            EnumC7268i enumC7268i = EnumC7268i.ACE;
            if (enumC7268i.m38120d()) {
                String str = ((Func) RG3DSpeedComponent.this).f22318g;
                StringBuilder sb2 = new StringBuilder("speed livedata apply ");
                sb2.append(c6725c != null ? Integer.valueOf(c6725c.m33835b()) : null);
                sb2.append(" + ");
                sb2.append(c6725c != null ? Integer.valueOf(c6725c.m33834a()) : null);
                enumC7268i.m38122e(str, sb2.toString());
            }
            if (c6725c == null) {
                return;
            }
            RG3DSpeedComponent.this.f29296t = c6725c.m33835b();
            RG3DSpeedComponent.this.f29297u = c6725c.m33834a();
            C5458a c5458a = (C5458a) ((C5978b) RG3DSpeedComponent.this.m21129l()).m25968b(C5458a.class);
            if (c5458a == null || (c1014a0M26399f = c5458a.m26399f()) == null || (value = c1014a0M26399f.getValue()) == null) {
                return;
            }
            value.m33837a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RG3DSpeedComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: b */
    private final void m30926b(C5618y.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateCurCarSpeed: " + bVar);
        }
        if (bVar != null) {
            RG3DSpeedView rG3DSpeedView = this.f29294r;
            if (rG3DSpeedView == null) {
                bVar = null;
            }
            if (bVar != null) {
                rG3DSpeedView.getClass();
                rG3DSpeedView.m30946a(bVar.m27394d(), bVar.m27397g(), bVar.m27398h(), this.f29295s, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_speed_text_size), bVar.m27396f(), this.f29296t, this.f29297u, bVar.m27389b());
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m30929J() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.state.UiStateModuleGroup, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        AbstractC1063x<C5618y.b> abstractC1063xM27381d;
        super.mo27504a(configuration);
        RG3DSpeedView rG3DSpeedView = this.f29294r;
        if (rG3DSpeedView != null) {
            rG3DSpeedView.m30945a();
        }
        C5618y c5618y = (C5618y) ((C5978b) m21129l()).mo25969c(C5618y.class);
        C5618y.b value = (c5618y == null || (abstractC1063xM27381d = c5618y.m27381d()) == null) ? null : abstractC1063xM27381d.getValue();
        if (value != null) {
            m30922a(value);
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModuleGroup
    /* JADX INFO: renamed from: c */
    public void mo28944c(boolean z10) {
        super.mo28944c(z10);
        RG3DSpeedView rG3DSpeedView = this.f29294r;
        if (rG3DSpeedView != null) {
            rG3DSpeedView.setSupportAnimator(!z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30929J();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "SpeedView3D";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        C1014a0<C6725c> c1014a0M26398e;
        C1014a0<C6726d> c1014a0M26399f;
        super.mo27552r();
        C5458a c5458a = (C5458a) ((C5978b) m21129l()).m25968b(C5458a.class);
        if (c5458a != null && (c1014a0M26399f = c5458a.m26399f()) != null) {
            c1014a0M26399f.observe(this, new C6352a());
        }
        C5458a c5458a2 = (C5458a) ((C5978b) m21129l()).m25968b(C5458a.class);
        if (c5458a2 != null && (c1014a0M26398e = c5458a2.m26398e()) != null) {
            c1014a0M26398e.observe(this, new C6353b());
        }
        C5618y c5618y = (C5618y) ((C5978b) m21129l()).mo25969c(C5618y.class);
        if (c5618y != null) {
            c5618y.m27381d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.speed.c
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RG3DSpeedComponent.m30924a(this.f29341a, (C5618y.b) obj);
                }
            });
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        ViewGroup viewGroup = view != null ? (ViewGroup) view.findViewById(C4662R.id.bn_rg_main_guide_stopwatch_container) : null;
        this.f34645j = viewGroup;
        viewGroup.getClass();
        return viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30924a(RG3DSpeedComponent rG3DSpeedComponent, C5618y.b bVar) {
        rG3DSpeedComponent.getClass();
        bVar.getClass();
        rG3DSpeedComponent.m30922a(bVar);
    }

    /* JADX INFO: renamed from: a */
    private final void m30922a(C5618y.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onChangeSpeed: " + bVar);
        }
        m30926b(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (this.f29294r == null) {
            Context contextMo20774a = ((C5978b) m21129l()).mo20774a();
            contextMo20774a.getClass();
            this.f29294r = new RG3DSpeedView(contextMo20774a, null, 0, 6, null);
        }
        RG3DSpeedView rG3DSpeedView = this.f29294r;
        if (rG3DSpeedView != null) {
            return rG3DSpeedView;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.ui.speed.RG3DSpeedView");
        return null;
    }
}
