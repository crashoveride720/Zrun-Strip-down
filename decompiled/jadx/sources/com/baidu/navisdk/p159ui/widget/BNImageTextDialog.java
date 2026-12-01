package com.baidu.navisdk.p159ui.widget;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BNImageTextDialog extends DialogC4521a implements DialogInterface.OnDismissListener {
    private boolean isSupportDayNight;
    private final Activity mActivity;
    private int mAutoHideTime;
    private LinearLayout mContentLayout;
    private TextView mFirstBtn;
    private boolean mFirstHasText;
    private Runnable mHideRunnable;
    private TextView mMessage;
    private OnNaviClickListener mOnFirstBtnClickListener;
    private OnNaviClickListener mOnSecondBtnClickListener;
    private View mPlaceView;
    private TextView mSecondBtn;
    private boolean mSecondHasText;
    private TextView mTitleBar;
    private ImageView mTopImageView;

    public interface OnNaviClickListener {
        void onClick();
    }

    public BNImageTextDialog(Activity activity) {
        super(activity, C4662R.style.BNDialog);
        this.isSupportDayNight = false;
        this.mAutoHideTime = 0;
        this.mHideRunnable = new Runnable() { // from class: com.baidu.navisdk.ui.widget.BNImageTextDialog.3
            @Override // java.lang.Runnable
            public void run() {
                if (BNImageTextDialog.this.isShowing()) {
                    try {
                        BNImageTextDialog.this.dismiss();
                    } catch (Exception e10) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.printException("BNImageTextDialog-dismiss", e10);
                        }
                    }
                }
            }
        };
        this.mActivity = activity;
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_image_text_dialog, null);
        try {
            setContentView(viewInflate);
            this.mContentLayout = (LinearLayout) viewInflate.findViewById(C4662R.id.it_dialog_content);
            this.mTopImageView = (ImageView) viewInflate.findViewById(C4662R.id.it_dialog_imageview);
            this.mTitleBar = (TextView) viewInflate.findViewById(C4662R.id.it_dialog_title);
            this.mMessage = (TextView) viewInflate.findViewById(C4662R.id.it_dialog_content_message);
            this.mFirstBtn = (TextView) viewInflate.findViewById(C4662R.id.first_btn);
            this.mSecondBtn = (TextView) viewInflate.findViewById(C4662R.id.second_btn);
            this.mPlaceView = viewInflate.findViewById(C4662R.id.place_view);
            this.mFirstBtn.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNImageTextDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (BNImageTextDialog.this.mOnFirstBtnClickListener != null) {
                        BNImageTextDialog.this.mOnFirstBtnClickListener.onClick();
                    }
                    BNImageTextDialog.this.dismiss();
                }
            });
            this.mSecondBtn.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNImageTextDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (BNImageTextDialog.this.mOnSecondBtnClickListener != null) {
                        BNImageTextDialog.this.mOnSecondBtnClickListener.onClick();
                    }
                    try {
                        BNImageTextDialog.this.dismiss();
                    } catch (Exception e10) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.printException("RoutePlan", e10);
                        }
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
            setOnDismissListener(this);
        } catch (Throwable unused) {
        }
    }

    private void runAutoHide() {
        LinearLayout linearLayout = this.mContentLayout;
        if (linearLayout != null) {
            linearLayout.postDelayed(this.mHideRunnable, this.mAutoHideTime);
        }
    }

    private void setBtnVisible() {
        boolean z10 = this.mFirstHasText;
        if (!z10 && !this.mSecondHasText) {
            this.mFirstBtn.setVisibility(8);
            this.mSecondBtn.setVisibility(8);
            this.mPlaceView.setVisibility(8);
            return;
        }
        boolean z11 = this.mSecondHasText;
        if (!z11 && z10) {
            this.mFirstBtn.setVisibility(0);
            this.mSecondBtn.setVisibility(8);
            this.mPlaceView.setVisibility(8);
            this.mFirstBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_image_text_dialog_button_selector));
            return;
        }
        if (!z10 && z11) {
            this.mFirstBtn.setVisibility(8);
            this.mSecondBtn.setVisibility(0);
            this.mPlaceView.setVisibility(8);
            this.mSecondBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_image_text_dialog_button_selector));
            return;
        }
        if (z10 && z11) {
            this.mFirstBtn.setVisibility(0);
            this.mSecondBtn.setVisibility(0);
            this.mPlaceView.setVisibility(0);
            this.mFirstBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_image_text_dialog_button_selector));
            this.mSecondBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_image_text_dialog_button_selector));
        }
    }

    private void updateDayStyle() {
        this.mTitleBar.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_text_a));
        this.mMessage.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_text_a));
        this.mFirstBtn.setTextColor(JarUtils.getResources().getColorStateList(C4662R.color.nsdk_color_image_text_dialog_btn_selector));
        this.mSecondBtn.setTextColor(JarUtils.getResources().getColorStateList(C4662R.color.nsdk_color_image_text_dialog_btn_selector));
        this.mFirstBtn.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.bnav_image_text_dialog_button_selector));
        this.mSecondBtn.setBackgroundDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.bnav_image_text_dialog_button_selector));
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.mFirstHasText = false;
        this.mSecondHasText = false;
        LinearLayout linearLayout = this.mContentLayout;
        if (linearLayout != null) {
            linearLayout.removeCallbacks(this.mHideRunnable);
        }
        super.dismiss();
    }

    public BNImageTextDialog enableBackKey(boolean z10) {
        super.setCancelable(z10);
        return this;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        LinearLayout linearLayout = this.mContentLayout;
        if (linearLayout != null) {
            linearLayout.removeCallbacks(this.mHideRunnable);
        }
    }

    public BNImageTextDialog setAutoHideTime(int i10) {
        this.mAutoHideTime = i10;
        return this;
    }

    public BNImageTextDialog setBottomImageDrawable(Drawable drawable) {
        this.mContentLayout.setBackgroundDrawable(drawable);
        return this;
    }

    public BNImageTextDialog setContentMessage(String str) {
        TextView textView = this.mMessage;
        if (str == null) {
            textView.setVisibility(8);
            this.mMessage.setText("", TextView.BufferType.SPANNABLE);
            return this;
        }
        textView.setVisibility(0);
        this.mMessage.setText(str, TextView.BufferType.SPANNABLE);
        return this;
    }

    public BNImageTextDialog setFirstBtnText(String str) {
        if (str == null) {
            this.mFirstHasText = false;
            this.mFirstBtn.setText("", TextView.BufferType.SPANNABLE);
        } else {
            this.mFirstHasText = true;
            this.mFirstBtn.setText(str, TextView.BufferType.SPANNABLE);
        }
        setBtnVisible();
        return this;
    }

    public BNImageTextDialog setMessageColor(int i10) {
        TextView textView = this.mMessage;
        if (textView != null) {
            textView.setTextColor(i10);
        }
        return this;
    }

    public BNImageTextDialog setMessageTextSize(int i10) {
        TextView textView = this.mMessage;
        if (textView != null) {
            textView.setTextSize(i10, 1.0f);
        }
        return this;
    }

    public BNImageTextDialog setOnFirstBtnClickListener(OnNaviClickListener onNaviClickListener) {
        this.mOnFirstBtnClickListener = onNaviClickListener;
        return this;
    }

    public BNImageTextDialog setOnSecondBtnClickListener(OnNaviClickListener onNaviClickListener) {
        this.mOnSecondBtnClickListener = onNaviClickListener;
        return this;
    }

    public BNImageTextDialog setSecondBtnChecked() {
        this.mSecondBtn.setSelected(true);
        return this;
    }

    public BNImageTextDialog setSecondBtnText(String str) {
        if (str == null) {
            this.mSecondHasText = false;
            this.mSecondBtn.setText("", TextView.BufferType.SPANNABLE);
        } else {
            this.mSecondHasText = true;
            this.mSecondBtn.setText(str, TextView.BufferType.SPANNABLE);
        }
        setBtnVisible();
        return this;
    }

    public BNImageTextDialog setTitleText(String str) {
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

    public BNImageTextDialog setTitleTextStyle(boolean z10) {
        TextView textView = this.mTitleBar;
        if (textView != null) {
            if (z10) {
                textView.setTypeface(Typeface.defaultFromStyle(1));
                return this;
            }
            textView.setTypeface(Typeface.defaultFromStyle(0));
        }
        return this;
    }

    public BNImageTextDialog setTopImageDrawable(Drawable drawable) {
        this.mTopImageView.setVisibility(0);
        this.mTopImageView.setImageDrawable(drawable);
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
        super.show();
        if (this.mAutoHideTime > 0) {
            runAutoHide();
        }
    }

    public void updateStyle() {
        this.isSupportDayNight = true;
        this.mTitleBar.setTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_content_text));
        this.mMessage.setTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_content_text));
        this.mFirstBtn.setTextColor(JarUtils.getResources().getColorStateList(C4662R.color.nsdk_color_image_text_dialog_btn_selector));
        this.mSecondBtn.setTextColor(JarUtils.getResources().getColorStateList(C4662R.color.nsdk_color_image_text_dialog_btn_selector));
        this.mFirstBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_image_text_dialog_button_selector));
        this.mSecondBtn.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_image_text_dialog_button_selector));
    }

    public BNImageTextDialog setFirstBtnText(boolean z10, String str) {
        if (str == null) {
            this.mFirstHasText = false;
            this.mFirstBtn.setText("", TextView.BufferType.SPANNABLE);
        } else {
            this.mFirstHasText = true;
            this.mFirstBtn.setText(str, TextView.BufferType.SPANNABLE);
        }
        setBtnVisible(z10);
        return this;
    }

    public BNImageTextDialog setSecondBtnText(boolean z10, String str) {
        if (str == null) {
            this.mSecondHasText = false;
            this.mSecondBtn.setText("", TextView.BufferType.SPANNABLE);
        } else {
            this.mSecondHasText = true;
            this.mSecondBtn.setText(str, TextView.BufferType.SPANNABLE);
        }
        setBtnVisible(z10);
        return this;
    }

    private void setBtnVisible(boolean z10) {
        boolean z11 = this.mFirstHasText;
        if (!z11 && !this.mSecondHasText) {
            this.mFirstBtn.setVisibility(8);
            this.mSecondBtn.setVisibility(8);
            return;
        }
        boolean z12 = this.mSecondHasText;
        if (!z12 && z11) {
            this.mFirstBtn.setVisibility(0);
            this.mSecondBtn.setVisibility(8);
            this.mFirstBtn.setBackgroundDrawable(C7080b.m37802c(C4662R.drawable.bnav_image_text_dialog_button_selector, z10));
        } else if (!z11 && z12) {
            this.mFirstBtn.setVisibility(8);
            this.mSecondBtn.setVisibility(0);
            this.mSecondBtn.setBackgroundDrawable(C7080b.m37802c(C4662R.drawable.bnav_image_text_dialog_button_selector, z10));
        } else if (z11 && z12) {
            this.mFirstBtn.setVisibility(0);
            this.mSecondBtn.setVisibility(0);
            this.mFirstBtn.setBackgroundDrawable(C7080b.m37802c(C4662R.drawable.bnav_image_text_dialog_button_selector, z10));
            this.mSecondBtn.setBackgroundDrawable(C7080b.m37802c(C4662R.drawable.bnav_image_text_dialog_button_selector, z10));
        }
    }
}
