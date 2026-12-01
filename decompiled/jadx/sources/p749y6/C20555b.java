package p749y6;

import no.InterfaceC16567l;

/* JADX INFO: renamed from: y6.b */
/* JADX INFO: loaded from: classes.dex */
public final class C20555b<P, T> {

    /* JADX INFO: renamed from: a */
    public InterfaceC16567l<? super P, ? extends T> f101217a;

    /* JADX INFO: renamed from: b */
    public Object f101218b = C20557d.f101219a;

    public C20555b(InterfaceC16567l<? super P, ? extends T> interfaceC16567l) {
        this.f101217a = interfaceC16567l;
    }

    /* JADX INFO: renamed from: a */
    public final T m96968a(P p10) {
        T tInvoke;
        T t10 = (T) this.f101218b;
        C20557d c20557d = C20557d.f101219a;
        if (t10 != c20557d) {
            return t10;
        }
        synchronized (this) {
            tInvoke = (T) this.f101218b;
            if (tInvoke == c20557d) {
                InterfaceC16567l<? super P, ? extends T> interfaceC16567l = this.f101217a;
                interfaceC16567l.getClass();
                tInvoke = interfaceC16567l.invoke(p10);
                this.f101218b = tInvoke;
                this.f101217a = null;
            }
        }
        return tInvoke;
    }
}
