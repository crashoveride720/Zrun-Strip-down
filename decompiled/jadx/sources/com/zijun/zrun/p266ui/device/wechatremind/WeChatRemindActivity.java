package com.zijun.zrun.p266ui.device.wechatremind;

import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import bm.AbstractC1810m4;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.wechatremind.WeChatRemindActivity;
import p467lq.C15836a;
import p789zl.C21286f;
import p789zl.C21295i;

/* JADX INFO: loaded from: classes5.dex */
public final class WeChatRemindActivity extends AbstractActivityC12349a<AbstractC1810m4> {

    /* JADX INFO: renamed from: h */
    public boolean f71600h;

    /* JADX INFO: renamed from: i */
    public boolean f71601i;

    /* JADX INFO: renamed from: K */
    public static boolean m68608K(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m68609M(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: N */
    public static boolean m68610N(WeChatRemindActivity weChatRemindActivity, MessageDialog messageDialog, View view) {
        weChatRemindActivity.m68614R();
        return false;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m68611O(WeChatRemindActivity weChatRemindActivity, MessageDialog messageDialog, View view) {
        C21286f.f103108a.m99201b(weChatRemindActivity);
        return false;
    }

    /* JADX INFO: renamed from: P */
    public final void m68612P() {
        if (!C21295i.f103124a.m99217c() || this.f71601i || Settings.canDrawOverlays(this)) {
            return;
        }
        this.f71601i = true;
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.wechat_remind_title)).setMessage(getString(R.string.overlay_permission_tip));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: xm.c
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return WeChatRemindActivity.m68610N(this.f99994a, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: xm.d
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return WeChatRemindActivity.m68609M((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: Q */
    public final void m68613Q() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (C21286f.f103108a.m99200a(this)) {
            m68612P();
        } else {
            if (this.f71600h) {
                return;
            }
            this.f71600h = true;
            m68615S();
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m68614R() {
        try {
            try {
                startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())));
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("WeChatRemind").mo80955c(e10, "open overlay settings failed", new Object[0]);
            }
        } catch (Exception unused) {
            startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getPackageName())));
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m68615S() {
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.wechat_remind_title)).setMessage(getString(R.string.battery_optimization_tip));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: xm.a
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return WeChatRemindActivity.m68611O(this.f99993a, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: xm.b
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return WeChatRemindActivity.m68608K((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_wechat_remind;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        if (!C21295i.f103124a.m99217c()) {
            finish();
            return;
        }
        String string = getString(R.string.wechat_remind_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8398A.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m68613Q();
    }
}
