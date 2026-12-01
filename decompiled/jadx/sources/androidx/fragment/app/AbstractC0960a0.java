package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p382i1.C14437c;
import p402j1.C14715a;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.fragment.app.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0960a0<H> extends AbstractC1007x {

    /* JADX INFO: renamed from: a */
    public final Activity f4235a;

    /* JADX INFO: renamed from: b */
    public final Context f4236b;

    /* JADX INFO: renamed from: c */
    public final Handler f4237c;

    /* JADX INFO: renamed from: d */
    public final int f4238d;

    /* JADX INFO: renamed from: e */
    public final FragmentManager f4239e;

    public AbstractC0960a0(Activity activity, Context context, Handler handler, int i10) {
        context.getClass();
        handler.getClass();
        this.f4235a = activity;
        this.f4236b = context;
        this.f4237c = handler;
        this.f4238d = i10;
        this.f4239e = new C0980j0();
    }

    @Override // androidx.fragment.app.AbstractC1007x
    /* JADX INFO: renamed from: c */
    public View mo4757c(int i10) {
        return null;
    }

    @Override // androidx.fragment.app.AbstractC1007x
    /* JADX INFO: renamed from: d */
    public boolean mo4758d() {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final Activity m4949e() {
        return this.f4235a;
    }

    /* JADX INFO: renamed from: f */
    public final Context m4950f() {
        return this.f4236b;
    }

    /* JADX INFO: renamed from: g */
    public final FragmentManager m4951g() {
        return this.f4239e;
    }

    /* JADX INFO: renamed from: h */
    public final Handler m4952h() {
        return this.f4237c;
    }

    /* JADX INFO: renamed from: i */
    public void mo4766i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        str.getClass();
        printWriter.getClass();
    }

    /* JADX INFO: renamed from: j */
    public abstract H mo4767j();

    /* JADX INFO: renamed from: k */
    public LayoutInflater mo4768k() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f4236b);
        layoutInflaterFrom.getClass();
        return layoutInflaterFrom;
    }

    /* JADX INFO: renamed from: l */
    public void m4953l(Fragment fragment, String[] strArr, int i10) {
        fragment.getClass();
        strArr.getClass();
    }

    /* JADX INFO: renamed from: m */
    public boolean mo4769m(String str) {
        str.getClass();
        return false;
    }

    /* JADX INFO: renamed from: n */
    public void m4954n(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        fragment.getClass();
        intent.getClass();
        if (i10 == -1) {
            C14715a.m76429j(this.f4236b, intent, bundle);
        } else {
            C18248r0.m88772a("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    /* JADX INFO: renamed from: o */
    public void m4955o(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        fragment.getClass();
        intentSender.getClass();
        if (i10 != -1) {
            C18248r0.m88772a("Starting intent sender with a requestCode requires a FragmentActivity host");
            return;
        }
        Activity activity = this.f4235a;
        if (activity != null) {
            C14437c.m75383v(activity, intentSender, i10, intent, i11, i12, i13, bundle);
        } else {
            C18248r0.m88772a("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
    }

    /* JADX INFO: renamed from: p */
    public void mo4770p() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC0960a0(FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
        fragmentActivity.getClass();
    }
}
