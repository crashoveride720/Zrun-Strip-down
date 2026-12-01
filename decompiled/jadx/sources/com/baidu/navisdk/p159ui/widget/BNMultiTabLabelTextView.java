package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.config.ImageDiskCacheStrategy;
import com.baidu.navisdk.imageloader.target.ImageLoaderGifTarget;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: loaded from: classes3.dex */
public class BNMultiTabLabelTextView extends BNRelativeLayout {
    protected ImageView labelIcon;
    protected LinearLayout labelLayout2;
    private View labelLine;
    protected TextView labelPartA;
    protected TextView labelPartB;
    protected ImageView labelTagIcon;
    protected TextView labelText;

    public BNMultiTabLabelTextView(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        LayoutInflater.from(context).inflate(layoutId(), (ViewGroup) this, true);
        initView();
    }

    private void initView() {
        this.labelIcon = (ImageView) findViewById(C4662R.id.label_icon);
        this.labelTagIcon = (ImageView) findViewById(C4662R.id.label_tag_icon);
        this.labelText = (TextView) findViewById(C4662R.id.label_title);
        this.labelLayout2 = (LinearLayout) findViewById(C4662R.id.label_layout2);
        this.labelPartA = (TextView) findViewById(C4662R.id.label_partA);
        this.labelPartB = (TextView) findViewById(C4662R.id.label_partB);
        this.labelLine = findViewById(C4662R.id.label_line);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0075  */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    public int getLabelWidth(String str, String str2) {
        float fMeasureText;
        int iDip2px = this.labelTagIcon.getVisibility() == 0 ? ScreenUtil.getInstance().dip2px(16) : 0;
        if (TextUtils.isEmpty(str)) {
            return iDip2px;
        }
        if (this.labelText.getVisibility() != 0) {
            if (this.labelLayout2.getVisibility() == 0) {
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                TextView textView = this.labelPartA;
                if (zIsEmpty) {
                    fMeasureText = textView.getPaint().measureText(str);
                } else {
                    fMeasureText = textView.getPaint().measureText(str + "·") + this.labelPartB.getPaint().measureText(str2);
                }
            }
            if (this.labelLine.getVisibility() == 0) {
                return iDip2px + ScreenUtil.getInstance().dip2px(5);
            }
            return iDip2px;
        }
        fMeasureText = this.labelText.getPaint().measureText(str);
        iDip2px = (int) fMeasureText;
        if (this.labelLine.getVisibility() == 0) {
            return iDip2px + ScreenUtil.getInstance().dip2px(5);
        }
        return iDip2px;
    }

    public int layoutId() {
        return C4662R.layout.bnav_layout_route_multi_tab_label_view;
    }

    public void setLabelIcon(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        ImageView imageView = this.labelIcon;
        if (zIsEmpty) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            ImageLoader.with(getContext()).load(str).into(this.labelIcon);
        }
    }

    public void setLabelLineVisible(boolean z10) {
        this.labelLine.setVisibility(z10 ? 0 : 8);
    }

    public void setLabelTagIcon(int i10, String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        ImageView imageView = this.labelTagIcon;
        if (zIsEmpty) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        if (i10 == -1) {
            ImageLoader.with(getContext()).load(str).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).into(this.labelTagIcon);
        } else if (i10 == 0) {
            ImageLoader.with(getContext()).load(str).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).into(new ImageLoaderGifTarget(this.labelTagIcon, 0));
        } else {
            ImageLoader.with(getContext()).load(str).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).into(new ImageLoaderGifTarget(this.labelTagIcon, i10));
        }
    }

    public void setText(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            setText(str);
            return;
        }
        this.labelText.setVisibility(8);
        this.labelLayout2.setVisibility(0);
        this.labelPartA.setText(str + "·");
        this.labelPartB.setText(str2);
    }

    public void setTextBold(boolean z10) {
        TextView textView = this.labelText;
        if (textView != null && textView.getVisibility() == 0) {
            this.labelText.setTypeface(z10 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        }
        LinearLayout linearLayout = this.labelLayout2;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        TextView textView2 = this.labelPartA;
        if (textView2 != null) {
            textView2.setTypeface(z10 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        }
        TextView textView3 = this.labelPartB;
        if (textView3 != null) {
            textView3.setTypeface(z10 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        }
    }

    public void setTextColor(int i10) {
        if (this.labelText.getVisibility() == 0) {
            this.labelText.setTextColor(i10);
        }
        this.labelLine.setBackgroundTintList(ColorStateList.valueOf(i10));
        if (this.labelLayout2.getVisibility() == 0) {
            this.labelPartA.setTextColor(i10);
            this.labelPartB.setTextColor(i10);
            this.labelPartB.setAlpha(0.7f);
        }
    }

    public void setTextSize(float f10) {
        TextView textView = this.labelText;
        if (textView != null && textView.getVisibility() == 0) {
            this.labelText.setTextSize(1, f10);
        }
        LinearLayout linearLayout = this.labelLayout2;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        TextView textView2 = this.labelPartA;
        if (textView2 != null) {
            textView2.setTextSize(1, f10);
        }
        TextView textView3 = this.labelPartB;
        if (textView3 != null) {
            textView3.setTextSize(1, f10);
        }
    }

    public BNMultiTabLabelTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public BNMultiTabLabelTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context);
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.labelLayout2.setVisibility(8);
        this.labelText.setVisibility(0);
        this.labelText.setText(str);
    }
}
