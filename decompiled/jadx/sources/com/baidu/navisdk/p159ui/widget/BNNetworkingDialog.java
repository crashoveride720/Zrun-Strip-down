package com.baidu.navisdk.p159ui.widget;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BNNetworkingDialog extends BNBaseDialog {
    private OnBackPressedListener mBackPressedListener;
    private TextView mConfirmNetworkingTv;
    private LinearLayout mContentLayout;
    private TextView mDownloadOfflinedataTv;
    private TextView mNetworkingCancleTv;
    private TextView mNetworkingContent;

    public interface OnBackPressedListener {
        void onBackPressed();
    }

    public BNNetworkingDialog(Activity activity) {
        super(activity);
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_network_dialog, null);
        setTitleText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_alert_notification));
        setContent(viewInflate);
        this.mContentLayout = (LinearLayout) viewInflate.findViewById(C4662R.id.content_layout);
        this.mNetworkingContent = (TextView) viewInflate.findViewById(C4662R.id.networking_content);
        this.mConfirmNetworkingTv = (TextView) viewInflate.findViewById(C4662R.id.confirm_networking_tv);
        this.mDownloadOfflinedataTv = (TextView) viewInflate.findViewById(C4662R.id.dl_offline_data_tv);
        this.mNetworkingCancleTv = (TextView) viewInflate.findViewById(C4662R.id.network_cancle_tv);
        setCanceledOnTouchOutside(false);
        initStyle();
    }

    public void initStyle() {
        this.mConfirmNetworkingTv.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_middle));
        this.mDownloadOfflinedataTv.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_middle));
        this.mNetworkingCancleTv.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_common_dialog_middle));
        this.mNetworkingContent.setTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_content_text));
        this.mConfirmNetworkingTv.setTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_other_btn_text));
        this.mDownloadOfflinedataTv.setTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_other_btn_text));
        this.mNetworkingCancleTv.setTextColor(C7080b.m37796b(C4662R.color.nsdk_color_dialog_other_btn_text));
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        OnBackPressedListener onBackPressedListener = this.mBackPressedListener;
        if (onBackPressedListener != null) {
            onBackPressedListener.onBackPressed();
        }
    }

    public BNNetworkingDialog setCancleListener(View.OnClickListener onClickListener) {
        this.mNetworkingCancleTv.setOnClickListener(onClickListener);
        return this;
    }

    public BNNetworkingDialog setConfirmNetworkMessage(String str) {
        this.mConfirmNetworkingTv.setText(str);
        return this;
    }

    public BNNetworkingDialog setConfirmNetworkingListener(View.OnClickListener onClickListener) {
        this.mConfirmNetworkingTv.setOnClickListener(onClickListener);
        return this;
    }

    public BNNetworkingDialog setDownloadListener(View.OnClickListener onClickListener) {
        this.mDownloadOfflinedataTv.setOnClickListener(onClickListener);
        return this;
    }

    public BNNetworkingDialog setNetworkingContentMessage(String str) {
        this.mNetworkingContent.setText(str);
        return this;
    }

    public BNNetworkingDialog setOnBackPressedListener(OnBackPressedListener onBackPressedListener) {
        this.mBackPressedListener = onBackPressedListener;
        return this;
    }

    public BNNetworkingDialog setOneButtonMode(boolean z10) {
        if (z10) {
            this.mDownloadOfflinedataTv.setVisibility(8);
            this.mNetworkingCancleTv.setVisibility(8);
        }
        return this;
    }

    public BNNetworkingDialog setTwoButtonMode(boolean z10) {
        if (z10) {
            this.mDownloadOfflinedataTv.setVisibility(8);
        }
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog, com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        initStyle();
        super.show();
    }
}
