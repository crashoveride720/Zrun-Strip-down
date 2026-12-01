package p778z9;

import android.os.SystemClock;
import android.view.View;
import ba.C1570a;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: z9.d */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnClickListenerC21116d implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final long f102622a;

    /* JADX INFO: renamed from: b */
    public InterfaceC16567l<? super View, C20221e0> f102623b;

    /* JADX INFO: renamed from: c */
    public long f102624c;

    public ViewOnClickListenerC21116d(long j10, InterfaceC16567l<? super View, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        this.f102622a = j10;
        this.f102623b = interfaceC16567l;
    }

    /* JADX INFO: renamed from: a */
    public final long m98635a() {
        C1570a c1570a = C1570a.f7203a;
        return c1570a.m8212b() ? c1570a.m8213c() : this.f102624c;
    }

    /* JADX INFO: renamed from: b */
    public final void m98636b(long j10) {
        C1570a c1570a = C1570a.f7203a;
        if (c1570a.m8212b()) {
            c1570a.m8215e(j10);
        } else {
            this.f102624c = j10;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - m98635a() > this.f102622a) {
            m98636b(jElapsedRealtime);
            this.f102623b.invoke(view);
        }
    }
}
