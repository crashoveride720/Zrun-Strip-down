package com.baidu.navisdk.p159ui.widget;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BNYawingProgressDialog extends DialogC4521a {
    private Activity mActivity;
    private Animation mAnim;
    private ImageView mCloseIV;
    private TextView mLoadingTipTV;
    private DialogInterface.OnCancelListener mOnCancelListener;
    private ImageView mProgress;

    public BNYawingProgressDialog(Activity activity) {
        super(activity, C4662R.style.theme_comm_progressdlg);
        View viewInflate = null;
        this.mOnCancelListener = null;
        this.mActivity = activity;
        Window window = getWindow();
        requestWindowFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        window.getAttributes().gravity = 17;
        setCarLifeDialogGravity(17);
        try {
            viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_yawing_progress_dialog_animation, null);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("", e10);
            }
        }
        if (viewInflate == null) {
            return;
        }
        setContentView(viewInflate);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        this.mLoadingTipTV = (TextView) findViewById(C4662R.id.progress_tip_text);
        this.mCloseIV = (ImageView) findViewById(C4662R.id.iv_dialog_close);
        this.mProgress = (ImageView) findViewById(C4662R.id.progress_cycle_normal);
        this.mCloseIV.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNYawingProgressDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BNYawingProgressDialog.this.mOnCancelListener != null) {
                    BNYawingProgressDialog.this.mOnCancelListener.onCancel(BNYawingProgressDialog.this);
                }
                BNYawingProgressDialog.this.dismiss();
            }
        });
    }

    public BNYawingProgressDialog setMessage(String str) {
        this.mLoadingTipTV.setText(str);
        return this;
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.mOnCancelListener = onCancelListener;
        super.setOnCancelListener(onCancelListener);
    }

    public void startProgressAnim() {
        this.mAnim = C7080b.m37798b(this.mActivity, C4662R.anim.nsdk_anim_yawing_progress_wait);
        this.mAnim.setInterpolator(new LinearInterpolator());
        Animation animation = this.mAnim;
        if (animation != null) {
            this.mProgress.startAnimation(animation);
        }
    }
}
