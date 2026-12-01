package com.baidu.navisdk.p159ui.widget.dialog;

import android.app.Activity;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BNDialog extends DialogC4521a {
    private boolean isFirstBtnHighLight;
    private boolean isSecondBtnHighLight;
    private boolean isSupportDayNight;
    private FrameLayout mContentList;
    private TextView mFirstBtn;
    private boolean mFirstHasText;
    private LinearLayout mLayoutContentList;
    private TextView mMessage;
    private OnNaviClickListener mOnFirstBtnClickListener;
    private OnNaviClickListener mOnSecondBtnClickListener;
    private TextView mSecondBtn;
    private boolean mSecondHasText;
    private TextView mTitleBar;
    private TextView mTitleBarList;
    private LinearLayout mTopContentLayout;

    public interface OnNaviClickListener {
        void onClick();
    }

    public BNDialog(Activity activity) {
        super(activity, C4662R.style.BNDialog);
        this.isSupportDayNight = false;
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_common_dialog, null);
        try {
            setContentView(viewInflate);
            this.mTopContentLayout = (LinearLayout) viewInflate.findViewById(C4662R.id.top_content);
            this.mTitleBar = (TextView) viewInflate.findViewById(C4662R.id.title_bar);
            this.mMessage = (TextView) viewInflate.findViewById(C4662R.id.content_message);
            this.mLayoutContentList = (LinearLayout) findViewById(C4662R.id.layout_list);
            this.mContentList = (FrameLayout) findViewById(C4662R.id.content_list);
            this.mTitleBarList = (TextView) findViewById(C4662R.id.title_bar_list);
            this.mFirstBtn = (TextView) viewInflate.findViewById(C4662R.id.first_btn);
            this.mSecondBtn = (TextView) viewInflate.findViewById(C4662R.id.second_btn);
            this.mFirstBtn.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.dialog.BNDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (BNDialog.this.mOnFirstBtnClickListener != null) {
                        BNDialog.this.mOnFirstBtnClickListener.onClick();
                    }
                    BNDialog.this.dismiss();
                }
            });
            this.mSecondBtn.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.dialog.BNDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (BNDialog.this.mOnSecondBtnClickListener != null) {
                        BNDialog.this.mOnSecondBtnClickListener.onClick();
                    }
                    try {
                        BNDialog.this.dismiss();
                    } catch (Exception unused) {
                    }
                }
            });
            this.mFirstHasText = false;
            this.mSecondHasText = false;
            this.mTitleBar.setVisibility(8);
            this.mMessage.setVisibility(8);
            this.mFirstBtn.setVisibility(8);
            this.mSecondBtn.setVisibility(8);
            setCanceledOnTouchOutside(false);
        } catch (Throwable unused) {
        }
    }

    private void setBtnVisible() {
        boolean z10 = this.mFirstHasText;
        if (!z10 && !this.mSecondHasText) {
            TextView textView = this.mFirstBtn;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.mSecondBtn;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        boolean z11 = this.mSecondHasText;
        if (!z11 && z10) {
            TextView textView3 = this.mFirstBtn;
            if (textView3 != null) {
                textView3.setVisibility(0);
                this.mFirstBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_chang));
            }
            TextView textView4 = this.mSecondBtn;
            if (textView4 != null) {
                textView4.setVisibility(8);
                return;
            }
            return;
        }
        if (!z10 && z11) {
            TextView textView5 = this.mFirstBtn;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            TextView textView6 = this.mSecondBtn;
            if (textView6 != null) {
                textView6.setVisibility(0);
                this.mSecondBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_chang));
                return;
            }
            return;
        }
        if (z10 && z11) {
            TextView textView7 = this.mFirstBtn;
            if (textView7 != null) {
                textView7.setVisibility(0);
                this.mFirstBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_left));
            }
            TextView textView8 = this.mSecondBtn;
            if (textView8 != null) {
                textView8.setVisibility(0);
                this.mSecondBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_right));
            }
        }
    }

    private void updateDayStyle() {
        LinearLayout linearLayout = this.mTopContentLayout;
        if (linearLayout == null || this.mTitleBar == null || this.mMessage == null || this.mFirstBtn == null || this.mSecondBtn == null) {
            return;
        }
        linearLayout.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_common_dialog_top));
        this.mTitleBar.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_color_dialog_content_text));
        this.mMessage.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_color_dialog_content_text));
        if (!this.isFirstBtnHighLight) {
            this.mFirstBtn.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_color_dialog_content_text));
        }
        if (!this.isSecondBtnHighLight) {
            this.mSecondBtn.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_color_dialog_content_text));
        }
        boolean z10 = this.mFirstHasText;
        if (z10 && this.mSecondHasText) {
            this.mFirstBtn.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_common_dialog_left));
            this.mSecondBtn.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_common_dialog_right));
        } else if (!z10 && this.mSecondHasText) {
            this.mSecondBtn.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_common_dialog_chang));
        } else {
            if (!z10 || this.mSecondHasText) {
                return;
            }
            this.mFirstBtn.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_common_dialog_chang));
        }
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.mFirstHasText = false;
        this.mSecondHasText = false;
        super.dismiss();
    }

    public BNDialog enableBackKey(boolean z10) {
        super.setCancelable(z10);
        return this;
    }

    public BNDialog setContentCenter() {
        TextView textView = this.mMessage;
        if (textView != null) {
            textView.setGravity(17);
        }
        return this;
    }

    public BNDialog setContentList(View view) {
        LinearLayout linearLayout = this.mTopContentLayout;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(C7080b.m37796b(C4662R.drawable.transparent));
        }
        LinearLayout linearLayout2 = this.mLayoutContentList;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        FrameLayout frameLayout = this.mContentList;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.mContentList.addView(view);
        }
        return this;
    }

    public BNDialog setContentMessage(String str) {
        if (this.mMessage == null) {
            return this;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.mMessage;
        if (zIsEmpty) {
            textView.setVisibility(8);
            this.mMessage.setText("", TextView.BufferType.SPANNABLE);
            return this;
        }
        textView.setVisibility(0);
        this.mMessage.setText(str, TextView.BufferType.SPANNABLE);
        return this;
    }

    public BNDialog setContentMessageFromActivity(int i10) {
        TextView textView = this.mMessage;
        if (textView != null) {
            textView.setVisibility(0);
            this.mMessage.setText(i10, TextView.BufferType.SPANNABLE);
        }
        return this;
    }

    public BNDialog setFirstBtnEnabled(boolean z10) {
        TextView textView = this.mFirstBtn;
        if (textView != null) {
            textView.setEnabled(z10);
        }
        return this;
    }

    public BNDialog setFirstBtnText(String str) {
        TextView textView = this.mFirstBtn;
        if (textView != null) {
            if (str == null) {
                this.mFirstHasText = false;
                textView.setText("", TextView.BufferType.SPANNABLE);
            } else {
                this.mFirstHasText = true;
                textView.setText(str, TextView.BufferType.SPANNABLE);
            }
            setBtnVisible();
        }
        return this;
    }

    public BNDialog setFirstBtnTextColorHighLight() {
        this.isFirstBtnHighLight = true;
        TextView textView = this.mFirstBtn;
        if (textView != null) {
            textView.setTextColor(-12352272);
        }
        return this;
    }

    public BNDialog setFirstBtnTextFromActivity(int i10) {
        this.mFirstHasText = true;
        this.mFirstBtn.setText(i10, TextView.BufferType.SPANNABLE);
        setBtnVisible();
        return this;
    }

    public BNDialog setListTitleText(String str) {
        LinearLayout linearLayout;
        TextView textView = this.mTitleBarList;
        if (textView != null && (linearLayout = this.mTopContentLayout) != null) {
            if (str == null) {
                textView.setVisibility(8);
                this.mTitleBarList.setText("", TextView.BufferType.SPANNABLE);
            } else {
                linearLayout.setVisibility(8);
                this.mTitleBarList.setVisibility(0);
                this.mTitleBarList.setText(str, TextView.BufferType.SPANNABLE);
            }
            this.mTitleBarList.setTextColor(C7080b.m37796b(C4662R.color.nsdk_navi_dialog_high_light));
            this.mTitleBarList.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_common_dialog_top));
        }
        return this;
    }

    public BNDialog setOnFirstBtnClickListener(OnNaviClickListener onNaviClickListener) {
        this.mOnFirstBtnClickListener = onNaviClickListener;
        return this;
    }

    public BNDialog setOnSecondBtnClickListener(OnNaviClickListener onNaviClickListener) {
        this.mOnSecondBtnClickListener = onNaviClickListener;
        return this;
    }

    public BNDialog setSecondBtnEnabled(boolean z10) {
        TextView textView = this.mSecondBtn;
        if (textView != null) {
            textView.setEnabled(z10);
        }
        return this;
    }

    public BNDialog setSecondBtnText(String str) {
        TextView textView = this.mSecondBtn;
        if (textView != null) {
            if (str == null) {
                this.mSecondHasText = false;
                textView.setText("", TextView.BufferType.SPANNABLE);
            } else {
                this.mSecondHasText = true;
                textView.setText(str, TextView.BufferType.SPANNABLE);
            }
            setBtnVisible();
        }
        return this;
    }

    public BNDialog setSecondBtnTextColorHighLight() {
        this.isSecondBtnHighLight = true;
        TextView textView = this.mSecondBtn;
        if (textView != null) {
            textView.setTextColor(-12352272);
        }
        return this;
    }

    public BNDialog setSecondBtnTextFromActivity(int i10) {
        TextView textView = this.mSecondBtn;
        if (textView != null) {
            this.mSecondHasText = true;
            textView.setText(i10, TextView.BufferType.SPANNABLE);
            setBtnVisible();
        }
        return this;
    }

    public BNDialog setTitleText(String str) {
        TextView textView = this.mTitleBar;
        if (textView != null) {
            if (str == null) {
                textView.setVisibility(8);
                this.mTitleBar.setText("", TextView.BufferType.SPANNABLE);
                return this;
            }
            textView.setVisibility(0);
            this.mTitleBar.setText(str, TextView.BufferType.SPANNABLE);
        }
        return this;
    }

    public BNDialog setTitleTextFromActivity(int i10) {
        TextView textView = this.mTitleBar;
        if (textView != null) {
            textView.setVisibility(0);
            this.mTitleBar.setText(i10, TextView.BufferType.SPANNABLE);
        }
        return this;
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        if (this.isSupportDayNight) {
            updateStyle();
        } else {
            updateDayStyle();
        }
        super.show();
    }

    public void updateStyle() {
        this.isSupportDayNight = true;
        LinearLayout linearLayout = this.mTopContentLayout;
        if (linearLayout == null || this.mTitleBar == null || this.mMessage == null || this.mFirstBtn == null || this.mSecondBtn == null) {
            return;
        }
        linearLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_common_dialog_top));
        this.mTitleBar.setTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_content_text));
        this.mMessage.setTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_content_text));
        this.mFirstBtn.setTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_content_text));
        this.mSecondBtn.setTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_content_text));
        boolean z10 = this.mFirstHasText;
        if (z10 && this.mSecondHasText) {
            this.mFirstBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_left));
            this.mSecondBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_right));
        } else if (!z10 && this.mSecondHasText) {
            this.mSecondBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_chang));
        } else {
            if (!z10 || this.mSecondHasText) {
                return;
            }
            this.mFirstBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_chang));
        }
    }

    public BNDialog setFirstBtnText(Spanned spanned) {
        TextView textView = this.mFirstBtn;
        if (textView != null) {
            if (spanned == null) {
                this.mFirstHasText = false;
                textView.setText("");
            } else {
                this.mFirstHasText = true;
                textView.setText(spanned);
            }
            setBtnVisible();
        }
        return this;
    }

    public BNDialog setSecondBtnText(Spanned spanned) {
        TextView textView = this.mSecondBtn;
        if (textView != null) {
            if (spanned == null) {
                this.mSecondHasText = false;
                textView.setText("");
            } else {
                this.mSecondHasText = true;
                textView.setText(spanned);
            }
            setBtnVisible();
        }
        return this;
    }

    public BNDialog setTitleText(int i10) {
        return setTitleText(JarUtils.getResources().getString(i10));
    }

    public BNDialog setFirstBtnText(boolean z10, String str) {
        TextView textView = this.mFirstBtn;
        if (textView != null) {
            if (str == null) {
                this.mFirstHasText = false;
                textView.setText("", TextView.BufferType.SPANNABLE);
            } else {
                this.mFirstHasText = true;
                textView.setText(str, TextView.BufferType.SPANNABLE);
            }
            setBtnVisible(z10);
        }
        return this;
    }

    public BNDialog setSecondBtnText(boolean z10, String str) {
        TextView textView = this.mSecondBtn;
        if (textView != null) {
            if (str == null) {
                this.mSecondHasText = false;
                textView.setText("", TextView.BufferType.SPANNABLE);
            } else {
                this.mSecondHasText = true;
                textView.setText(str, TextView.BufferType.SPANNABLE);
            }
            setBtnVisible(z10);
        }
        return this;
    }

    public BNDialog setContentMessage(int i10) {
        return setContentMessage(JarUtils.getResources().getString(i10));
    }

    public BNDialog setFirstBtnText(int i10) {
        return setFirstBtnText(JarUtils.getResources().getString(i10));
    }

    public BNDialog setSecondBtnText(int i10) {
        return setSecondBtnText(JarUtils.getResources().getString(i10));
    }

    private void setBtnVisible(boolean z10) {
        boolean z11 = this.mFirstHasText;
        if (!z11 && !this.mSecondHasText) {
            TextView textView = this.mFirstBtn;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.mSecondBtn;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        boolean z12 = this.mSecondHasText;
        if (!z12 && z11) {
            TextView textView3 = this.mFirstBtn;
            if (textView3 != null) {
                textView3.setVisibility(0);
                this.mFirstBtn.setBackgroundDrawable(C7080b.m37802c(C4662R.drawable.nsdk_common_dialog_chang, z10));
            }
            TextView textView4 = this.mSecondBtn;
            if (textView4 != null) {
                textView4.setVisibility(8);
                return;
            }
            return;
        }
        if (!z11 && z12) {
            TextView textView5 = this.mFirstBtn;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            TextView textView6 = this.mSecondBtn;
            if (textView6 != null) {
                textView6.setVisibility(0);
                this.mSecondBtn.setBackgroundDrawable(C7080b.m37802c(C4662R.drawable.nsdk_common_dialog_chang, z10));
                return;
            }
            return;
        }
        if (z11 && z12) {
            TextView textView7 = this.mFirstBtn;
            if (textView7 != null) {
                textView7.setVisibility(0);
                this.mFirstBtn.setBackgroundDrawable(C7080b.m37802c(C4662R.drawable.nsdk_common_dialog_left, z10));
            }
            TextView textView8 = this.mSecondBtn;
            if (textView8 != null) {
                textView8.setVisibility(0);
                this.mSecondBtn.setBackgroundDrawable(C7080b.m37802c(C4662R.drawable.nsdk_common_dialog_right, z10));
            }
        }
    }
}
