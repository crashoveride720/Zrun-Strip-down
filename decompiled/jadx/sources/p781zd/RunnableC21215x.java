package p781zd;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import java.util.Objects;
import p657ud.C19070s;

/* JADX INFO: renamed from: zd.x */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC21215x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f102937a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f102938b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f102939c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f102940d;

    public RunnableC21215x(C21218y c21218y, Context context, String str, boolean z10, boolean z11) {
        this.f102937a = context;
        this.f102938b = str;
        this.f102939c = z10;
        this.f102940d = z11;
        Objects.requireNonNull(c21218y);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19070s.m92441g();
        Context context = this.f102937a;
        AlertDialog.Builder builderM98836n = C21148d2.m98836n(context);
        builderM98836n.setMessage(this.f102938b);
        if (this.f102939c) {
            builderM98836n.setTitle("Error");
        } else {
            builderM98836n.setTitle("Info");
        }
        if (this.f102940d) {
            builderM98836n.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
        } else {
            builderM98836n.setPositiveButton("Learn More", new DialogInterfaceOnClickListenerC21212w(this, context));
            builderM98836n.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
        }
        builderM98836n.create().show();
    }
}
