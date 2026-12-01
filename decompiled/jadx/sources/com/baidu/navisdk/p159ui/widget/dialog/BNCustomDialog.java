package com.baidu.navisdk.p159ui.widget.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.listener.IDialogViewClickListener;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: loaded from: classes3.dex */
public class BNCustomDialog extends DialogC4521a implements IDialogViewClickListener, View.OnClickListener {
    private static final String TAG = "CustomDialog";
    private boolean cancelTouchout;
    private Context context;
    private long delayDismissTime;
    private int height;
    private AbstractRunnableC7425b mCancelDialogDelayRunnable;
    private int resStyle;
    private View view;
    private int width;

    public static final class Builder {
        private boolean cancelTouchout;
        private final Context context;
        private View view;
        private int height = -1;
        private int width = -1;
        private int resStyle = -1;
        private long delayDismissTime = -1;

        public Builder(Context context) {
            this.context = context;
        }

        public Builder addViewOnclick(int i10, View.OnClickListener onClickListener) {
            this.view.findViewById(i10).setOnClickListener(onClickListener);
            return this;
        }

        public BNCustomDialog build() {
            int i10 = this.resStyle;
            if (i10 == -1) {
                i10 = C4662R.style.BNDialog;
            }
            return new BNCustomDialog(this, i10);
        }

        public Builder cancelTouchout(boolean z10) {
            this.cancelTouchout = z10;
            return this;
        }

        public Builder heightDimenRes(int i10) {
            this.height = this.context.getResources().getDimensionPixelOffset(i10);
            return this;
        }

        public Builder heightdp(int i10) {
            this.height = BNCustomDialog.dip2px(this.context, i10);
            return this;
        }

        public Builder heightpx(int i10) {
            this.height = i10;
            return this;
        }

        public Builder setContentView(int i10) {
            this.view = LayoutInflater.from(this.context).inflate(i10, (ViewGroup) null);
            return this;
        }

        public Builder setDelayDismissTime(long j10) {
            this.delayDismissTime = j10;
            return this;
        }

        public Builder setViewText(int i10, String str) {
            if (this.view.findViewById(i10) instanceof TextView) {
                ((TextView) this.view.findViewById(i10)).setText(str);
                ((TextView) this.view.findViewById(i10)).setVisibility(0);
            }
            return this;
        }

        public Builder style(int i10) {
            this.resStyle = i10;
            return this;
        }

        public Builder widthDimenRes(int i10) {
            this.width = this.context.getResources().getDimensionPixelOffset(i10);
            return this;
        }

        public Builder widthdp(int i10) {
            this.width = BNCustomDialog.dip2px(this.context, i10);
            return this;
        }

        public Builder widthpx(int i10) {
            this.width = i10;
            return this;
        }
    }

    public BNCustomDialog(Builder builder, int i10) {
        super(builder.context, i10);
        this.height = -1;
        this.width = -1;
        this.resStyle = -1;
        this.delayDismissTime = -1L;
        this.context = builder.context;
        this.height = builder.height;
        this.width = builder.width;
        this.cancelTouchout = builder.cancelTouchout;
        this.view = builder.view;
        this.delayDismissTime = builder.delayDismissTime;
        this.resStyle = i10;
    }

    public static int dip2px(Context context, float f10) {
        return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        AbstractRunnableC7425b abstractRunnableC7425b = this.mCancelDialogDelayRunnable;
        if (abstractRunnableC7425b != null) {
            C7424a.m39130a(abstractRunnableC7425b);
        }
    }

    @Override // android.app.Dialog
    public void hide() {
        super.hide();
        AbstractRunnableC7425b abstractRunnableC7425b = this.mCancelDialogDelayRunnable;
        if (abstractRunnableC7425b != null) {
            C7424a.m39130a(abstractRunnableC7425b);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.view);
        setCanceledOnTouchOutside(this.cancelTouchout);
    }

    @Override // com.baidu.navisdk.p159ui.widget.listener.IDialogViewClickListener
    public void onDialogViewClickListener(View view) {
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        setCarLifeDialogGravity(17);
        super.show();
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 17;
        int i10 = this.height;
        if (i10 == -1) {
            i10 = -2;
        }
        attributes.height = i10;
        int i11 = this.width;
        attributes.width = i11 != -1 ? i11 : -2;
        window.setAttributes(attributes);
        setCarLifeDialogGravity(17);
        if (this.delayDismissTime != -1) {
            if (this.mCancelDialogDelayRunnable == null) {
                this.mCancelDialogDelayRunnable = new AbstractRunnableC7425b("CustomDialog::mCancelDialogDelayRunnable") { // from class: com.baidu.navisdk.ui.widget.dialog.BNCustomDialog.1
                    @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
                    public void run() {
                        BNCustomDialog.this.dismiss();
                    }
                };
            }
            C7424a.m39134a(this.mCancelDialogDelayRunnable, this.delayDismissTime);
        }
    }

    public BNCustomDialog(Context context) {
        super(context);
        this.height = -1;
        this.width = -1;
        this.resStyle = -1;
        this.delayDismissTime = -1L;
    }
}
