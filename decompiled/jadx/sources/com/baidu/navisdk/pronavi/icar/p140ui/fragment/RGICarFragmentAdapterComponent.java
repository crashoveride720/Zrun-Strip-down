package com.baidu.navisdk.pronavi.icar.p140ui.fragment;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.pronavi.util.C6379b;
import com.baidu.navisdk.uiframe.UiModule;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGICarFragmentAdapterComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: u */
    public static final C5653a f27328u = new C5653a(null);

    /* JADX INFO: renamed from: s */
    private View f27329s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC20227i f27330t;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fragment.RGICarFragmentAdapterComponent$b */
    public static final class C5654b extends AbstractC15528u implements InterfaceC16556a<View.OnClickListener> {
        public C5654b() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m27548a(RGICarFragmentAdapterComponent rGICarFragmentAdapterComponent, View view) {
            Activity activityM20961b;
            rGICarFragmentAdapterComponent.getClass();
            ViewGroup viewGroup = ((UiModule) rGICarFragmentAdapterComponent).f34645j;
            if ((viewGroup != null ? viewGroup.getChildCount() : 0) <= 0 || (activityM20961b = C4665a.m20958c().m20961b()) == null) {
                return;
            }
            activityM20961b.onBackPressed();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final View.OnClickListener invoke() {
            final RGICarFragmentAdapterComponent rGICarFragmentAdapterComponent = RGICarFragmentAdapterComponent.this;
            return new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.icar.ui.fragment.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RGICarFragmentAdapterComponent.C5654b.m27548a(rGICarFragmentAdapterComponent, view);
                }
            };
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGICarFragmentAdapterComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f27330t = C20228j.m95603a(new C5654b());
    }

    /* JADX INFO: renamed from: K */
    private final View.OnClickListener m27535K() {
        return (View.OnClickListener) this.f27330t.getValue();
    }

    /* JADX INFO: renamed from: L */
    private final void m27536L() {
        View view = this.f27329s;
        if (view != null) {
            view.setBackgroundResource(0);
            view.setOnClickListener(null);
            view.setClickable(false);
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m27537M() {
        View view = this.f27329s;
        if (view != null) {
            view.setBackgroundResource(C4662R.color.bnav_mask_layer_bg);
            view.setOnClickListener(m27535K());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27539a(RGICarFragmentAdapterComponent rGICarFragmentAdapterComponent, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        rGICarFragmentAdapterComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = rGICarFragmentAdapterComponent.f22318g;
            StringBuilder sb2 = new StringBuilder("addOnLayoutChangeListener childCount: ");
            ViewGroup viewGroup = rGICarFragmentAdapterComponent.f34645j;
            sb2.append(viewGroup != null ? Integer.valueOf(viewGroup.getChildCount()) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        ViewGroup viewGroup2 = rGICarFragmentAdapterComponent.f34645j;
        if ((viewGroup2 != null ? viewGroup2.getChildCount() : 0) > 0) {
            rGICarFragmentAdapterComponent.m27537M();
        } else {
            rGICarFragmentAdapterComponent.m27536L();
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m27540f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "changeFragmentLayout: " + i10);
        }
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (i10 == 2) {
                C5653a c5653a = f27328u;
                marginLayoutParams.leftMargin = c5653a.m27545b();
                marginLayoutParams.width = JarUtils.getResources().getDimensionPixelOffset(C6379b.f29442a.m31116b());
                marginLayoutParams.topMargin = c5653a.m27546c();
            } else {
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.width = -1;
                marginLayoutParams.height = -1;
            }
            viewGroup.requestLayout();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            viewGroup.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.baidu.navisdk.pronavi.icar.ui.fragment.a
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                    RGICarFragmentAdapterComponent.m27539a(this.f27332a, view, i10, i11, i12, i13, i14, i15, i16, i17);
                }
            });
        }
        m27540f(this.f28203q);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m27536L();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGICarFragmentAdapterComponent";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fragment.RGICarFragmentAdapterComponent$a */
    public static final class C5653a {
        public /* synthetic */ C5653a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Bundle m27544a(Bundle bundle) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            C6378a c6378a = C6378a.f29433a;
            bundle.putBoolean("is_icar", c6378a.m31110k());
            if (c6378a.m31110k()) {
                bundle.putInt("icar_fragment_land_width", JarUtils.getResources().getDimensionPixelOffset(C6379b.f29442a.m31116b()));
                C5653a c5653a = RGICarFragmentAdapterComponent.f27328u;
                bundle.putInt("icar_fragment_land_margin_left", c5653a.m27545b());
                bundle.putInt("icar_fragment_land_margin_top", c5653a.m27546c());
                bundle.putInt("icar_fragment_land_height", c5653a.m27543a());
            }
            return bundle;
        }

        /* JADX INFO: renamed from: b */
        public final int m27545b() {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_left_panel_margin_left) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left) + C6854a.m35415c().m35416a();
        }

        /* JADX INFO: renamed from: c */
        public final int m27546c() {
            return C6378a.m31082a(C6378a.f29433a, null, 1, null);
        }

        /* JADX INFO: renamed from: d */
        public final Bundle m27547d() {
            return m27542a(this, null, 1, null);
        }

        private C5653a() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Bundle m27542a(C5653a c5653a, Bundle bundle, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bundle = null;
            }
            return c5653a.m27544a(bundle);
        }

        /* JADX INFO: renamed from: a */
        public final int m27543a() {
            return C6378a.f29433a.m31101e() - m27546c();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        this.f27329s = view != null ? view.findViewById(C4662R.id.bnav_fragment_container_mask_layer) : null;
        if (view != null) {
            return (ViewGroup) view.findViewById(C4662R.id.bnav_fragment_container);
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        m27540f(this.f28203q);
    }
}
