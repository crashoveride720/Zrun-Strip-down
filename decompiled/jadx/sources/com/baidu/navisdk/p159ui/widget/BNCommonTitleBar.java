package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4712p;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BNCommonTitleBar extends FrameLayout {
    protected static final int DEFAULT_TITLE_HEIGHT = 60;
    protected static final int DEFAULT_TITLE_TEXT_COLOR = 16777215;
    protected static final int DEFAULT_TITLE_TEXT_SIZE = 20;
    protected static final int MIDDLE_TITLE_TEXT_SIZE = 12;
    private boolean hasSetLeftContentFromOutSide;
    private boolean hasSetMiddleContentFromOutSide;
    private boolean hasSetRightContentFromOutSide;
    private boolean isMapMode;
    protected FrameLayout mLayout;
    protected Button mLeftButton;
    protected FrameLayout mLeftContent;
    protected ImageView mLeftImageView;
    private View.OnClickListener mLeftListener;
    protected FrameLayout mMiddleContent;
    private View.OnClickListener mMiddleListern;
    protected TextView mMiddleTextView;
    protected RelativeLayout mReLayout;
    protected Button mRightButton;
    protected FrameLayout mRightContent;
    protected ImageView mRightImageView;
    private View.OnClickListener mRightListner;
    protected View mTitleBarDivideLine;

    public BNCommonTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        InterfaceC4712p interfaceC4712pM21163m = C4678c.m21147p().m21163m();
        if (interfaceC4712pM21163m != null) {
            this.isMapMode = interfaceC4712pM21163m.mo21188K();
        }
        initView(context);
        if (this.mLayout == null) {
            return;
        }
        initAttr(context, attributeSet);
    }

    public View getLeftContent() {
        return this.mLeftImageView;
    }

    public View getMiddleContent() {
        return this.mMiddleContent;
    }

    public View getRightContent() {
        return this.mRightContent;
    }

    public void initAttr(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.CommonTitleBar);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.CommonTitleBar_nsdk_backGroundImage);
        if (drawable != null) {
            this.mReLayout.setBackground(drawable);
        }
        boolean z10 = typedArrayObtainStyledAttributes.peekValue(C4662R.styleable.CommonTitleBar_nsdk_rightContentVisible) != null ? typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.CommonTitleBar_nsdk_rightContentVisible, true) : true;
        FrameLayout frameLayout = this.mRightContent;
        if (z10) {
            frameLayout.setVisibility(0);
        } else {
            frameLayout.setVisibility(4);
        }
        this.mMiddleTextView.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.CommonTitleBar_nsdk_middleContentText));
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.CommonTitleBar_nsdk_rightContentImage);
        ImageView imageView = this.mRightImageView;
        if (drawable2 != null) {
            imageView.setImageDrawable(drawable2);
            this.mRightImageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        String string = typedArrayObtainStyledAttributes.getString(C4662R.styleable.CommonTitleBar_nsdk_rightContentText);
        if (TextUtils.isEmpty(string)) {
            int visibility = this.mRightImageView.getVisibility();
            Button button = this.mRightButton;
            if (visibility == 0) {
                button.setVisibility(8);
            } else {
                button.setVisibility(4);
            }
        } else {
            this.mRightButton.setText(string);
            this.mRightButton.setVisibility(0);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.CommonTitleBar_nsdk_leftContentImage);
        if (drawable3 != null) {
            this.mLeftImageView.setImageDrawable(drawable3);
            this.mLeftImageView.setVisibility(0);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(C4662R.styleable.CommonTitleBar_nsdk_leftContentText);
        boolean zIsEmpty = TextUtils.isEmpty(string2);
        Button button2 = this.mLeftButton;
        if (zIsEmpty) {
            button2.setVisibility(8);
        } else {
            button2.setText(string2);
            this.mLeftButton.setVisibility(0);
            this.mLeftImageView.setVisibility(8);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void initView(Context context) {
        if (this.isMapMode) {
            this.mLayout = (FrameLayout) C7080b.m37782a(context, C4662R.layout.nsdk_layout_com_title_bar, this);
        } else {
            this.mLayout = (FrameLayout) C7080b.m37782a(context, C4662R.layout.nsdk_layout_carmode_com_title_bar, this);
        }
        FrameLayout frameLayout = this.mLayout;
        if (frameLayout == null) {
            return;
        }
        this.mReLayout = (RelativeLayout) frameLayout.findViewById(C4662R.id.top_layout);
        ImageView imageView = (ImageView) this.mLayout.findViewById(C4662R.id.left_imageview);
        this.mLeftImageView = imageView;
        if (imageView.getDrawable() != null) {
            this.mLeftImageView.getDrawable().setTint(C7080b.m37796b(C4662R.color.nsdk_titlebar_image_tint_color));
        }
        this.mLeftButton = (Button) this.mLayout.findViewById(C4662R.id.left_button);
        this.mRightImageView = (ImageView) this.mLayout.findViewById(C4662R.id.right_imageview);
        this.mRightButton = (Button) this.mLayout.findViewById(C4662R.id.right_button);
        this.mMiddleContent = (FrameLayout) this.mLayout.findViewById(C4662R.id.middle_content);
        this.mRightContent = (FrameLayout) this.mLayout.findViewById(C4662R.id.right_content);
        this.mLeftContent = (FrameLayout) this.mLayout.findViewById(C4662R.id.left_content);
        this.mTitleBarDivideLine = this.mLayout.findViewById(C4662R.id.title_bar_divide_line);
        this.mLeftButton.setVisibility(8);
        TextView textView = (TextView) this.mLayout.findViewById(C4662R.id.middle_text);
        this.mMiddleTextView = textView;
        textView.setTextColor(JarUtils.getResources().getColor(this.isMapMode ? C4662R.color.bnav_common_titlebar_middle_text : C4662R.color.nsdk_common_carmode_titlebar_text_bg));
    }

    public void setLeftContent(View view) {
        FrameLayout frameLayout = this.mLeftContent;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.mLeftContent.addView(view, new FrameLayout.LayoutParams(-1, -1));
            this.mLeftContent.setOnClickListener(this.mLeftListener);
            this.mLeftContent.setClickable(true);
        }
        this.hasSetRightContentFromOutSide = true;
    }

    public void setLeftContentBackgroud(Drawable drawable) {
        this.mLeftContent.setBackgroundDrawable(drawable);
    }

    public void setLeftContentClickable(boolean z10) {
        this.mLeftContent.setClickable(z10);
    }

    public void setLeftContentVisible(boolean z10) {
        this.mLeftContent.setVisibility(z10 ? 0 : 4);
    }

    public void setLeftEnabled(boolean z10) {
        Button button = this.mLeftButton;
        if (button != null) {
            button.setEnabled(z10);
        }
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setEnabled(z10);
        }
    }

    public void setLeftIcon(Drawable drawable) {
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            this.mLeftImageView.setVisibility(0);
        }
        Button button = this.mLeftButton;
        if (button != null) {
            button.setVisibility(4);
        }
    }

    public void setLeftIconAlpha(float f10) {
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            try {
                imageView.setAlpha(f10);
            } catch (Exception unused) {
            }
        }
    }

    public void setLeftIconBackGround(Drawable drawable) {
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setBackgroundDrawable(drawable);
            this.mLeftImageView.setVisibility(0);
        }
        Button button = this.mLeftButton;
        if (button != null) {
            button.setVisibility(8);
        }
    }

    public void setLeftIconMargin(int i10, int i11, int i12, int i13) {
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.topMargin = i10;
            layoutParams.bottomMargin = i11;
            layoutParams.leftMargin = i12;
            layoutParams.rightMargin = i13;
            this.mLeftImageView.setLayoutParams(layoutParams);
        }
    }

    public void setLeftIconVisible(boolean z10) {
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 4);
        }
    }

    public void setLeftImageViewSrc(Drawable drawable) {
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setLeftOnClickedListener(View.OnClickListener onClickListener) {
        FrameLayout frameLayout = this.mLeftContent;
        if (frameLayout == null) {
            return;
        }
        this.mLeftListener = onClickListener;
        if (this.hasSetLeftContentFromOutSide) {
            frameLayout.setClickable(true);
            this.mLeftContent.setOnClickListener(onClickListener);
            return;
        }
        frameLayout.setClickable(false);
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
        Button button = this.mLeftButton;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }

    public void setLeftText(String str) {
        int iDip2px = ScreenUtil.getInstance().dip2px(8);
        Button button = this.mLeftButton;
        if (button != null) {
            button.setText(str);
            this.mLeftButton.setPadding(iDip2px, 0, iDip2px, 0);
            this.mLeftButton.setVisibility(0);
            this.mLeftContent.setVisibility(0);
        }
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void setLeftTextBackground(Drawable drawable) {
        Button button = this.mLeftButton;
        if (button != null) {
            button.setBackgroundDrawable(drawable);
            this.mLeftButton.setVisibility(0);
        }
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void setLeftTextColor(int i10) {
        Button button = this.mLeftButton;
        if (button != null) {
            button.setTextColor(i10);
            this.mLeftButton.setVisibility(0);
        }
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    public void setLeftTextVisible(boolean z10) {
        Button button = this.mLeftButton;
        if (button != null) {
            button.setVisibility(z10 ? 0 : 4);
        }
    }

    public void setMiddleContenVisible(boolean z10) {
        this.mMiddleContent.setVisibility(z10 ? 0 : 4);
    }

    public void setMiddleContent(View view) {
        FrameLayout frameLayout = this.mMiddleContent;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.mMiddleContent.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
        this.hasSetMiddleContentFromOutSide = true;
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setVisibility(4);
        }
    }

    public void setMiddleContentBackgroud(Drawable drawable) {
        this.mMiddleContent.setBackgroundDrawable(drawable);
    }

    public void setMiddleContentClickable(boolean z10) {
        this.mMiddleContent.setClickable(z10);
    }

    public void setMiddleOnClickedListener(View.OnClickListener onClickListener) {
        this.mMiddleContent.setOnClickListener(onClickListener);
        this.mMiddleContent.setClickable(true);
    }

    public void setMiddleText(int i10) {
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setText(i10);
        }
    }

    public void setMiddleTextColor(int i10) {
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    public void setMiddleTextSize(float f10) {
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setTextSize(f10);
        }
    }

    public void setMiddleTextSizeDP(int i10) {
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setTextSize(1, i10);
        }
    }

    public void setMiddleTextSizePX(int i10) {
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setTextSize(0, i10);
        }
    }

    public void setMiddleTextTypeface(Typeface typeface) {
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    public void setMiddleTextVisible(boolean z10) {
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setRightContent(View view) {
        FrameLayout frameLayout = this.mRightContent;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.mRightContent.addView(view, new FrameLayout.LayoutParams(-1, -1));
            this.mRightContent.setOnClickListener(this.mRightListner);
            this.mRightContent.setClickable(true);
        }
        this.hasSetRightContentFromOutSide = true;
    }

    public void setRightContentBackgroud(Drawable drawable) {
        this.mRightContent.setBackgroundDrawable(drawable);
    }

    public void setRightContentClickable(boolean z10) {
        this.mRightContent.setClickable(z10);
    }

    public void setRightContentVisible(boolean z10) {
        this.mRightContent.setVisibility(z10 ? 0 : 4);
    }

    public void setRightEnabled(boolean z10) {
        Button button = this.mRightButton;
        if (button != null) {
            button.setEnabled(z10);
        }
        ImageView imageView = this.mRightImageView;
        if (imageView != null) {
            imageView.setEnabled(z10);
        }
    }

    public void setRightIcon(Drawable drawable) {
        ImageView imageView = this.mRightImageView;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            this.mRightImageView.setVisibility(0);
        }
        Button button = this.mRightButton;
        if (button != null) {
            button.setVisibility(4);
        }
    }

    public void setRightIconBackGround(Drawable drawable) {
        ImageView imageView = this.mRightImageView;
        if (imageView != null) {
            imageView.setBackgroundDrawable(drawable);
            this.mRightImageView.setVisibility(0);
        }
        Button button = this.mRightButton;
        if (button != null) {
            button.setVisibility(4);
        }
    }

    public void setRightIconVisible(boolean z10) {
        ImageView imageView = this.mRightImageView;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 4);
        }
    }

    public void setRightImgRightMargin(int i10) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRightImageView.getLayoutParams();
        layoutParams.rightMargin = i10;
        this.mRightImageView.setLayoutParams(layoutParams);
    }

    public void setRightOnClickedListener(View.OnClickListener onClickListener) {
        this.mRightListner = onClickListener;
        boolean z10 = this.hasSetRightContentFromOutSide;
        FrameLayout frameLayout = this.mRightContent;
        if (z10) {
            frameLayout.setClickable(true);
            this.mRightContent.setOnClickListener(onClickListener);
            return;
        }
        frameLayout.setClickable(false);
        ImageView imageView = this.mRightImageView;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
        Button button = this.mRightButton;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }

    public void setRightText(String str) {
        Button button = this.mRightButton;
        if (button != null) {
            button.setText(str);
            this.mRightButton.setVisibility(0);
        }
        ImageView imageView = this.mRightImageView;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    public void setRightTextBackground(Drawable drawable) {
        Button button = this.mRightButton;
        if (button != null) {
            button.setBackgroundDrawable(drawable);
            this.mRightButton.setVisibility(0);
        }
        ImageView imageView = this.mRightImageView;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    public void setRightTextColor(int i10) {
        Button button = this.mRightButton;
        if (button != null) {
            button.setTextColor(i10);
            this.mRightButton.setVisibility(0);
        }
        ImageView imageView = this.mRightImageView;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    public void setRightTextMargin(int i10, int i11, int i12, int i13) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRightButton.getLayoutParams();
        layoutParams.leftMargin = i12;
        layoutParams.rightMargin = i13;
        layoutParams.topMargin = i10;
        layoutParams.bottomMargin = i11;
        this.mRightButton.setLayoutParams(layoutParams);
    }

    public void setRightTextSize(float f10) {
        Button button = this.mRightButton;
        if (button != null) {
            button.setTextSize(f10);
        }
    }

    public void setRightTextSizeDP(float f10) {
        Button button = this.mRightButton;
        if (button != null) {
            button.setTextSize(1, f10);
        }
    }

    public void setRightTextVisible(boolean z10) {
        Button button = this.mRightButton;
        if (button != null) {
            button.setVisibility(z10 ? 0 : 4);
        }
    }

    public void setTitleBarBackground(Drawable drawable) {
        this.mReLayout.setBackgroundDrawable(drawable);
    }

    public void setTitleBarBackgroundColor(int i10) {
        this.mReLayout.setBackgroundColor(i10);
    }

    public void setTitleBarDivideLineBackgroudColor(int i10) {
        View view = this.mTitleBarDivideLine;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    public void setTitleBarDivideLineVisibility(int i10) {
        View view = this.mTitleBarDivideLine;
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    public void updateStyle() {
        if (this.isMapMode) {
            ImageView imageView = this.mLeftImageView;
            if (imageView != null) {
                imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_titlebar_ic_back_normal));
            }
            Button button = this.mLeftButton;
            if (button != null) {
                button.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_titlebar_btn_transparent_bg_selector));
            }
            this.mReLayout.setBackgroundColor(C7080b.m37796b(C4662R.color.bnav_common_titlebar_bg));
            ImageView imageView2 = this.mRightImageView;
            if (imageView2 != null) {
                imageView2.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_titlebar_btn_transparent_bg_selector));
            }
            Button button2 = this.mRightButton;
            if (button2 != null) {
                button2.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_titlebar_btn_transparent_bg_selector));
                this.mRightButton.setTextColor(C7080b.m37796b(C4662R.color.bnav_common_titlebar_middle_text));
            }
            TextView textView = this.mMiddleTextView;
            if (textView != null) {
                textView.setTextColor(C7080b.m37796b(C4662R.color.bnav_common_titlebar_middle_text));
            }
        }
    }

    public void setMiddleText(CharSequence charSequence) {
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setRightText(int i10) {
        setRightText(C7080b.m37807g(i10));
    }

    public BNCommonTitleBar(Context context) {
        super(context);
        InterfaceC4712p interfaceC4712pM21163m = C4678c.m21147p().m21163m();
        if (interfaceC4712pM21163m != null) {
            this.isMapMode = interfaceC4712pM21163m.mo21188K();
        }
        initView(context);
    }

    public void setLeftText(int i10) {
        setLeftText(C7080b.m37807g(i10));
    }
}
