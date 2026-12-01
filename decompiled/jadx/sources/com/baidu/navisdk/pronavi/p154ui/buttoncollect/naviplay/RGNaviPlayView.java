package com.baidu.navisdk.pronavi.p154ui.buttoncollect.naviplay;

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
public final class RGNaviPlayView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private int f28589a;

    /* JADX INFO: renamed from: b */
    private final ArrayList<RGImageTextBtn> f28590b;

    /* JADX INFO: renamed from: c */
    private final ArrayList<RGImageTextBtn> f28591c;

    /* JADX INFO: renamed from: d */
    private final ArrayList<C6083a> f28592d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6116b f28593e;

    /* JADX INFO: renamed from: f */
    private final Rect f28594f;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.naviplay.RGNaviPlayView$b */
    public interface InterfaceC6116b {
        /* JADX INFO: renamed from: a */
        void mo27567a(C6083a c6083a, View view);
    }

    static {
        new C6115a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNaviPlayView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        context.getClass();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.RGNaviPlayView);
            typedArrayObtainStyledAttributes.getClass();
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.RGNaviPlayView_nsdk_show_type)) {
                this.f28589a = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.RGNaviPlayView_nsdk_show_type, 0);
            }
        }
        setOrientation(this.f28589a != 0 ? 1 : 0);
        this.f28590b = new ArrayList<>(3);
        this.f28591c = new ArrayList<>(3);
        this.f28592d = new ArrayList<>(3);
        this.f28594f = new Rect();
    }

    /* JADX INFO: renamed from: c */
    private final C20232n<Integer, Integer> m29826c(int i10) {
        if (i10 == 2) {
            return new C20232n<>(-1, Integer.valueOf(C6378a.f29433a.m31110k() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_land_dynamic_btn_width) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_collect_multi_btn_land_height)));
        }
        return new C20232n<>(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_collect_multi_btn_port_width)), -1);
    }

    /* JADX INFO: renamed from: d */
    private final View m29828d(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = new View(getContext());
        if (i10 == 1) {
            C7080b.m37787a(view, C4662R.drawable.bnav_interval_divider_land);
            marginLayoutParams = new ViewGroup.MarginLayoutParams(getDividerSize(), -1);
        } else {
            C7080b.m37787a(view, C4662R.drawable.bnav_interval_divider);
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, getDividerSize());
        }
        int itemMargin = getItemMargin();
        if (i10 == 1) {
            marginLayoutParams.topMargin = itemMargin;
            marginLayoutParams.bottomMargin = itemMargin;
        } else {
            marginLayoutParams.leftMargin = itemMargin;
            marginLayoutParams.rightMargin = itemMargin;
        }
        view.setLayoutParams(marginLayoutParams);
        return view;
    }

    private final int getDividerSize() {
        return 1;
    }

    private final int getItemMargin() {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_collect_view_divider_margin);
    }

    /* JADX INFO: renamed from: a */
    public final void m29831a(ArrayList<C6083a> arrayList, int i10) {
        if (arrayList == null) {
            return;
        }
        this.f28592d.clear();
        this.f28592d.addAll(arrayList);
        int size = this.f28592d.size();
        removeAllViews();
        if (i10 == 1) {
            for (final int i11 = 0; i11 < size; i11++) {
                C6083a c6083a = this.f28592d.get(i11);
                c6083a.getClass();
                RGImageTextBtn rGImageTextBtnM29822a = m29822a(c6083a, i10);
                addView(rGImageTextBtnM29822a);
                rGImageTextBtnM29822a.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.naviplay.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RGNaviPlayView.m29824a(this.f28603a, i11, view);
                    }
                });
                if (i11 != size - 1) {
                    addView(m29828d(i10));
                }
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        for (final int i12 = size - 1; -1 < i12; i12--) {
            C6083a c6083a2 = this.f28592d.get(i12);
            c6083a2.getClass();
            RGImageTextBtn rGImageTextBtnM29822a2 = m29822a(c6083a2, i10);
            addView(rGImageTextBtnM29822a2);
            rGImageTextBtnM29822a2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.naviplay.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RGNaviPlayView.m29825b(this.f28601a, i12, view);
                }
            });
            if (i12 != 0) {
                addView(m29828d(i10));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29832b(int i10) {
        if (i10 == 1) {
            for (RGImageTextBtn rGImageTextBtn : this.f28590b) {
                C20232n<Integer, Integer> c20232nM29826c = m29826c(i10);
                rGImageTextBtn.m31171a(i10, c20232nM29826c.m95606a().intValue(), c20232nM29826c.m95607b().intValue());
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        for (RGImageTextBtn rGImageTextBtn2 : this.f28591c) {
            C20232n<Integer, Integer> c20232nM29826c2 = m29826c(i10);
            rGImageTextBtn2.m31171a(i10, c20232nM29826c2.m95606a().intValue(), c20232nM29826c2.m95607b().intValue());
        }
    }

    public final Rect getLayoutBgShadow() {
        Drawable background = getBackground();
        if (background != null) {
            background.getPadding(this.f28594f);
        }
        return this.f28594f;
    }

    public final int getMType() {
        return this.f28589a;
    }

    public final void setMType(int i10) {
        this.f28589a = i10;
    }

    public final void setOnClickListener(InterfaceC6116b interfaceC6116b) {
        interfaceC6116b.getClass();
        this.f28593e = interfaceC6116b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.naviplay.RGNaviPlayView$a */
    public static final class C6115a {
        public /* synthetic */ C6115a(C15509j c15509j) {
            this();
        }

        private C6115a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGNaviPlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGNaviPlayView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        context.getClass();
    }

    public /* synthetic */ RGNaviPlayView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, C15509j c15509j) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGNaviPlayView(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m29825b(RGNaviPlayView rGNaviPlayView, int i10, View view) {
        rGNaviPlayView.getClass();
        view.getClass();
        rGNaviPlayView.m29823a(view, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29824a(RGNaviPlayView rGNaviPlayView, int i10, View view) {
        rGNaviPlayView.getClass();
        view.getClass();
        rGNaviPlayView.m29823a(view, i10);
    }

    /* JADX INFO: renamed from: a */
    private final void m29823a(View view, int i10) {
        InterfaceC6116b interfaceC6116b = this.f28593e;
        if (interfaceC6116b != null) {
            C6083a c6083a = this.f28592d.get(i10);
            c6083a.getClass();
            interfaceC6116b.mo27567a(c6083a, view);
        }
    }

    /* JADX INFO: renamed from: a */
    private final RGImageTextBtn m29822a(C6083a c6083a, int i10) {
        C20232n<Integer, Integer> c20232nM29826c = m29826c(i10);
        int iIntValue = c20232nM29826c.m95606a().intValue();
        int iIntValue2 = c20232nM29826c.m95607b().intValue();
        RGImageTextBtn.C6391a c6391a = RGImageTextBtn.f29492c;
        Context context = getContext();
        context.getClass();
        RGImageTextBtn rGImageTextBtnM31175a = c6391a.m31175a(context, c6083a.m29600e(), c6083a.m29606j(), i10, C4662R.drawable.transparent, iIntValue, iIntValue2, c6083a.m29607k());
        rGImageTextBtnM31175a.setTag(c6083a.m29605i());
        return rGImageTextBtnM31175a;
    }

    /* JADX INFO: renamed from: a */
    public final int m29830a(int i10) {
        return (m29826c(2).m95609d().intValue() * i10) + ((i10 - 1) * getDividerSize());
    }
}
