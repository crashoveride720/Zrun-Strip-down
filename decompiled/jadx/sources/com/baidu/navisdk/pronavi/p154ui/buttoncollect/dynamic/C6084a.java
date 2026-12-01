package com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.navisdk.p159ui.widget.expandlayout.IExpandConstraintLayout;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.widget.C6398b;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.util.common.C7264g;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p739xn.C20232n;
import p765yn.C20771a0;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.dynamic.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6084a extends BNExpandConstraintLayout.Adapter {

    /* JADX INFO: renamed from: d */
    public static final a f28503d = new a(null);

    /* JADX INFO: renamed from: a */
    private final C5978b f28504a;

    /* JADX INFO: renamed from: b */
    private ArrayList<C6083a> f28505b;

    /* JADX INFO: renamed from: c */
    private C6398b f28506c;

    public C6084a(C5978b c5978b) {
        c5978b.getClass();
        this.f28504a = c5978b;
    }

    /* JADX INFO: renamed from: a */
    private final RGImageTextBtn m29610a(Context context, C6083a c6083a, int i10) {
        RGImageTextBtn rGImageTextBtnM31177a;
        if (c6083a == null) {
            return null;
        }
        C20232n<Integer, Integer> c20232nM29620a = f28503d.m29620a(i10, this.f28504a.m26182G());
        int iIntValue = c20232nM29620a.m95606a().intValue();
        int iIntValue2 = c20232nM29620a.m95607b().intValue();
        if (c6083a.m29602f() != 0) {
            Drawable drawableM29608a = m29608a(c6083a);
            RGImageTextBtn.C6391a c6391a = RGImageTextBtn.f29492c;
            drawableM29608a.getClass();
            rGImageTextBtnM31177a = c6391a.m31176a(context, drawableM29608a, c6083a.m29606j(), i10, c6083a.m29586a(), iIntValue, iIntValue2, c6083a.m29607k());
        } else {
            rGImageTextBtnM31177a = !TextUtils.isEmpty(c6083a.m29603g()) ? RGImageTextBtn.f29492c.m31177a(context, c6083a.m29603g(), c6083a.m29595c(), c6083a.m29606j(), i10, C4662R.drawable.transparent, iIntValue, iIntValue2, c6083a.m29607k()) : RGImageTextBtn.f29492c.m31175a(context, c6083a.m29600e(), c6083a.m29606j(), i10, C4662R.drawable.transparent, iIntValue, iIntValue2, c6083a.m29607k());
        }
        rGImageTextBtnM31177a.setTag(c6083a.m29605i());
        return rGImageTextBtnM31177a;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m29613b(int i10) {
        ArrayList<C6083a> arrayList = this.f28505b;
        if (arrayList == null) {
            return false;
        }
        C6083a c6083a = (C6083a) C20771a0.m97535a0(arrayList, i10);
        return C15526s.m79938b(c6083a != null ? c6083a.m29605i() : null, "scenicBroadcast");
    }

    /* JADX INFO: renamed from: c */
    public final void m29617c() {
        C6398b c6398b = this.f28506c;
        if (c6398b != null) {
            c6398b.m31226a();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m29618d() {
        C6398b c6398b = this.f28506c;
        if (c6398b != null) {
            c6398b.m31230d();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m29619e() {
        C6398b c6398b = this.f28506c;
        if (c6398b != null) {
            c6398b.m31231e();
        }
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public int getDynamicItemSize() {
        ArrayList<C6083a> arrayList = this.f28505b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public int getItemViewType(int i10) {
        return m29613b(i10) ? 1 : 0;
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public int getMoreItemPadding(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnAdapter", "getMoreItemPadding: " + i10);
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_3dp);
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public ArrayList<View> onCreateBottomFixedView(Context context, ViewGroup viewGroup, View view, boolean z10, int i10) {
        context.getClass();
        viewGroup.getClass();
        return new ArrayList<>(0);
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public View onCreateDynamicHeadView(Context context, ViewGroup viewGroup, View view, boolean z10, int i10, boolean z11) {
        context.getClass();
        viewGroup.getClass();
        return null;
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
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onCreateDynamicView: ");
            sb2.append(i12);
            sb2.append(", ");
            ArrayList<C6083a> arrayList = this.f28505b;
            sb2.append(arrayList != null ? arrayList.get(i10) : null);
            enumC7268i.m38122e("RGDynamicBtnAdapter", sb2.toString());
        }
        if (i12 != 1) {
            if (view == null) {
                return m29610a(context, m29609a(i10), i11);
            }
            m29612a(m29609a(i10), view);
            return view;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnAdapter", "onCreateDynamicView: isScenicBroadcastBtn," + i10);
        }
        if (this.f28506c == null) {
            this.f28506c = new C6398b(this.f28504a, C4662R.drawable.transparent, true, this.f28505b);
        }
        C6083a c6083aM29609a = m29609a(i10);
        C6398b c6398b = this.f28506c;
        c6398b.getClass();
        View viewM31225a = c6398b.m31225a(viewGroup, i11, context);
        viewM31225a.setTag(c6083aM29609a != null ? c6083aM29609a.m29605i() : null);
        return viewM31225a;
    }

    @Override // com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout.Adapter
    public void onOrientationDynamicView(Context context, ViewGroup viewGroup, View view, int i10, int i11) {
        context.getClass();
        viewGroup.getClass();
        if (i11 != 1) {
            m29611a(i10, view);
            return;
        }
        C6398b c6398b = this.f28506c;
        if (c6398b != null) {
            c6398b.m31227a(i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.dynamic.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C20232n<Integer, Integer> m29620a(int i10, boolean z10) {
            if (i10 == 2) {
                return new C20232n<>(Integer.valueOf(z10 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_land_dynamic_btn_width) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_dynamic_one_btn_land_width)), -1);
            }
            return new C20232n<>(-1, Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_dynamic_one_btn_port_height)));
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29616b() {
        C6398b c6398b = this.f28506c;
        return c6398b != null && c6398b.m31229c();
    }

    /* JADX INFO: renamed from: a */
    private final C6083a m29609a(int i10) {
        ArrayList<C6083a> arrayList = this.f28505b;
        if (arrayList != null) {
            return (C6083a) C20771a0.m97535a0(arrayList, i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private final void m29611a(int i10, View view) {
        if (view != null) {
            if (view instanceof RGImageTextBtn) {
                C20232n<Integer, Integer> c20232nM29620a = f28503d.m29620a(i10, this.f28504a.m26182G());
                ((RGImageTextBtn) view).m31171a(i10, c20232nM29620a.m95606a().intValue(), c20232nM29620a.m95607b().intValue());
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                C20232n<Integer, Integer> c20232nM29620a2 = f28503d.m29620a(i10, this.f28504a.m26182G());
                int iIntValue = c20232nM29620a2.m95606a().intValue();
                int iIntValue2 = c20232nM29620a2.m95607b().intValue();
                layoutParams.width = iIntValue;
                layoutParams.height = iIntValue2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29614a(ArrayList<C6083a> arrayList) {
        arrayList.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicBtnAdapter", "handleDynamicBtnList: " + arrayList);
        }
        this.f28505b = arrayList;
        IExpandConstraintLayout.DefaultImpls.onUpdateAllDynamicItem$default(this, false, 1, null);
    }

    /* JADX INFO: renamed from: a */
    private final void m29612a(C6083a c6083a, View view) {
        RGImageTextBtn rGImageTextBtn = view instanceof RGImageTextBtn ? (RGImageTextBtn) view : null;
        if (rGImageTextBtn != null) {
            if (c6083a == null) {
                rGImageTextBtn = null;
            }
            if (rGImageTextBtn != null) {
                c6083a.getClass();
                rGImageTextBtn.setBg(c6083a.m29586a());
                rGImageTextBtn.setTextContent(c6083a.m29606j());
                rGImageTextBtn.setTextColor(c6083a.m29607k());
                rGImageTextBtn.setTag(c6083a.m29605i());
                if (c6083a.m29602f() != 0) {
                    rGImageTextBtn.getIcon().setTag(null);
                    rGImageTextBtn.setIconDrawable(m29608a(c6083a));
                } else if (!TextUtils.isEmpty(c6083a.m29603g())) {
                    rGImageTextBtn.m31172a(c6083a.m29603g(), c6083a.m29595c());
                } else {
                    rGImageTextBtn.setIcon(c6083a.m29600e());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final Drawable m29608a(C6083a c6083a) {
        if (c6083a == null) {
            return null;
        }
        Drawable drawable = JarUtils.getResources().getDrawable(c6083a.m29600e());
        return c6083a.m29602f() != 0 ? C7264g.m38081a(drawable, C7080b.m37796b(c6083a.m29602f())) : drawable;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m29615a() {
        C6398b c6398b = this.f28506c;
        return c6398b != null && c6398b.m31228b();
    }
}
