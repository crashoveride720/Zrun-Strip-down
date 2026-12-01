package p781zd;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import java.util.Objects;
import p657ud.C19070s;

/* JADX INFO: renamed from: zd.w */
/* JADX INFO: loaded from: classes3.dex */
public final class DialogInterfaceOnClickListenerC21212w implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f102934a;

    public DialogInterfaceOnClickListenerC21212w(RunnableC21215x runnableC21215x, Context context) {
        this.f102934a = context;
        Objects.requireNonNull(runnableC21215x);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        C19070s.m92441g();
        C21148d2.m98848z(this.f102934a, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
    }
}
