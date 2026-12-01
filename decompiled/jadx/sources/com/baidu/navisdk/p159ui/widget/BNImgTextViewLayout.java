package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes3.dex */
public class BNImgTextViewLayout extends LinearLayout {
    private static final String TAG = "BNImgTextViewLayout";
    private ImageView mImageView;
    private TextView mTextView;

    public BNImgTextViewLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        int dimensionPixelSize;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int dimensionPixelSize2;
        int color;
        ViewGroup.LayoutParams layoutParams;
        int resourceId;
        if (context == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "init context == null");
                return;
            }
            return;
        }
        setOrientation(1);
        setGravity(17);
        C7080b.m37783a(context, C4662R.layout.nsdk_layout_img_text_view_btn, this, true);
        this.mImageView = (ImageView) findViewById(C4662R.id.nsdk_img_text_img);
        this.mTextView = (TextView) findViewById(C4662R.id.nsdk_img_text_text);
        if (attributeSet == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "init attrs == null");
                return;
            }
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNImgTextViewLayout);
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_img_src) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_img_src, -1)) > 0) {
            this.mImageView.setImageResource(resourceId);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_img_src_width) && typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_img_src_height)) {
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_img_src_width, Integer.MAX_VALUE);
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_img_src_height, Integer.MAX_VALUE);
            if (resourceId2 != Integer.MAX_VALUE && resourceId3 != Integer.MAX_VALUE && (layoutParams = this.mImageView.getLayoutParams()) != null) {
                layoutParams.width = resourceId2;
                layoutParams.height = resourceId3;
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_text)) {
            this.mTextView.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_text));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_text_color) && (color = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_text_color, -1)) > 0) {
            this.mTextView.setTextColor(color);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_text_size) && (dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_text_size, 0)) > 0) {
            this.mTextView.setTextSize(0, dimensionPixelSize2);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_text_margin_top) && (dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_text_margin_top, Integer.MAX_VALUE)) != Integer.MAX_VALUE && (marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mTextView.getLayoutParams()) != null) {
            marginLayoutParams.topMargin = dimensionPixelSize;
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_text_style)) {
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNImgTextViewLayout_nsdk_bn_imgtext_text_style, 0);
            TextView textView = this.mTextView;
            if (dimensionPixelSize3 == 1) {
                textView.setTypeface(textView.getTypeface(), 1);
            } else {
                textView.setTypeface(textView.getTypeface(), 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void changeImage(int i10) {
        ImageView imageView = this.mImageView;
        if (imageView != null) {
            imageView.setImageDrawable(C7080b.m37806f(i10));
        }
    }

    public void changeImgText(int i10, int i11) {
        TextView textView = this.mTextView;
        if (textView != null) {
            textView.setText(i11);
        }
        ImageView imageView = this.mImageView;
        if (imageView != null) {
            imageView.setImageResource(i10);
        }
    }

    public void changeText(String str) {
        TextView textView = this.mTextView;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void changeTextAndColor(String str, int i10) {
        TextView textView = this.mTextView;
        if (textView != null) {
            textView.setText(str);
            this.mTextView.setTextColor(i10);
        }
    }

    public void changeTextColor(int i10) {
        TextView textView = this.mTextView;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    public void onDestroy() {
        C7089k.m37849b(this.mImageView);
    }

    public BNImgTextViewLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNImgTextViewLayout(Context context) {
        this(context, null);
    }

    public void changeText(int i10) {
        TextView textView = this.mTextView;
        if (textView != null) {
            textView.setText(i10);
        }
    }

    public BNImgTextViewLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        init(context, attributeSet);
    }

    public void changeImage(Drawable drawable) {
        ImageView imageView = this.mImageView;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void changeImgText(Drawable drawable, int i10) {
        TextView textView = this.mTextView;
        if (textView != null) {
            textView.setText(i10);
        }
        ImageView imageView = this.mImageView;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }
}
