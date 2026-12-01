package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BNMapTitleBar extends FrameLayout {
    protected static final int MAP_TITLE_TEXT_COLOR = -16777216;
    protected View mLayout;
    protected ImageView mLeftImageView;
    protected TextView mMiddleTextView;
    protected ImageView mRightImageView;

    public BNMapTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        RelativeLayout relativeLayout = (RelativeLayout) JarUtils.inflate(context, C4662R.layout.nsdk_com_map_title_bar, null);
        this.mLayout = relativeLayout;
        addView(relativeLayout);
        initView(context);
    }

    private void initView(Context context) {
        this.mRightImageView = (ImageView) this.mLayout.findViewById(C4662R.id.right_imageview);
        this.mLeftImageView = (ImageView) this.mLayout.findViewById(C4662R.id.left_imageview);
        this.mMiddleTextView = (TextView) this.mLayout.findViewById(C4662R.id.middle_text);
    }

    public void onUpdateStyle(boolean z10) {
    }

    public void setLeftButtonBackground(Drawable drawable) {
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setBackgroundDrawable(drawable);
        }
    }

    public void setLeftButtonVisible(boolean z10) {
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setLeftOnClickedListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.mLeftImageView;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setMiddleText(String str) {
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setMiddleTextColor(int i10) {
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    public void setMiddleTextVisible(boolean z10) {
        TextView textView = this.mMiddleTextView;
        if (textView != null) {
            textView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setRightButtonBackground(Drawable drawable) {
        ImageView imageView = this.mRightImageView;
        if (imageView != null) {
            imageView.setBackgroundDrawable(drawable);
            this.mRightImageView.setVisibility(0);
        }
    }

    public void setRightButtonVisible(boolean z10) {
        ImageView imageView = this.mRightImageView;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setRightOnClickedListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.mRightImageView;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            this.mRightImageView.setVisibility(0);
        }
    }

    public void setMiddleText(int i10) {
        setMiddleText(C7080b.m37807g(i10));
    }

    public BNMapTitleBar(Context context) {
        super(context);
    }
}
