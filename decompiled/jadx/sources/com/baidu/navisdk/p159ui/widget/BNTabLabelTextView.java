package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.config.ImageDiskCacheStrategy;
import com.baidu.navisdk.imageloader.target.ImageLoaderGifTarget;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class BNTabLabelTextView extends FrameLayout {
    private final ImageView labelIcon;
    private final LinearLayout labelLayout;
    private final TextView labelPartA;
    private final TextView labelPartB;
    private final ImageView labelTagIcon;
    private final TextView labelText;

    public BNTabLabelTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        View viewInflate = LayoutInflater.from(context).inflate(C4662R.layout.bnav_layout_route_tab_label_view, this);
        this.labelIcon = (ImageView) viewInflate.findViewById(C4662R.id.label_icon);
        this.labelTagIcon = (ImageView) viewInflate.findViewById(C4662R.id.label_tag_icon);
        this.labelText = (TextView) viewInflate.findViewById(C4662R.id.label_title);
        this.labelLayout = (LinearLayout) viewInflate.findViewById(C4662R.id.label_layout);
        this.labelPartA = (TextView) viewInflate.findViewById(C4662R.id.label_partA);
        this.labelPartB = (TextView) viewInflate.findViewById(C4662R.id.label_partB);
    }

    public void setBackgroundColor(String str) {
        if (this.labelText.getVisibility() == 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor(str));
            gradientDrawable.setCornerRadius(JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_2dp));
            gradientDrawable.setShape(0);
            this.labelText.setBackground(gradientDrawable);
        }
        if (this.labelLayout.getVisibility() == 0) {
            float dimension = JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_2dp);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(Color.parseColor(str));
            gradientDrawable2.setCornerRadii(new float[]{dimension, dimension, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, dimension, dimension});
            gradientDrawable2.setShape(0);
            this.labelPartA.setBackground(gradientDrawable2);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setStroke(1, Color.parseColor(str));
            gradientDrawable2.setCornerRadii(new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, dimension, dimension, dimension, dimension, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN});
            gradientDrawable3.setShape(0);
            this.labelPartB.setBackground(gradientDrawable3);
        }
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
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("label title = " + str + ", des = " + str2);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            setText(str);
            return;
        }
        this.labelText.setVisibility(8);
        this.labelLayout.setVisibility(0);
        this.labelPartA.setText(str);
        this.labelPartB.setText(str2);
    }

    public void setTextColor(int i10) {
        if (this.labelText.getVisibility() == 0) {
            this.labelText.setTextColor(i10);
        }
        if (this.labelLayout.getVisibility() == 0) {
            this.labelPartA.setTextColor(i10);
            this.labelPartB.setTextColor(i10);
        }
    }

    public void setTextSize(float f10) {
        TextView textView = this.labelText;
        if (textView != null && textView.getVisibility() == 0) {
            this.labelText.setTextSize(1, f10);
        }
        LinearLayout linearLayout = this.labelLayout;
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

    public void setText(String str) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("label title = " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.labelLayout.setVisibility(8);
        this.labelText.setVisibility(0);
        this.labelText.setText(str);
    }

    public BNTabLabelTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public BNTabLabelTextView(Context context) {
        this(context, null);
    }
}
