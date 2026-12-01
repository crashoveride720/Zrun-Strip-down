package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.intervalspeed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6902p;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.data.p138vm.C5540l;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.intervalspeed.C6196a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6027a extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private C6196a f28366i;

    /* JADX INFO: renamed from: j */
    private boolean f28367j;

    /* JADX INFO: renamed from: k */
    private boolean f28368k;

    /* JADX INFO: renamed from: l */
    private boolean f28369l;

    static {
        new a(null);
    }

    public C6027a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        if (c5978b != null) {
            LifecycleOwner lifecycleOwner2 = this.f28271b;
            c5978b = lifecycleOwner2 == null ? null : c5978b;
            if (c5978b != null) {
                lifecycleOwner2.getClass();
                C5540l c5540l = (C5540l) c5978b.mo25969c(C5540l.class);
                if (c5540l != null) {
                    AbstractC1063x<C5540l.b> abstractC1063xM26968d = c5540l.m26968d();
                    if (abstractC1063xM26968d != null) {
                        abstractC1063xM26968d.observe(lifecycleOwner2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.d
                            @Override // androidx.lifecycle.InterfaceC1017b0
                            public final void onChanged(Object obj) {
                                C6027a.m29388a(this.f28375a, (C5540l.b) obj);
                            }
                        });
                    }
                    c5540l.m26969e().observe(lifecycleOwner2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.e
                        @Override // androidx.lifecycle.InterfaceC1017b0
                        public final void onChanged(Object obj) {
                            C6027a.m29389a(this.f28376a, (Boolean) obj);
                        }
                    });
                }
                C5588d c5588d = (C5588d) c5978b.mo25969c(C5588d.class);
                if (c5588d != null) {
                    c5588d.m27261e().observe(lifecycleOwner2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.f
                        @Override // androidx.lifecycle.InterfaceC1017b0
                        public final void onChanged(Object obj) {
                            C6027a.m29390a(this.f28377a, (Integer) obj);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private final boolean m29392y() {
        C5588d c5588d = (C5588d) this.f28270a.mo25969c(C5588d.class);
        return c5588d != null && c5588d.m27260d() == 2;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        viewGroup.getClass();
        context.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeed3DPanel", "onCreate");
        }
        if (this.f28366i == null) {
            this.f28366i = new C6196a();
        }
        C6196a c6196a = this.f28366i;
        c6196a.getClass();
        return c6196a.m30268a(context, viewGroup, i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        if (i10 != 2) {
            dimensionPixelSize = ((JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_speed_view_size) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_interval_speed_bg_width)) / 2) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_land_3d_guide_panel_padding_h);
            dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_speed_margin_start);
        } else {
            dimensionPixelSize = ((JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_speed_view_size) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_interval_speed_3d_bg_width_land)) / 2) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_land_3d_guide_panel_padding_h);
            dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_3d_speed_margin_start);
        }
        return dimensionPixelSize + dimensionPixelSize2;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        C5548c c5548c;
        AbstractC1063x<Boolean> abstractC1063xM27093e;
        if (m29265h()) {
            return 8;
        }
        if (!BNSettingManager.isMeasurementEnable()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("IntervalSpeed3DPanel", "visibility: measurement disable");
            }
            return 8;
        }
        if (!C6784b.m34169g0().m34171A()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("IntervalSpeed3DPanel", "visibility: calcRoute is not ok");
            }
            return 8;
        }
        if (!this.f28369l) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("IntervalSpeed3DPanel", "visibility: not hasIntervalCamera");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("IntervalSpeed3DPanel", "visibility: isYawing");
            }
            return 8;
        }
        if (!m29392y()) {
            EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e("IntervalSpeed3DPanel", "visibility: is show 2D guide panel view");
            }
            return 8;
        }
        C5978b c5978b = this.f28270a;
        if ((c5978b == null || (c5548c = (C5548c) c5978b.mo25969c(C5548c.class)) == null || (abstractC1063xM27093e = c5548c.m27093e()) == null) ? false : C15526s.m79938b(abstractC1063xM27093e.getValue(), Boolean.TRUE)) {
            EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
            if (enumC7268i6.m38120d()) {
                enumC7268i6.m38122e("IntervalSpeed3DPanel", "visibility: is show multi route tab");
            }
            return 8;
        }
        if (m29260b(RGFSMTable.FsmState.SimpleGuide, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice)) {
            EnumC7268i enumC7268i7 = EnumC7268i.PRO_NAV;
            if (enumC7268i7.m38120d()) {
                enumC7268i7.m38122e("IntervalSpeed3DPanel", "visibility: VISIBLE");
            }
            return 0;
        }
        EnumC7268i enumC7268i8 = EnumC7268i.PRO_NAV;
        if (enumC7268i8.m38120d()) {
            enumC7268i8.m38122e("IntervalSpeed3DPanel", "visibility: not SimpleGuide or EnlargeRoadmap");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public boolean isInterceptSetVisible(int i10) {
        return i10 == 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: k */
    public boolean mo29268k() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
        C6196a c6196a = this.f28366i;
        if (c6196a != null) {
            c6196a.m30273b();
        }
        this.f28366i = null;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onInterceptSetVisible(View view, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeed3DPanel", "onInterceptSetVisible: " + i10);
        }
        if (this.f28367j) {
            C6196a c6196a = this.f28366i;
            if (c6196a != null) {
                c6196a.m30271a(new C6902p.i() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.c
                    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6902p.i
                    /* JADX INFO: renamed from: a */
                    public final void mo29415a(int i11, C6902p.h hVar) {
                        C6027a.m29387a(this.f28374a, i11, hVar);
                    }
                });
            }
        } else {
            m29394x();
        }
        this.f28367j = false;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        if (i10 == 0) {
            C6196a c6196a = this.f28366i;
            if (c6196a != null) {
                c6196a.m30275c();
            }
            C7411b.m39083r().mo21702a("3.19.1", "0");
        } else {
            C7411b.m39083r().mo21702a("3.19.1", "1");
        }
        this.f28367j = false;
    }

    /* JADX INFO: renamed from: x */
    public final void m29394x() {
        C6196a c6196a = this.f28366i;
        if (c6196a != null) {
            c6196a.m30269a();
        }
        this.f28270a.m20786j().m19141e("RGBucketGroupComponent").m19123a(1017).m19124a((Object) 2).m19126a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29389a(C6027a c6027a, Boolean bool) {
        c6027a.getClass();
        bool.getClass();
        boolean zBooleanValue = bool.booleanValue();
        c6027a.f28368k = zBooleanValue;
        c6027a.m29391c(zBooleanValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29390a(C6027a c6027a, Integer num) {
        c6027a.getClass();
        c6027a.m29391c(c6027a.f28368k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29388a(C6027a c6027a, C5540l.b bVar) {
        c6027a.getClass();
        bVar.getClass();
        c6027a.m29386a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29387a(C6027a c6027a, int i10, C6902p.h hVar) {
        c6027a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeed3DPanel", "setIntervalCameraVisibility->animationEnd callback,animType=" + hVar);
        }
        if (hVar == C6902p.h.EXIT) {
            c6027a.m29394x();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public void mo29255a(boolean z10) {
        super.mo29255a(z10);
        C6196a c6196a = this.f28366i;
        if (c6196a != null) {
            c6196a.m30272a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m29386a(C5540l.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeed3DPanel", "onChangeIntervalSpeed: " + bVar);
        }
        C6196a c6196a = this.f28366i;
        if (c6196a != null) {
            c6196a.m30270a(bVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29393b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("IntervalSpeed3DPanel", "onDisableAnimation: " + z10);
        }
        C6196a c6196a = this.f28366i;
        if (c6196a != null) {
            c6196a.m30274b(!z10);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m29391c(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeed3DPanel", "onShowChange isHashData: " + this.f28368k + " -> " + this.f28369l + " is3DGuidePanel = " + m29392y());
        }
        boolean z11 = z10 && m29392y();
        if (this.f28369l != z11) {
            this.f28369l = z11;
            refreshVisible();
        }
    }
}
