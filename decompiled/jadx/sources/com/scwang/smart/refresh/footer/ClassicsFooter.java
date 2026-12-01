package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.scwang.smart.refresh.footer.classics.R$id;
import com.scwang.smart.refresh.footer.classics.R$layout;
import com.scwang.smart.refresh.footer.classics.R$string;
import com.scwang.smart.refresh.footer.classics.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import p375hj.C14378b;
import p397ij.AbstractC14633b;
import p397ij.C14632a;
import p419jj.InterfaceC14922c;
import p419jj.InterfaceC14925f;
import p440kj.C15422c;
import p440kj.EnumC15421b;
import p497nj.InterpolatorC16493b;

/* JADX INFO: loaded from: classes3.dex */
public class ClassicsFooter extends AbstractC14633b<ClassicsFooter> implements InterfaceC14922c {

    /* JADX INFO: renamed from: B */
    public static String f66283B;

    /* JADX INFO: renamed from: C */
    public static String f66284C;

    /* JADX INFO: renamed from: D */
    public static String f66285D;

    /* JADX INFO: renamed from: E */
    public static String f66286E;

    /* JADX INFO: renamed from: F */
    public static String f66287F;

    /* JADX INFO: renamed from: G */
    public static String f66288G;

    /* JADX INFO: renamed from: H */
    public static String f66289H;

    /* JADX INFO: renamed from: A */
    public boolean f66290A;

    /* JADX INFO: renamed from: t */
    public String f66291t;

    /* JADX INFO: renamed from: u */
    public String f66292u;

    /* JADX INFO: renamed from: v */
    public String f66293v;

    /* JADX INFO: renamed from: w */
    public String f66294w;

    /* JADX INFO: renamed from: x */
    public String f66295x;

    /* JADX INFO: renamed from: y */
    public String f66296y;

    /* JADX INFO: renamed from: z */
    public String f66297z;

    /* JADX INFO: renamed from: com.scwang.smart.refresh.footer.ClassicsFooter$a */
    public static /* synthetic */ class C11711a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f66298a;

