package p372hg;

import android.view.View;
import java.util.Objects;

/* JADX INFO: renamed from: hg.s */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnClickListenerC14352s implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C14354t f79022a;

    public ViewOnClickListenerC14352s(C14354t c14354t) {
        Objects.requireNonNull(c14354t);
        this.f79022a = c14354t;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f79022a.m75121b();
    }
}
