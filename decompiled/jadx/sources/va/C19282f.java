package va;

import android.view.View;
import java.util.concurrent.TimeUnit;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: va.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C19282f {
    /* JADX INFO: renamed from: a */
    public static final void m93136a(View view, long j10, TimeUnit timeUnit, InterfaceC16567l<? super View, C20221e0> interfaceC16567l) {
        view.getClass();
        timeUnit.getClass();
        interfaceC16567l.getClass();
        view.setOnClickListener(new ViewOnClickListenerC19283g(j10, timeUnit, interfaceC16567l));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m93137b(View view, long j10, TimeUnit timeUnit, InterfaceC16567l interfaceC16567l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 500;
        }
        if ((i10 & 2) != 0) {
            timeUnit = TimeUnit.MILLISECONDS;
        }
        m93136a(view, j10, timeUnit, interfaceC16567l);
    }
}