        static {
            int[] iArr = new int[EnumC15421b.values().length];
            f66298a = iArr;
            try {
                iArr[EnumC15421b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66298a[EnumC15421b.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66298a[EnumC15421b.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f66298a[EnumC15421b.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f66298a[EnumC15421b.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f66298a[EnumC15421b.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f66290A = false;
        View.inflate(context, R$layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R$id.srl_classics_arrow);
        this.f80097e = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.srl_classics_progress);
        this.f80098f = imageView2;
        this.f80096d = (TextView) findViewById(R$id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlDrawableMarginRight, InterpolatorC16493b.m82867c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.f80105m = typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlFinishDuration, this.f80105m);
        this.f84740b = C15422c.f83224i[typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.f84740b.f83225a)];
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlDrawableArrow);
        ImageView imageView3 = this.f80097e;
        if (zHasValue) {
            imageView3.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.ClassicsFooter_srlDrawableArrow));
        } else if (imageView3.getDrawable() == null) {
            C14632a c14632a = new C14632a();
            this.f80100h = c14632a;
            c14632a.m75155a(-10066330);
            this.f80097e.setImageDrawable(this.f80100h);
        }
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlDrawableProgress);
        ImageView imageView4 = this.f80098f;
        if (zHasValue2) {
            imageView4.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.ClassicsFooter_srlDrawableProgress));
        } else if (imageView4.getDrawable() == null) {
            C14378b c14378b = new C14378b();
            this.f80101i = c14378b;
            c14378b.m75155a(-10066330);
            this.f80098f.setImageDrawable(this.f80101i);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.f80096d.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlTextSizeTitle, InterpolatorC16493b.m82867c(16.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlPrimaryColor)) {
            super.m76180l(typedArrayObtainStyledAttributes.getColor(R$styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlAccentColor)) {
            super.m76179k(typedArrayObtainStyledAttributes.getColor(R$styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextPulling)) {
            this.f66291t = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextPulling);
        } else {
            String str = f66283B;
            if (str != null) {
                this.f66291t = str;
            } else {
                this.f66291t = context.getString(R$string.srl_footer_pulling);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextRelease)) {
            this.f66292u = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextRelease);
        } else {
            String str2 = f66284C;
            if (str2 != null) {
                this.f66292u = str2;
            } else {
                this.f66292u = context.getString(R$string.srl_footer_release);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextLoading)) {
            this.f66293v = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextLoading);
        } else {
            String str3 = f66285D;
            if (str3 != null) {
                this.f66293v = str3;
            } else {
                this.f66293v = context.getString(R$string.srl_footer_loading);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextRefreshing)) {
            this.f66294w = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            String str4 = f66286E;
            if (str4 != null) {
                this.f66294w = str4;
            } else {
                this.f66294w = context.getString(R$string.srl_footer_refreshing);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextFinish)) {
            this.f66295x = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextFinish);
        } else {
            String str5 = f66287F;
            if (str5 != null) {
                this.f66295x = str5;
            } else {
                this.f66295x = context.getString(R$string.srl_footer_finish);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextFailed)) {
            this.f66296y = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextFailed);
        } else {
            String str6 = f66288G;
            if (str6 != null) {
                this.f66296y = str6;
            } else {
                this.f66296y = context.getString(R$string.srl_footer_failed);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextNothing)) {
            this.f66297z = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextNothing);
        } else {
            String str7 = f66289H;
            if (str7 != null) {
                this.f66297z = str7;
            } else {
                this.f66297z = context.getString(R$string.srl_footer_nothing);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f80096d.setText(isInEditMode() ? this.f66293v : this.f66291t);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    @Override // p482mj.AbstractC16006b, p419jj.InterfaceC14922c
    /* JADX INFO: renamed from: a */
    public boolean mo63855a(boolean z10) {
        if (this.f66290A == z10) {
            return true;
        }
        this.f66290A = z10;
        ImageView imageView = this.f80097e;
        TextView textView = this.f80096d;
        if (z10) {
            textView.setText(this.f66297z);
            imageView.setVisibility(8);
            return true;
        }
        textView.setText(this.f66291t);
        imageView.setVisibility(0);
        return true;
    }

    @Override // p482mj.AbstractC16006b, p461lj.InterfaceC15747f
    /* JADX INFO: renamed from: b */
    public void mo63856b(InterfaceC14925f interfaceC14925f, EnumC15421b enumC15421b, EnumC15421b enumC15421b2) {
        ImageView imageView = this.f80097e;
        if (this.f66290A) {
            return;
        }
        switch (C11711a.f66298a[enumC15421b2.ordinal()]) {
            case 1:
                imageView.setVisibility(0);
                break;
            case 2:
                break;
            case 3:
            case 4:
                imageView.setVisibility(8);
                this.f80096d.setText(this.f66293v);
                return;
            case 5:
                this.f80096d.setText(this.f66292u);
                imageView.animate().rotation(LlmConfig.TEMPERATURE_MIN);
                return;
            case 6:
                this.f80096d.setText(this.f66294w);
                imageView.setVisibility(8);
                return;
            default:
                return;
        }
        this.f80096d.setText(this.f66291t);
        imageView.animate().rotation(180.0f);
    }

    @Override // p397ij.AbstractC14633b, p482mj.AbstractC16006b, p419jj.InterfaceC14920a
    /* JADX INFO: renamed from: e */
    public int mo63857e(InterfaceC14925f interfaceC14925f, boolean z10) {
        super.mo63857e(interfaceC14925f, z10);
        if (this.f66290A) {
            return 0;
        }
        this.f80096d.setText(z10 ? this.f66295x : this.f66296y);
        return this.f80105m;
    }

    @Override // p397ij.AbstractC14633b, p482mj.AbstractC16006b, p419jj.InterfaceC14920a
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (this.f84740b == C15422c.f83221f) {
            super.setPrimaryColors(iArr);
        }
    }
}
