package p031b9;

import android.content.Context;

/* JADX INFO: renamed from: b9.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C1554d implements InterfaceC1552b {

    /* JADX INFO: renamed from: a */
    public final Context f7163a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1552b.a f7164b;

    public C1554d(Context context, InterfaceC1552b.a aVar) {
        this.f7163a = context.getApplicationContext();
        this.f7164b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m8174a() {
        C1568r.m8197a(this.f7163a).m8200d(this.f7164b);
    }

    /* JADX INFO: renamed from: b */
    public final void m8175b() {
        C1568r.m8197a(this.f7163a).m8201e(this.f7164b);
    }

    @Override // p031b9.InterfaceC1562l
    public void onDestroy() {
    }

    @Override // p031b9.InterfaceC1562l
    public void onStart() {
        m8174a();
    }

    @Override // p031b9.InterfaceC1562l
    public void onStop() {
        m8175b();
    }
}
