package com.baidu.navisdk.p159ui.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import org.bouncycastle.i18n.TextBundle;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes3.dex */
public class BNImageTextBtn extends RelativeLayout {
    private int bgResId;
    public ImageView icon;
    public TextView text;
    private int textColorResId;

    public enum TipPointLocation {
        LEFT_TOP,
        RIGHT_TOP
    }

    public /* synthetic */ BNImageTextBtn(int i10, Context context, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 0 : i10, context, (i12 & 4) != 0 ? null : attributeSet, (i12 & 8) != 0 ? 0 : i11);
    }

    private final void init(Context context, AttributeSet attributeSet) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int resourceId;
        inflateAndInitView(context);
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNImageTextBtn);
        typedArrayObtainStyledAttributes.getClass();
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImageTextBtn_nsdk_icon_src) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNImageTextBtn_nsdk_icon_src, -1)) > 0) {
            setIcon(resourceId);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImageTextBtn_nsdk_icon_width) && typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImageTextBtn_nsdk_icon_height)) {
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNImageTextBtn_nsdk_icon_width, Integer.MAX_VALUE);
            int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNImageTextBtn_nsdk_icon_height, Integer.MAX_VALUE);
            if (dimensionPixelSize3 != Integer.MAX_VALUE && dimensionPixelSize4 != Integer.MAX_VALUE) {
                ViewGroup.LayoutParams layoutParams = getIcon().getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = dimensionPixelSize3;
                }
                ViewGroup.LayoutParams layoutParams2 = getIcon().getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = dimensionPixelSize4;
                }
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImageTextBtn_nsdk_txt_content)) {
            getText().setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNImageTextBtn_nsdk_txt_content));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImageTextBtn_nsdk_txt_color)) {
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNImageTextBtn_nsdk_txt_color, 0);
            if (resourceId2 != 0) {
                this.textColorResId = resourceId2;
                getText().setTextColor(C14715a.m76421b(context, resourceId2));
            } else {
                getText().setTextColor(typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNImageTextBtn_nsdk_txt_color, -1));
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImageTextBtn_nsdk_txt_size) && (dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNImageTextBtn_nsdk_txt_size, 0)) > 0) {
            getText().setTextSize(0, dimensionPixelSize2);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImageTextBtn_nsdk_txt_margin_top) && (dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNImageTextBtn_nsdk_txt_margin_top, Integer.MAX_VALUE)) != Integer.MAX_VALUE) {
            ViewGroup.LayoutParams layoutParams3 = getText().getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = dimensionPixelSize;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        inflateDone();
    }

    public final void addTipPoint(Drawable drawable, TipPointLocation tipPointLocation) {
        drawable.getClass();
        tipPointLocation.getClass();
    }

    public final int getBgResId() {
        return this.bgResId;
    }

    public final ImageView getIcon() {
        ImageView imageView = this.icon;
        if (imageView != null) {
            return imageView;
        }
        C15526s.m79949m("icon");
        return null;
    }

    public final TextView getText() {
        TextView textView = this.text;
        if (textView != null) {
            return textView;
        }
        C15526s.m79949m(TextBundle.TEXT_ENTRY);
        return null;
    }

    public final int getTextColorResId() {
        return this.textColorResId;
    }

    public void inflateAndInitView(Context context) {
        context.getClass();
        LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_image_text_btn, (ViewGroup) this, true);
        View viewFindViewById = findViewById(C4662R.id.bn_img_txt_btn_icon);
        viewFindViewById.getClass();
        setIcon((ImageView) viewFindViewById);
        View viewFindViewById2 = findViewById(C4662R.id.bn_img_txt_btn_text);
        viewFindViewById2.getClass();
        setText((TextView) viewFindViewById2);
    }

    public void inflateDone() {
    }

    public final void setBgResId(int i10) {
        this.bgResId = i10;
    }

    public void setIcon(int i10) {
        getIcon().setImageResource(i10);
    }

    public final void setText(TextView textView) {
        textView.getClass();
        this.text = textView;
    }

    public final void setTextColorResId(int i10) {
        this.textColorResId = i10;
    }

    public final void setIcon(ImageView imageView) {
        imageView.getClass();
        this.icon = imageView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNImageTextBtn(int i10, Context context, AttributeSet attributeSet) {
        this(i10, context, attributeSet, 0, 8, (C15509j) null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNImageTextBtn(Context context) {
        this(0, context, (AttributeSet) null, 0, 13, (C15509j) null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNImageTextBtn(int i10, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        context.getClass();
        this.bgResId = i10;
        init(context, attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNImageTextBtn(int i10, Context context) {
        this(i10, context, (AttributeSet) null, 0, 12, (C15509j) null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @TargetApi(21)
    public BNImageTextBtn(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        context.getClass();
        init(context, attributeSet);
    }

    public /* synthetic */ BNImageTextBtn(Context context, AttributeSet attributeSet, int i10, int i11, int i12, C15509j c15509j) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, i11);
    }
}
