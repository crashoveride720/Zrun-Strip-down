package p756yd;

import android.view.View;
import java.util.Objects;

/* JADX INFO: renamed from: yd.m */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnClickListenerC20644m implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BinderC20655x f101490a;

    public ViewOnClickListenerC20644m(BinderC20655x binderC20655x) {
        Objects.requireNonNull(binderC20655x);
        this.f101490a = binderC20655x;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BinderC20655x binderC20655x = this.f101490a;
        binderC20655x.f101526w = 2;
        binderC20655x.f101504a.finish();
    }
}
