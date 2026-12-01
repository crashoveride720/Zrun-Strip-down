package com.baidu.navisdk.p159ui.chargelist.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.BNLinearLayout;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes3.dex */
public final class ChargeListStationLayout extends BNLinearLayout {

    /* JADX INFO: renamed from: a */
    public TextView f31627a;

    /* JADX INFO: renamed from: b */
    public ImageView f31628b;

    public /* synthetic */ ChargeListStationLayout(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final ImageView getStationImg() {
        ImageView imageView = this.f31628b;
        if (imageView != null) {
            return imageView;
        }
        C15526s.m79949m("stationImg");
        return null;
    }

    public final TextView getStationInfo() {
        TextView textView = this.f31627a;
        if (textView != null) {
            return textView;
        }
        C15526s.m79949m("stationInfo");
        return null;
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.bnav_layout_charge_station_layout, (ViewGroup) this, true);
        View viewFindViewById = findViewById(C4662R.id.charge_list_station_info);
        viewFindViewById.getClass();
        setStationInfo((TextView) viewFindViewById);
        View viewFindViewById2 = findViewById(C4662R.id.charge_list_station_img);
        viewFindViewById2.getClass();
        setStationImg((ImageView) viewFindViewById2);
    }

    public final void setStationImg(ImageView imageView) {
        imageView.getClass();
        this.f31628b = imageView;
    }

    public final void setStationInfo(TextView textView) {
        textView.getClass();
        this.f31627a = textView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargeListStationLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChargeListStationLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        initView();
    }
}
