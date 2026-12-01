package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.ace.C6725c;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.data.model.C5458a;
import com.baidu.navisdk.pronavi.data.p138vm.C5486a;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.widget.C6397a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6009a extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private C6397a f28293i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC20227i f28294j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC1017b0<C5486a.a> f28295k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC1017b0<Boolean> f28296l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC1017b0<C6725c> f28297m;

    /* JADX INFO: renamed from: n */
    private boolean f28298n;

    /* JADX INFO: renamed from: o */
    private int f28299o;

    /* JADX INFO: renamed from: p */
    private int f28300p;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C5486a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f28301a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C5978b c5978b) {
            super(0);
            this.f28301a = c5978b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5486a invoke() {
            return (C5486a) this.f28301a.mo25969c(C5486a.class);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6009a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        c5978b.getClass();
        c6002c.getClass();
        lifecycleOwner.getClass();
        this.f28294j = C20228j.m95603a(new b(c5978b));
        this.f28295k = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.c
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6009a.m29303a(this.f28322a, (C5486a.a) obj);
            }
        };
        this.f28296l = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.d
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6009a.m29305a(this.f28323a, (Boolean) obj);
            }
        };
        this.f28297m = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.e
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6009a.m29304a(this.f28324a, (C6725c) obj);
            }
        };
    }

    /* JADX INFO: renamed from: x */
    private final C5486a m29308x() {
        return (C5486a) this.f28294j.getValue();
    }

    /* JADX INFO: renamed from: y */
    private final void m29309y() {
        int i10;
        C6397a c6397a;
        int i11 = this.f28299o;
        if (i11 == 0 || (i10 = this.f28300p) == 0 || (c6397a = this.f28293i) == null) {
            return;
        }
        c6397a.m31201a(i11, i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        viewGroup.getClass();
        context.getClass();
        C6397a c6397a = new C6397a(context, i10, null, 0, 12, null);
        this.f28293i = c6397a;
        c6397a.setLayoutParams(i10 == 2 ? new ViewGroup.MarginLayoutParams(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_ace_3d_green_light_speed_width_land), JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_ace_3d_green_light_speed_height_land)) : new ViewGroup.MarginLayoutParams(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_ace_3d_green_light_speed_width), JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_ace_3d_green_light_speed_height)));
        C5486a c5486aM29308x = m29308x();
        m29302a(c5486aM29308x != null ? c5486aM29308x.m26696d() : null);
        m29309y();
        C6397a c6397a2 = this.f28293i;
        c6397a2.getClass();
        return c6397a2;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        if (i10 != 2) {
            dimensionPixelSize = ((JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_speed_view_size) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_ace_3d_green_light_speed_width)) / 2) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_land_3d_guide_panel_padding_h);
            dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_speed_margin_start);
        } else {
            dimensionPixelSize = ((JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_speed_view_size) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_ace_3d_green_light_speed_width_land)) / 2) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_land_3d_guide_panel_padding_h);
            dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_speed_margin_start);
        }
        return dimensionPixelSize + dimensionPixelSize2;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        C5548c c5548c;
        AbstractC1063x<Boolean> abstractC1063xM27093e;
        if (!C6784b.m34169g0().m34171A()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGACE3DLightSpeedItem", "visibility: not hasCalcRouteOk");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGACE3DLightSpeedItem", "visibility: isYawing");
            }
            return 8;
        }
        if (!this.f28298n) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGACE3DLightSpeedItem", "visibility: not show");
            }
            return 8;
        }
        C5978b c5978b = this.f28270a;
        if ((c5978b == null || (c5548c = (C5548c) c5978b.mo25969c(C5548c.class)) == null || (abstractC1063xM27093e = c5548c.m27093e()) == null) ? false : C15526s.m79938b(abstractC1063xM27093e.getValue(), Boolean.TRUE)) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGACE3DLightSpeedItem", "visibility: is show multi route tab");
            }
            return 8;
        }
        if (!BNRouteGuider.getInstance().getIsCrossRoadGreenWave()) {
            return this.f28270a.m26194c(RGFSMTable.FsmState.SimpleGuide, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice) ? 0 : 8;
        }
        EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
        if (enumC7268i5.m38120d()) {
            enumC7268i5.m38122e("RGACE3DLightSpeedItem", "visibility: is in CrossRoadGreenWave");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: k */
    public boolean mo29268k() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: r */
    public void mo28711r() {
        C1014a0<C6725c> c1014a0M26398e;
        super.mo28711r();
        LifecycleOwner lifecycleOwner = this.f28271b;
        if (lifecycleOwner != null) {
            C5486a c5486aM29308x = m29308x();
            if (c5486aM29308x != null) {
                c5486aM29308x.m26698f().observe(lifecycleOwner, this.f28296l);
                c5486aM29308x.m26697e().observe(lifecycleOwner, this.f28295k);
            }
            C5458a c5458a = (C5458a) this.f28270a.m25968b(C5458a.class);
            if (c5458a == null || (c1014a0M26398e = c5458a.m26398e()) == null) {
                return;
            }
            c1014a0M26398e.observe(lifecycleOwner, this.f28297m);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: u */
    public void mo28712u() {
        C1014a0<C6725c> c1014a0M26398e;
        super.mo28712u();
        C5486a c5486aM29308x = m29308x();
        if (c5486aM29308x != null) {
            c5486aM29308x.m26698f().removeObserver(this.f28296l);
            c5486aM29308x.m26697e().removeObserver(this.f28295k);
        }
        C5458a c5458a = (C5458a) this.f28270a.m25968b(C5458a.class);
        if (c5458a == null || (c1014a0M26398e = c5458a.m26398e()) == null) {
            return;
        }
        c1014a0M26398e.removeObserver(this.f28297m);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m29307b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGACE3DLightSpeedItem", "refreshVisibility: " + this.f28298n + " -> " + z10);
        }
        this.f28298n = z10;
        if (z10 && isVisible()) {
            return;
        }
        refreshVisible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29305a(C6009a c6009a, Boolean bool) {
        c6009a.getClass();
        bool.getClass();
        c6009a.m29307b(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29304a(C6009a c6009a, C6725c c6725c) {
        c6009a.getClass();
        c6725c.getClass();
        c6009a.m29306a(c6725c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29303a(C6009a c6009a, C5486a.a aVar) {
        c6009a.getClass();
        c6009a.m29302a(aVar);
    }

    /* JADX INFO: renamed from: a */
    private final void m29302a(C5486a.a aVar) {
        C6397a c6397a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGACE3DLightSpeedItem", "updatePanelData: " + aVar);
        }
        if (aVar == null || (c6397a = this.f28293i) == null) {
            return;
        }
        c6397a.m31202a(aVar);
    }

    /* JADX INFO: renamed from: a */
    private final void m29306a(C6725c c6725c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGACE3DLightSpeedItem", "updateGreenLightSpeed: " + c6725c);
        }
        this.f28299o = c6725c.m33835b();
        this.f28300p = c6725c.m33834a();
        m29309y();
    }
}
