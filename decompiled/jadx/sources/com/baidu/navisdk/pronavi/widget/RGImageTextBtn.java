package com.baidu.navisdk.pronavi.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.target.ImageLoaderCustomTarget;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNImageTextBtn;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p614rp.C18237m;
import p687vo.C19614g0;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes2.dex */
public class RGImageTextBtn extends BNImageTextBtn {

    /* JADX INFO: renamed from: c */
    public static final C6391a f29492c = new C6391a(null);

    /* JADX INFO: renamed from: a */
    private int f29493a;

    /* JADX INFO: renamed from: b */
    private int f29494b;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.RGImageTextBtn$b */
    public static final class C6392b extends ImageLoaderCustomTarget<Drawable> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f29495a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RGImageTextBtn f29496b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f29497c;

        public C6392b(String str, RGImageTextBtn rGImageTextBtn, int i10) {
            this.f29495a = str;
            this.f29496b = rGImageTextBtn;
            this.f29497c = i10;
        }

        @Override // com.baidu.navisdk.imageloader.target.ImageLoaderCustomTarget
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onImageLoaderResourceReady(Drawable drawable) {
            if (C15526s.m79938b(this.f29495a, this.f29496b.getIcon().getTag())) {
                this.f29496b.setIconDrawable(drawable);
            }
        }

