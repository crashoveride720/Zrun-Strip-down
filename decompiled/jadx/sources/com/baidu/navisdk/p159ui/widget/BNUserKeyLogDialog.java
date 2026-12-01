package com.baidu.navisdk.p159ui.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.skyeye.C6435c;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7291t0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BNUserKeyLogDialog extends Dialog implements View.OnClickListener, C7291t0.b {
    private static final String TAG = "BNUserKeyLogDialog";
    private ImageView mAddTestPlanCb;
    private View mCancleView;
    private EditText mDespEText;
    private View mIssueIdCopyBtn;
    private TextView mIssueIdTv;
    private ImageView mLogSwitchCb;
    private C6435c mModel;
    private View mTakePhotoBtn;
    private C7291t0 mTimerUtil;
    private Button mUploadBtn;

    public BNUserKeyLogDialog(Activity activity) {
        super(activity, C4662R.style.BNDialog);
        this.mModel = null;
        this.mTimerUtil = null;
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_user_key_log, null);
        setContentView(viewInflate);
        this.mCancleView = viewInflate.findViewById(C4662R.id.eye_spy_paper_cancle);
        this.mUploadBtn = (Button) viewInflate.findViewById(C4662R.id.eye_spy_paper_upload);
        this.mLogSwitchCb = (ImageView) viewInflate.findViewById(C4662R.id.eye_spy_paper_open_normal_log_checkbox);
        this.mAddTestPlanCb = (ImageView) viewInflate.findViewById(C4662R.id.eye_spy_paper_add_to_testplan_checkbox);
        this.mDespEText = (EditText) viewInflate.findViewById(C4662R.id.eye_spy_paper_desp_et);
        this.mIssueIdTv = (TextView) viewInflate.findViewById(C4662R.id.eye_spy_paper_issue_id);
        this.mIssueIdCopyBtn = viewInflate.findViewById(C4662R.id.eye_spy_paper_issue_id_copy);
        this.mTakePhotoBtn = viewInflate.findViewById(C4662R.id.eye_spy_paper_take_picure);
        this.mModel = C6433a.m31364m().m31373d();
        initListener();
        initCheckBox();
    }

    private void initCheckBox() {
        this.mModel.m31400a();
        updateAddTestPlanCheckBox(this.mModel.m31406e());
        updateLogSwitchCheckBox(LogUtil.LOGWRITE);
        this.mIssueIdTv.setText(C7261e0.m38054e());
    }

    private void initListener() {
        C7291t0 c7291t0 = new C7291t0();
        this.mTimerUtil = c7291t0;
        c7291t0.m38304a(this);
        this.mLogSwitchCb.setOnClickListener(this);
        this.mAddTestPlanCb.setOnClickListener(this);
        this.mUploadBtn.setOnClickListener(this);
        this.mCancleView.setOnClickListener(this);
        this.mIssueIdCopyBtn.setOnClickListener(this);
        this.mDespEText.setOnClickListener(this);
        this.mTakePhotoBtn.setOnClickListener(this);
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.baidu.navisdk.ui.widget.BNUserKeyLogDialog.1
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                BNUserKeyLogDialog.this.mTimerUtil.m38302a(10);
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.baidu.navisdk.ui.widget.BNUserKeyLogDialog.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                C6433a.m31364m().m31376g();
                BNUserKeyLogDialog.this.mTimerUtil.m38301a();
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.mTimerUtil.m38301a();
        Button button = this.mUploadBtn;
        if (button != null) {
            button.setText("上报");
        }
        int id2 = view.getId();
        if (id2 == C4662R.id.eye_spy_paper_issue_id_copy) {
            ((ClipboardManager) view.getContext().getSystemService("clipboard")).setText(this.mIssueIdTv.getText());
            TipTool.onCreateToastDialog(view.getContext(), "复制成功");
            return;
        }
        if (id2 == C4662R.id.eye_spy_paper_cancle) {
            dismiss();
            return;
        }
        if (id2 == C4662R.id.eye_spy_paper_open_normal_log_checkbox) {
            if (LogUtil.LOGWRITE) {
                LogUtil.LOGWRITE = false;
            } else {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "普通日志开关已打开,请复现问题后点击右侧按钮上传日志");
                LogUtil.LOGWRITE = true;
            }
            updateLogSwitchCheckBox(LogUtil.LOGWRITE);
            return;
        }
        if (id2 == C4662R.id.eye_spy_paper_add_to_testplan_checkbox) {
            if (this.mModel.m31406e()) {
                C6433a.m31364m().m31368a(false);
            } else {
                C6433a.m31364m().m31368a(true);
            }
            updateAddTestPlanCheckBox(this.mModel.m31406e());
            return;
        }
        if (id2 == C4662R.id.eye_spy_paper_upload) {
            C6433a.m31364m().m31369a(2, 255, this.mDespEText.getText().toString());
            dismiss();
        }
    }

    @Override // com.baidu.navisdk.util.common.C7291t0.b
    public void onTick(int i10) {
        if (i10 == 0) {
            C6433a.m31364m().m31369a(2, 255, this.mDespEText.getText().toString());
            dismiss();
            return;
        }
        Button button = this.mUploadBtn;
        if (button != null) {
            button.setText("上报(" + i10 + "s)");
        }
    }

    public void updateAddTestPlanCheckBox(boolean z10) {
        ImageView imageView = this.mAddTestPlanCb;
        try {
            if (z10) {
                imageView.setImageDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_set_checkout_icon));
            } else {
                imageView.setImageDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_set_checkin_icon));
            }
        } catch (Exception e10) {
            LogUtil.m37974e(TAG, "Exception updateLogCheckBoxDrawable:" + e10.getMessage());
        }
    }

    public void updateLogSwitchCheckBox(boolean z10) {
        ImageView imageView = this.mLogSwitchCb;
        try {
            if (z10) {
                imageView.setImageDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_set_checkin_icon));
            } else {
                imageView.setImageDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_set_checkout_icon));
            }
        } catch (Exception e10) {
            LogUtil.m37974e(TAG, "Exception updateLogCheckBoxDrawable:" + e10.getMessage());
        }
    }
}
