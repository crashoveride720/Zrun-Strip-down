package com.baidu.navisdk.pronavi.smallscreen.bucket.item;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6056a;
import com.baidu.navisdk.pronavi.p154ui.speed.base.C6358a;
import com.baidu.navisdk.pronavi.smallscreen.speed.C5936b;
import com.baidu.navisdk.pronavi.smallscreen.speed.C5937c;
import com.baidu.navisdk.pronavi.smallscreen.utils.C5943a;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.bucket.item.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5926c extends C6056a {

    /* JADX INFO: renamed from: m */
    private final InterfaceC20227i f28110m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC20227i f28111n;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.bucket.item.c$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C5937c> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f28112a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5926c f28113b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C5978b c5978b, C5926c c5926c) {
            super(0);
            this.f28112a = c5978b;
            this.f28113b = c5926c;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5937c invoke() {
            C5937c c5937c = new C5937c(this.f28112a, null, 0, 6, null);
            c5937c.setLayoutParams(new FrameLayout.LayoutParams(this.f28113b.mo28834B(), this.f28113b.mo28834B()));
            return c5937c;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.bucket.item.c$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C5936b> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f28114a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5926c f28115b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C5978b c5978b, C5926c c5926c) {
            super(0);
            this.f28114a = c5978b;
            this.f28115b = c5926c;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5936b invoke() {
            C5936b c5936b = new C5936b(this.f28114a, null, 0, 6, null);
            c5936b.setLayoutParams(new FrameLayout.LayoutParams(this.f28115b.mo28834B(), this.f28115b.mo28834B()));
            return c5936b;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5926c(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        c5978b.getClass();
        c6002c.getClass();
        lifecycleOwner.getClass();
        this.f28110m = C20228j.m95603a(new b(c5978b, this));
        this.f28111n = C20228j.m95603a(new c(c5978b, this));
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6056a
    /* JADX INFO: renamed from: A */
    public int mo28833A() {
        return this.f28270a.m26176A().mo26157a(RouteGuideParams.RGKey.AssistInfo.Speed, C4662R.dimen.nsdk_rg_ss_2d_speed_parent_view_size);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6056a
    /* JADX INFO: renamed from: B */
    public int mo28834B() {
        return this.f28270a.m26176A().mo26157a(RouteGuideParams.RGKey.AssistInfo.Speed, C4662R.dimen.nsdk_rg_ss_2d_speed_view_size);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6056a
    /* JADX INFO: renamed from: a */
    public void mo28836a(C5618y.b bVar) {
        boolean zIsVisible = isVisible();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSSSpeedItem", "updateCurCarSpeed: " + zIsVisible + ", " + bVar);
        }
        if (bVar != null) {
            if (!zIsVisible || m29515y() == null) {
                bVar = null;
            }
            if (bVar != null) {
                int iMo26157a = this.f28270a.m26176A().mo26157a(RouteGuideParams.RGKey.AssistInfo.Speed, C4662R.dimen.nsdk_rg_ss_2d_speed_text_size);
                C6358a c6358aM29515y = m29515y();
                if (c6358aM29515y != null) {
                    c6358aM29515y.m30960a(bVar.m27394d(), bVar.m27397g(), iMo26157a, bVar.m27396f());
                }
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6056a, com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        C5943a c5943a = C5943a.f28130a;
        C5978b c5978b = this.f28270a;
        c5978b.getClass();
        return c5943a.m28892a(c5978b, C4662R.dimen.nsdk_rg_ss_2d_speed_margin_left);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6056a, com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        if (!C6784b.m34169g0().m34171A()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSSSpeedItem", "visibility: not hasCalcRouteOk");
            }
            return 8;
        }
        if (!C6929b0.m36405D().m36456y()) {
            return 0;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGSSSpeedItem", "visibility: isYawing");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onRefreshViewStyle(int i10) {
        super.onRefreshViewStyle(i10);
        ViewGroup.LayoutParams layoutParams = mo28837x().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        ViewGroup.LayoutParams layoutParams2 = mo28838z().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.width = mo28834B();
            marginLayoutParams.height = mo28834B();
            mo28837x().setLayoutParams(marginLayoutParams);
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.width = mo28834B();
            marginLayoutParams2.height = mo28834B();
            mo28838z().setLayoutParams(marginLayoutParams2);
        }
        View view = getView();
        ViewGroup.LayoutParams layoutParams3 = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.width = mo28833A();
            marginLayoutParams3.height = mo28833A();
            View view2 = getView();
            if (view2 == null) {
                return;
            }
            view2.setLayoutParams(marginLayoutParams3);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6056a
    /* JADX INFO: renamed from: x */
    public C6358a mo28837x() {
        return (C6358a) this.f28110m.getValue();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6056a
    /* JADX INFO: renamed from: z */
    public C6358a mo28838z() {
        return (C6358a) this.f28111n.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.bucket.item.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public void mo28835a(int i10) {
        super.mo28835a(i10);
    }
}