        @Override // com.baidu.navisdk.imageloader.target.ImageLoaderCustomTarget
        public void onImageLoaderLoadFailed(Drawable drawable) {
            if (C15526s.m79938b(this.f29495a, this.f29496b.getIcon().getTag())) {
                this.f29496b.setIcon(this.f29497c);
            }
        }
    }

    public /* synthetic */ RGImageTextBtn(Context context, AttributeSet attributeSet, int i10, int i11, int i12, C15509j c15509j) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? C4662R.drawable.bnav_rg_btn_new_transparency_bg : i11);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m31171a(int i10, int i11, int i12) {
        boolean z10;
        C6391a c6391a;
        int iIntValue;
        int iIntValue2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iM31181d;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(getClass().getSimpleName(), "onOrientationChange: " + this.f29493a + " -> " + i10);
            enumC7268i.m38122e(getClass().getSimpleName(), "onOrientationChange:" + i11 + ':' + i12 + ' ');
        }
        if (this.f29493a == i10) {
            return;
        }
        this.f29493a = i10;
        ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
        boolean z11 = true;
        if (layoutParams3 != null) {
            if (layoutParams3.width == i11 && layoutParams3.height == i12) {
                z10 = false;
            } else {
                layoutParams3.width = i11;
                layoutParams3.height = i12;
            }
            c6391a = f29492c;
            C20232n<Integer, Integer> c20232nM31179b = c6391a.m31179b(i10);
            iIntValue = c20232nM31179b.m95606a().intValue();
            iIntValue2 = c20232nM31179b.m95607b().intValue();
            layoutParams = getIcon().getLayoutParams();
            if (layoutParams.width != iIntValue && layoutParams.height != iIntValue2) {
                layoutParams.width = iIntValue;
                layoutParams.height = iIntValue2;
                z10 = true;
            }
            setTextSize(c6391a.m31180c(i10));
            layoutParams2 = getText().getLayoutParams();
            if (layoutParams2 != null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            iM31181d = c6391a.m31181d(i10);
            if (marginLayoutParams.topMargin != iM31181d) {
                marginLayoutParams.topMargin = iM31181d;
            } else {
                z11 = z10;
            }
            if (z11) {
                requestLayout();
            }
        }
        setLayoutParams(new ViewGroup.MarginLayoutParams(i11, i12));
        z10 = true;
        c6391a = f29492c;
        C20232n<Integer, Integer> c20232nM31179b2 = c6391a.m31179b(i10);
        iIntValue = c20232nM31179b2.m95606a().intValue();
        iIntValue2 = c20232nM31179b2.m95607b().intValue();
        layoutParams = getIcon().getLayoutParams();
        if (layoutParams.width != iIntValue) {
            layoutParams.width = iIntValue;
            layoutParams.height = iIntValue2;
            z10 = true;
        }
        setTextSize(c6391a.m31180c(i10));
        layoutParams2 = getText().getLayoutParams();
        if (layoutParams2 != null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        iM31181d = c6391a.m31181d(i10);
        if (marginLayoutParams.topMargin != iM31181d) {
            marginLayoutParams.topMargin = iM31181d;
        } else {
            z11 = z10;
        }
        if (z11) {
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m31173b(int i10, int i11, int i12) {
        ViewGroup.LayoutParams layoutParams = getIcon().getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.width == i10 && marginLayoutParams.height == i11 && marginLayoutParams.topMargin == i12) {
            return;
        }
        marginLayoutParams.width = i10;
        marginLayoutParams.height = i11;
        marginLayoutParams.topMargin = i12;
        requestLayout();
    }

    public final int getIconResId() {
        return this.f29494b;
    }

    public final int getOrientation() {
        return this.f29493a;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNImageTextBtn
    public void inflateAndInitView(Context context) {
        context.getClass();
        C6378a.f29433a.m31110k();
        m31169a();
        C7080b.m37783a(context, C4662R.layout.nsdk_layout_rg_image_text_btn, this, true);
        View viewFindViewById = findViewById(C4662R.id.bn_img_txt_btn_icon);
        viewFindViewById.getClass();
        setIcon((ImageView) viewFindViewById);
        View viewFindViewById2 = findViewById(C4662R.id.bn_img_txt_btn_text);
        viewFindViewById2.getClass();
        setText((TextView) viewFindViewById2);
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNImageTextBtn
    public void inflateDone() {
        super.inflateDone();
        C7080b.m37791a(getText(), getTextColorResId());
    }

    public final void setBg(int i10) {
        setBgResId(i10);
        C7080b.m37787a(this, i10);
    }

    public final void setICar(boolean z10) {
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNImageTextBtn
    public void setIcon(int i10) {
        if (i10 == 0) {
            return;
        }
        getIcon().setTag(null);
        this.f29494b = i10;
        C7080b.m37789a(getIcon(), i10);
    }

    public final void setIconDrawable(Drawable drawable) {
        if (drawable != null) {
            C7080b.m37786a(getIcon());
            getIcon().setImageDrawable(drawable);
            getIcon().setTag(null);
        }
    }

    public final void setIconResId(int i10) {
        this.f29494b = i10;
    }

    public final void setOrientation(int i10) {
        this.f29493a = i10;
    }

    public final void setTextColor(int i10) {
        setTextColorResId(i10);
        C7080b.m37791a(getText(), i10);
    }

    public final void setTextContent(CharSequence charSequence) {
        charSequence.getClass();
        getText().setText(charSequence);
    }

    public final void setTextSize(float f10) {
        getText().setTextSize(0, f10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.RGImageTextBtn$a */
    public static final class C6391a {
        public /* synthetic */ C6391a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C20232n<Integer, Integer> m31178a(int i10) {
            if (i10 != 2) {
                return new C20232n<>(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_width_new)), Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_height_new)));
            }
            if (C6378a.f29433a.m31110k()) {
                int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_land_btn_size);
                return new C20232n<>(Integer.valueOf(dimensionPixelSize), Integer.valueOf(dimensionPixelSize));
            }
            int dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_width);
            int dimensionPixelSize3 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_height);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C6391a.class.getSimpleName(), "getBntWidthHeight: " + dimensionPixelSize2 + ':' + dimensionPixelSize3);
                String simpleName = C6391a.class.getSimpleName();
                StringBuilder sb2 = new StringBuilder("getBntWidthHeight:");
                sb2.append(JarUtils.getResources().getDisplayMetrics());
                enumC7268i.m38122e(simpleName, sb2.toString());
            }
            return new C20232n<>(Integer.valueOf(dimensionPixelSize2), Integer.valueOf(dimensionPixelSize3));
        }

        /* JADX INFO: renamed from: b */
        public final C20232n<Integer, Integer> m31179b(int i10) {
            if (i10 != 2) {
                return new C20232n<>(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_port_icon_size)), Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_port_icon_size)));
            }
            if (C6378a.f29433a.m31110k()) {
                int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_bottom_fixed_btn_size);
                return new C20232n<>(Integer.valueOf(dimensionPixelSize), Integer.valueOf(dimensionPixelSize));
            }
            return new C20232n<>(Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_land_icon_size)), Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_btn_fixed_btn_land_icon_size)));
        }

        /* JADX INFO: renamed from: c */
        public final float m31180c(int i10) {
            int dimensionPixelSize;
            if (i10 == 2) {
                dimensionPixelSize = C6378a.f29433a.m31110k() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_dynamic_btn_text_size) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
            } else {
                dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_text_size_new);
            }
            return dimensionPixelSize;
        }

        /* JADX INFO: renamed from: d */
        public final int m31181d(int i10) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_0dp);
        }

        private C6391a() {
        }

        /* JADX INFO: renamed from: a */
        public final RGImageTextBtn m31175a(Context context, int i10, CharSequence charSequence, int i11, int i12, int i13, int i14, int i15) {
            context.getClass();
            charSequence.getClass();
            RGImageTextBtn rGImageTextBtn = new RGImageTextBtn(context, null, 0, i12, 6, null);
            rGImageTextBtn.setOrientation(0);
            rGImageTextBtn.m31171a(i11, i13, i14);
            rGImageTextBtn.setTextContent(charSequence);
            rGImageTextBtn.setIcon(i10);
            rGImageTextBtn.setTextColor(i15);
            return rGImageTextBtn;
        }

        /* JADX INFO: renamed from: a */
        public final RGImageTextBtn m31177a(Context context, String str, int i10, CharSequence charSequence, int i11, int i12, int i13, int i14, int i15) {
            context.getClass();
            str.getClass();
            charSequence.getClass();
            RGImageTextBtn rGImageTextBtn = new RGImageTextBtn(context, null, 0, i12, 6, null);
            rGImageTextBtn.setOrientation(0);
            rGImageTextBtn.m31171a(i11, i13, i14);
            rGImageTextBtn.setTextContent(charSequence);
            rGImageTextBtn.m31172a(str, i10);
            rGImageTextBtn.setTextColor(i15);
            return rGImageTextBtn;
        }

        /* JADX INFO: renamed from: a */
        public final RGImageTextBtn m31176a(Context context, Drawable drawable, CharSequence charSequence, int i10, int i11, int i12, int i13, int i14) {
            context.getClass();
            drawable.getClass();
            charSequence.getClass();
            RGImageTextBtn rGImageTextBtn = new RGImageTextBtn(context, null, 0, i11, 6, null);
            rGImageTextBtn.setOrientation(0);
            rGImageTextBtn.m31171a(i10, i12, i13);
            rGImageTextBtn.setTextContent(charSequence);
            rGImageTextBtn.setIconDrawable(drawable);
            rGImageTextBtn.setTextColor(i14);
            return rGImageTextBtn;
        }

        /* JADX INFO: renamed from: a */
        public final RGImageTextBtn m31174a(Context context, int i10, CharSequence charSequence, int i11, int i12, int i13) {
            context.getClass();
            charSequence.getClass();
            RGImageTextBtn rGImageTextBtn = new RGImageTextBtn(context, null, 0, i12, 6, null);
            rGImageTextBtn.setOrientation(0);
            rGImageTextBtn.m31170a(i11);
            rGImageTextBtn.setTextContent(charSequence);
            rGImageTextBtn.setIcon(i10);
            rGImageTextBtn.setTextColor(i13);
            return rGImageTextBtn;
        }
    }

    public final void setTextContent(int i10) {
        getText().setText(i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGImageTextBtn(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGImageTextBtn(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGImageTextBtn(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGImageTextBtn(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(i11, context, attributeSet, i10);
        context.getClass();
        this.f29493a = 1;
    }

    /* JADX INFO: renamed from: b */
    public void mo31162b() {
    }

    /* JADX INFO: renamed from: a */
    public final void m31172a(String str, int i10) {
        if (str == null || C19614g0.m93923o0(str)) {
            return;
        }
        getIcon().setImageDrawable(null);
        getIcon().setTag(str);
        ImageLoader.with(getContext()).load(str).into(new C6392b(str, this, i10));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m31168a(RGImageTextBtn rGImageTextBtn, int i10, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: setIconSize");
            return;
        }
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        rGImageTextBtn.m31173b(i10, i11, i12);
    }

    /* JADX INFO: renamed from: a */
    public final void m31170a(int i10) {
        C20232n<Integer, Integer> c20232nM31178a = f29492c.m31178a(i10);
        m31171a(i10, c20232nM31178a.m95606a().intValue(), c20232nM31178a.m95607b().intValue());
    }

    /* JADX INFO: renamed from: a */
    public final void m31169a() {
        if (getBgResId() == 0) {
            setBgResId(C4662R.drawable.nsdk_rg_selector_common_control_btn_bg);
        }
        setTextColorResId(C4662R.color.nsdk_cl_text_h);
        C7080b.m37787a(this, getBgResId());
        setVerticalGravity(17);
    }
}
