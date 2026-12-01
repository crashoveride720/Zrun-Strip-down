package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.ace.C6725c;
import com.baidu.navisdk.p159ui.routeguide.ace.C6726d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6860d;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.data.model.C5458a;
import com.baidu.navisdk.pronavi.data.model.C5480u;
import com.baidu.navisdk.pronavi.data.p138vm.C5486a;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.speed.C6356a;
import com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6010b extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private final String f28302i;

    /* JADX INFO: renamed from: j */
    private ViewGroup f28303j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC20227i f28304k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC20227i f28305l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC20227i f28306m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC1017b0<C5486a.a> f28307n;

    /* JADX INFO: renamed from: o */
    private boolean f28308o;

    /* JADX INFO: renamed from: p */
    private int f28309p;

    /* JADX INFO: renamed from: q */
    private int f28310q;

    /* JADX INFO: renamed from: r */
    private int f28311r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC20227i f28312s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC20227i f28313t;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.b$a */
    public static final class a implements InterfaceC1017b0<C6726d> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C6726d c6726d) {
            EnumC7268i enumC7268i = EnumC7268i.ACE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C6010b.this.m29326C(), "status livedata apply " + c6726d);
            }
            if (c6726d == null) {
                return;
            }
            if (c6726d.m33837a()) {
                C6010b.this.m29324a(false, 0);
                return;
            }
            if (!c6726d.m33839b() && !c6726d.m33841c()) {
                C6010b.this.m29324a(false, 0);
            } else if (c6726d.m33839b()) {
                C6010b.this.m29324a(true, 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.b$b */
    public static final class b implements InterfaceC1017b0<C6725c> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5978b f28316b;

        public b(C5978b c5978b) {
            this.f28316b = c5978b;
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C6725c c6725c) {
            C1014a0<C6726d> c1014a0M26399f;
            C6726d value;
            C1014a0<C6726d> c1014a0M26399f2;
            C6726d value2;
            EnumC7268i enumC7268i = EnumC7268i.ACE;
            Boolean boolValueOf = null;
            if (enumC7268i.m38120d()) {
                String strM29326C = C6010b.this.m29326C();
                StringBuilder sb2 = new StringBuilder("speed livedata apply ");
                sb2.append(c6725c != null ? Integer.valueOf(c6725c.m33835b()) : null);
                sb2.append(" + ");
                sb2.append(c6725c != null ? Integer.valueOf(c6725c.m33834a()) : null);
                enumC7268i.m38122e(strM29326C, sb2.toString());
            }
            if (c6725c == null) {
                return;
            }
            C6010b.this.m29330e(c6725c.m33835b());
            C6010b.this.m29329d(c6725c.m33834a());
            C5458a c5458a = (C5458a) this.f28316b.m25968b(C5458a.class);
            if (c5458a == null || (c1014a0M26399f2 = c5458a.m26399f()) == null || (value2 = c1014a0M26399f2.getValue()) == null || !value2.m33837a()) {
                C5458a c5458a2 = (C5458a) this.f28316b.m25968b(C5458a.class);
                if (c5458a2 != null && (c1014a0M26399f = c5458a2.m26399f()) != null && (value = c1014a0M26399f.getValue()) != null) {
                    boolValueOf = Boolean.valueOf(value.m33841c());
                }
                C6010b.this.m29324a(C15526s.m79938b(boolValueOf, Boolean.TRUE), 2);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.b$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C5486a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f28317a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C5978b c5978b) {
            super(0);
            this.f28317a = c5978b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5486a invoke() {
            return (C5486a) this.f28317a.mo25969c(C5486a.class);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.b$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<ViewGroup.MarginLayoutParams> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final ViewGroup.MarginLayoutParams invoke() {
            return new ViewGroup.MarginLayoutParams(C6010b.this.mo28830y(), C6010b.this.mo28829x());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.b$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C6860d> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f28319a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C5978b c5978b) {
            super(0);
            this.f28319a = c5978b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6860d invoke() {
            return new C6860d(this.f28319a, null, 0, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.b$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C6356a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f28320a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C5978b c5978b) {
            super(0);
            this.f28320a = c5978b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6356a invoke() {
            return new C6356a(this.f28320a, null, 0, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.b$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<ViewGroup.MarginLayoutParams> {
        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final ViewGroup.MarginLayoutParams invoke() {
            int iMo28827B = C6010b.this.mo28827B();
            return new ViewGroup.MarginLayoutParams(iMo28827B, iMo28827B);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6010b(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        C1014a0<C6725c> c1014a0M26398e;
        C1014a0<C6726d> c1014a0M26399f;
        super(c5978b, c6002c, lifecycleOwner);
        c5978b.getClass();
        c6002c.getClass();
        lifecycleOwner.getClass();
        this.f28302i = getClass().getSimpleName();
        this.f28304k = C20228j.m95603a(new f(c5978b));
        this.f28305l = C20228j.m95603a(new e(c5978b));
        this.f28306m = C20228j.m95603a(new c(c5978b));
        this.f28307n = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.f
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6010b.m29321a(this.f28325a, (C5486a.a) obj);
            }
        };
        this.f28308o = true;
        this.f28312s = C20228j.m95603a(new g());
        this.f28313t = C20228j.m95603a(new d());
        C5458a c5458a = (C5458a) c5978b.m25968b(C5458a.class);
        if (c5458a != null && (c1014a0M26399f = c5458a.m26399f()) != null) {
            LifecycleOwner lifecycleOwner2 = this.f28271b;
            lifecycleOwner2.getClass();
            c1014a0M26399f.observe(lifecycleOwner2, new a());
        }
        C5458a c5458a2 = (C5458a) c5978b.m25968b(C5458a.class);
        if (c5458a2 != null && (c1014a0M26398e = c5458a2.m26398e()) != null) {
            LifecycleOwner lifecycleOwner3 = this.f28271b;
            lifecycleOwner3.getClass();
            c1014a0M26398e.observe(lifecycleOwner3, new b(c5978b));
        }
        C5588d c5588d = (C5588d) c5978b.mo25969c(C5588d.class);
        if (c5588d != null) {
            c5588d.m27261e().observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.ace.g
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6010b.m29322a(this.f28326a, (Integer) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: F */
    private final C5486a m29312F() {
        return (C5486a) this.f28306m.getValue();
    }

    /* JADX INFO: renamed from: G */
    private final ViewGroup.LayoutParams m29313G() {
        return (ViewGroup.LayoutParams) this.f28313t.getValue();
    }

    /* JADX INFO: renamed from: H */
    private final int m29314H() {
        C5588d c5588d = (C5588d) this.f28270a.mo25969c(C5588d.class);
        if (c5588d != null) {
            return c5588d.m27260d();
        }
        return 1;
    }

    /* JADX INFO: renamed from: I */
    private final ViewGroup.LayoutParams m29315I() {
        return (ViewGroup.LayoutParams) this.f28312s.getValue();
    }

    /* JADX INFO: renamed from: J */
    private final void m29316J() {
        ViewGroup viewGroup = this.f28303j;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        ViewGroup viewGroup2 = this.f28303j;
        if (viewGroup2 != null) {
            viewGroup2.addView(mo28831z(), m29313G());
        }
    }

    /* JADX INFO: renamed from: K */
    private final void m29317K() {
        ViewGroup viewGroup = this.f28303j;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        ViewGroup viewGroup2 = this.f28303j;
        if (viewGroup2 != null) {
            viewGroup2.addView(mo28826A(), m29315I());
        }
    }

    /* JADX INFO: renamed from: L */
    private final void m29318L() {
        int i10 = this.f28309p;
        if (i10 != 2) {
            if (i10 == 1) {
                m29317K();
            }
        } else {
            m29316J();
            if (this.f28310q == 0 || this.f28311r == 0) {
                return;
            }
            mo28831z().mo28873a(this.f28310q, this.f28311r);
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m29319M() {
        this.f28270a.m20786j().m19141e("RGBucketGroupComponent").m19123a(1018).m19126a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29322a(C6010b c6010b, Integer num) {
        c6010b.getClass();
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(c6010b.f28302i, "switch map mode, map mode = " + num + ", show status = " + c6010b.f28309p);
        }
        if (c6010b.f28309p != 0) {
            c6010b.m29324a(num == null || num.intValue() != 2, c6010b.f28309p);
        }
    }

    /* JADX INFO: renamed from: A */
    public C6356a mo28826A() {
        return (C6356a) this.f28304k.getValue();
    }

    /* JADX INFO: renamed from: B */
    public int mo28827B() {
        return this.f28270a.m26182G() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_speed_view_size) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_2d_speed_view_size);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m29327D() {
        return this.f28308o;
    }

    /* JADX INFO: renamed from: E */
    public void m29328E() {
        C5480u c5480u;
        C5618y c5618y;
        boolean z10;
        String strM27394d;
        AbstractC1063x<C5618y.b> abstractC1063xM27381d;
        if (isVisible()) {
            C5978b c5978b = this.f28270a;
            C5618y.b value = null;
            if (c5978b != null) {
                c5480u = (C5480u) c5978b.m25968b(C5480u.class);
                c5618y = (C5618y) this.f28270a.mo25969c(C5618y.class);
            } else {
                c5480u = null;
                c5618y = null;
            }
            int i10 = 0;
            if ((c5480u != null ? c5480u.m26656d() : null) != null) {
                int iM26368b = c5480u.m26656d().m26368b();
                if (c5480u.m26656d().m26371c() > c5480u.m26656d().m26368b()) {
                    i10 = iM26368b;
                    z10 = true;
                } else {
                    z10 = false;
                    i10 = iM26368b;
                }
            } else {
                z10 = false;
            }
            if (c5618y != null && (abstractC1063xM27381d = c5618y.m27381d()) != null) {
                value = abstractC1063xM27381d.getValue();
            }
            if (value != null) {
                C5618y.b value2 = c5618y.m27381d().getValue();
                value2.getClass();
                strM27394d = value2.m27394d();
            } else {
                strM27394d = HttpClient.ENDFLAG;
            }
            String str = strM27394d;
            int iMo28828a = mo28828a(c5618y);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f28302i, "speed is " + str + ", overSpeed is " + i10 + ", mShowStatus is " + this.f28309p);
            }
            int i11 = this.f28309p;
            if (i11 == 1) {
                C6358a.m30952a(mo28826A(), str, z10, iMo28828a, null, 8, null);
            } else {
                if (i11 != 2) {
                    return;
                }
                mo28831z().m35525a(str, this.f28310q, this.f28311r, i10);
            }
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

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        C5548c c5548c;
        AbstractC1063x<Boolean> abstractC1063xM27093e;
        if (!C6784b.m34169g0().m34171A()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f28302i, "visibility: not hasCalcRouteOk");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f28302i, "visibility: isYawing");
            }
            return 8;
        }
        if (m29314H() == 2) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e(this.f28302i, "visibility: is show 3D speed view");
            }
            return 8;
        }
        if (!this.f28308o) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e(this.f28302i, "visibility: hasIntervalCamera");
            }
            return 8;
        }
        C5978b c5978b = this.f28270a;
        if ((c5978b == null || (c5548c = (C5548c) c5978b.mo25969c(C5548c.class)) == null || (abstractC1063xM27093e = c5548c.m27093e()) == null) ? false : C15526s.m79938b(abstractC1063xM27093e.getValue(), Boolean.TRUE)) {
            EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e(this.f28302i, "visibility: is show multi route tab");
            }
            return 8;
        }
        if (!BNRouteGuider.getInstance().getIsCrossRoadGreenWave()) {
            return this.f28270a.m26194c(RGFSMTable.FsmState.SimpleGuide, RGFSMTable.FsmState.EnlargeRoadmap, RGFSMTable.FsmState.Voice) ? 0 : 8;
        }
        EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
        if (enumC7268i6.m38120d()) {
            enumC7268i6.m38122e(this.f28302i, "visibility: is in CrossRoadGreenWave");
        }
        return 8;
    }

    /* JADX INFO: renamed from: d */
    public final void m29329d(int i10) {
        this.f28311r = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m29330e(int i10) {
        this.f28310q = i10;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        super.onDestroy();
        this.f28309p = 0;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onOrientationChangePre(int i10) {
        super.onOrientationChangePre(i10);
        if (this.f28309p == 1) {
            C6356a c6356aMo28826A = mo28826A();
            if (c6356aMo28826A != null) {
                c6356aMo28826A.m30959a();
            }
            m29328E();
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        super.onVisibleChange(i10);
        if (i10 == 0) {
            m29319M();
            m29328E();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: r */
    public void mo28711r() {
        C5486a c5486aM29312F;
        C4749c<C5486a.a> c4749cM26697e;
        super.mo28711r();
        if (this.f28271b == null || (c5486aM29312F = m29312F()) == null || (c4749cM26697e = c5486aM29312F.m26697e()) == null) {
            return;
        }
        LifecycleOwner lifecycleOwner = this.f28271b;
        lifecycleOwner.getClass();
        c4749cM26697e.observe(lifecycleOwner, this.f28307n);
    }

    /* JADX INFO: renamed from: x */
    public int mo28829x() {
        return this.f28270a.m26182G() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_green_speed_bg_height) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_195dp);
    }

    /* JADX INFO: renamed from: y */
    public int mo28830y() {
        return this.f28270a.m26182G() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_green_speed_bg_width) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_green_speed_width);
    }

    /* JADX INFO: renamed from: z */
    public C6860d mo28831z() {
        return (C6860d) this.f28305l.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final String m29326C() {
        return this.f28302i;
    }

    /* JADX INFO: renamed from: b */
    private final void m29325b(boolean z10) {
        this.f28308o = z10;
        if (z10 && isVisible()) {
            return;
        }
        refreshVisible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29321a(C6010b c6010b, C5486a.a aVar) {
        c6010b.getClass();
        c6010b.m29320a(aVar);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        viewGroup.getClass();
        context.getClass();
        this.f28303j = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        ViewGroup viewGroup2 = this.f28303j;
        if (viewGroup2 != null) {
            viewGroup2.setLayoutParams(layoutParams);
        }
        C5486a c5486aM29312F = m29312F();
        m29320a(c5486aM29312F != null ? c5486aM29312F.m26696d() : null);
        m29318L();
        ViewGroup viewGroup3 = this.f28303j;
        viewGroup3.getClass();
        return viewGroup3;
    }

    /* JADX INFO: renamed from: a */
    public int mo28828a(C5618y c5618y) {
        AbstractC1063x<C5618y.b> abstractC1063xM27381d;
        C5618y.b value;
        return (c5618y == null || (abstractC1063xM27381d = c5618y.m27381d()) == null || (value = abstractC1063xM27381d.getValue()) == null) ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_speed_text_size) : value.m27395e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m29324a(boolean z10, int i10) {
        this.f28309p = i10;
        if (z10) {
            m29318L();
            m29325b(true);
        } else {
            m29325b(false);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m29320a(C5486a.a aVar) {
        if (aVar != null) {
            mo28831z().m35526a(aVar.m26699a(), aVar.m26706c());
        }
    }
}
