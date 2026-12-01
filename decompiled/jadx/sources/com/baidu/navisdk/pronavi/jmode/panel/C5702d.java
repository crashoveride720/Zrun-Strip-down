package com.baidu.navisdk.pronavi.jmode.panel;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.p123i.InterfaceC4345c;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.lifecycle.C4747a;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.module.asr.EnumC4974d;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.C6756c;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.C6759f;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.EnumC6760g;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNMockRelativeLayout;
import com.baidu.navisdk.pronavi.data.model.C5459b;
import com.baidu.navisdk.pronavi.data.model.C5483x;
import com.baidu.navisdk.pronavi.data.p138vm.C5498d;
import com.baidu.navisdk.pronavi.data.p138vm.C5574q;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5682a;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5684c;
import com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5685a;
import com.baidu.navisdk.pronavi.jmode.asr.view.C5690b;
import com.baidu.navisdk.pronavi.jmode.p144ui.RGJVirtualHumanLayout;
import com.baidu.navisdk.pronavi.jmode.panel.p143i.InterfaceC5708a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p057b.C3582i;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5702d implements InterfaceC5700b {

    /* JADX INFO: renamed from: a */
    private final LifecycleOwner f27526a;

    /* JADX INFO: renamed from: b */
    private final Context f27527b;

    /* JADX INFO: renamed from: c */
    private final C5978b f27528c;

    /* JADX INFO: renamed from: d */
    private View f27529d;

    /* JADX INFO: renamed from: e */
    private C5701c f27530e;

    /* JADX INFO: renamed from: f */
    private BNMockRelativeLayout f27531f;

    /* JADX INFO: renamed from: g */
    private InterfaceC5708a f27532g;

    /* JADX INFO: renamed from: h */
    private ViewGroup f27533h;

    /* JADX INFO: renamed from: i */
    private ViewGroup f27534i;

    /* JADX INFO: renamed from: j */
    private RGJVirtualHumanLayout f27535j;

    /* JADX INFO: renamed from: k */
    private ViewGroup f27536k;

    /* JADX INFO: renamed from: l */
    private ViewGroup f27537l;

    /* JADX INFO: renamed from: m */
    private View f27538m;

    /* JADX INFO: renamed from: n */
    private ImageView f27539n;

    /* JADX INFO: renamed from: o */
    private WeakReference<View.OnClickListener> f27540o;

    /* JADX INFO: renamed from: p */
    private EnumC5682a f27541p;

    /* JADX INFO: renamed from: q */
    private boolean f27542q;

    /* JADX INFO: renamed from: r */
    private int f27543r;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.d$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27544a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f27545b;

        static {
            int[] iArr = new int[EnumC5684c.values().length];
            iArr[EnumC5684c.HOLDING.ordinal()] = 1;
            iArr[EnumC5684c.ONLY_ACTION.ordinal()] = 2;
            iArr[EnumC5684c.SHOW_NOTIFICATION.ordinal()] = 3;
            iArr[EnumC5684c.IN_ASR.ordinal()] = 4;
            f27544a = iArr;
            int[] iArr2 = new int[EnumC6760g.values().length];
            iArr2[EnumC6760g.START.ordinal()] = 1;
            iArr2[EnumC6760g.RELISTEN.ordinal()] = 2;
            iArr2[EnumC6760g.MUTIPLY_PLAY_END.ordinal()] = 3;
            iArr2[EnumC6760g.LISTEN.ordinal()] = 4;
            iArr2[EnumC6760g.RECOGNIZE.ordinal()] = 5;
            iArr2[EnumC6760g.CANCEL.ordinal()] = 6;
            iArr2[EnumC6760g.FINISH.ordinal()] = 7;
            iArr2[EnumC6760g.MUTIPLY_PLAY.ordinal()] = 8;
            iArr2[EnumC6760g.REJECT.ordinal()] = 9;
            iArr2[EnumC6760g.CANCEL_ALL.ordinal()] = 10;
            f27545b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.d$c */
    public static final class c implements InterfaceC5685a {
        public c(C5702d c5702d) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.d$d */
    public static final class d implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    static {
        new a(null);
    }

    public C5702d(LifecycleOwner lifecycleOwner, Context context, C5978b c5978b) {
        lifecycleOwner.getClass();
        context.getClass();
        c5978b.getClass();
        this.f27526a = lifecycleOwner;
        this.f27527b = context;
        this.f27528c = c5978b;
        this.f27541p = EnumC5682a.NORMAL;
        this.f27543r = 1;
        View viewM37781a = C7080b.m37781a(context, C4662R.layout.nsdk_layout_virtual_human);
        viewM37781a.getClass();
        this.f27529d = viewM37781a;
        View view = null;
        if (viewM37781a == null) {
            C15526s.m79949m("contentView");
            viewM37781a = null;
        }
        this.f27533h = (ViewGroup) viewM37781a.findViewById(C4662R.id.bnav_rg_virtual_human_ly);
        View view2 = this.f27529d;
        if (view2 == null) {
            C15526s.m79949m("contentView");
            view2 = null;
        }
        this.f27531f = (BNMockRelativeLayout) view2.findViewById(C4662R.id.bnav_rg_notification_panel_j);
        View view3 = this.f27529d;
        if (view3 == null) {
            C15526s.m79949m("contentView");
            view3 = null;
        }
        this.f27534i = (ViewGroup) view3.findViewById(C4662R.id.bnav_rg_notification_container_j);
        View view4 = this.f27529d;
        if (view4 == null) {
            C15526s.m79949m("contentView");
            view4 = null;
        }
        RGJVirtualHumanLayout rGJVirtualHumanLayout = (RGJVirtualHumanLayout) view4.findViewById(C4662R.id.bnav_rg_j_bg);
        this.f27535j = rGJVirtualHumanLayout;
        if (rGJVirtualHumanLayout != null) {
            rGJVirtualHumanLayout.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.jmode.panel.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    C5702d.m27859a(view5);
                }
            });
        }
        View view5 = this.f27529d;
        if (view5 == null) {
            C15526s.m79949m("contentView");
            view5 = null;
        }
        View viewFindViewById = view5.findViewById(C4662R.id.all_build);
        viewFindViewById.getClass();
        this.f27539n = (ImageView) viewFindViewById;
        View view6 = this.f27529d;
        if (view6 == null) {
            C15526s.m79949m("contentView");
            view6 = null;
        }
        View viewFindViewById2 = view6.findViewById(C4662R.id.j_close);
        viewFindViewById2.getClass();
        this.f27538m = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.jmode.panel.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                C5702d.m27864a(this.f27556a, view7);
            }
        });
        View view7 = this.f27529d;
        if (view7 == null) {
            C15526s.m79949m("contentView");
        } else {
            view = view7;
        }
        this.f27537l = (ViewGroup) view.findViewById(C4662R.id.bnav_rg_voice_panel_layout);
        m27887a();
    }

    /* JADX INFO: renamed from: a */
    private final void m27862a(EnumC5684c enumC5684c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGJPaneView", "onUiStateChange: " + enumC5684c);
        }
        int i10 = b.f27544a[enumC5684c.ordinal()];
        if (i10 == 1) {
            RGJVirtualHumanLayout rGJVirtualHumanLayout = this.f27535j;
            if (rGJVirtualHumanLayout != null) {
                rGJVirtualHumanLayout.setVisibility(8);
            }
            ViewGroup viewGroup = this.f27537l;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.f27536k;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            this.f27538m.setVisibility(8);
            this.f27539n.setVisibility(8);
            BNMockRelativeLayout bNMockRelativeLayout = this.f27531f;
            if (bNMockRelativeLayout != null) {
                bNMockRelativeLayout.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.f27533h;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(this.f27541p == EnumC5682a.NORMAL ? 8 : 4);
            }
            InterfaceC5708a interfaceC5708a = this.f27532g;
            if (interfaceC5708a != null) {
                interfaceC5708a.mo27765a();
                return;
            }
            return;
        }
        if (i10 == 2) {
            RGJVirtualHumanLayout rGJVirtualHumanLayout2 = this.f27535j;
            if (rGJVirtualHumanLayout2 != null) {
                rGJVirtualHumanLayout2.setVisibility(8);
            }
            ViewGroup viewGroup4 = this.f27537l;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(8);
            }
            ViewGroup viewGroup5 = this.f27536k;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(8);
            }
            BNMockRelativeLayout bNMockRelativeLayout2 = this.f27531f;
            if (bNMockRelativeLayout2 != null) {
                bNMockRelativeLayout2.setVisibility(8);
            }
            ViewGroup viewGroup6 = this.f27533h;
            if (viewGroup6 != null) {
                viewGroup6.setVisibility(0);
            }
            m27885j();
            return;
        }
        if (i10 == 3) {
            RGJVirtualHumanLayout rGJVirtualHumanLayout3 = this.f27535j;
            if (rGJVirtualHumanLayout3 != null) {
                rGJVirtualHumanLayout3.setVisibility(0);
            }
            ViewGroup viewGroup7 = this.f27537l;
            if (viewGroup7 != null) {
                viewGroup7.setVisibility(8);
            }
            ViewGroup viewGroup8 = this.f27536k;
            if (viewGroup8 != null) {
                viewGroup8.setVisibility(8);
            }
            BNMockRelativeLayout bNMockRelativeLayout3 = this.f27531f;
            if (bNMockRelativeLayout3 != null) {
                bNMockRelativeLayout3.setVisibility(0);
            }
            this.f27538m.setVisibility(0);
            ViewGroup viewGroup9 = this.f27533h;
            if (viewGroup9 != null) {
                viewGroup9.setVisibility(0);
            }
            InterfaceC5708a interfaceC5708a2 = this.f27532g;
            if (interfaceC5708a2 != null) {
                interfaceC5708a2.mo27767a((Bundle) null);
            }
            InterfaceC5708a interfaceC5708a3 = this.f27532g;
            if (interfaceC5708a3 != null) {
                interfaceC5708a3.mo27775d();
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onUiStateChange: ");
            C5701c c5701c = this.f27530e;
            if (c5701c == null) {
                C15526s.m79949m("mVM");
                c5701c = null;
            }
            sb2.append(c5701c.m27854e().getValue());
            enumC7268i.m38122e("RGJPaneView", sb2.toString());
        }
        RGJVirtualHumanLayout rGJVirtualHumanLayout4 = this.f27535j;
        if (rGJVirtualHumanLayout4 != null) {
            rGJVirtualHumanLayout4.setVisibility(0);
        }
        ViewGroup viewGroup10 = this.f27537l;
        if (viewGroup10 != null) {
            viewGroup10.setVisibility(0);
        }
        BNMockRelativeLayout bNMockRelativeLayout4 = this.f27531f;
        if (bNMockRelativeLayout4 != null) {
            C5701c c5701c2 = this.f27530e;
            if (c5701c2 == null) {
                C15526s.m79949m("mVM");
                c5701c2 = null;
            }
            bNMockRelativeLayout4.setVisibility(C15526s.m79938b(c5701c2.m27854e().getValue(), Boolean.TRUE) ? 0 : 8);
        }
        ViewGroup viewGroup11 = this.f27536k;
        if (viewGroup11 != null) {
            viewGroup11.setVisibility(0);
        }
        this.f27538m.setVisibility(0);
        ViewGroup viewGroup12 = this.f27533h;
        if (viewGroup12 != null) {
            viewGroup12.setVisibility(0);
        }
        InterfaceC5708a interfaceC5708a4 = this.f27532g;
        if (interfaceC5708a4 != null) {
            interfaceC5708a4.mo27767a((Bundle) null);
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m27876d(int i10) {
        BNMockRelativeLayout bNMockRelativeLayout = this.f27531f;
        ViewGroup.LayoutParams layoutParams = bNMockRelativeLayout != null ? bNMockRelativeLayout.getLayoutParams() : null;
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) layoutParams;
        ViewGroup viewGroup = this.f27537l;
        ViewGroup.LayoutParams layoutParams2 = viewGroup != null ? viewGroup.getLayoutParams() : null;
        if (layoutParams2 == null) {
            C3582i.m15514a("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        ConstraintLayout.C0718b c0718b2 = (ConstraintLayout.C0718b) layoutParams2;
        if (i10 == 2) {
            boolean z10 = this.f27542q;
            Context context = this.f27527b;
            if (z10) {
                ((ViewGroup.MarginLayoutParams) c0718b).leftMargin = context.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_icar_dimens_120dp);
            } else {
                ((ViewGroup.MarginLayoutParams) c0718b).leftMargin = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_120dp);
            }
            ((ViewGroup.MarginLayoutParams) c0718b).rightMargin = this.f27527b.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_12dp);
            ((ViewGroup.MarginLayoutParams) c0718b2).leftMargin = this.f27527b.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_97dp);
        } else {
            ((ViewGroup.MarginLayoutParams) c0718b).rightMargin = this.f27527b.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_12dp);
            ((ViewGroup.MarginLayoutParams) c0718b).leftMargin = this.f27527b.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_146dp);
            ((ViewGroup.MarginLayoutParams) c0718b2).leftMargin = this.f27527b.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_123dp);
        }
        BNMockRelativeLayout bNMockRelativeLayout2 = this.f27531f;
        if (bNMockRelativeLayout2 != null) {
            bNMockRelativeLayout2.setLayoutParams(c0718b);
        }
        ViewGroup viewGroup2 = this.f27537l;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setLayoutParams(c0718b2);
    }

    /* JADX INFO: renamed from: h */
    private final void m27881h() {
        EnumC7268i.ASR.m38121e("closeBtn clicked");
        C7411b.m39083r().m39087a("3.c.z.5", null, null, "0");
        EnumC4974d.INSTANCE.m22777a("voiceRobotClick.close", new Bundle());
        InterfaceC4345c.b bVarM19252m = C4338e.m19198E().m19252m();
        if (C4338e.m19198E().m19255p()) {
            if (bVarM19252m != null) {
                bVarM19252m.m19277a();
            }
        } else if (bVarM19252m != null) {
            bVarM19252m.m19279b();
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m27883i() {
        this.f27541p = EnumC5682a.NORMAL;
        C5690b c5690b = new C5690b(this.f27528c, this.f27526a);
        this.f27532g = c5690b;
        View viewMo27764a = c5690b.mo27764a(this.f27527b);
        ViewGroup viewGroup = this.f27533h;
        if (viewGroup != null) {
            viewGroup.addView(viewMo27764a);
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m27885j() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f27527b, C4662R.anim.nsdk_virtual_man_show_in);
        animationLoadAnimation.setRepeatCount(1);
        animationLoadAnimation.setAnimationListener(new d());
        ViewGroup viewGroup = this.f27533h;
        if (viewGroup != null) {
            viewGroup.startAnimation(animationLoadAnimation);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m27891b(int i10) {
        int iM37585b;
        int dimensionPixelSize;
        View view = this.f27529d;
        View view2 = null;
        if (view == null) {
            C15526s.m79949m("contentView");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int dimensionPixelSize2 = 0;
        if (i10 == 2) {
            if (this.f27542q) {
                iM37585b = this.f27527b.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
                dimensionPixelSize2 = this.f27527b.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_land_bottom_fixed_btn_margin_bottom);
                dimensionPixelSize = this.f27527b.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_left_panel_margin_left);
            } else {
                iM37585b = C7050b.m37585b(false, false);
                dimensionPixelSize = 0;
            }
            layoutParams.width = C7050b.m37596e() - (iM37585b * 2);
            layoutParams2.leftMargin = C6854a.m35415c().m35416a() + iM37585b + dimensionPixelSize;
            layoutParams2.rightMargin = iM37585b;
            layoutParams2.bottomMargin = dimensionPixelSize2;
        } else {
            layoutParams.width = -1;
            layoutParams2.leftMargin = 0;
            layoutParams2.rightMargin = 0;
            layoutParams2.bottomMargin = 0;
        }
        View view3 = this.f27529d;
        if (view3 == null) {
            C15526s.m79949m("contentView");
        } else {
            view2 = view3;
        }
        view2.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: c */
    public final void m27892c(int i10) {
        RGJVirtualHumanLayout rGJVirtualHumanLayout = this.f27535j;
        if (rGJVirtualHumanLayout == null) {
            return;
        }
        if (i10 == 2 && this.f27542q) {
            C7080b.m37787a(rGJVirtualHumanLayout, C4662R.drawable.bnav_rg_icar_xd_bg);
        } else if (this.f27541p == EnumC5682a.NORMAL) {
            C7080b.m37787a(rGJVirtualHumanLayout, C4662R.drawable.bnav_drawable_jarvis_panel_bg);
        } else {
            C7080b.m37787a(rGJVirtualHumanLayout, C4662R.drawable.nsdk_drawable_virtual_man_bg);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m27895f() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.f27534i;
        if ((viewGroup2 != null ? viewGroup2.getChildCount() : 0) > 0 && (viewGroup = this.f27534i) != null) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                childAt.getClass();
                childAt.setVisibility(8);
            }
        }
        ViewGroup viewGroup3 = this.f27534i;
        if (viewGroup3 != null) {
            viewGroup3.removeAllViews();
        }
        C6823s.m34780f0().m34924j().clear();
        C6823s.m34780f0().m34885c().clear();
    }

    /* JADX INFO: renamed from: g */
    public final void m27896g() {
        ViewGroup viewGroup = this.f27533h;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(4);
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.InterfaceC5700b
    public void onPause() {
        InterfaceC5708a interfaceC5708a = this.f27532g;
        if (interfaceC5708a != null) {
            interfaceC5708a.onPause();
        }
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.InterfaceC5700b
    public void onResume() {
        InterfaceC5708a interfaceC5708a = this.f27532g;
        if (interfaceC5708a != null) {
            interfaceC5708a.onResume();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: e */
    public final ViewGroup m27894e() {
        return this.f27531f;
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.InterfaceC5700b
    /* JADX INFO: renamed from: c */
    public View mo27834c() {
        View view = this.f27529d;
        if (view != null) {
            return view;
        }
        C15526s.m79949m("contentView");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27872b(C5702d c5702d, View view) {
        c5702d.getClass();
        C5701c c5701c = c5702d.f27530e;
        if (c5701c == null) {
            C15526s.m79949m("mVM");
            c5701c = null;
        }
        c5701c.m27857h();
    }

    @Override // com.baidu.navisdk.pronavi.jmode.panel.InterfaceC5700b
    /* JADX INFO: renamed from: b */
    public void mo27833b() {
        InterfaceC5708a interfaceC5708a = this.f27532g;
        if (interfaceC5708a != null) {
            interfaceC5708a.mo27773b();
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m27874b(boolean z10) {
        this.f27539n.setVisibility(z10 ? 0 : 8);
    }

    /* JADX INFO: renamed from: d */
    public final ViewGroup m27893d() {
        return this.f27534i;
    }

    /* JADX INFO: renamed from: a */
    public final void m27890a(boolean z10) {
        this.f27542q = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27864a(C5702d c5702d, View view) {
        C5548c c5548c;
        C5498d c5498d;
        View.OnClickListener onClickListener;
        c5702d.getClass();
        WeakReference<View.OnClickListener> weakReference = c5702d.f27540o;
        if (weakReference != null && (onClickListener = weakReference.get()) != null) {
            onClickListener.onClick(view);
        }
        c5702d.m27895f();
        c5702d.m27881h();
        C5701c c5701c = c5702d.f27530e;
        C5701c c5701c2 = null;
        if (c5701c == null) {
            C15526s.m79949m("mVM");
            c5701c = null;
        }
        if (c5701c.m27855f().getValue() == EnumC5684c.SHOW_NOTIFICATION) {
            C5701c c5701c3 = c5702d.f27530e;
            if (c5701c3 == null) {
                C15526s.m79949m("mVM");
                c5701c3 = null;
            }
            c5701c3.m27851a(false);
        }
        C5701c c5701c4 = c5702d.f27530e;
        if (c5701c4 == null) {
            C15526s.m79949m("mVM");
            c5701c4 = null;
        }
        c5701c4.m27852b(false);
        C5701c c5701c5 = c5702d.f27530e;
        if (c5701c5 == null) {
            C15526s.m79949m("mVM");
        } else {
            c5701c2 = c5701c5;
        }
        C1014a0<Boolean> c1014a0M27853d = c5701c2.m27853d();
        Boolean bool = Boolean.FALSE;
        c1014a0M27853d.setValue(bool);
        C6756c c6756c = (C6756c) c5702d.f27528c.mo25969c(C6756c.class);
        if (c6756c != null) {
            c6756c.m34017a(false);
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null && (c5498d = (C5498d) c5978bM34245v.mo25969c(C5498d.class)) != null) {
            c5498d.m26778a(bool);
        }
        C6828x.m34987a().m35260b1();
        C5978b c5978bM34245v2 = C6784b.m34169g0().m34245v();
        if (c5978bM34245v2 == null || (c5548c = (C5548c) c5978bM34245v2.mo25969c(C5548c.class)) == null) {
            return;
        }
        c5548c.m27088a(false);
    }

    /* JADX INFO: renamed from: a */
    public final void m27887a() {
        C4750d<EnumC4915u> c4750dM27146e;
        C4749c<C5483x.a> c4749cM26676c;
        C4749c<C5699a> c4749cM26675b;
        C4747a<C6759f> c4747aM26402c;
        C5978b c5978b = this.f27528c;
        C5701c c5701c = null;
        C5701c c5701c2 = c5978b != null ? (C5701c) c5978b.mo25969c(C5701c.class) : null;
        c5701c2.getClass();
        this.f27530e = c5701c2;
        if (c5701c2 == null) {
            C15526s.m79949m("mVM");
            c5701c2 = null;
        }
        c5701c2.m27855f().observe(this.f27526a, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.panel.i
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5702d.m27867a(this.f27550a, (EnumC5684c) obj);
            }
        });
        C5701c c5701c3 = this.f27530e;
        if (c5701c3 == null) {
            C15526s.m79949m("mVM");
        } else {
            c5701c = c5701c3;
        }
        c5701c.m27853d().observe(this.f27526a, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.panel.j
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5702d.m27870a(this.f27551a, (Boolean) obj);
            }
        });
        C5459b c5459b = (C5459b) this.f27528c.m25968b(C5459b.class);
        if (c5459b != null && (c4747aM26402c = c5459b.m26402c()) != null) {
            c4747aM26402c.observe(this.f27526a, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.panel.k
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5702d.m27869a(this.f27552a, (C6759f) obj);
                }
            });
        }
        C5483x c5483x = (C5483x) this.f27528c.m25968b(C5483x.class);
        if (c5483x != null && (c4749cM26675b = c5483x.m26675b()) != null) {
            c4749cM26675b.observe(this.f27526a, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.panel.l
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5702d.m27868a(this.f27553a, (C5699a) obj);
                }
            });
        }
        C5483x c5483x2 = (C5483x) this.f27528c.m25968b(C5483x.class);
        if (c5483x2 != null && (c4749cM26676c = c5483x2.m26676c()) != null) {
            c4749cM26676c.observe(this.f27526a, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.panel.m
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5702d.m27866a(this.f27554a, (C5483x.a) obj);
                }
            });
        }
        C5574q c5574q = (C5574q) this.f27528c.mo25969c(C5574q.class);
        if (c5574q == null || (c4750dM27146e = c5574q.m27146e()) == null) {
            return;
        }
        c4750dM27146e.observe(this.f27526a, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.panel.n
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5702d.m27865a(this.f27555a, (EnumC4915u) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27867a(C5702d c5702d, EnumC5684c enumC5684c) {
        c5702d.getClass();
        EnumC7268i enumC7268i = EnumC7268i.JARVIS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("uiState = " + enumC5684c);
        }
        enumC5684c.getClass();
        c5702d.m27862a(enumC5684c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27870a(C5702d c5702d, Boolean bool) {
        c5702d.getClass();
        bool.getClass();
        c5702d.m27874b(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27869a(C5702d c5702d, C6759f c6759f) {
        c5702d.getClass();
        c6759f.getClass();
        c5702d.m27871a(c6759f);
        InterfaceC5708a interfaceC5708a = c5702d.f27532g;
        if (interfaceC5708a != null) {
            interfaceC5708a.mo27770a(c6759f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27868a(C5702d c5702d, C5699a c5699a) {
        c5702d.getClass();
        c5699a.getClass();
        c5702d.m27863a(c5699a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27866a(C5702d c5702d, C5483x.a aVar) {
        c5702d.getClass();
        aVar.getClass();
        c5702d.m27860a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27865a(C5702d c5702d, EnumC4915u enumC4915u) {
        c5702d.getClass();
        C5701c c5701c = c5702d.f27530e;
        if (c5701c == null) {
            C15526s.m79949m("mVM");
            c5701c = null;
        }
        if (c5701c.m27855f().getValue() != EnumC5684c.ONLY_ACTION || enumC4915u == EnumC4915u.BOTTOM) {
            return;
        }
        c5702d.m27896g();
    }

    /* JADX INFO: renamed from: a */
    private final void m27860a(C5483x.a aVar) {
        Object objM20991a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGJPaneView", "onVoicePacketChange: " + aVar);
        }
        ViewGroup viewGroup = this.f27533h;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        m27861a(aVar.m26679c());
        InterfaceC5708a interfaceC5708a = this.f27532g;
        if (interfaceC5708a != null) {
            interfaceC5708a.mo27773b();
        }
        this.f27541p = aVar.m26679c();
        C5701c c5701c = this.f27530e;
        if (c5701c == null) {
            C15526s.m79949m("mVM");
            c5701c = null;
        }
        EnumC5684c value = c5701c.m27855f().getValue();
        if (value != null) {
            m27862a(value);
        }
        EnumC5682a enumC5682a = this.f27541p;
        if (enumC5682a == EnumC5682a.YE_YOU_YOU) {
            Object objM21034c = C4666b.m21034c();
            if (objM21034c != null) {
                InterfaceC5708a interfaceC5708a2 = (InterfaceC5708a) objM21034c;
                this.f27532g = interfaceC5708a2;
                View viewMo27764a = interfaceC5708a2.mo27764a(this.f27527b);
                InterfaceC5708a interfaceC5708a3 = this.f27532g;
                if (interfaceC5708a3 != null) {
                    interfaceC5708a3.mo27766a(this.f27543r);
                }
                ViewGroup viewGroup2 = this.f27533h;
                if (viewGroup2 != null) {
                    viewGroup2.addView(viewMo27764a);
                }
                InterfaceC5708a interfaceC5708a4 = this.f27532g;
                if (interfaceC5708a4 != null) {
                    interfaceC5708a4.mo27768a(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.jmode.panel.q
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C5702d.m27872b(this.f27557a, view);
                        }
                    });
                }
                InterfaceC5708a interfaceC5708a5 = this.f27532g;
                if (interfaceC5708a5 != null) {
                    interfaceC5708a5.mo27769a(new c(this));
                }
            }
        } else if (enumC5682a == EnumC5682a.DIGITAL_HUMAN && (objM20991a = C4666b.m20991a(aVar.m26677a(), aVar.m26678b())) != null) {
            InterfaceC5708a interfaceC5708a6 = (InterfaceC5708a) objM20991a;
            this.f27532g = interfaceC5708a6;
            View viewMo27764a2 = interfaceC5708a6.mo27764a(this.f27527b);
            ViewGroup viewGroup3 = this.f27533h;
            if (viewGroup3 != null) {
                viewGroup3.addView(viewMo27764a2);
            }
        } else {
            m27883i();
        }
        m27892c(this.f27543r);
    }

    /* JADX INFO: renamed from: a */
    private final void m27861a(EnumC5682a enumC5682a) {
        ViewGroup viewGroup = this.f27533h;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        if (layoutParams != null) {
            ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) layoutParams;
            if (enumC5682a == EnumC5682a.NORMAL) {
                ((ViewGroup.MarginLayoutParams) c0718b).height = 0;
                RGJVirtualHumanLayout rGJVirtualHumanLayout = this.f27535j;
                c0718b.f3367i = rGJVirtualHumanLayout != null ? rGJVirtualHumanLayout.getId() : -1;
                RGJVirtualHumanLayout rGJVirtualHumanLayout2 = this.f27535j;
                c0718b.f3373l = rGJVirtualHumanLayout2 != null ? rGJVirtualHumanLayout2.getId() : -1;
            } else {
                ((ViewGroup.MarginLayoutParams) c0718b).height = -2;
                c0718b.f3367i = -1;
                RGJVirtualHumanLayout rGJVirtualHumanLayout3 = this.f27535j;
                c0718b.f3373l = rGJVirtualHumanLayout3 != null ? rGJVirtualHumanLayout3.getId() : -1;
            }
            ViewGroup viewGroup2 = this.f27533h;
            if (viewGroup2 == null) {
                return;
            }
            viewGroup2.setLayoutParams(c0718b);
            return;
        }
        C3582i.m15514a("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    /* JADX INFO: renamed from: a */
    private final void m27863a(C5699a c5699a) {
        C5699a.a aVarM27831b = c5699a.m27831b();
        C5699a.a aVar = C5699a.a.DO;
        InterfaceC5708a interfaceC5708a = this.f27532g;
        if (aVarM27831b == aVar) {
            if (interfaceC5708a != null) {
                interfaceC5708a.mo27772a(c5699a.m27828a());
            }
        } else if (interfaceC5708a != null) {
            interfaceC5708a.mo27774c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27859a(View view) {
    }

    /* JADX INFO: renamed from: a */
    private final void m27871a(C6759f c6759f) {
        if (C4820j.m21709d()) {
            return;
        }
        C5701c c5701c = null;
        switch (b.f27545b[c6759f.m34055d().ordinal()]) {
            case 1:
                String str = C6741d.m33915k().m33925b() ? "1301" : "1310";
                C5701c c5701c2 = this.f27530e;
                if (c5701c2 == null) {
                    C15526s.m79949m("mVM");
                } else {
                    c5701c = c5701c2;
                }
                c5701c.m27850a(str);
                break;
            case 2:
                C5701c c5701c3 = this.f27530e;
                if (c5701c3 == null) {
                    C15526s.m79949m("mVM");
                } else {
                    c5701c = c5701c3;
                }
                c5701c.m27850a("1310");
                break;
            case 3:
                C5701c c5701c4 = this.f27530e;
                if (c5701c4 == null) {
                    C15526s.m79949m("mVM");
                } else {
                    c5701c = c5701c4;
                }
                c5701c.m27850a("1310");
                break;
            case 4:
                C5701c c5701c5 = this.f27530e;
                if (c5701c5 == null) {
                    C15526s.m79949m("mVM");
                } else {
                    c5701c = c5701c5;
                }
                c5701c.m27850a("1310");
                break;
            case 6:
            case 7:
                C5701c c5701c6 = this.f27530e;
                if (c5701c6 == null) {
                    C15526s.m79949m("mVM");
                } else {
                    c5701c = c5701c6;
                }
                c5701c.m27858i();
                break;
            case 8:
                String strM34054c = c6759f.m34054c();
                if (strM34054c != null && !C19614g0.m93923o0(strM34054c)) {
                    C5701c c5701c7 = this.f27530e;
                    if (c5701c7 == null) {
                        C15526s.m79949m("mVM");
                    } else {
                        c5701c = c5701c7;
                    }
                    c5701c.m27850a("1301");
                    break;
                }
                break;
            case 9:
                C5701c c5701c8 = this.f27530e;
                if (c5701c8 == null) {
                    C15526s.m79949m("mVM");
                } else {
                    c5701c = c5701c8;
                }
                c5701c.m27850a("1312");
                break;
            case 10:
                C5701c c5701c9 = this.f27530e;
                if (c5701c9 == null) {
                    C15526s.m79949m("mVM");
                } else {
                    c5701c = c5701c9;
                }
                c5701c.m27858i();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27888a(int i10) {
        this.f27543r = i10;
        m27876d(i10);
        m27891b(i10);
        m27892c(i10);
        InterfaceC5708a interfaceC5708a = this.f27532g;
        if (interfaceC5708a != null) {
            interfaceC5708a.mo27766a(i10);
        }
        C6756c c6756c = (C6756c) this.f27528c.mo25969c(C6756c.class);
        if (c6756c != null) {
            c6756c.m34015a(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27889a(View.OnClickListener onClickListener) {
        if (onClickListener == null) {
            this.f27540o = null;
        } else {
            this.f27540o = new WeakReference<>(onClickListener);
        }
    }
}
