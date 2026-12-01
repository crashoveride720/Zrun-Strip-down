package androidx.lifecycle;

import p471m2.C15851a;
import p471m2.C15852b;
import p471m2.C15855e;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: androidx.lifecycle.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1064x0 {

    /* JADX INFO: renamed from: a */
    public static final C15855e f4606a = new C15855e();

    /* JADX INFO: renamed from: a */
    public static final InterfaceC20877n0 m5375a(AbstractC1062w0 abstractC1062w0) {
        C15851a c15851aM81085b;
        abstractC1062w0.getClass();
        synchronized (f4606a) {
            c15851aM81085b = (C15851a) abstractC1062w0.getCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c15851aM81085b == null) {
                c15851aM81085b = C15852b.m81085b();
                abstractC1062w0.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c15851aM81085b);
            }
        }
        return c15851aM81085b;
    }
}
