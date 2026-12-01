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
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6057b;
import com.baidu.navisdk.pronavi.p154ui.intervalspeed.C6197b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6028b extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private C6197b f28370i;

    /* JADX INFO: renamed from: j */
    private boolean f28371j;

    /* JADX INFO: renamed from: k */
    private boolean f28372k;

    /* JADX INFO: renamed from: l */
    private boolean f28373l;

    static {
        new a(null);
    }

    public C6028b(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        AbstractC1063x<C5618y.b> abstractC1063xM27381d;
        AbstractC1063x<C6057b.a> abstractC1063xM29521e;
        super(c5978b, c6002c, lifecycleOwner);
        if (c5978b != null) {
            LifecycleOwner lifecycleOwner2 = this.f28271b;
            c5978b = lifecycleOwner2 == null ? null : c5978b;
            if (c5978b != null) {
                lifecycleOwner2.getClass();
                C6057b c6057b = (C6057b) c5978b.mo25969c(C6057b.class);
                if (c6057b != null && (abstractC1063xM29521e = c6057b.m29521e()) != null) {
                    abstractC1063xM29521e.observe(lifecycleOwner2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.h
                        @Override // androidx.lifecycle.InterfaceC1017b0
                        public final void onChanged(Object obj) {
                            C6028b.m29406a(this.f28379a, (C6057b.a) obj);
                        }
                    });
                }
                C5618y c5618y = (C5618y) c5978b.mo25969c(C5618y.class);
                if (c5618y != null && (abstractC1063xM27381d = c5618y.m27381d()) != null) {
                    abstractC1063xM27381d.observe(lifecycleOwner2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.i
                        @Override // androidx.lifecycle.InterfaceC1017b0
                        public final void onChanged(Object obj) {
                            C6028b.m29405a(this.f28380a, (C5618y.b) obj);
                        }
                    });
                }
                C5540l c5540l = (C5540l) c5978b.mo25969c(C5540l.class);
                if (c5540l != null) {
                    AbstractC1063x<C5540l.b> abstractC1063xM26968d = c5540l.m26968d();
                    if (abstractC1063xM26968d != null) {
                        abstractC1063xM26968d.observe(lifecycleOwner2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.j
                            @Override // androidx.lifecycle.InterfaceC1017b0
                            public final void onChanged(Object obj) {
                                C6028b.m29404a(this.f28381a, (C5540l.b) obj);
                            }
                        });
                    }
                    c5540l.m26969e().observe(lifecycleOwner2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.k
                        @Override // androidx.lifecycle.InterfaceC1017b0
                        public final void onChanged(Object obj) {
                            C6028b.m29407a(this.f28382a, (Boolean) obj);
                        }
                    });
                }
                C5588d c5588d = (C5588d) c5978b.mo25969c(C5588d.class);
                if (c5588d != null) {
                    c5588d.m27261e().observe(lifecycleOwner2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.l
                        @Override // androidx.lifecycle.InterfaceC1017b0
                        public final void onChanged(Object obj) {
                            C6028b.m29408a(this.f28383a, (Integer) obj);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private final boolean m29411z() {
        C5588d c5588d = (C5588d) this.f28270a.mo25969c(C5588d.class);
        return c5588d != null && c5588d.m27260d() == 2;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        C6057b.a aVarM29520d;
        viewGroup.getClass();
        context.getClass();
        if (this.f28370i == null) {
            this.f28370i = new C6197b(this.f28270a);
        }
        C6197b c6197b = this.f28370i;
        if (c6197b != null) {
            c6197b.m30283b(this.f28270a.m26182G());
        }
        C6197b c6197b2 = this.f28370i;
        c6197b2.getClass();
        C5978b c5978b = this.f28270a;
        c5978b.getClass();
        C6057b c6057b = (C6057b) this.f28270a.mo25969c(C6057b.class);
        if (c6057b == null || (aVarM29520d = c6057b.m29520d()) == null) {
            aVarM29520d = C6057b.a.COMMON;
        }
        return c6197b2.m30277a(c5978b, viewGroup, 1, aVarM29520d);
    }

    /* JADX INFO: renamed from: b */
    public final void m29413b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("IntervalSpeedPanel", "onDisableAnimation: " + z10);
        }
        C6197b c6197b = this.f28370i;
        if (c6197b != null) {
            c6197b.m30284c(!z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        C5548c c5548c;
        AbstractC1063x<Boolean> abstractC1063xM27093e;
        if (m29265h() || !BNSettingManager.isMeasurementEnable() || !C6784b.m34169g0().m34171A()) {
            return 8;
        }
        if (!this.f28372k) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("IntervalSpeedPanel", "visibility: not hasIntervalCamera");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("IntervalSpeedPanel", "visibility: isYawing");
            }
            return 8;
        }
        if (m29411z()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("IntervalSpeedPanel", "visibility: is show 3D guide panel view");
            }
            return 8;
        }
        C5978b c5978b = this.f28270a;
        if (!((c5978b == null || (c5548c = (C5548c) c5978b.mo25969c(C5548c.class)) == null || (abstractC1063xM27093e = c5548c.m27093e()) == null) ? false : C15526s.m79938b(abstractC1063xM27093e.getValue(), Boolean.TRUE))) {
            return !m29260b(RGFSMTable.FsmState.SimpleGuide, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice) ? 8 : 0;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("IntervalSpeedPanel", "visibility: is show multi route tab");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public boolean isInterceptSetVisible(int i10) {
        return i10 == 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: l */
    public boolean mo29269l() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
        C6197b c6197b = this.f28370i;
        if (c6197b != null) {
            c6197b.m30288i();
        }
        this.f28370i = null;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onInterceptSetVisible(View view, int i10) {
        super.onInterceptSetVisible(view, i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeedPanel", "onInterceptSetVisible: " + i10);
        }
        if (this.f28371j) {
            C6197b c6197b = this.f28370i;
            if (c6197b != null) {
                c6197b.m30281a(new C6902p.i() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.g
                    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6902p.i
                    /* JADX INFO: renamed from: a */
                    public final void mo29415a(int i11, C6902p.h hVar) {
                        C6028b.m29403a(this.f28378a, i11, hVar);
                    }
                });
            }
        } else {
            mo28832y();
        }
        this.f28371j = false;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onOrientationChangePre(int i10) {
        C5618y c5618y;
        AbstractC1063x<C5618y.b> abstractC1063xM27381d;
        C5618y.b value;
        super.onOrientationChangePre(i10);
        C6197b c6197b = this.f28370i;
        if (c6197b != null) {
            c6197b.m30290k();
        }
        C5978b c5978b = this.f28270a;
        if (c5978b == null || (c5618y = (C5618y) c5978b.mo25969c(C5618y.class)) == null || (abstractC1063xM27381d = c5618y.m27381d()) == null || (value = abstractC1063xM27381d.getValue()) == null) {
            return;
        }
        m29402a(value);
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        C5618y c5618y;
        AbstractC1063x<C5618y.b> abstractC1063xM27381d;
        super.onVisibleChange(i10);
        if (i10 == 0) {
            C6197b c6197b = this.f28370i;
            if (c6197b != null) {
                c6197b.m30289j();
                C5978b c5978b = this.f28270a;
                c6197b.mo28862a((c5978b == null || (c5618y = (C5618y) c5978b.mo25969c(C5618y.class)) == null || (abstractC1063xM27381d = c5618y.m27381d()) == null) ? null : abstractC1063xM27381d.getValue());
            }
            C7411b.m39083r().mo21702a("3.19.1", "0");
        } else {
            C7411b.m39083r().mo21702a("3.19.1", "1");
        }
        this.f28371j = false;
    }

    /* JADX INFO: renamed from: x */
    public final C6197b m29414x() {
        return this.f28370i;
    }

    /* JADX INFO: renamed from: y */
    public void mo28832y() {
        C6197b c6197b = this.f28370i;
        if (c6197b != null) {
            c6197b.m30287h();
        }
        this.f28270a.m20786j().m19141e("RGBucketGroupComponent").m19123a(1017).m19124a((Object) 2).m19126a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.intervalspeed.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        if (i10 != 2) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29406a(C6028b c6028b, C6057b.a aVar) {
        c6028b.getClass();
        aVar.getClass();
        c6028b.m29409a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29405a(C6028b c6028b, C5618y.b bVar) {
        c6028b.getClass();
        bVar.getClass();
        c6028b.m29402a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29404a(C6028b c6028b, C5540l.b bVar) {
        c6028b.getClass();
        bVar.getClass();
        c6028b.m29401a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29407a(C6028b c6028b, Boolean bool) {
        c6028b.getClass();
        bool.getClass();
        c6028b.m29410c(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29408a(C6028b c6028b, Integer num) {
        c6028b.getClass();
        c6028b.m29410c(c6028b.f28373l);
    }

    /* JADX INFO: renamed from: a */
    public final void m29412a(C6197b c6197b) {
        this.f28370i = c6197b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29403a(C6028b c6028b, int i10, C6902p.h hVar) {
        c6028b.getClass();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("IntervalSpeedPanel", "setIntervalCameraVisibility->animationEnd callback,animType=" + hVar);
        }
        if (hVar == C6902p.h.EXIT) {
            c6028b.mo28832y();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m29409a(C6057b.a aVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeedPanel", "onChangeCurSpeedStyle: " + aVar);
        }
        C6197b c6197b = this.f28370i;
        if (c6197b != null) {
            c6197b.m30280a(aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m29402a(C5618y.b bVar) {
        C6197b c6197b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeedPanel", "onChangeCurSpeed: " + bVar);
        }
        if (this.f28370i == null || !isVisible() || (c6197b = this.f28370i) == null) {
            return;
        }
        c6197b.mo28862a(bVar);
    }

    /* JADX INFO: renamed from: a */
    private final void m29401a(C5540l.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeedPanel", "onChangeIntervalSpeed: " + bVar);
        }
        C6197b c6197b = this.f28370i;
        if (c6197b != null) {
            c6197b.m30279a(bVar);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public void mo29255a(boolean z10) {
        super.mo29255a(z10);
        C6197b c6197b = this.f28370i;
        if (c6197b != null) {
            c6197b.m30282a(z10);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m29410c(boolean z10) {
        boolean z11 = z10 && !m29411z();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("IntervalSpeedPanel", "onShowChange: " + this.f28372k + " -> " + z11 + ' ');
        }
        this.f28373l = z10;
        if (this.f28372k != z11) {
            this.f28372k = z11;
            refreshVisible();
        }
    }
}
