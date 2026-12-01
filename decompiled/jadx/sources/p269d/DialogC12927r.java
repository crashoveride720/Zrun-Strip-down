package p269d;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1021c1;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.LifecycleOwner;
import p430k5.C15239d;
import p430k5.C15240e;
import p430k5.C15242g;
import p430k5.InterfaceC15241f;

/* JADX INFO: renamed from: d.r */
/* JADX INFO: loaded from: classes.dex */
public class DialogC12927r extends Dialog implements LifecycleOwner, InterfaceC12935z, InterfaceC15241f {

    /* JADX INFO: renamed from: a */
    public C1051r f73188a;

    /* JADX INFO: renamed from: b */
    public final C15240e f73189b;

    /* JADX INFO: renamed from: c */
    public final C12932w f73190c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC12927r(Context context, int i10) {
        super(context, i10);
        context.getClass();
        this.f73189b = C15240e.f82378d.m78887a(this);
        this.f73190c = new C12932w(new Runnable() { // from class: d.q
            @Override // java.lang.Runnable
            public final void run() {
                DialogC12927r.m69780a(this.f73187a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m69780a(DialogC12927r dialogC12927r) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        m69782c();
        super.addContentView(view, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public final C1051r m69781b() {
        C1051r c1051r = this.f73188a;
        if (c1051r != null) {
            return c1051r;
        }
        C1051r c1051r2 = new C1051r(this);
        this.f73188a = c1051r2;
        return c1051r2;
    }

    /* JADX INFO: renamed from: c */
    public void m69782c() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        C1021c1.m5260a(decorView, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        C12911b0.m69755a(decorView2, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        C15242g.m78888a(decorView3, this);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return m69781b();
    }

    @Override // p269d.InterfaceC12935z
    public final C12932w getOnBackPressedDispatcher() {
        return this.f73190c;
    }

    @Override // p430k5.InterfaceC15241f
    public C15239d getSavedStateRegistry() {
        return this.f73189b.m78883b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f73190c.m69804l();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            C12932w c12932w = this.f73190c;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            c12932w.m69807o(onBackInvokedDispatcher);
        }
        this.f73189b.m78885d(bundle);
        m69781b().m5337i(AbstractC1035j.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.f73189b.m78886e(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        m69781b().m5337i(AbstractC1035j.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        m69781b().m5337i(AbstractC1035j.a.ON_DESTROY);
        this.f73188a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        m69782c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        m69782c();
        super.setContentView(i10);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        m69782c();
        super.setContentView(view, layoutParams);
    }
}
