package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class BNTitleBar extends BNRelativeLayout {
    private ImageView backIcon;
    private TextView title;
    private final int[] visibilityFlags;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNTitleBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        LayoutInflater.from(context).inflate(C4662R.layout.bnav_layout_title_bar, (ViewGroup) this, true);
        initView();
        setViewProperty(context, attributeSet);
        this.visibilityFlags = new int[]{0, 4, 8};
    }

    private final void initView() {
        this.backIcon = (ImageView) findViewById(C4662R.id.back_btn);
        this.title = (TextView) findViewById(C4662R.id.title);
    }

    private final void setViewProperty(Context context, AttributeSet attributeSet) {
        int i10;
        TextView textView;
        int color;
        TextView textView2;
        int dimensionPixelSize;
        TextView textView3;
        String string;
        TextView textView4;
        int dimensionPixelSize2;
        ImageView imageView;
        int resourceId;
        ImageView imageView2;
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNTitleBar);
        typedArrayObtainStyledAttributes.getClass();
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNTitleBar_back_drawable) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNTitleBar_back_drawable, -1)) != -1 && (imageView2 = this.backIcon) != null) {
            imageView2.setImageResource(resourceId);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNTitleBar_back_paddingHorizontal) && (dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNTitleBar_back_paddingHorizontal, 0)) != 0 && (imageView = this.backIcon) != null) {
            imageView.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNTitleBar_title_text) && (string = typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNTitleBar_title_text)) != null && string.length() != 0 && (textView4 = this.title) != null) {
            textView4.setText(string);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNTitleBar_title_textSize) && (dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNTitleBar_title_textSize, 0)) != 0 && (textView3 = this.title) != null) {
            textView3.setTextSize(0, dimensionPixelSize);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNTitleBar_title_textColor) && (color = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNTitleBar_title_textColor, 0)) != 0 && (textView2 = this.title) != null) {
            textView2.setTextColor(color);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNTitleBar_title_textVisibility) && (i10 = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNTitleBar_title_textVisibility, -1)) != -1 && (textView = this.title) != null) {
            textView.setVisibility(this.visibilityFlags[i10]);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setBackClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.backIcon;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public final void setBackDrawable(int i10) {
        ImageView imageView = this.backIcon;
        if (imageView != null) {
            imageView.setImageResource(i10);
        }
    }

    public final void setTitleText(String str) {
        TextView textView = this.title;
        if (textView != null) {
            textView.setVisibility((str == null || str.length() == 0) ? 8 : 0);
        }
        TextView textView2 = this.title;
        if (textView2 == null) {
            return;
        }
        textView2.setText(str);
    }

    public final void setTitleTextColor(int i10) {
        TextView textView = this.title;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    public final void setTitleTextSize(int i10, float f10) {
        TextView textView = this.title;
        if (textView != null) {
            textView.setTextSize(i10, f10);
        }
    }

    public final void setTitleVisibility(int i10) {
        TextView textView = this.title;
        if (textView == null) {
            return;
        }
        textView.setVisibility(i10);
    }

    public final void setBackDrawable(Drawable drawable) {
        ImageView imageView = this.backIcon;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public final void setTitleText(int i10) {
        TextView textView = this.title;
        if (textView != null) {
            textView.setText(i10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ BNTitleBar(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNTitleBar(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
