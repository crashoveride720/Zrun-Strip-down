package com.baidu.navisdk.module.routeresultbase.view.support.widgit;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: loaded from: classes2.dex */
public class RouteResultButton extends BNRelativeLayout {

    /* JADX INFO: renamed from: a */
    private int f26024a;

    /* JADX INFO: renamed from: b */
    protected ImageView f26025b;

    /* JADX INFO: renamed from: c */
    protected TextView f26026c;

    /* JADX INFO: renamed from: d */
    protected TextView f26027d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f26028e;

    /* JADX INFO: renamed from: f */
    private Drawable f26029f;

    /* JADX INFO: renamed from: g */
    private int f26030g;

    public RouteResultButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25434a(context, attributeSet, i10);
    }

    /* JADX INFO: renamed from: a */
    private void m25434a(Context context, AttributeSet attributeSet, int i10) {
        ViewGroup.LayoutParams layoutParams;
        LayoutInflater.from(getContext()).inflate(C4662R.layout.nsdk_layout_route_result_pack_up_toolbox_item, (ViewGroup) this, true);
        this.f26025b = (ImageView) findViewById(C4662R.id.toolbox_iv);
        this.f26026c = (TextView) findViewById(C4662R.id.toolbox_label);
        this.f26027d = (TextView) findViewById(C4662R.id.toolbox_tv);
        this.f26028e = (RelativeLayout) findViewById(C4662R.id.toolbox_iv_collection);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.RouteResultButton, i10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.RouteResultButton_nsdk_rrb_icon_width, ScreenUtil.getInstance().dip2px(18));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.RouteResultButton_nsdk_rrb_icon_height, ScreenUtil.getInstance().dip2px(18));
        typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.RouteResultButton_nsdk_icon_src_unusable);
        this.f26029f = typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.RouteResultButton_nsdk_icon_src_normal);
        typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.RouteResultButton_nsdk_icon_src_selected);
        int i11 = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.RouteResultButton_nsdk_rrb_icon_scaleType, 0);
        ImageView imageView = this.f26025b;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = dimensionPixelSize2;
                layoutParams2.width = dimensionPixelSize;
                this.f26025b.setLayoutParams(layoutParams2);
            }
            Drawable drawable = this.f26029f;
            if (drawable != null) {
                this.f26025b.setImageDrawable(drawable);
            }
            if (i11 != 1) {
                ImageView imageView2 = this.f26025b;
                if (i11 != 2) {
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                } else {
                    imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
            } else {
                this.f26025b.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }
        RelativeLayout relativeLayout = this.f26028e;
        if (relativeLayout != null && (layoutParams = relativeLayout.getLayoutParams()) != null) {
            layoutParams.height = dimensionPixelSize2;
            layoutParams.width = dimensionPixelSize;
            this.f26028e.setLayoutParams(layoutParams);
        }
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.RouteResultButton_nsdk_label_size, ScreenUtil.getInstance().dip2px(6));
        int color = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.RouteResultButton_nsdk_label_text_color, context.getResources().getColor(C4662R.color.nsdk_route_yellow_banner_text_white));
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(C4662R.styleable.RouteResultButton_nsdk_label_background);
        TextView textView = this.f26026c;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = dimensionPixelSize3;
                layoutParams3.width = dimensionPixelSize3;
                this.f26026c.setLayoutParams(layoutParams3);
            }
            if (drawable2 != null) {
                this.f26026c.setBackgroundDrawable(drawable2);
            }
            this.f26026c.setTextColor(color);
        }
        String string = typedArrayObtainStyledAttributes.getString(C4662R.styleable.RouteResultButton_nsdk_rrb_title_text);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.RouteResultButton_nsdk_rrb_title_width, -1);
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.RouteResultButton_nsdk_title_height, -1);
        typedArrayObtainStyledAttributes.getColor(C4662R.styleable.RouteResultButton_nsdk_title_text_color_unusable, context.getResources().getColor(C4662R.color.nsdk_route_yellow_banner_text_black));
        this.f26030g = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.RouteResultButton_nsdk_title_text_color_normal, context.getResources().getColor(C4662R.color.nsdk_route_yellow_banner_text_black));
        typedArrayObtainStyledAttributes.getColor(C4662R.styleable.RouteResultButton_nsdk_title_text_color_selected, context.getResources().getColor(C4662R.color.nsdk_end_remind_btn_bg_border_color));
        int dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.RouteResultButton_nsdk_title_text_size, ScreenUtil.getInstance().dip2px(5));
        int dimensionPixelSize7 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.RouteResultButton_nsdk_title_margin_icon, 0);
        TextView textView2 = this.f26027d;
        if (textView2 != null) {
            if (textView2.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f26027d.getLayoutParams();
                if (dimensionPixelSize5 <= 0) {
                    dimensionPixelSize5 = -2;
                }
                if (dimensionPixelSize4 <= 0) {
                    dimensionPixelSize4 = -2;
                }
                layoutParams4.height = dimensionPixelSize5;
                layoutParams4.width = dimensionPixelSize4;
                layoutParams4.topMargin = dimensionPixelSize7;
                this.f26027d.setLayoutParams(layoutParams4);
            }
            this.f26027d.setTextSize(0, dimensionPixelSize6);
            this.f26027d.setTextColor(this.f26030g);
            boolean zIsEmpty = TextUtils.isEmpty(string);
            TextView textView3 = this.f26027d;
            if (zIsEmpty) {
                textView3.setVisibility(8);
            } else {
                textView3.setText(string);
                this.f26027d.setVisibility(0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getStatus() {
        return this.f26024a;
    }

    public void setIconDrawable(Drawable drawable) {
        ImageView imageView = this.f26025b;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setIconVisibility(int i10) {
        ImageView imageView = this.f26025b;
        if (imageView != null) {
            imageView.setVisibility(i10);
        }
    }

    public void setLabelBackground(Drawable drawable) {
        TextView textView = this.f26026c;
        if (textView != null) {
            textView.setBackgroundDrawable(drawable);
        }
    }

    public void setLabelText(String str) {
        TextView textView = this.f26026c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setLabelVisibility(int i10) {
        TextView textView = this.f26026c;
        if (textView != null) {
            textView.setVisibility(i10);
        }
    }

    public void setTitleText(String str) {
        TextView textView = this.f26027d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTitleVisibility(int i10) {
        TextView textView = this.f26027d;
        if (textView != null) {
            textView.setVisibility(i10);
        }
    }

    public RouteResultButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
