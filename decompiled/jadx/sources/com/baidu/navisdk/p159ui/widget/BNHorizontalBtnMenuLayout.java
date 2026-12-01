package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class BNHorizontalBtnMenuLayout extends LinearLayout {
    private CharSequence[] mContents;
    private int mDefaultTxtColor;
    private int[] mSelectedDrawableId;
    private int mSelectedTxtColor;
    private int mTextSize;
    private int[] mUnselectedDrawableId;

    public interface OnClickButtonListener {
        void onClickButton(int i10, View view);
    }

    public BNHorizontalBtnMenuLayout(Context context) {
        super(context);
        this.mDefaultTxtColor = -1;
        this.mSelectedTxtColor = -1;
        this.mTextSize = -1;
    }

    public BNHorizontalBtnMenuLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDefaultTxtColor = -1;
        this.mSelectedTxtColor = -1;
        this.mTextSize = -1;
    }

    public BNHorizontalBtnMenuLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mDefaultTxtColor = -1;
        this.mSelectedTxtColor = -1;
        this.mTextSize = -1;
    }

    public BNHorizontalBtnMenuLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mDefaultTxtColor = -1;
        this.mSelectedTxtColor = -1;
        this.mTextSize = -1;
    }
}
