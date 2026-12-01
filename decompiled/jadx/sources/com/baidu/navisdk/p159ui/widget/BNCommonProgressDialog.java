package com.baidu.navisdk.p159ui.widget;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class BNCommonProgressDialog extends DialogC4521a {
    private final Activity mActivity;
    protected ImageView mCloseIV;
    protected TextView mLoadingTipTV;
    protected DialogInterface.OnCancelListener mOnCancelListener;

    public BNCommonProgressDialog(Activity activity) {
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
            viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_common_progress_dialog_animation, null);
        } catch (Exception unused) {
        }
        if (viewInflate == null) {
            return;
        }
        setContentView(viewInflate);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        getWindow().getAttributes().gravity = 17;
        setCarLifeDialogGravity(17);
        this.mLoadingTipTV = (TextView) findViewById(C4662R.id.progress_tip_text);
        this.mCloseIV = (ImageView) findViewById(C4662R.id.iv_dialog_close);
        setCloseIVListener();
    }

    public void setCloseGone() {
        this.mCloseIV.setVisibility(8);
    }

    public void setCloseIVListener() {
        this.mCloseIV.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNCommonProgressDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BNCommonProgressDialog bNCommonProgressDialog = BNCommonProgressDialog.this;
                DialogInterface.OnCancelListener onCancelListener = bNCommonProgressDialog.mOnCancelListener;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(bNCommonProgressDialog);
                }
                BNCommonProgressDialog.this.dismiss();
            }
        });
    }

    public void setCloseVisible() {
        this.mCloseIV.setVisibility(0);
    }

    public BNCommonProgressDialog setDimAmount(float f10) {
        getWindow().setDimAmount(LlmConfig.TEMPERATURE_MIN);
        return this;
    }

    public BNCommonProgressDialog setMessage(String str) {
        this.mLoadingTipTV.setText(str);
        return this;
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.mOnCancelListener = onCancelListener;
        super.setOnCancelListener(onCancelListener);
    }

    public BNCommonProgressDialog setYawingStyleGrivity(boolean z10) {
        if (z10) {
            getWindow().getAttributes().gravity = 51;
            setCarLifeDialogGravity(51);
            return this;
        }
        getWindow().getAttributes().gravity = 17;
        setCarLifeDialogGravity(17);
        return this;
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        if (!this.mActivity.isInPictureInPictureMode()) {
            super.show();
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("in pip mode, not show");
        }
    }
}
