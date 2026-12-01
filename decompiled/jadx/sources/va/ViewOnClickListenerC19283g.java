package va;

import android.view.View;
import java.util.concurrent.TimeUnit;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: va.g */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnClickListenerC19283g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final long f97408a;

    /* JADX INFO: renamed from: b */
    public final TimeUnit f97409b;

    /* JADX INFO: renamed from: c */
    public InterfaceC16567l<? super View, C20221e0> f97410c;

    /* JADX INFO: renamed from: d */
    public long f97411d;

    public ViewOnClickListenerC19283g(long j10, TimeUnit timeUnit, InterfaceC16567l<? super View, C20221e0> interfaceC16567l) {
        timeUnit.getClass();
        interfaceC16567l.getClass();
        this.f97408a = j10;
        this.f97409b = timeUnit;
        this.f97410c = interfaceC16567l;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f97411d > this.f97409b.toMillis(this.f97408a)) {
            this.f97411d = jCurrentTimeMillis;
            this.f97410c.invoke(view);
        }
    }
}
