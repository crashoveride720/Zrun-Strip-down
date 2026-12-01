package com.baidu.navisdk.pronavi.p154ui.lane;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6946q;
import com.baidu.navisdk.p159ui.routeguide.model.C6947r;
import com.baidu.navisdk.p159ui.routeguide.model.RGLineItem;
import com.baidu.navisdk.p159ui.routeguide.subview.util.C7035b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public class RG3DLaneLineView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private Context f28896a;

    /* JADX INFO: renamed from: b */
    private String f28897b;

    /* JADX INFO: renamed from: c */
    private SparseArray<ViewGroup> f28898c;

    /* JADX INFO: renamed from: d */
    private SparseArray<ImageView> f28899d;

    /* JADX INFO: renamed from: e */
    private ViewGroup f28900e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6200a f28901f;

    /* JADX INFO: renamed from: g */
    private int f28902g;

    /* JADX INFO: renamed from: h */
    private Path f28903h;

    /* JADX INFO: renamed from: i */
    private float f28904i;

    /* JADX INFO: renamed from: j */
    private final int f28905j;

    /* JADX INFO: renamed from: k */
    private final int f28906k;

    /* JADX INFO: renamed from: l */
    private final int f28907l;

    /* JADX INFO: renamed from: m */
    private int f28908m;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lane.RG3DLaneLineView$a */
    public interface InterfaceC6200a {
        /* JADX INFO: renamed from: a */
        void mo30302a(int i10, int i11);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lane.RG3DLaneLineView$b */
    public static final class AnimationAnimationListenerC6201b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f28909a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Animation f28910b;

        public AnimationAnimationListenerC6201b(View view, Animation animation) {
            this.f28909a = view;
            this.f28910b = animation;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            animation.getClass();
            this.f28909a.startAnimation(this.f28910b);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            animation.getClass();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            animation.getClass();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lane.RG3DLaneLineView$c */
    public static final class AnimationAnimationListenerC6202c implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f28911a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Animation f28912b;

        public AnimationAnimationListenerC6202c(View view, Animation animation) {
            this.f28911a = view;
            this.f28912b = animation;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            animation.getClass();
            this.f28911a.startAnimation(this.f28912b);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            animation.getClass();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            animation.getClass();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RG3DLaneLineView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f28896a = context;
        this.f28897b = "RG3DLaneLineView";
        this.f28903h = new Path();
        this.f28904i = C7080b.m37804d(C4662R.dimen.navi_dimens_20dp);
        this.f28906k = 1;
        this.f28907l = 2;
        this.f28908m = this.f28905j;
        m30305b();
    }

    /* JADX INFO: renamed from: a */
    private final ViewGroup m30304a(int i10, Drawable drawable, int i11, boolean z10, int i12) {
        ImageView imageView;
        ImageView imageView2;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28897b, "generateLaneLineView1: " + i10 + ',' + drawable + ',' + i11 + ", " + z10);
        }
        int iMo27556c = mo27556c(i12);
        int iMo27553a = mo27553a(i12);
        getLaneViewContainerHeight();
        int iM30313d = m30313d(i12);
        if (this.f28898c == null) {
            this.f28898c = new SparseArray<>();
        }
        SparseArray<ViewGroup> sparseArray = this.f28898c;
        sparseArray.getClass();
        ViewGroup viewGroup = sparseArray.get(i10);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28897b, "generateLaneLineView2: " + viewGroup + ',' + iMo27556c + ',' + iMo27553a + ',' + iM30313d);
        }
        if (viewGroup == null) {
            View viewInflate = JarUtils.inflate(this.f28896a, C4662R.layout.nsdk_layout_lane_line_item, null);
            if (viewInflate == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup");
                return null;
            }
            viewGroup = (ViewGroup) viewInflate;
            View viewFindViewById = viewGroup.findViewById(C4662R.id.line_imageview);
            viewFindViewById.getClass();
            imageView2 = (ImageView) viewFindViewById;
            View viewFindViewById2 = viewGroup.findViewById(C4662R.id.line_coverview);
            viewFindViewById2.getClass();
            imageView = (ImageView) viewFindViewById2;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iMo27556c, iMo27553a);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iM30313d, -1);
            layoutParams.addRule(13);
            imageView2.setLayoutParams(layoutParams);
            viewGroup.setLayoutParams(layoutParams2);
            viewGroup.setTag(Integer.valueOf(iMo27556c));
            SparseArray<ViewGroup> sparseArray2 = this.f28898c;
            sparseArray2.getClass();
            sparseArray2.put(i10, viewGroup);
        } else {
            View viewFindViewById3 = viewGroup.findViewById(C4662R.id.line_imageview);
            viewFindViewById3.getClass();
            ImageView imageView3 = (ImageView) viewFindViewById3;
            View viewFindViewById4 = viewGroup.findViewById(C4662R.id.line_coverview);
            viewFindViewById4.getClass();
            imageView = (ImageView) viewFindViewById4;
            Object tag = viewGroup.getTag();
            if (tag == null) {
                C3582i.m15514a("null cannot be cast to non-null type kotlin.Int");
                return null;
            }
            if (((Integer) tag).intValue() != iMo27556c) {
                viewGroup.setTag(Integer.valueOf(i12));
                ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                if (layoutParams3 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    return null;
                }
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.width = iM30313d;
                viewGroup.setLayoutParams(layoutParams4);
                ViewGroup.LayoutParams layoutParams5 = imageView3.getLayoutParams();
                if (layoutParams5 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    return null;
                }
                RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                layoutParams6.width = iMo27556c;
                layoutParams6.height = iMo27553a;
                imageView3.setLayoutParams(layoutParams6);
            }
            imageView2 = imageView3;
        }
        imageView.clearAnimation();
        imageView2.clearAnimation();
        imageView2.setImageDrawable(drawable);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#00FFFFFF"), Color.parseColor("#260162FF"), Color.parseColor("#FF0162FF")});
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28897b, "车道线推荐:" + z10 + ", 工程模式设置：" + BNSettingManager.isLaneLineDebugEnabled());
        }
        if (z10 || BNSettingManager.isLaneLineDebugEnabled()) {
            m30311a(imageView2, 1.0f, 0.2f);
            m30311a(imageView, 1.0f, 0.6f);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        imageView.setImageDrawable(gradientDrawable);
        return viewGroup;
    }

    /* JADX INFO: renamed from: b */
    private final void m30305b() {
        this.f28898c = new SparseArray<>();
        this.f28899d = new SparseArray<>();
        Context context = this.f28896a;
        if (context == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f28897b, "initViews: mContext is null");
                return;
            }
            return;
        }
        JarUtils.inflate(context, C4662R.layout.nsdk_layout_3d_lane_line, this, true);
        ViewGroup viewGroup = (ViewGroup) findViewById(C4662R.id.bnav_rg_3d_lane_line_root_view);
        this.f28900e = viewGroup;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) (viewGroup != null ? viewGroup.getLayoutParams() : null);
        if (layoutParams != null) {
            layoutParams.gravity = 1;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            String str = this.f28897b;
            StringBuilder sb2 = new StringBuilder("initViews: mLaneLineView hashCode:");
            ViewGroup viewGroup2 = this.f28900e;
            sb2.append(viewGroup2 != null ? Integer.valueOf(viewGroup2.hashCode()) : null);
            enumC7268i2.m38122e(str, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    private final ImageView m30306e(int i10) {
        if (this.f28899d == null) {
            this.f28899d = new SparseArray<>();
        }
        SparseArray<ImageView> sparseArray = this.f28899d;
        sparseArray.getClass();
        ImageView imageView = sparseArray.get(i10);
        if (imageView != null) {
            return imageView;
        }
        ImageView imageView2 = new ImageView(this.f28896a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        imageView2.setLayoutParams(layoutParams);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setImageDrawable(getDividerDrawable());
        SparseArray<ImageView> sparseArray2 = this.f28899d;
        sparseArray2.getClass();
        sparseArray2.put(i10, imageView2);
        return imageView2;
    }

    /* JADX INFO: renamed from: f */
    private final int m30307f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28897b, "getDisplayLaneCount: containerWidth= " + getWidth() + ", mOldWidth = " + this.f28902g + ", type = " + i10);
        }
        int width = getWidth() == 0 ? this.f28902g : getWidth();
        if (width <= 0) {
            if (!enumC7268i.m38120d()) {
                return 0;
            }
            enumC7268i.m38122e(this.f28897b, "getDisplayLaneCount: containerWidth is 0");
            return 0;
        }
        int iMo27556c = mo27556c(i10);
        int iMo27554b = mo27554b(i10);
        int laneDivideViewWidth = getLaneDivideViewWidth();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28897b, "getDisplayLaneCount: laneIconWidth= " + iMo27556c + ", divideWidth = " + laneDivideViewWidth + ", horizonMargin = " + iMo27554b);
        }
        int i11 = (width + laneDivideViewWidth) / ((iMo27556c + laneDivideViewWidth) + (iMo27554b * 2));
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28897b, "getDisplayLaneCount: return " + i11);
        }
        return i11;
    }

    /* JADX INFO: renamed from: g */
    private final int m30308g(int i10) {
        int i11;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f28897b, "getLaneLineImageSize -> isOrientationPortrait: " + C6828x.m34987a().m35163G0());
        }
        if (getWidth() == 0) {
            i11 = -1;
        } else if (m30307f(this.f28905j) >= i10) {
            i11 = this.f28905j;
        } else if (m30307f(this.f28906k) >= i10) {
            i11 = this.f28906k;
        } else {
            m30307f(this.f28907l);
            i11 = this.f28907l;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f28897b, "getLaneLineImageSize -> laneImageSize: " + i11);
        }
        return i11;
    }

    private final ColorDrawable getErrorColorDrawable() {
        return new ColorDrawable(5149694);
    }

    private final int getLaneDivideViewWidth() {
        return ScreenUtil.getInstance().dip2px(1);
    }

    /* JADX INFO: renamed from: c */
    public int mo27556c(int i10) {
        boolean zM35163G0 = C6828x.m34987a().m35163G0();
        int i11 = this.f28905j;
        if (zM35163G0) {
            if (i10 == i11) {
                return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_22dp);
            }
            return i10 == this.f28906k ? JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_17dp) : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_12dp);
        }
        if (i10 == i11) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_22dp);
        }
        return i10 == this.f28906k ? JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_15dp) : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_10dp);
    }

    /* JADX INFO: renamed from: d */
    public int m30313d(int i10) {
        return mo27556c(i10) + (mo27554b(i10) * 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.f28903h.isEmpty() && canvas != null) {
            canvas.clipPath(this.f28903h);
        }
        super.dispatchDraw(canvas);
    }

    public final Path getClipPath() {
        return this.f28903h;
    }

    public Drawable getDividerDrawable() {
        try {
            return JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_3d_ic_lane_dotted_line);
        } catch (Throwable unused) {
            return new ColorDrawable(Color.parseColor("#cc77797A"));
        }
    }

    public final int getLANE_IMAGE_BIG() {
        return this.f28905j;
    }

    public final int getLANE_IMAGE_MEDIUM() {
        return this.f28906k;
    }

    public final int getLANE_IMAGE_SMALL() {
        return this.f28907l;
    }

    public int getLaneViewContainerHeight() {
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_39dp);
    }

    public final Context getMContext() {
        return this.f28896a;
    }

    public final InterfaceC6200a getMOnSizeChangeCallback() {
        return this.f28901f;
    }

    public final float getRadius() {
        return this.f28904i;
    }

    public final String getTAG() {
        return this.f28897b;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f28897b, "onSizeChange== width:" + getWidth() + ", height:" + getHeight());
        }
        mo27555b(i10, i11);
        this.f28902g = i10;
        InterfaceC6200a interfaceC6200a = this.f28901f;
        if (interfaceC6200a != null) {
            interfaceC6200a.mo30302a(i10, i11);
        }
    }

    public final void setClipPath(Path path) {
        path.getClass();
        this.f28903h = path;
    }

    public final void setMContext(Context context) {
        context.getClass();
        this.f28896a = context;
    }

    public final void setMOnSizeChangeCallback(InterfaceC6200a interfaceC6200a) {
        this.f28901f = interfaceC6200a;
    }

    public final void setRadius(float f10) {
        this.f28904i = f10;
    }

    public final void setTAG(String str) {
        str.getClass();
        this.f28897b = str;
    }

    public /* synthetic */ RG3DLaneLineView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: b */
    public void mo27555b(float f10, float f11) {
        this.f28903h.reset();
        this.f28903h.lineTo(f10, LlmConfig.TEMPERATURE_MIN);
        this.f28903h.lineTo(f10, f11 - this.f28904i);
        Path path = this.f28903h;
        float f12 = 2 * this.f28904i;
        path.arcTo(f10 - f12, f11 - f12, f10, f11, LlmConfig.TEMPERATURE_MIN, 90.0f, true);
        this.f28903h.lineTo(LlmConfig.TEMPERATURE_MIN, f11);
        this.f28903h.lineTo(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: b */
    public int mo27554b(int i10) {
        if (i10 == this.f28905j) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_4dp);
        }
        if (i10 == this.f28906k) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_3dp);
        }
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_2dp);
    }

    /* JADX INFO: renamed from: a */
    public final void m30312a(ArrayList<Integer> arrayList, C6946q c6946q) {
        ViewGroup viewGroup;
        Drawable drawableM37806f;
        RGLineItem rGLineItem;
        RGLineItem[] rGLineItemArrM36753e = c6946q != null ? c6946q.m36753e() : null;
        if (this.f28896a != null && (viewGroup = this.f28900e) != null && arrayList != null && rGLineItemArrM36753e != null) {
            viewGroup.removeAllViews();
            int size = arrayList.size();
            this.f28908m = m30308g(size);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f28897b, "updateImageView -> list = " + arrayList.size());
            }
            int i10 = this.f28908m < 0 ? 0 : size;
            for (int i11 = 0; i11 < i10; i11++) {
                Integer num = arrayList.get(i11);
                num.getClass();
                int iIntValue = num.intValue();
                if (iIntValue == 99) {
                    drawableM37806f = getErrorColorDrawable();
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e(this.f28897b, "get error drawble");
                    }
                } else {
                    drawableM37806f = C7080b.m37806f(iIntValue);
                    if ((c6946q != null ? c6946q.m36738a() : 0) == 1 && C6947r.m36762a(iIntValue)) {
                        drawableM37806f = C7035b.m37502a(drawableM37806f);
                    }
                }
                Drawable drawable = drawableM37806f;
                EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e(this.f28897b, "updateImageView: " + iIntValue + (char) 65292 + drawable);
                }
                if (C5044f.m23195c().f24119c.f24276X == 1) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(this.f28897b, "云控关闭车道线动画");
                    }
                    RGLineItem rGLineItem2 = rGLineItemArrM36753e[i11];
                    if (rGLineItem2 != null) {
                        rGLineItem2.bRecommend = false;
                    }
                    if (i11 < i10 - 1 && (rGLineItem = rGLineItemArrM36753e[i11 + 1]) != null) {
                        rGLineItem.bRecommend = false;
                    }
                }
                RGLineItem rGLineItem3 = rGLineItemArrM36753e[i11];
                ViewGroup viewGroupM30304a = m30304a(i11, drawable, i10, rGLineItem3 != null && rGLineItem3.bRecommend, this.f28908m);
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e(this.f28897b, "updateImageView end: " + i11 + (char) 65292 + viewGroupM30304a);
                }
                ViewGroup viewGroup2 = this.f28900e;
                viewGroup2.getClass();
                viewGroup2.addView(viewGroupM30304a);
                if (i11 < i10 - 1) {
                    ImageView imageViewM30306e = m30306e(i11);
                    ViewGroup viewGroup3 = this.f28900e;
                    viewGroup3.getClass();
                    viewGroup3.addView(imageViewM30306e);
                }
            }
            if (i10 <= 0 || getWidth() <= 0 || this.f28900e == null) {
                return;
            }
            measureChild(this.f28900e, View.MeasureSpec.makeMeasureSpec(getWidth(), MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(getHeight(), MemoryConstants.f12967GB));
            return;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e(this.f28897b, "updateImageView -> mContext = " + this.f28896a + ", mLaneLineView = " + this.f28900e + " list= " + arrayList + ", rgLineItemList = " + rGLineItemArrM36753e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30311a(View view, float f10, float f11) {
        view.getClass();
        Animation animationM30309a = m30309a(f10, f11);
        Animation animationM30309a2 = m30309a(f11, f10);
        view.setAnimation(animationM30309a);
        view.setAnimation(animationM30309a2);
        animationM30309a.setAnimationListener(new AnimationAnimationListenerC6201b(view, animationM30309a2));
        animationM30309a2.setAnimationListener(new AnimationAnimationListenerC6202c(view, animationM30309a));
    }

    /* JADX INFO: renamed from: a */
    public final Animation m30309a(float f10, float f11) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f10, f11);
        alphaAnimation.setInterpolator(new DecelerateInterpolator());
        alphaAnimation.setDuration(440L);
        return alphaAnimation;
    }

    /* JADX INFO: renamed from: a */
    public int mo27553a(int i10) {
        boolean zM35163G0 = C6828x.m34987a().m35163G0();
        int i11 = this.f28905j;
        if (zM35163G0) {
            if (i10 == i11) {
                return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_28dp);
            }
            if (i10 == this.f28906k) {
                return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_21dp);
            }
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_15dp);
        }
        if (i10 == i11) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_28dp);
        }
        if (i10 == this.f28906k) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_18dp);
        }
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_12dp);
    }

    /* JADX INFO: renamed from: a */
    public final void m30310a() {
        SparseArray<ViewGroup> sparseArray = this.f28898c;
        if (sparseArray != null) {
            sparseArray.clear();
        }
        SparseArray<ImageView> sparseArray2 = this.f28899d;
        if (sparseArray2 != null) {
            sparseArray2.clear();
        }
        this.f28898c = null;
        this.f28899d = null;
    }
}
