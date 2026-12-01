package com.baidu.navisdk.p159ui.widget;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BNBaseDialog extends DialogC4521a {
    protected boolean isSupportDayNight;
    private final Activity mActivity;
    private FrameLayout mContent;
    private TextView mFirstBtn;
    private boolean mFirstHasText;
    private OnNaviClickListener mOnFirstBtnClickListener;
    private OnNaviClickListener mOnSecondBtnClickListener;
    private TextView mSecondBtn;
    private boolean mSecondHasText;
    private TextView mTitleBar;
    private LinearLayout mTopContentLayout;

    public interface OnNaviClickListener {
        void onClick();
    }

    public BNBaseDialog(Activity activity) {
        super(activity, C4662R.style.BNDialog);
        this.isSupportDayNight = false;
        this.mActivity = activity;
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_dialog, null);
        setContentView(viewInflate);
        this.mTopContentLayout = (LinearLayout) viewInflate.findViewById(C4662R.id.top_content);
        this.mTitleBar = (TextView) viewInflate.findViewById(C4662R.id.title_bar);
        this.mContent = (FrameLayout) viewInflate.findViewById(C4662R.id.content);
        this.mFirstBtn = (TextView) viewInflate.findViewById(C4662R.id.first_btn);
        this.mSecondBtn = (TextView) viewInflate.findViewById(C4662R.id.second_btn);
        this.mFirstBtn.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNBaseDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BNBaseDialog.this.mOnFirstBtnClickListener != null) {
                    BNBaseDialog.this.mOnFirstBtnClickListener.onClick();
                }
                BNBaseDialog.this.dismiss();
            }
        });
        this.mSecondBtn.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNBaseDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BNBaseDialog.this.mOnSecondBtnClickListener != null) {
                    BNBaseDialog.this.mOnSecondBtnClickListener.onClick();
                }
                BNBaseDialog.this.dismiss();
            }
        });
        this.mFirstHasText = false;
        this.mSecondHasText = false;
        this.mTitleBar.setVisibility(8);
        this.mFirstBtn.setVisibility(8);
        this.mSecondBtn.setVisibility(8);
        setCanceledOnTouchOutside(false);
        updateDayStyle();
    }

    private void setBtnVisible() {
        boolean z10 = this.mFirstHasText;
        if (!z10 && !this.mSecondHasText) {
            this.mFirstBtn.setVisibility(8);
            this.mSecondBtn.setVisibility(8);
            return;
        }
        boolean z11 = this.mSecondHasText;
        if (!z11 && z10) {
            this.mFirstBtn.setVisibility(0);
            this.mSecondBtn.setVisibility(8);
            this.mFirstBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_chang));
        } else if (!z10 && z11) {
            this.mFirstBtn.setVisibility(8);
            this.mSecondBtn.setVisibility(0);
            this.mSecondBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_chang));
        } else if (z10 && z11) {
            this.mFirstBtn.setVisibility(0);
            this.mSecondBtn.setVisibility(0);
            this.mFirstBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_left));
            this.mSecondBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_right));
        }
    }

    private void updateDayStyle() {
        this.mTopContentLayout.setBackground(C7080b.m37802c(C4662R.drawable.nsdk_drawable_common_dialog_top, true));
        this.mTitleBar.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_common_color_dialog_content_text));
        boolean z10 = this.mFirstHasText;
        if (z10 && this.mSecondHasText) {
            this.mFirstBtn.setBackground(C7080b.m37802c(C4662R.drawable.nsdk_common_dialog_left, true));
            this.mSecondBtn.setBackground(C7080b.m37802c(C4662R.drawable.nsdk_common_dialog_right, true));
        } else if (!z10 && this.mSecondHasText) {
            this.mSecondBtn.setBackground(C7080b.m37802c(C4662R.drawable.nsdk_common_dialog_chang, true));
        } else {
            if (this.mSecondHasText || !z10) {
                return;
            }
            this.mFirstBtn.setBackground(C7080b.m37802c(C4662R.drawable.nsdk_common_dialog_chang, true));
        }
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
    }

    public BNBaseDialog enableBackKey(boolean z10) {
        super.setCancelable(z10);
        return this;
    }

    public BNBaseDialog setContent(View view) {
        FrameLayout frameLayout = this.mContent;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.mContent.addView(view);
        }
        return this;
    }

    public BNBaseDialog setContentHeight(int i10) {
        ViewGroup.LayoutParams layoutParams = this.mContent.getLayoutParams();
        layoutParams.height = i10;
        this.mContent.setLayoutParams(layoutParams);
        return this;
    }

    public BNBaseDialog setContentWidth(int i10) {
        ViewGroup.LayoutParams layoutParams = this.mContent.getLayoutParams();
        layoutParams.width = i10;
        this.mContent.setLayoutParams(layoutParams);
        return this;
    }

    public BNBaseDialog setFirstBtnEnabled(boolean z10) {
        this.mFirstBtn.setEnabled(z10);
        return this;
    }

    public BNBaseDialog setFirstBtnText(String str) {
        if (str == null) {
            this.mFirstHasText = false;
            this.mFirstBtn.setText("", TextView.BufferType.SPANNABLE);
        } else {
            this.mFirstHasText = true;
            this.mFirstBtn.setText(str, TextView.BufferType.SPANNABLE);
        }
        setBtnVisible();
        this.mFirstBtn.setTextColor(C7080b.m37796b(C4662R.color.nsdk_common_color_dialog_other_btn_text));
        return this;
    }

    public BNBaseDialog setFirstBtnTextColor(int i10) {
        this.mFirstBtn.setTextColor(i10);
        return this;
    }

    public BNBaseDialog setOnFirstBtnClickListener(OnNaviClickListener onNaviClickListener) {
        this.mOnFirstBtnClickListener = onNaviClickListener;
        return this;
    }

    public BNBaseDialog setOnSecondBtnClickListener(OnNaviClickListener onNaviClickListener) {
        this.mOnSecondBtnClickListener = onNaviClickListener;
        return this;
    }

    public BNBaseDialog setSecondBtnEnabled(boolean z10) {
        this.mSecondBtn.setEnabled(z10);
        return this;
    }

    public BNBaseDialog setSecondBtnText(String str) {
        if (str == null) {
            this.mSecondHasText = false;
            this.mSecondBtn.setText("", TextView.BufferType.SPANNABLE);
        } else {
            this.mSecondHasText = true;
            this.mSecondBtn.setText(str, TextView.BufferType.SPANNABLE);
        }
        setBtnVisible();
        this.mSecondBtn.setTextColor(C7080b.m37796b(C4662R.color.nsdk_common_color_dialog_other_btn_text));
        return this;
    }

    public BNBaseDialog setSecondBtnTextColor(int i10) {
        this.mSecondBtn.setTextColor(i10);
        return this;
    }

    public BNBaseDialog setTitleText(String str) {
        TextView textView = this.mTitleBar;
        if (str == null) {
            textView.setVisibility(8);
            this.mTitleBar.setText("", TextView.BufferType.SPANNABLE);
            return this;
        }
        textView.setVisibility(0);
        this.mTitleBar.setText(str, TextView.BufferType.SPANNABLE);
        return this;
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        if (this.mActivity.isInPictureInPictureMode()) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38104a("in pip mode, not show");
                return;
            }
            return;
        }
        if (this.isSupportDayNight) {
            updateStyle();
        } else {
            updateDayStyle();
        }
        try {
            super.show();
        } catch (Exception unused) {
        }
    }

    public void updateStyle() {
        this.isSupportDayNight = true;
        this.mTopContentLayout.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_drawable_common_dialog_top));
        this.mTitleBar.setTextColor(C7080b.m37796b(C4662R.color.nsdk_common_color_dialog_content_text));
        boolean z10 = this.mFirstHasText;
        if (z10 && this.mSecondHasText) {
            this.mFirstBtn.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_left));
            this.mSecondBtn.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_right));
        } else if (!z10 && this.mSecondHasText) {
            this.mSecondBtn.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_chang));
        } else {
            if (this.mSecondHasText || !z10) {
                return;
            }
            this.mFirstBtn.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_chang));
        }
    }
}
