package p753ya;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: ya.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDialogC20573c extends Dialog implements DialogInterface.OnShowListener, DialogInterface.OnDismissListener, InterfaceC1043n {

    /* JADX INFO: renamed from: a */
    public Activity f101229a;

    /* JADX INFO: renamed from: b */
    public View f101230b;

    public AbstractDialogC20573c(Activity activity, int i10) {
        super(activity, i10);
        m96996f(activity);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m96992a(DialogInterface.OnShowListener onShowListener, DialogInterface.OnShowListener onShowListener2, DialogInterface dialogInterface) {
        onShowListener.onShow(dialogInterface);
        onShowListener2.onShow(dialogInterface);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m96993b(DialogInterface.OnDismissListener onDismissListener, DialogInterface.OnDismissListener onDismissListener2, DialogInterface dialogInterface) {
        onDismissListener.onDismiss(dialogInterface);
        onDismissListener2.onDismiss(dialogInterface);
    }

    /* JADX INFO: renamed from: d */
    public abstract View mo96994d();

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            m96995e();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m96995e() {
        try {
            super.dismiss();
            C20578h.m97021a("dialog dismiss");
        } catch (Throwable th2) {
            C20578h.m97021a(th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m96996f(Activity activity) {
        if (activity instanceof LifecycleOwner) {
            ((LifecycleOwner) activity).getLifecycle().mo5293a(this);
        }
        this.f101229a = activity;
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        super.setOnShowListener(this);
        super.setOnDismissListener(this);
        Window window = super.getWindow();
        if (window != null) {
            window.requestFeature(1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(activity.getResources().getDisplayMetrics().widthPixels, -2);
            window.setGravity(17);
            window.getDecorView().setPadding(0, 0, 0, 0);
        }
        mo97001k(null);
        super.create();
    }

    /* JADX INFO: renamed from: g */
    public void m96997g() {
        C20578h.m97021a("dialog initData");
    }

    /* JADX INFO: renamed from: h */
    public void mo96998h() {
        m96999i(this.f101230b);
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public void m96999i(View view) {
        C20578h.m97021a("dialog initView");
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public void m97000j(Activity activity, Bundle bundle) {
        C20578h.m97021a("dialog onInit");
    }

    /* JADX INFO: renamed from: k */
    public void mo97001k(Bundle bundle) {
        m97000j(this.f101229a, bundle);
    }

    /* JADX INFO: renamed from: l */
    public final void m97002l() {
        View viewMo96994d = mo96994d();
        this.f101230b = viewMo96994d;
        viewMo96994d.setFocusable(true);
        this.f101230b.setFocusableInTouchMode(true);
        setContentView(this.f101230b);
        mo96998h();
    }

    /* JADX INFO: renamed from: m */
    public final void m97003m(int i10, int i11) {
        m97004n(i10, 20, i11);
    }

    /* JADX INFO: renamed from: n */
    public final void m97004n(int i10, int i11, int i12) {
        Drawable colorDrawable;
        View view = this.f101230b;
        if (view == null) {
            return;
        }
        float f10 = view.getResources().getDisplayMetrics().density * i11;
        this.f101230b.setLayerType(1, null);
        if (i10 == 1) {
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN}, null, null));
            shapeDrawable.setColorFilter(new PorterDuffColorFilter(i12, PorterDuff.Mode.SRC_IN));
            colorDrawable = shapeDrawable;
        } else if (i10 != 2) {
            colorDrawable = new ColorDrawable(i12);
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(f10);
            gradientDrawable.setColorFilter(new PorterDuffColorFilter(i12, PorterDuff.Mode.SRC_IN));
            colorDrawable = gradientDrawable;
        }
        this.f101230b.setBackground(colorDrawable);
    }

    /* JADX INFO: renamed from: o */
    public final void m97005o(int i10) {
        getWindow().setGravity(i10);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        C20578h.m97021a("dialog attached to window");
        super.onAttachedToWindow();
        m96997g();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C20578h.m97021a("dialog onCreate");
        if (this.f101230b == null) {
            m97002l();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C20578h.m97021a("dialog detached from window");
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C20578h.m97021a("dialog onDismiss");
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        C20578h.m97021a("dialog onShow");
    }

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        if (aVar.equals(AbstractC1035j.a.ON_DESTROY)) {
            C20578h.m97021a("dismiss dialog when " + lifecycleOwner.getClass().getName() + " on destroy");
            dismiss();
            lifecycleOwner.getLifecycle().mo5296d(this);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m97006p(int i10) {
        getWindow().setLayout(i10, getWindow().getAttributes().height);
    }

    /* JADX INFO: renamed from: q */
    public void m97007q() {
        try {
            super.show();
            C20578h.m97021a("dialog show");
        } catch (Throwable th2) {
            C20578h.m97021a(th2);
        }
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(final DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener == null) {
            return;
        }
        super.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ya.b
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                AbstractDialogC20573c.m96993b(this, onDismissListener, dialogInterface);
            }
        });
    }

    @Override // android.app.Dialog
    public void setOnShowListener(final DialogInterface.OnShowListener onShowListener) {
        if (onShowListener == null) {
            return;
        }
        super.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ya.a
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AbstractDialogC20573c.m96992a(this, onShowListener, dialogInterface);
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        if (isShowing()) {
            return;
        }
        m97007q();
    }
}
