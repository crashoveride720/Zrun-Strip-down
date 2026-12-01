package com.baidu.navisdk.module.navifeedback.ugcfee.p130ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class BNaviResultUgcFeeCardView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private TextView f24659a;

    /* JADX INFO: renamed from: b */
    private TextView f24660b;

    /* JADX INFO: renamed from: c */
    private TextView f24661c;

    public BNaviResultUgcFeeCardView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setBackgroundResource(C4662R.drawable.bnav_bg_ugc_fee_card);
        LayoutInflater.from(context).inflate(C4662R.layout.bnav_ugc_fee_card_layout, (ViewGroup) this, true);
        this.f24659a = (TextView) findViewById(C4662R.id.tv_title);
        this.f24660b = (TextView) findViewById(C4662R.id.tv_estimate_fee);
        this.f24661c = (TextView) findViewById(C4662R.id.tv_real_fee);
    }

    public /* synthetic */ BNaviResultUgcFeeCardView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? -1 : i10);
    }

    public BNaviResultUgcFeeCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }
}
