package com.baidu.navisdk.lightnavi.utils;

import android.app.Activity;
import android.content.DialogInterface;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.p159ui.widget.BNCommonProgressDialog;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.utils.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4851b {

    /* JADX INFO: renamed from: c */
    private static volatile C4851b f22869c;

    /* JADX INFO: renamed from: a */
    private BNCommonProgressDialog f22870a;

    /* JADX INFO: renamed from: b */
    private Activity f22871b;

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.utils.b$a */
    public class a implements DialogInterface.OnCancelListener {
        public a(C4851b c4851b) {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C4929a.m22560i().f23671l = true;
        }
    }

    public C4851b(Activity activity) {
        this.f22871b = activity;
    }

    /* JADX INFO: renamed from: a */
    public void m21919a() {
        BNCommonProgressDialog bNCommonProgressDialog;
        try {
            Activity activity = this.f22871b;
            if (activity != null && !activity.isFinishing() && (bNCommonProgressDialog = this.f22870a) != null && bNCommonProgressDialog.isShowing()) {
                this.f22870a.dismiss();
            }
        } catch (Exception e10) {
            LogUtil.m37974e("LightNaviDialogHelper", e10.toString());
        }
        this.f22870a = null;
    }

    /* JADX INFO: renamed from: b */
    public BNCommonProgressDialog m21920b() {
        BNCommonProgressDialog bNCommonProgressDialog;
        if (this.f22871b == null) {
            return null;
        }
        try {
            if (this.f22870a == null) {
                this.f22870a = new BNCommonProgressDialog(this.f22871b);
            }
            Activity activity = this.f22871b;
            if (activity != null && !activity.isFinishing() && (bNCommonProgressDialog = this.f22870a) != null) {
                bNCommonProgressDialog.setMessage("分享请求中...");
                this.f22870a.setOnCancelListener(new a(this));
                this.f22870a.show();
            }
        } catch (Exception e10) {
            LogUtil.m37974e("LightNaviDialogHelper", e10.toString());
        }
        return this.f22870a;
    }

    /* JADX INFO: renamed from: a */
    public static C4851b m21918a(Activity activity) {
        if (f22869c == null) {
            f22869c = new C4851b(activity);
        }
        return f22869c;
    }
}
