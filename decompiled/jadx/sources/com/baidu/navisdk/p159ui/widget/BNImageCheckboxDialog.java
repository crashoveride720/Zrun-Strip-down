package com.baidu.navisdk.p159ui.widget;

import android.app.Activity;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BNImageCheckboxDialog extends DialogC4521a implements View.OnClickListener {
    private final boolean isSupportDayNight;
    private Runnable mAutoHideRunnable;
    private int mAutoHideTime;
    private View mConfirmView;
    private LinearLayout mContentLayout;
    private CheckBox mFirstItemCheckbox;
    private TextView mFirstItemMainTextView;
    private TextView mFirstItemSubTextView;
    private View mFirstItemView;
    private OnClickListener mOnClickListener;
    private CheckBox mSecondItemCheckbox;
    private TextView mSecondItemMainTextView;
    private TextView mSecondItemSubTextView;
    private View mSecondItemView;
    private TextView mTitleTextView;
    private ImageView mTopImageView;

    public interface OnClickListener {
        void onAutoHide(int i10);

        void onItemChecked(int i10);
    }

    public BNImageCheckboxDialog(Activity activity, boolean z10) {
        super(activity, C4662R.style.BNDialog);
        this.mAutoHideTime = 0;
        this.isSupportDayNight = z10;
        View viewM37781a = z10 ? C7080b.m37781a(activity, C4662R.layout.nsdk_layout_image_checkbox_dialog) : JarUtils.inflate(activity, C4662R.layout.nsdk_layout_image_checkbox_dialog, null);
        try {
            setContentView(viewM37781a);
            this.mContentLayout = (LinearLayout) viewM37781a.findViewById(C4662R.id.ic_dialog_content);
            this.mTopImageView = (ImageView) viewM37781a.findViewById(C4662R.id.ic_dialog_imageview);
            this.mTitleTextView = (TextView) viewM37781a.findViewById(C4662R.id.ic_dialog_title);
            this.mFirstItemView = viewM37781a.findViewById(C4662R.id.ic_dialog_first_item);
            this.mFirstItemMainTextView = (TextView) viewM37781a.findViewById(C4662R.id.ic_dialog_first_item_main_txt);
            this.mFirstItemSubTextView = (TextView) viewM37781a.findViewById(C4662R.id.ic_dialog_first_item_sub_txt);
            CheckBox checkBox = (CheckBox) viewM37781a.findViewById(C4662R.id.ic_dialog_first_item_checkbox);
            this.mFirstItemCheckbox = checkBox;
            checkBox.setChecked(true);
            this.mFirstItemCheckbox.setOnClickListener(this);
            this.mSecondItemView = viewM37781a.findViewById(C4662R.id.ic_dialog_second_item);
            this.mSecondItemMainTextView = (TextView) viewM37781a.findViewById(C4662R.id.ic_dialog_second_item_main_txt);
            this.mSecondItemSubTextView = (TextView) viewM37781a.findViewById(C4662R.id.ic_dialog_second_item_sub_txt);
            CheckBox checkBox2 = (CheckBox) viewM37781a.findViewById(C4662R.id.ic_dialog_second_item_checkbox);
            this.mSecondItemCheckbox = checkBox2;
            checkBox2.setChecked(false);
            this.mSecondItemCheckbox.setOnClickListener(this);
            View viewFindViewById = viewM37781a.findViewById(C4662R.id.confirm_btn);
            this.mConfirmView = viewFindViewById;
            viewFindViewById.setOnClickListener(this);
            setCanceledOnTouchOutside(false);
        } catch (Throwable unused) {
        }
    }

    private void runAutoHide() {
        if (this.mContentLayout != null) {
            Runnable runnable = new Runnable() { // from class: com.baidu.navisdk.ui.widget.BNImageCheckboxDialog.1
                @Override // java.lang.Runnable
                public void run() {
                    if (BNImageCheckboxDialog.this.isShowing()) {
                        BNImageCheckboxDialog.this.dismiss();
                        if (BNImageCheckboxDialog.this.mOnClickListener == null || BNImageCheckboxDialog.this.mFirstItemCheckbox == null) {
                            return;
                        }
                        BNImageCheckboxDialog.this.mOnClickListener.onAutoHide(BNImageCheckboxDialog.this.mFirstItemCheckbox.isChecked() ? 1 : 2);
                    }
                }
            };
            this.mAutoHideRunnable = runnable;
            this.mContentLayout.postDelayed(runnable, this.mAutoHideTime);
        }
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("BNImageCheckboxDialog-dismiss", e10);
            }
        }
        LinearLayout linearLayout = this.mContentLayout;
        if (linearLayout != null) {
            linearLayout.removeCallbacks(this.mAutoHideRunnable);
        }
    }

    public BNImageCheckboxDialog enableBackKey(boolean z10) {
        super.setCancelable(z10);
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        OnClickListener onClickListener;
        CheckBox checkBox = this.mFirstItemCheckbox;
        if (checkBox == view) {
            checkBox.setChecked(true);
            this.mSecondItemCheckbox.setChecked(false);
        } else if (this.mSecondItemCheckbox == view) {
            checkBox.setChecked(false);
            this.mSecondItemCheckbox.setChecked(true);
        } else {
            if (this.mConfirmView != view || (onClickListener = this.mOnClickListener) == null) {
                return;
            }
            onClickListener.onItemChecked(checkBox.isChecked() ? 1 : 2);
        }
    }

    public BNImageCheckboxDialog setAutoHideTime(int i10) {
        this.mAutoHideTime = i10;
        return this;
    }

    public BNImageCheckboxDialog setBottomBackground(int i10) {
        boolean z10 = this.isSupportDayNight;
        LinearLayout linearLayout = this.mContentLayout;
        if (z10) {
            C7080b.m37787a(linearLayout, i10);
            return this;
        }
        linearLayout.setBackgroundResource(i10);
        return this;
    }

    public BNImageCheckboxDialog setFirstItemMainText(String str) {
        TextView textView = this.mFirstItemMainTextView;
        if (textView != null) {
            textView.setText(str);
        }
        return this;
    }

    public BNImageCheckboxDialog setFirstItemSubText(String str) {
        TextView textView = this.mFirstItemSubTextView;
        if (textView != null) {
            textView.setText(str);
            this.mFirstItemSubTextView.setVisibility(0);
        }
        return this;
    }

    public BNImageCheckboxDialog setOnClickListener(OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
        return this;
    }

    public BNImageCheckboxDialog setSecondItemMainText(String str) {
        TextView textView = this.mSecondItemMainTextView;
        if (textView != null) {
            textView.setText(str);
        }
        return this;
    }

    public BNImageCheckboxDialog setSecondItemSubText(String str) {
        TextView textView = this.mSecondItemSubTextView;
        if (textView != null) {
            textView.setText(str);
            this.mSecondItemSubTextView.setVisibility(0);
        }
        return this;
    }

    public BNImageCheckboxDialog setTitle(String str) {
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setText(str);
            this.mTitleTextView.setVisibility(0);
        }
        return this;
    }

    public BNImageCheckboxDialog setTopImageDrawable(int i10) {
        this.mTopImageView.setVisibility(0);
        boolean z10 = this.isSupportDayNight;
        ImageView imageView = this.mTopImageView;
        if (z10) {
            C7080b.m37789a(imageView, i10);
            return this;
        }
        imageView.setImageResource(i10);
        return this;
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        super.show();
        if (this.mAutoHideTime > 0) {
            runAutoHide();
        }
    }
}
