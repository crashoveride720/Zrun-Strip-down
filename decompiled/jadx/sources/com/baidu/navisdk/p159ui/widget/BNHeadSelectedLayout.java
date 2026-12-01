package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes3.dex */
public final class BNHeadSelectedLayout extends BNLinearLayout {
    public TextView headFirstBtn;
    public TextView headSecondBtn;

    public /* synthetic */ BNHeadSelectedLayout(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final TextView getHeadFirstBtn() {
        TextView textView = this.headFirstBtn;
        if (textView != null) {
            return textView;
        }
        C15526s.m79949m("headFirstBtn");
        return null;
    }

    public final TextView getHeadSecondBtn() {
        TextView textView = this.headSecondBtn;
        if (textView != null) {
            return textView;
        }
        C15526s.m79949m("headSecondBtn");
        return null;
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.bnav_layout_charge_head, (ViewGroup) this, true);
        View viewFindViewById = findViewById(C4662R.id.charge_head_first_btn);
        viewFindViewById.getClass();
        setHeadFirstBtn((TextView) viewFindViewById);
        View viewFindViewById2 = findViewById(C4662R.id.charge_head_second_btn);
        viewFindViewById2.getClass();
        setHeadSecondBtn((TextView) viewFindViewById2);
        setScaleX(1.2f);
        setScaleY(1.2f);
    }

    public final void setFirstBtnClickListener(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        getHeadFirstBtn().setOnClickListener(onClickListener);
    }

    public final void setHeadFirstBtn(TextView textView) {
        textView.getClass();
        this.headFirstBtn = textView;
    }

    public final void setHeadSecondBtn(TextView textView) {
        textView.getClass();
        this.headSecondBtn = textView;
    }

    public final void setSecondBtnClickListener(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        getHeadSecondBtn().setOnClickListener(onClickListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNHeadSelectedLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNHeadSelectedLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNHeadSelectedLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        initView();
    }
}
