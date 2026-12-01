package com.baidu.navisdk.pronavi.p154ui.buttoncollect.multimapswitch;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.pronavi.widget.RGImageTextBtn;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes2.dex */
public final class RGMultiMapSwitchView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private int f28574a;

    /* JADX INFO: renamed from: b */
    private final ArrayList<RGImageTextBtn> f28575b;

    /* JADX INFO: renamed from: c */
    private final ArrayList<RGImageTextBtn> f28576c;

    /* JADX INFO: renamed from: d */
    private final ArrayList<C6083a> f28577d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6110b f28578e;

    /* JADX INFO: renamed from: f */
    private final Rect f28579f;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.multimapswitch.RGMultiMapSwitchView$b */
    public interface InterfaceC6110b {
        /* JADX INFO: renamed from: b */
        void mo29798b(C6083a c6083a, View view);
    }

    static {
        new C6109a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGMultiMapSwitchView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        context.getClass();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.RGNaviPlayView);
            typedArrayObtainStyledAttributes.getClass();
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.RGNaviPlayView_nsdk_show_type)) {
                this.f28574a = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.RGNaviPlayView_nsdk_show_type, 0);
            }
        }
        setOrientation(this.f28574a != 0 ? 1 : 0);
        this.f28575b = new ArrayList<>(3);
        this.f28576c = new ArrayList<>(3);
        this.f28577d = new ArrayList<>(3);
        this.f28579f = new Rect();
    }

    /* JADX INFO: renamed from: b */
    private final C20232n<Integer, Integer> m29807b(int i10) {
        if (i10 == 2) {
            return new C20232n<>(-1, Integer.valueOf(C6378a.f29433a.m31110k() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_land_dynamic_btn_width) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_collect_multi_btn_land_height)));
        }
        return new C20232n<>(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_collect_multi_btn_port_width)), -1);
    }

    /* JADX INFO: renamed from: c */
    private final C20232n<Integer, Integer> m29809c(int i10) {
        if (i10 == 2) {
            return new C20232n<>(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_land_icon_size)), Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_land_icon_size)));
        }
        return new C20232n<>(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_port_icon_size)), Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_port_icon_size)));
    }

    /* JADX INFO: renamed from: d */
    private final View m29811d(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = new View(getContext());
        if (i10 == 1) {
            C7080b.m37787a(view, C4662R.drawable.bnav_interval_divider_land);
            marginLayoutParams = new ViewGroup.MarginLayoutParams(1, -1);
        } else {
            C7080b.m37787a(view, C4662R.drawable.bnav_interval_divider);
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, 1);
        }
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_collect_view_divider_margin);
        if (i10 == 1) {
            marginLayoutParams.topMargin = dimensionPixelSize;
            marginLayoutParams.bottomMargin = dimensionPixelSize;
        } else {
            marginLayoutParams.leftMargin = dimensionPixelSize;
            marginLayoutParams.rightMargin = dimensionPixelSize;
        }
        view.setLayoutParams(marginLayoutParams);
        return view;
    }

    /* JADX INFO: renamed from: a */
    public final void m29814a(ArrayList<C6083a> arrayList, int i10) {
        arrayList.getClass();
        this.f28577d.clear();
        this.f28577d.addAll(arrayList);
        int size = this.f28577d.size();
        removeAllViews();
        if (i10 == 1) {
            for (final int i11 = 0; i11 < size; i11++) {
                C6083a c6083a = this.f28577d.get(i11);
                c6083a.getClass();
                RGImageTextBtn rGImageTextBtnM29804a = m29804a(c6083a, i10);
                addView(rGImageTextBtnM29804a);
                rGImageTextBtnM29804a.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.multimapswitch.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RGMultiMapSwitchView.m29806a(this.f28586a, i11, view);
                    }
                });
                if (i11 != size - 1) {
                    addView(m29811d(i10));
                }
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        for (final int i12 = size - 1; -1 < i12; i12--) {
            C6083a c6083a2 = this.f28577d.get(i12);
            c6083a2.getClass();
            RGImageTextBtn rGImageTextBtnM29804a2 = m29804a(c6083a2, i10);
            addView(rGImageTextBtnM29804a2);
            rGImageTextBtnM29804a2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.multimapswitch.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RGMultiMapSwitchView.m29808b(this.f28584a, i12, view);
                }
            });
            if (i12 != 0) {
                addView(m29811d(i10));
            }
        }
    }

    public final Rect getLayoutBgShadow() {
        Drawable background = getBackground();
        if (background != null) {
            background.getPadding(this.f28579f);
        }
        return this.f28579f;
    }

    public final int getMType() {
        return this.f28574a;
    }

    public final void setMType(int i10) {
        this.f28574a = i10;
    }

    public final void setOnClickListener(InterfaceC6110b interfaceC6110b) {
        interfaceC6110b.getClass();
        this.f28578e = interfaceC6110b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.multimapswitch.RGMultiMapSwitchView$a */
    public static final class C6109a {
        public /* synthetic */ C6109a(C15509j c15509j) {
            this();
        }

        private C6109a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m29808b(RGMultiMapSwitchView rGMultiMapSwitchView, int i10, View view) {
        rGMultiMapSwitchView.getClass();
        view.getClass();
        rGMultiMapSwitchView.m29805a(view, i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGMultiMapSwitchView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        context.getClass();
    }

    public /* synthetic */ RGMultiMapSwitchView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, C15509j c15509j) {
        this(context, attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGMultiMapSwitchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29806a(RGMultiMapSwitchView rGMultiMapSwitchView, int i10, View view) {
        rGMultiMapSwitchView.getClass();
        view.getClass();
        rGMultiMapSwitchView.m29805a(view, i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m29813a(int i10) {
        if (i10 == 1) {
            for (RGImageTextBtn rGImageTextBtn : this.f28575b) {
                C20232n<Integer, Integer> c20232nM29807b = m29807b(i10);
                rGImageTextBtn.m31171a(i10, c20232nM29807b.m95606a().intValue(), c20232nM29807b.m95607b().intValue());
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        for (RGImageTextBtn rGImageTextBtn2 : this.f28576c) {
            C20232n<Integer, Integer> c20232nM29807b2 = m29807b(i10);
            rGImageTextBtn2.m31171a(i10, c20232nM29807b2.m95606a().intValue(), c20232nM29807b2.m95607b().intValue());
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m29805a(View view, int i10) {
        InterfaceC6110b interfaceC6110b = this.f28578e;
        if (interfaceC6110b != null) {
            C6083a c6083a = this.f28577d.get(i10);
            c6083a.getClass();
            interfaceC6110b.mo29798b(c6083a, view);
        }
    }

    /* JADX INFO: renamed from: a */
    private final RGImageTextBtn m29804a(C6083a c6083a, int i10) {
        C20232n<Integer, Integer> c20232nM29807b = m29807b(i10);
        int iIntValue = c20232nM29807b.m95606a().intValue();
        int iIntValue2 = c20232nM29807b.m95607b().intValue();
        RGImageTextBtn.C6391a c6391a = RGImageTextBtn.f29492c;
        Context context = getContext();
        context.getClass();
        RGImageTextBtn rGImageTextBtnM31175a = c6391a.m31175a(context, c6083a.m29600e(), c6083a.m29606j(), i10, C4662R.drawable.transparent, iIntValue, iIntValue2, c6083a.m29607k());
        C20232n<Integer, Integer> c20232nM29809c = m29809c(i10);
        RGImageTextBtn.m31168a(rGImageTextBtnM31175a, c20232nM29809c.m95606a().intValue(), c20232nM29809c.m95607b().intValue(), 0, 4, null);
        rGImageTextBtnM31175a.setTag(c6083a.m29605i());
        return rGImageTextBtnM31175a;
    }
}
