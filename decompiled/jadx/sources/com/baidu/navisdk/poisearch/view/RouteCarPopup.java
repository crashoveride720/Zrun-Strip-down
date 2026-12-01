package com.baidu.navisdk.poisearch.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: loaded from: classes2.dex */
public class RouteCarPopup extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private final Context f26433a;

    /* JADX INFO: renamed from: b */
    private TextView f26434b;

    /* JADX INFO: renamed from: c */
    private TextView f26435c;

    /* JADX INFO: renamed from: d */
    private TextView f26436d;

    /* JADX INFO: renamed from: e */
    private TextView f26437e;

    /* JADX INFO: renamed from: f */
    private ImageView f26438f;

    /* JADX INFO: renamed from: g */
    private RelativeLayout f26439g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f26440h;

    /* JADX INFO: renamed from: i */
    private View f26441i;

    @SuppressLint({"NewApi"})
    public RouteCarPopup(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f26433a = context;
        m26091a();
    }

    /* JADX INFO: renamed from: a */
    private void m26091a() {
        ((LayoutInflater) this.f26433a.getSystemService("layout_inflater")).inflate(C4662R.layout.nsdk_layout_route_result_pop, this);
        this.f26434b = (TextView) findViewById(C4662R.id.poi_name);
        this.f26435c = (TextView) findViewById(C4662R.id.route_cost);
        this.f26436d = (TextView) findViewById(C4662R.id.shop_open_time);
        this.f26437e = (TextView) findViewById(C4662R.id.set_waypoint_txt);
        this.f26438f = (ImageView) findViewById(C4662R.id.set_waypoint_img);
        this.f26439g = (RelativeLayout) findViewById(C4662R.id.left_content);
        this.f26440h = (RelativeLayout) findViewById(C4662R.id.right_content);
        this.f26441i = findViewById(C4662R.id.pin_placeholder);
    }

    public int getLeftContentHeight() {
        return this.f26439g.getMeasuredHeight();
    }

    public Bundle getLeftContentSizeBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("l", 0);
        bundle.putInt("r", getLeftContentWidth());
        bundle.putInt(C11807bt.f67031aO, getLeftContentHeight() + getPinPlaceHolderHeight());
        bundle.putInt("b", getPinPlaceHolderHeight());
        return bundle;
    }

    public int getLeftContentWidth() {
        return this.f26439g.getMeasuredWidth();
    }

    public int getPinPlaceHolderHeight() {
        return this.f26441i.getMeasuredHeight();
    }

    public int getRightContentHeight() {
        return this.f26440h.getMeasuredHeight();
    }

    public Bundle getRightContentSizeBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("l", getLeftContentWidth());
        bundle.putInt("r", getLeftContentWidth() + getRightContentWidth());
        bundle.putInt(C11807bt.f67031aO, getRightContentHeight() + getPinPlaceHolderHeight());
        bundle.putInt("b", getPinPlaceHolderHeight());
        return bundle;
    }

    public int getRightContentWidth() {
        return this.f26440h.getMeasuredWidth();
    }

    public void setPinPlaceholderHeight(int i10) {
        ViewGroup.LayoutParams layoutParams = this.f26441i.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, i10);
        }
        layoutParams.height = i10;
        this.f26441i.setLayoutParams(layoutParams);
    }

    public void setPoiInfo(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.f26435c;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            this.f26435c.setVisibility(0);
        }
    }

    public void setPoiName(String str) {
        this.f26434b.setText(str);
    }

    public void setRightBtnBackgroundDrawable(int i10) {
        this.f26440h.setBackgroundDrawable(getResources().getDrawable(i10));
    }

    public void setRightBtnDrawable(int i10) {
        this.f26438f.setImageDrawable(getResources().getDrawable(i10));
    }

    public void setShopOpenTime(String str) {
        int i10;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.f26436d;
        if (zIsEmpty) {
            textView.setVisibility(8);
            i10 = 56;
        } else {
            textView.setText(Html.fromHtml(str));
            this.f26436d.setVisibility(0);
            i10 = 74;
        }
        RelativeLayout relativeLayout = this.f26439g;
        if (relativeLayout != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.height = ScreenUtil.getInstance().dip2px(i10);
            this.f26439g.setLayoutParams(layoutParams);
        }
    }

    public RouteCarPopup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RouteCarPopup(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public void m26092a(String str, int i10) {
        this.f26437e.setText(str);
        this.f26437e.setTextColor(i10);
    }
}
