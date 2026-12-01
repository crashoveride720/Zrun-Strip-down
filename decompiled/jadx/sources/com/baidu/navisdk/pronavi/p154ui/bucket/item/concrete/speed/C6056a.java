package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.data.p138vm.C5568o;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.speed.C6356a;
import com.baidu.navisdk.pronavi.p154ui.speed.C6357b;
import com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.speed.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6056a extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private C6358a f28440i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC20227i f28441j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC20227i f28442k;

    /* JADX INFO: renamed from: l */
    private boolean f28443l;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.speed.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C6356a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f28444a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6056a f28445b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C5978b c5978b, C6056a c6056a) {
            super(0);
            this.f28444a = c5978b;
            this.f28445b = c6056a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6356a invoke() {
            C6356a c6356a = new C6356a(this.f28444a, null, 0, 6, null);
            c6356a.setLayoutParams(new FrameLayout.LayoutParams(this.f28445b.mo28834B(), this.f28445b.mo28834B()));
            return c6356a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.speed.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C6357b> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f28446a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6056a f28447b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C5978b c5978b, C6056a c6056a) {
            super(0);
            this.f28446a = c5978b;
            this.f28447b = c6056a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6357b invoke() {
            C6357b c6357b = new C6357b(this.f28446a, null, 0, 6, null);
            c6357b.setLayoutParams(new FrameLayout.LayoutParams(this.f28447b.mo28834B(), this.f28447b.mo28834B()));
            return c6357b;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6056a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        AbstractC1063x<C6057b.a> abstractC1063xM29521e;
        super(c5978b, c6002c, lifecycleOwner);
        c5978b.getClass();
        c6002c.getClass();
        lifecycleOwner.getClass();
        this.f28441j = C20228j.m95603a(new b(c5978b, this));
        this.f28442k = C20228j.m95603a(new c(c5978b, this));
        this.f28443l = true;
        LifecycleOwner lifecycleOwner2 = this.f28271b;
        if (lifecycleOwner2 != null) {
            C6057b c6057b = (C6057b) c5978b.mo25969c(C6057b.class);
            if (c6057b != null && (abstractC1063xM29521e = c6057b.m29521e()) != null) {
                abstractC1063xM29521e.observe(lifecycleOwner2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.speed.c
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6056a.m29509a(this.f28453a, (C6057b.a) obj);
                    }
                });
            }
            C5618y c5618y = (C5618y) c5978b.mo25969c(C5618y.class);
            if (c5618y != null) {
                c5618y.m27381d().observe(lifecycleOwner2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.speed.d
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6056a.m29508a(this.f28454a, (C5618y.b) obj);
                    }
                });
                c5618y.m27383e().observe(lifecycleOwner2, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.speed.e
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C6056a.m29510a(this.f28455a, (Boolean) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m29512b(C5618y.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSpeedItem", "onChangeSpeed: " + bVar + ", isVisible: " + isVisible());
        }
        if (isVisible()) {
            mo28836a(bVar);
        }
    }

    /* JADX INFO: renamed from: A */
    public int mo28833A() {
        return this.f28270a.m26182G() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_speed_view_size) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_speed_view_size);
    }

    /* JADX INFO: renamed from: B */
    public int mo28834B() {
        return this.f28270a.m26182G() ? JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_speed_view_size) : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_2d_speed_view_size);
    }

    /* JADX INFO: renamed from: a */
    public void mo28836a(C5618y.b bVar) {
        C6358a c6358a;
        boolean zIsVisible = isVisible();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSpeedItem", "updateCurCarSpeed: " + zIsVisible + ", " + bVar);
        }
        if (bVar != null) {
            if (!zIsVisible || this.f28440i == null) {
                bVar = null;
            }
            if (bVar == null || (c6358a = this.f28440i) == null) {
                return;
            }
            c6358a.m30960a(bVar.m27394d(), bVar.m27397g(), bVar.m27395e(), bVar.m27396f());
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        C5568o c5568o;
        if (!BNCommSettingManager.getInstance().isShowSpeedClock()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSpeedItem", "show user setting not show");
            }
            return 8;
        }
        if (!C6784b.m34169g0().m34171A()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGSpeedItem", "visibility: not hasCalcRouteOk");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGSpeedItem", "visibility: isYawing");
            }
            return 8;
        }
        if (!C5254j.m24998g().m25009d() && (!this.f28270a.m26182G() || this.f28270a.m26186K() || (c5568o = (C5568o) this.f28270a.mo25969c(C5568o.class)) == null || !c5568o.m27128f())) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGSpeedItem", "visibility: not isCurCarSpeedVisiable");
            }
            return 8;
        }
        if (this.f28443l) {
            return this.f28270a.m26194c(RGFSMTable.FsmState.SimpleGuide, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice) ? 0 : 8;
        }
        EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
        if (enumC7268i5.m38120d()) {
            enumC7268i5.m38122e("RGSpeedItem", "visibility: hasIntervalCamera");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: l */
    public boolean mo29269l() {
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onOrientationChangePre(int i10) {
        C5618y c5618y;
        AbstractC1063x<C5618y.b> abstractC1063xM27381d;
        C5618y.b value;
        super.onOrientationChangePre(i10);
        C6358a c6358a = this.f28440i;
        if (c6358a != null) {
            c6358a.m30959a();
        }
        C5978b c5978b = this.f28270a;
        if (c5978b == null || (c5618y = (C5618y) c5978b.mo25969c(C5618y.class)) == null || (abstractC1063xM27381d = c5618y.m27381d()) == null || (value = abstractC1063xM27381d.getValue()) == null) {
            return;
        }
        mo28836a(value);
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        AbstractC1063x<C5618y.b> abstractC1063xM27381d;
        super.onVisibleChange(i10);
        if (i10 == 0) {
            C5618y c5618y = (C5618y) this.f28270a.mo25969c(C5618y.class);
            mo28836a((c5618y == null || (abstractC1063xM27381d = c5618y.m27381d()) == null) ? null : abstractC1063xM27381d.getValue());
        }
    }

    /* JADX INFO: renamed from: x */
    public C6358a mo28837x() {
        return (C6358a) this.f28441j.getValue();
    }

    /* JADX INFO: renamed from: y */
    public final C6358a m29515y() {
        return this.f28440i;
    }

    /* JADX INFO: renamed from: z */
    public C6358a mo28838z() {
        return (C6358a) this.f28442k.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.speed.a$a */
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

    /* JADX INFO: renamed from: b */
    public final void m29514b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38105a("RGSpeedItem", "onDisableAnimation: " + z10);
        }
        boolean z11 = !z10;
        mo28837x().setSupportAnimator(z11);
        mo28838z().setSupportAnimator(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29508a(C6056a c6056a, C5618y.b bVar) {
        c6056a.getClass();
        bVar.getClass();
        c6056a.m29512b(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29510a(C6056a c6056a, Boolean bool) {
        c6056a.getClass();
        bool.getClass();
        c6056a.m29513c(bool.booleanValue());
    }

    /* JADX INFO: renamed from: a */
    private final void m29511a(C6057b.a aVar, ViewGroup viewGroup) {
        AbstractC1063x<C5618y.b> abstractC1063xM27381d;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSpeedItem", "onChangeSpeedStyle: " + aVar);
        }
        C6358a c6358aM29506a = m29506a(aVar);
        if (!C15526s.m79938b(this.f28440i, c6358aM29506a)) {
            this.f28440i = c6358aM29506a;
        }
        m29507a(viewGroup);
        C5618y c5618y = (C5618y) this.f28270a.mo25969c(C5618y.class);
        mo28836a((c5618y == null || (abstractC1063xM27381d = c5618y.m27381d()) == null) ? null : abstractC1063xM27381d.getValue());
    }

    /* JADX INFO: renamed from: a */
    private final void m29507a(ViewGroup viewGroup) {
        if (viewGroup != null) {
            if (this.f28440i == null) {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(this.f28440i);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        C6057b.a aVarM29520d;
        viewGroup.getClass();
        context.getClass();
        int iMo28833A = mo28833A();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(iMo28833A, iMo28833A));
        C6057b c6057b = (C6057b) this.f28270a.mo25969c(C6057b.class);
        if (c6057b == null || (aVarM29520d = c6057b.m29520d()) == null) {
            aVarM29520d = C6057b.a.COMMON;
        }
        m29511a(aVarM29520d, frameLayout);
        return frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29509a(C6056a c6056a, C6057b.a aVar) {
        c6056a.getClass();
        aVar.getClass();
        View view = c6056a.getView();
        c6056a.m29511a(aVar, view instanceof ViewGroup ? (ViewGroup) view : null);
    }

    /* JADX INFO: renamed from: a */
    private final C6358a m29506a(C6057b.a aVar) {
        if (aVar == C6057b.a.I_HIGH_SPEED) {
            return mo28838z();
        }
        return mo28837x();
    }

    /* JADX INFO: renamed from: c */
    private final void m29513c(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSpeedItem", "onChangeIsShow: " + this.f28443l + " -> " + z10);
        }
        if (z10 != this.f28443l) {
            this.f28443l = z10;
            refreshVisible();
        }
    }
}
