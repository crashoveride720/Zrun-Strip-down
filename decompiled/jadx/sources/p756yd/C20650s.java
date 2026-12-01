package p756yd;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.internal.ads.sv0;

/* JADX INFO: renamed from: yd.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C20650s {

    /* JADX INFO: renamed from: a */
    public final int f101496a;

    /* JADX INFO: renamed from: b */
    public final ViewGroup.LayoutParams f101497b;

    /* JADX INFO: renamed from: c */
    public final ViewGroup f101498c;

    /* JADX INFO: renamed from: d */
    public final Context f101499d;

    public C20650s(sv0 sv0Var) throws C20648q {
        this.f101497b = sv0Var.getLayoutParams();
        ViewParent parent = sv0Var.getParent();
        this.f101499d = sv0Var.mo54445r();
        if (!(parent instanceof ViewGroup)) {
            throw new C20648q("Could not get the parent of the WebView for an overlay.");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.f101498c = viewGroup;
        this.f101496a = viewGroup.indexOfChild(sv0Var.mo54455y());
        viewGroup.removeView(sv0Var.mo54455y());
        sv0Var.mo54407T0(true);
    }
}
