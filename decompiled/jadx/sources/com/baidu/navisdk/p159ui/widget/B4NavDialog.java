package com.baidu.navisdk.p159ui.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: loaded from: classes3.dex */
public class B4NavDialog extends Dialog implements View.OnClickListener {
    private static final String TAG = "B4NavDialog";
    private View mBtnGap;
    private View mButtonCollection;
    private View mContentView;
    private ImageView mIcon;
    private TextView mMessage;
    private TextView mNegativeBtn;
    private DialogInterface.OnClickListener mNegativeButtonListener;
    private TextView mPositiveBtn;
    private DialogInterface.OnClickListener mPositiveButtonListener;
    private View mRootView;
    private TextView mTitle;

    private B4NavDialog(Context context, int i10) {
        super(context, i10);
        initView();
    }

    private void initView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C4662R.layout.nsdk_layout_before_nav_dialog, (ViewGroup) null);
        this.mRootView = viewInflate;
        if (viewInflate != null) {
            this.mIcon = (ImageView) viewInflate.findViewById(C4662R.id.icon);
            this.mTitle = (TextView) this.mRootView.findViewById(C4662R.id.title);
            this.mMessage = (TextView) this.mRootView.findViewById(C4662R.id.message);
            this.mPositiveBtn = (TextView) this.mRootView.findViewById(C4662R.id.positive_btn);
            this.mNegativeBtn = (TextView) this.mRootView.findViewById(C4662R.id.negative_btn);
            this.mContentView = this.mRootView.findViewById(C4662R.id.content);
            this.mBtnGap = this.mRootView.findViewById(C4662R.id.btn_gap);
            this.mButtonCollection = this.mRootView.findViewById(C4662R.id.button_collection);
            this.mTitle.getPaint().setFakeBoldText(true);
            this.mMessage.getPaint().setFakeBoldText(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C4662R.id.positive_btn) {
            DialogInterface.OnClickListener onClickListener = this.mPositiveButtonListener;
            if (onClickListener != null) {
                onClickListener.onClick(this, -1);
            }
            dismiss();
            return;
        }
        if (view.getId() == C4662R.id.negative_btn) {
            DialogInterface.OnClickListener onClickListener2 = this.mNegativeButtonListener;
            if (onClickListener2 != null) {
                onClickListener2.onClick(this, -2);
            }
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View view = this.mRootView;
        if (view != null) {
            setContentView(view, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        if (TextUtils.isEmpty(this.mTitle.getText()) && TextUtils.isEmpty(this.mMessage.getText())) {
            this.mContentView.setVisibility(8);
        } else {
            this.mContentView.setVisibility(0);
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.mTitle.getText());
        TextView textView = this.mTitle;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(this.mMessage.getText());
        TextView textView2 = this.mMessage;
        if (zIsEmpty2) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
        }
        if (TextUtils.isEmpty(this.mPositiveBtn.getText()) && TextUtils.isEmpty(this.mNegativeBtn.getText())) {
            this.mButtonCollection.setVisibility(8);
            return;
        }
        if (TextUtils.isEmpty(this.mPositiveBtn.getText()) || TextUtils.isEmpty(this.mNegativeBtn.getText())) {
            this.mButtonCollection.setVisibility(0);
            this.mBtnGap.setVisibility(8);
        } else {
            this.mButtonCollection.setVisibility(0);
            this.mBtnGap.setVisibility(0);
        }
    }

    public void setIcon(int i10) {
        Drawable drawable = getContext().getResources() != null ? getContext().getResources().getDrawable(i10) : null;
        ImageView imageView = this.mIcon;
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
            this.mIcon.setVisibility(0);
        }
    }

    public void setMessage(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.mMessage;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            this.mMessage.setText(charSequence);
        }
    }

    public void setMessageGravity(int i10) {
        this.mMessage.setGravity(i10);
    }

    public void setMessageSize(int i10) {
        this.mMessage.setTextSize(1, i10);
    }

    public void setNegativeButtonListener(DialogInterface.OnClickListener onClickListener) {
        this.mNegativeButtonListener = onClickListener;
    }

    public void setNegativeButtonText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.mNegativeBtn;
        if (zIsEmpty) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        this.mNegativeBtn.setText(charSequence);
        this.mNegativeBtn.setOnClickListener(this);
    }

    public void setPositiveButtonListener(DialogInterface.OnClickListener onClickListener) {
        this.mPositiveButtonListener = onClickListener;
    }

    public void setPositiveButtonText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.mPositiveBtn;
        if (zIsEmpty) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        this.mPositiveBtn.setText(charSequence);
        this.mPositiveBtn.setOnClickListener(this);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.mTitle;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            this.mTitle.setText(charSequence);
        }
    }

    public void setTitleSize(int i10) {
        this.mTitle.setTextSize(1, i10);
    }

    public static class Builder {
        private boolean mCancelable;
        private final Context mContext;
        private Drawable mIcon;
        private int mIconId;
        private CharSequence mMessage;
        private int mMessageGravity;
        private int mMessageSize;
        private DialogInterface.OnClickListener mNegativeButtonListener;
        private CharSequence mNegativeButtonText;
        private DialogInterface.OnCancelListener mOnCancelListener;
        private DialogInterface.OnDismissListener mOnDismissListener;
        private DialogInterface.OnShowListener mOnShowListener;
        private DialogInterface.OnClickListener mPositiveButtonListener;
        private CharSequence mPositiveButtonText;
        private final int mTheme;
        private CharSequence mTitle;
        private int mTitleSize;

        public Builder(Context context) {
            this.mMessageGravity = 17;
            this.mCancelable = true;
            this.mContext = context;
            this.mTheme = C4662R.style.B4NavDialog;
        }

        public B4NavDialog create() {
            B4NavDialog b4NavDialog = new B4NavDialog(this.mContext, this.mTheme);
            int i10 = this.mIconId;
            if (i10 > 0) {
                b4NavDialog.setIcon(i10);
            } else {
                b4NavDialog.setIcon(this.mIcon);
            }
            int i11 = this.mTitleSize;
            if (i11 > 0) {
                b4NavDialog.setTitleSize(i11);
            }
            int i12 = this.mMessageSize;
            if (i12 > 0) {
                b4NavDialog.setMessageSize(i12);
            }
            int i13 = this.mMessageGravity;
            if (i13 != 17) {
                b4NavDialog.setMessageGravity(i13);
            }
            b4NavDialog.setTitle(this.mTitle);
            b4NavDialog.setMessage(this.mMessage);
            b4NavDialog.setPositiveButtonText(this.mPositiveButtonText);
            b4NavDialog.setPositiveButtonListener(this.mPositiveButtonListener);
            b4NavDialog.setNegativeButtonText(this.mNegativeButtonText);
            b4NavDialog.setNegativeButtonListener(this.mNegativeButtonListener);
            b4NavDialog.setOnShowListener(this.mOnShowListener);
            b4NavDialog.setOnDismissListener(this.mOnDismissListener);
            b4NavDialog.setOnCancelListener(this.mOnCancelListener);
            b4NavDialog.setCancelable(this.mCancelable);
            return b4NavDialog;
        }

        public Builder setCancelable(boolean z10) {
            this.mCancelable = z10;
            return this;
        }

        public Builder setIcon(int i10) {
            this.mIconId = i10;
            return this;
        }

        public Builder setMessage(int i10, int i11, int i12) {
            this.mMessage = this.mContext.getText(i10);
            this.mMessageSize = i11;
            this.mMessageGravity = i12;
            return this;
        }

        public Builder setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            this.mNegativeButtonText = this.mContext.getText(i10);
            this.mNegativeButtonListener = onClickListener;
            return this;
        }

        public Builder setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            this.mOnCancelListener = onCancelListener;
            return this;
        }

        public Builder setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.mOnDismissListener = onDismissListener;
            return this;
        }

        public Builder setOnShowListener(DialogInterface.OnShowListener onShowListener) {
            this.mOnShowListener = onShowListener;
            return this;
        }

        public Builder setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            this.mPositiveButtonText = this.mContext.getText(i10);
            this.mPositiveButtonListener = onClickListener;
            return this;
        }

        public Builder setTitle(int i10, int i11) {
            this.mTitle = this.mContext.getText(i10);
            this.mTitleSize = i11;
            return this;
        }

        public B4NavDialog show() {
            B4NavDialog b4NavDialogCreate = create();
            b4NavDialogCreate.show();
            return b4NavDialogCreate;
        }

        public Builder setIcon(Drawable drawable) {
            this.mIcon = drawable;
            return this;
        }

        public Builder setNegativeButton(String str, DialogInterface.OnClickListener onClickListener) {
            this.mNegativeButtonText = str;
            this.mNegativeButtonListener = onClickListener;
            return this;
        }

        public Builder setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.mPositiveButtonText = charSequence;
            this.mPositiveButtonListener = onClickListener;
            return this;
        }

        public Builder setTitle(int i10) {
            this.mTitle = this.mContext.getText(i10);
            return this;
        }

        public Builder setTitle(CharSequence charSequence) {
            this.mTitle = charSequence;
            return this;
        }

        public Builder setMessage(int i10, int i11) {
            this.mMessage = this.mContext.getText(i10);
            this.mMessageSize = i11;
            return this;
        }

        public Builder setTitle(CharSequence charSequence, int i10) {
            this.mTitle = charSequence;
            this.mTitleSize = i10;
            return this;
        }

        public Builder setMessage(int i10) {
            this.mMessage = this.mContext.getText(i10);
            return this;
        }

        public Builder setMessage(CharSequence charSequence) {
            this.mMessage = charSequence;
            return this;
        }

        public Builder(Context context, int i10) {
            this.mMessageGravity = 17;
            this.mCancelable = true;
            this.mContext = context;
            this.mTheme = i10;
        }

        public Builder setMessage(CharSequence charSequence, int i10) {
            this.mMessage = charSequence;
            this.mMessageSize = i10;
            return this;
        }

        public Builder setMessage(CharSequence charSequence, int i10, int i11) {
            this.mMessage = charSequence;
            this.mMessageSize = i10;
            this.mMessageGravity = i11;
            return this;
        }
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        setTitle(getContext().getString(i10));
    }

    public void setIcon(Drawable drawable) {
        ImageView imageView = this.mIcon;
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
            this.mIcon.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
    }
}
