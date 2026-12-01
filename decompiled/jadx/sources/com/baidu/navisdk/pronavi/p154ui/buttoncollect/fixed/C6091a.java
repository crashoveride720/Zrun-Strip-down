package com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.navisdk.p159ui.widget.expandlayout.IExpandConstraintLayout;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.widget.RGFullViewBtn;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.pronavi.widget.RGSwitcherBtm;
import com.baidu.navisdk.util.common.C7264g;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p739xn.C20232n;
import p765yn.C20771a0;
import p765yn.C20803r;
import p765yn.C20810y;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6091a extends BNExpandConstraintLayout.Adapter {

    /* JADX INFO: renamed from: a */
    private final C5978b f28523a;

    /* JADX INFO: renamed from: b */
    private ArrayList<C6083a> f28524b;

    /* JADX INFO: renamed from: c */
    private ArrayList<C6083a> f28525c;

    static {
        new a(null);
    }

    public C6091a(C5978b c5978b) {
        c5978b.getClass();
        this.f28523a = c5978b;
        this.f28524b = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    private final RGImageTextBtn m29681a(Context context, C6083a c6083a, int i10) {
        RGImageTextBtn rGImageTextBtnM31175a;
        if (c6083a == null) {
            return null;
        }
        C20232n<Integer, Integer> c20232nM29682a = m29682a(i10, this.f28523a.m26182G());
        int iIntValue = c20232nM29682a.m95606a().intValue();
        int iIntValue2 = c20232nM29682a.m95607b().intValue();
        if (c6083a.m29602f() != 0) {
            Drawable drawableM29680a = m29680a(c6083a);
            RGImageTextBtn.C6391a c6391a = RGImageTextBtn.f29492c;
            drawableM29680a.getClass();
            rGImageTextBtnM31175a = c6391a.m31176a(context, drawableM29680a, c6083a.m29606j(), i10, C4662R.drawable.transparent, iIntValue, iIntValue2, c6083a.m29607k());
        } else {
            rGImageTextBtnM31175a = RGImageTextBtn.f29492c.m31175a(context, c6083a.m29600e(), c6083a.m29606j(), i10, C4662R.drawable.transparent, iIntValue, iIntValue2, c6083a.m29607k());
        }
        rGImageTextBtnM31175a.setTag(c6083a.m29605i());
        return rGImageTextBtnM31175a;
    }

    /* JADX INFO: renamed from: b */
    private final C20232n<Integer, Integer> m29687b(int i10, boolean z10) {
        if (i10 == 2) {
            return new C20232n<>(Integer.valueOf(z10 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_land_dynamic_btn_width) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_one_btn_land_width)), -1);
        }
        return new C20232n<>(-1, Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_one_btn_port_height)));
    }

    /* JADX INFO: renamed from: c */
    private final C20232n<Integer, Integer> m29689c(int i10) {
        if (i10 != 2) {
            int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_port_icon_size);
            return new C20232n<>(Integer.valueOf(dimensionPixelSize), Integer.valueOf(dimensionPixelSize));
        }
        if (this.f28523a.m26182G()) {
            int dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_bottom_fixed_btn_size);
            return new C20232n<>(Integer.valueOf(dimensionPixelSize2), Integer.valueOf(dimensionPixelSize2));
        }
        int dimensionPixelSize3 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_land_icon_size);
        return new C20232n<>(Integer.valueOf(dimensionPixelSize3), Integer.valueOf(dimensionPixelSize3));
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public long getAnimationDuration() {
        return 300L;
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public int getDynamicItemSize() {
        ArrayList<C6083a> arrayList = this.f28525c;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public int getMoreItemPadding(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnAdapter", "getMoreItemPadding: " + i10);
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_3dp);
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public ArrayList<View> onCreateBottomFixedView(Context context, ViewGroup viewGroup, View view, boolean z10, int i10) {
        C6091a c6091a;
        int i11;
        RGImageTextBtn rGImageTextBtnM31175a;
        C6091a c6091a2 = this;
        context.getClass();
        viewGroup.getClass();
        ArrayList<View> arrayList = new ArrayList<>();
        int size = c6091a2.f28524b.size();
        int i12 = 0;
        int i13 = 0;
        for (Object obj : c6091a2.f28524b) {
            int i14 = i13 + 1;
            if (i13 < 0) {
                C20803r.m97734u();
            }
            C6083a c6083a = (C6083a) obj;
            View viewM29690a = c6091a2.m29690a(context, viewGroup, null, z10, i10);
            if (i13 == 0) {
                int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_divider_circle_radius);
                if (i10 == 1) {
                    viewM29690a.getLayoutParams().height = dimensionPixelSize;
                    ViewGroup.LayoutParams layoutParams = viewM29690a.getLayoutParams();
                    if (layoutParams == null) {
                        C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return null;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i12;
                    ViewGroup.LayoutParams layoutParams2 = viewM29690a.getLayoutParams();
                    if (layoutParams2 == null) {
                        C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return null;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = i12;
                    ViewGroup.LayoutParams layoutParams3 = viewM29690a.getLayoutParams();
                    if (layoutParams3 == null) {
                        C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return null;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = 0 - dimensionPixelSize;
                    C7080b.m37787a(viewM29690a, C4662R.drawable.bnav_divider_circle_bg);
                } else {
                    viewM29690a.getLayoutParams().width = dimensionPixelSize;
                    ViewGroup.LayoutParams layoutParams4 = viewM29690a.getLayoutParams();
                    if (layoutParams4 == null) {
                        C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return null;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = i12;
                    ViewGroup.LayoutParams layoutParams5 = viewM29690a.getLayoutParams();
                    if (layoutParams5 == null) {
                        C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return null;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = i12;
                    ViewGroup.LayoutParams layoutParams6 = viewM29690a.getLayoutParams();
                    if (layoutParams6 == null) {
                        C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return null;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = 0 - dimensionPixelSize;
                    C7080b.m37787a(viewM29690a, C4662R.drawable.bnav_divider_circle_bg_land);
                }
            }
            arrayList.add(viewM29690a);
            C20232n<Integer, Integer> c20232nM29687b = c6091a2.m29687b(i10, c6091a2.f28523a.m26182G());
            int iIntValue = c20232nM29687b.m95606a().intValue();
            int iIntValue2 = c20232nM29687b.m95607b().intValue();
            if (C15526s.m79938b(c6083a.m29605i(), "full")) {
                RGFullViewBtn.C6386a c6386a = RGFullViewBtn.f29472s;
                int iM29600e = c6083a.m29600e();
                String strM29606j = c6083a.m29606j();
                int i15 = C4662R.drawable.transparent;
                C5978b c5978b = c6091a2.f28523a;
                c6091a = c6091a2;
                rGImageTextBtnM31175a = c6386a.m31167a(context, iM29600e, strM29606j, i10, i15, iIntValue, iIntValue2, c5978b, c5978b.m29092N(), c6083a.m29607k());
                i11 = i10;
            } else {
                c6091a = c6091a2;
                if (C15526s.m79938b(c6083a.m29605i(), "switch")) {
                    i11 = i10;
                    rGImageTextBtnM31175a = RGSwitcherBtm.f29498p.m31200a(context, c6083a.m29600e(), c6083a.m29591b(), i11, C4662R.drawable.transparent, iIntValue, iIntValue2, c6083a.m29607k());
                } else {
                    i11 = i10;
                    rGImageTextBtnM31175a = RGImageTextBtn.f29492c.m31175a(context, c6083a.m29600e(), c6083a.m29606j(), i11, C4662R.drawable.transparent, iIntValue, iIntValue2, c6083a.m29607k());
                }
            }
            RGImageTextBtn rGImageTextBtn = rGImageTextBtnM31175a;
            C20232n<Integer, Integer> c20232nM29689c = c6091a.m29689c(i11);
            RGImageTextBtn.m31168a(rGImageTextBtn, c20232nM29689c.m95606a().intValue(), c20232nM29689c.m95607b().intValue(), 0, 4, null);
            rGImageTextBtn.setTag(c6083a.m29605i());
            c6091a.m29684a(i11, rGImageTextBtn, size);
            arrayList.add(rGImageTextBtn);
            c6091a2 = c6091a;
            i13 = i14;
            i12 = 0;
        }
        if (i10 == 2) {
            C20810y.m97753N(arrayList);
        }
        return arrayList;
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public View onCreateDynamicHeadView(Context context, ViewGroup viewGroup, View view, boolean z10, int i10, boolean z11) {
        context.getClass();
        viewGroup.getClass();
        if (view != null) {
            return view;
        }
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        C7080b.m37789a(imageView, m29688c(i10, z11));
        imageView.setLayoutParams(i10 == 1 ? new ViewGroup.MarginLayoutParams(-1, m29679a(i10)) : new ViewGroup.MarginLayoutParams(m29679a(i10), -1));
        imageView.setTag("head");
        return imageView;
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public View onCreateDynamicItemDivider(Context context, ViewGroup viewGroup, View view, boolean z10, int i10) {
        context.getClass();
        viewGroup.getClass();
        if (view == null) {
            view = new View(context);
        }
        if (i10 == 1) {
            C7080b.m37787a(view, C4662R.drawable.bnav_interval_divider);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, 1);
            int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_collect_view_divider_margin);
            marginLayoutParams.leftMargin = dimensionPixelSize;
            marginLayoutParams.rightMargin = dimensionPixelSize;
            view.setLayoutParams(marginLayoutParams);
            return view;
        }
        C7080b.m37787a(view, C4662R.drawable.bnav_interval_divider_land);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(1, -1);
        int dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_collect_view_divider_margin);
        marginLayoutParams2.topMargin = dimensionPixelSize2;
        marginLayoutParams2.bottomMargin = dimensionPixelSize2;
        view.setLayoutParams(marginLayoutParams2);
        return view;
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public View onCreateDynamicView(Context context, ViewGroup viewGroup, int i10, View view, boolean z10, int i11, int i12) {
        context.getClass();
        viewGroup.getClass();
        if (view == null) {
            return m29681a(context, m29686b(i10), i11);
        }
        m29685a(m29686b(i10), view);
        return view;
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public void onOrientationDynamicHeadView(Context context, ViewGroup viewGroup, View view, int i10) {
        ViewGroup.LayoutParams layoutParams;
        context.getClass();
        viewGroup.getClass();
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = m29679a(i10);
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public void onOrientationDynamicView(Context context, ViewGroup viewGroup, View view, int i10, int i11) {
        context.getClass();
        viewGroup.getClass();
        m29683a(i10, view);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.fixed.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final C6083a m29686b(int i10) {
        ArrayList<C6083a> arrayList = this.f28525c;
        if (arrayList != null) {
            return (C6083a) C20771a0.m97535a0(arrayList, i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m29693b(ArrayList<C6083a> arrayList) {
        arrayList.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnAdapter", "handleDynamicBtnList: " + arrayList);
        }
        this.f28525c = arrayList;
        IExpandConstraintLayout.DefaultImpls.onUpdateAllDynamicItem$default(this, false, 1, null);
    }

    /* JADX INFO: renamed from: c */
    private final int m29688c(int i10, boolean z10) {
        if (i10 == 2) {
            if (z10) {
                return C4662R.drawable.bnav_rg_2_whippletree_close_land;
            }
            return C4662R.drawable.bnav_rg_2_whippletree_land;
        }
        if (z10) {
            return C4662R.drawable.bnav_rg_2_whippletree_close;
        }
        return C4662R.drawable.bnav_rg_2_whippletree;
    }

    /* JADX INFO: renamed from: a */
    public final void m29692a(C20232n<C6083a, Integer> c20232n) {
        c20232n.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnAdapter", "updateDynamicBtn: " + c20232n);
        }
        C6083a c6083aM95608c = c20232n.m95608c();
        onUpdateDynamicItem(c6083aM95608c != null ? c6083aM95608c.m29605i() : null, c20232n.m95609d().intValue());
    }

    /* JADX INFO: renamed from: a */
    public final View m29690a(Context context, ViewGroup viewGroup, View view, boolean z10, int i10) {
        context.getClass();
        viewGroup.getClass();
        if (view == null) {
            view = new View(context);
        }
        if (i10 == 1) {
            C7080b.m37787a(view, C4662R.drawable.bnav_interval_divider_notday);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, 1);
            int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_collect_view_divider_margin);
            marginLayoutParams.leftMargin = dimensionPixelSize;
            marginLayoutParams.rightMargin = dimensionPixelSize;
            view.setLayoutParams(marginLayoutParams);
            return view;
        }
        C7080b.m37787a(view, C4662R.drawable.bnav_interval_divider_land_notday);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(1, -1);
        int dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_collect_view_divider_margin);
        marginLayoutParams2.topMargin = dimensionPixelSize2;
        marginLayoutParams2.bottomMargin = dimensionPixelSize2;
        view.setLayoutParams(marginLayoutParams2);
        return view;
    }

    /* JADX INFO: renamed from: a */
    private final void m29683a(int i10, View view) {
        if (view != null) {
            if (view instanceof RGImageTextBtn) {
                C20232n<Integer, Integer> c20232nM29682a = m29682a(i10, this.f28523a.m26182G());
                ((RGImageTextBtn) view).m31171a(i10, c20232nM29682a.m95606a().intValue(), c20232nM29682a.m95607b().intValue());
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                C20232n<Integer, Integer> c20232nM29682a2 = m29682a(i10, this.f28523a.m26182G());
                int iIntValue = c20232nM29682a2.m95606a().intValue();
                int iIntValue2 = c20232nM29682a2.m95607b().intValue();
                layoutParams.width = iIntValue;
                layoutParams.height = iIntValue2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29691a(ArrayList<C6083a> arrayList) {
        arrayList.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFixedBtnAdapter", "handleBottomFixedBtn: " + arrayList);
        }
        this.f28524b = arrayList;
        onUpdateBottomFixedView();
    }

    /* JADX INFO: renamed from: a */
    private final void m29685a(C6083a c6083a, View view) {
        RGImageTextBtn rGImageTextBtn = view instanceof RGImageTextBtn ? (RGImageTextBtn) view : null;
        if (rGImageTextBtn != null) {
            RGImageTextBtn rGImageTextBtn2 = c6083a != null ? rGImageTextBtn : null;
            if (rGImageTextBtn2 != null) {
                c6083a.getClass();
                if (c6083a.m29602f() != 0) {
                    rGImageTextBtn2.setIconDrawable(m29680a(c6083a));
                } else {
                    rGImageTextBtn2.setIcon(c6083a.m29600e());
                }
                rGImageTextBtn2.setTextContent(c6083a.m29606j());
                rGImageTextBtn2.setTextColor(c6083a.m29607k());
                rGImageTextBtn2.setTag(c6083a.m29605i());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final Drawable m29680a(C6083a c6083a) {
        if (c6083a == null) {
            return null;
        }
        Drawable drawable = JarUtils.getResources().getDrawable(c6083a.m29600e());
        return c6083a.m29602f() != 0 ? C7264g.m38081a(drawable, C7080b.m37796b(c6083a.m29602f())) : drawable;
    }

    /* JADX INFO: renamed from: a */
    private final int m29679a(int i10) {
        if (i10 == 2) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_24dp);
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_32dp);
    }

    /* JADX INFO: renamed from: a */
    private final C20232n<Integer, Integer> m29682a(int i10, boolean z10) {
        int dimensionPixelSize;
        if (i10 == 2) {
            if (z10) {
                dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_land_dynamic_btn_width);
            } else {
                dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_one_btn_land_width);
            }
            return new C20232n<>(Integer.valueOf(dimensionPixelSize), -1);
        }
        return new C20232n<>(-1, Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_collect_btn_port_height)));
    }

    /* JADX INFO: renamed from: a */
    private final void m29684a(int i10, View view, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (i11 > 1) {
                int moreItemPadding = getMoreItemPadding(i10);
                if (i10 == 2) {
                    marginLayoutParams.leftMargin = moreItemPadding;
                    marginLayoutParams.rightMargin = moreItemPadding;
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.bottomMargin = 0;
                    return;
                }
                marginLayoutParams.topMargin = moreItemPadding;
                marginLayoutParams.bottomMargin = moreItemPadding;
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                return;
            }
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
        }
    }
}
