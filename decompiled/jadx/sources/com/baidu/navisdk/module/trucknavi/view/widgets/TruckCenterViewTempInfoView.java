package com.baidu.navisdk.module.trucknavi.view.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.trucknavi.C5347c;
import com.baidu.navisdk.p159ui.widget.BNLinearLayout;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class TruckCenterViewTempInfoView extends BNLinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private TextView f26183a;

    /* JADX INFO: renamed from: b */
    private TextView f26184b;

    /* JADX INFO: renamed from: c */
    private View f26185c;

    /* JADX INFO: renamed from: d */
    private View f26186d;

    /* JADX INFO: renamed from: e */
    private View.OnClickListener f26187e;

    /* JADX INFO: renamed from: f */
    private View.OnClickListener f26188f;

    public TruckCenterViewTempInfoView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        initView();
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.truck_layout_center_view_height_panel, (ViewGroup) this, true);
        this.f26185c = findViewById(C4662R.id.truck_limit_temp_height_button);
        this.f26186d = findViewById(C4662R.id.truck_limit_temp_weight_button);
        this.f26183a = (TextView) findViewById(C4662R.id.tv_height_value);
        this.f26184b = (TextView) findViewById(C4662R.id.tv_weight_value);
        this.f26185c.setOnClickListener(this);
        this.f26186d.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        int id2 = view.getId();
        if (id2 == C4662R.id.truck_limit_temp_height_button) {
            View.OnClickListener onClickListener2 = this.f26187e;
            if (onClickListener2 != null) {
                onClickListener2.onClick(view);
                return;
            }
            return;
        }
        if (id2 != C4662R.id.truck_limit_temp_weight_button || (onClickListener = this.f26188f) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    public void setHeight(float f10) {
        TextView textView = this.f26183a;
        if (textView != null) {
            textView.setText(String.valueOf(C5347c.m25521a(f10)));
        }
    }

    public void setHeightButtonClickListener(View.OnClickListener onClickListener) {
        this.f26187e = onClickListener;
    }

    public void setWeight(float f10) {
        if (this.f26184b != null) {
            String strM25521a = C5347c.m25521a(f10);
            this.f26184b.setText(strM25521a);
            this.f26184b.setTextSize(0, strM25521a.contains(".") ? JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_10dp) : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_12dp));
        }
    }

    public void setWeightButtonClickListener(View.OnClickListener onClickListener) {
        this.f26188f = onClickListener;
    }

    public TruckCenterViewTempInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
