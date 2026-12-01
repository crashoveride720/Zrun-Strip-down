package p753ya;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import com.baidu.p055ar.constants.HttpConstants;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: ya.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDialogC20575e extends AbstractDialogC20573c {

    /* JADX INFO: renamed from: c */
    public View f101232c;

    public AbstractDialogC20575e(Activity activity, int i10) {
        super(activity, i10);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ boolean m97008r(AbstractDialogC20575e abstractDialogC20575e, View view, int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            abstractDialogC20575e.dismiss();
            return true;
        }
        abstractDialogC20575e.getClass();
        return false;
    }

    @Override // p753ya.AbstractDialogC20573c
    /* JADX INFO: renamed from: k */
    public void mo97001k(Bundle bundle) {
        super.mo97001k(bundle);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        m97006p(this.f101229a.getResources().getDisplayMetrics().widthPixels);
        m97005o(80);
    }

    @Override // p753ya.AbstractDialogC20573c, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        m97011u();
        super.onDismiss(dialogInterface);
    }

    @Override // p753ya.AbstractDialogC20573c, android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        super.onShow(dialogInterface);
        if (mo97010t()) {
            m97009s();
        }
    }

    /* JADX INFO: renamed from: s */
    public void m97009s() {
        try {
            getWindow().setDimAmount(LlmConfig.TEMPERATURE_MIN);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = -1;
            Point point = new Point();
            this.f101229a.getWindowManager().getDefaultDisplay().getRealSize(point);
            layoutParams.height = point.y - this.f101229a.getResources().getDimensionPixelSize(this.f101229a.getResources().getIdentifier("navigation_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE));
            layoutParams.gravity = 48;
            if (Build.VERSION.SDK_INT >= 28) {
                layoutParams.layoutInDisplayCutoutMode = 1;
            }
            layoutParams.systemUiVisibility = 1280;
            layoutParams.type = 1000;
            layoutParams.format = -3;
            layoutParams.token = this.f101229a.getWindow().getDecorView().getWindowToken();
            layoutParams.softInputMode = 18;
            View view = new View(this.f101229a);
            this.f101232c = view;
            view.setBackgroundColor(2130706432);
            this.f101232c.setFitsSystemWindows(false);
            this.f101232c.setOnKeyListener(new View.OnKeyListener() { // from class: ya.d
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i10, KeyEvent keyEvent) {
                    return AbstractDialogC20575e.m97008r(this.f101231a, view2, i10, keyEvent);
                }
            });
            this.f101229a.getWindowManager().addView(this.f101232c, layoutParams);
            C20578h.m97021a("dialog add mask view");
        } catch (Throwable th2) {
            C20578h.m97021a(th2);
        }
    }

    /* JADX INFO: renamed from: t */
    public abstract boolean mo97010t();

    /* JADX INFO: renamed from: u */
    public void m97011u() {
        if (this.f101232c == null) {
            C20578h.m97021a("mask view is null");
            return;
        }
        try {
            this.f101229a.getWindowManager().removeViewImmediate(this.f101232c);
            C20578h.m97021a("dialog remove mask view");
        } catch (Throwable th2) {
            C20578h.m97021a(th2);
        }
        this.f101232c = null;
    }
}
