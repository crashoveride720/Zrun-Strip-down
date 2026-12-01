package com.baidu.navisdk.ugc.eventdetails.control;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNCommonProgressDialog;
import com.baidu.navisdk.p159ui.widget.BNLoadingView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.e */
/* JADX INFO: loaded from: classes2.dex */
public class C6486e {

    /* JADX INFO: renamed from: a */
    private BNLoadingView f30040a;

    /* JADX INFO: renamed from: b */
    private BNCommonProgressDialog f30041b = null;

    /* JADX INFO: renamed from: c */
    private Handler f30042c = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.e$a */
    public class a extends HandlerC7426a {
        public a() {
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            removeMessages(1);
            C6486e.this.m31820b();
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "请求超时");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.e$b */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f30044a;

        public b(C6486e c6486e, d dVar) {
            this.f30044a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f30044a.onAction(1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.e$c */
    public class c implements DialogInterface.OnCancelListener {
        public c(C6486e c6486e) {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "mUgcDetailViewShowProgress onCancel!");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.e$d */
    public interface d {
        void onAction(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m31820b() {
        try {
            BNCommonProgressDialog bNCommonProgressDialog = this.f30041b;
            if (bNCommonProgressDialog != null && bNCommonProgressDialog.isShowing()) {
                this.f30041b.dismiss();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f30041b = null;
        return true;
    }

    /* JADX INFO: renamed from: c */
    private void m31821c() {
        if (this.f30042c == null) {
            this.f30042c = new a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31826a(Activity activity, int i10, ViewGroup viewGroup) {
        Handler handler;
        if (activity == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_EventDetails", "onLoadingStart activity == null");
                return;
            }
            return;
        }
        if (i10 == 1) {
            m31821c();
            if (!m31818a(activity) || (handler = this.f30042c) == null) {
                return;
            }
            handler.sendEmptyMessageDelayed(1, 10000L);
            return;
        }
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (this.f30040a == null) {
                this.f30040a = new BNLoadingView(activity);
            }
            if (this.f30040a.getParent() != null && (this.f30040a.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.f30040a.getParent()).removeView(this.f30040a);
            }
            this.f30040a.resetBottomLoadtab(1);
            viewGroup.addView(this.f30040a, layoutParams);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31825a(int i10, boolean z10, ViewGroup viewGroup, d dVar) {
        if (i10 == 1) {
            Handler handler = this.f30042c;
            if (handler != null) {
                handler.removeMessages(1);
            }
            m31820b();
            return;
        }
        if (z10) {
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
        } else {
            BNLoadingView bNLoadingView = this.f30040a;
            if (bNLoadingView != null) {
                bNLoadingView.resetBottomLoadtab(3);
                this.f30040a.setErrorViewText("加载失败", true);
                this.f30040a.setErrorRepeatBtnListener(new b(this, dVar));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m31818a(Activity activity) {
        BNCommonProgressDialog bNCommonProgressDialog;
        try {
            if (this.f30041b == null && activity != null) {
                BNCommonProgressDialog bNCommonProgressDialog2 = new BNCommonProgressDialog(activity);
                this.f30041b = bNCommonProgressDialog2;
                bNCommonProgressDialog2.setMessage("加载中...");
            }
            if (activity == null || activity.isFinishing() || (bNCommonProgressDialog = this.f30041b) == null) {
                return false;
            }
            bNCommonProgressDialog.setOnCancelListener(new c(this));
            this.f30041b.show();
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31824a() {
        m31820b();
        Handler handler = this.f30042c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f30042c = null;
        }
        this.f30040a = null;
    }

    /* JADX INFO: renamed from: a */
    public View m31822a(Context context) {
        if (this.f30040a == null) {
            BNLoadingView bNLoadingView = new BNLoadingView(context);
            this.f30040a = bNLoadingView;
            bNLoadingView.resetBottomLoadtab(1);
        }
        return this.f30040a;
    }

    /* JADX INFO: renamed from: a */
    public View m31823a(Context context, int i10) {
        if (this.f30040a == null) {
            this.f30040a = new BNLoadingView(context);
        }
        this.f30040a.resetBottomLoadtab(i10);
        return this.f30040a;
    }
}
