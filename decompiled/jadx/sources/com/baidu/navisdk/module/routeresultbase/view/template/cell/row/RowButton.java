package com.baidu.navisdk.module.routeresultbase.view.template.cell.row;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class RowButton extends RelativeLayout {

    /* JADX INFO: renamed from: e */
    private static final int f26088e = ScreenUtil.getInstance().dip2px(19);

    /* JADX INFO: renamed from: f */
    private static final int f26089f = ScreenUtil.getInstance().dip2px(19);

    /* JADX INFO: renamed from: g */
    private static final int f26090g = ScreenUtil.getInstance().dip2px(7);

    /* JADX INFO: renamed from: h */
    private static final int f26091h = ScreenUtil.getInstance().dip2px(7);

    /* JADX INFO: renamed from: a */
    private ImageView f26092a;

    /* JADX INFO: renamed from: b */
    private TextView f26093b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f26094c;

    /* JADX INFO: renamed from: d */
    private int f26095d;

    public RowButton(Context context) {
        super(context);
        m25452a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25452a(Context context) {
        View.inflate(context, C4662R.layout.nsdk_layout_rr_dynamic_card_row_button, this);
        this.f26092a = (ImageView) findViewById(C4662R.id.button_left_image);
        this.f26093b = (TextView) findViewById(C4662R.id.button_text);
        this.f26094c = (LinearLayout) findViewById(C4662R.id.mid_layout);
    }

    public ImageView getImage() {
        return this.f26092a;
    }

    public int getType() {
        return this.f26095d;
    }

    public void setImageColorFilter(int i10) {
        ImageView imageView = this.f26092a;
        if (imageView != null) {
            imageView.setColorFilter(i10);
        }
    }

    public void setText(CharSequence charSequence) {
        TextView textView = this.f26093b;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        this.f26093b.setText(charSequence);
    }

    public void setTextColor(int i10) {
        TextView textView = this.f26093b;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    public void setType(int i10) {
        this.f26095d = i10;
        if (i10 == 1) {
            setPadding(f26088e, f26090g, f26089f, f26091h);
        } else {
            setPadding(0, 0, 0, 0);
        }
        if (i10 == 6) {
            findViewById(C4662R.id.button_video).setVisibility(0);
            findViewById(C4662R.id.button_panorama).setVisibility(8);
            findViewById(C4662R.id.button_normal).setVisibility(8);
            this.f26092a = (ImageView) findViewById(C4662R.id.video_bg_image);
            this.f26093b = null;
            return;
        }
        if (i10 == 7) {
            findViewById(C4662R.id.button_video).setVisibility(8);
            findViewById(C4662R.id.button_panorama).setVisibility(0);
            findViewById(C4662R.id.button_normal).setVisibility(8);
            this.f26092a = (ImageView) findViewById(C4662R.id.panorama_bg_image);
            this.f26093b = (TextView) findViewById(C4662R.id.panorama_text);
            return;
        }
        findViewById(C4662R.id.button_video).setVisibility(8);
        findViewById(C4662R.id.button_panorama).setVisibility(8);
        findViewById(C4662R.id.button_normal).setVisibility(0);
        this.f26093b = (TextView) findViewById(C4662R.id.button_text);
        if (i10 == 3) {
            findViewById(C4662R.id.button_left_image).setVisibility(8);
            findViewById(C4662R.id.button_bottom_image).setVisibility(8);
            this.f26092a = (ImageView) findViewById(C4662R.id.button_top_image);
            this.f26093b.setTextSize(1, 12.0f);
            this.f26093b.setCompoundDrawables(null, null, null, null);
            return;
        }
        if (i10 == 5) {
            findViewById(C4662R.id.button_left_image).setVisibility(8);
            findViewById(C4662R.id.button_top_image).setVisibility(8);
            this.f26092a = (ImageView) findViewById(C4662R.id.button_bottom_image);
            this.f26093b.setTextSize(1, 15.0f);
            this.f26093b.setCompoundDrawables(null, null, null, null);
            return;
        }
        if (i10 != 2) {
            findViewById(C4662R.id.button_top_image).setVisibility(8);
            findViewById(C4662R.id.button_bottom_image).setVisibility(8);
            this.f26092a = (ImageView) findViewById(C4662R.id.button_left_image);
            this.f26093b.setTextSize(1, 12.0f);
            this.f26093b.setCompoundDrawables(null, null, null, null);
            return;
        }
        findViewById(C4662R.id.button_top_image).setVisibility(8);
        findViewById(C4662R.id.button_bottom_image).setVisibility(8);
        this.f26092a = (ImageView) findViewById(C4662R.id.button_left_image);
        Drawable drawable = JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_card_button_right_arrow);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        this.f26094c.setLayoutParams(layoutParams);
        this.f26093b.setTextColor(Color.parseColor("#999999"));
        this.f26093b.setCompoundDrawables(null, null, drawable, null);
        this.f26093b.setTextSize(1, 13.0f);
    }

    public RowButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25452a(context);
    }

    public RowButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25452a(context);
    }
}
