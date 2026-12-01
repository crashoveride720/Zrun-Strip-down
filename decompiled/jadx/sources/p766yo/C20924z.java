package p766yo;

import bo.InterfaceC2018i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16572q;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C20924z<R> {

    /* JADX INFO: renamed from: a */
    public final R f102136a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20862k f102137b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16572q<Throwable, R, InterfaceC2018i, C20221e0> f102138c;

    /* JADX INFO: renamed from: d */
    public final Object f102139d;

    /* JADX INFO: renamed from: e */
    public final Throwable f102140e;

    public /* synthetic */ C20924z(Object obj, InterfaceC20862k interfaceC20862k, InterfaceC16572q interfaceC16572q, Object obj2, Throwable th2, int i10, C15509j c15509j) {
        this(obj, (i10 & 2) != 0 ? null : interfaceC20862k, (i10 & 4) != 0 ? null : interfaceC16572q, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C20924z m98074b(C20924z c20924z, Object obj, InterfaceC20862k interfaceC20862k, InterfaceC16572q interfaceC16572q, Object obj2, Throwable th2, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = c20924z.f102136a;
        }
        if ((i10 & 2) != 0) {
            interfaceC20862k = c20924z.f102137b;
        }
        if ((i10 & 4) != 0) {
            interfaceC16572q = c20924z.f102138c;
        }
        if ((i10 & 8) != 0) {
            obj2 = c20924z.f102139d;
        }
        if ((i10 & 16) != 0) {
            th2 = c20924z.f102140e;
        }
        Throwable th3 = th2;
        InterfaceC16572q interfaceC16572q2 = interfaceC16572q;
        return c20924z.m98075a(obj, interfaceC20862k, interfaceC16572q2, obj2, th3);
    }

    /* JADX INFO: renamed from: a */
    public final C20924z<R> m98075a(R r10, InterfaceC20862k interfaceC20862k, InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q, Object obj, Throwable th2) {
        return new C20924z<>(r10, interfaceC20862k, interfaceC16572q, obj, th2);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m98076c() {
        return this.f102140e != null;
    }

    /* JADX INFO: renamed from: d */
    public final void m98077d(C20876n<?> c20876n, Throwable th2) {
        InterfaceC20862k interfaceC20862k = this.f102137b;
        if (interfaceC20862k != null) {
            c20876n.m98008n(interfaceC20862k, th2);
        }
        InterfaceC16572q<Throwable, R, InterfaceC2018i, C20221e0> interfaceC16572q = this.f102138c;
        if (interfaceC16572q != null) {
            c20876n.m98009r(interfaceC16572q, th2, this.f102136a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20924z)) {
            return false;
        }
        C20924z c20924z = (C20924z) obj;
        return C15526s.m79938b(this.f102136a, c20924z.f102136a) && C15526s.m79938b(this.f102137b, c20924z.f102137b) && C15526s.m79938b(this.f102138c, c20924z.f102138c) && C15526s.m79938b(this.f102139d, c20924z.f102139d) && C15526s.m79938b(this.f102140e, c20924z.f102140e);
    }

    public int hashCode() {
        R r10 = this.f102136a;
        int iHashCode = (r10 == null ? 0 : r10.hashCode()) * 31;
        InterfaceC20862k interfaceC20862k = this.f102137b;
        int iHashCode2 = (iHashCode + (interfaceC20862k == null ? 0 : interfaceC20862k.hashCode())) * 31;
        InterfaceC16572q<Throwable, R, InterfaceC2018i, C20221e0> interfaceC16572q = this.f102138c;
        int iHashCode3 = (iHashCode2 + (interfaceC16572q == null ? 0 : interfaceC16572q.hashCode())) * 31;
        Object obj = this.f102139d;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        Throwable th2 = this.f102140e;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f102136a + ", cancelHandler=" + this.f102137b + ", onCancellation=" + this.f102138c + ", idempotentResume=" + this.f102139d + ", cancelCause=" + this.f102140e + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20924z(R r10, InterfaceC20862k interfaceC20862k, InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q, Object obj, Throwable th2) {
        this.f102136a = r10;
        this.f102137b = interfaceC20862k;
        this.f102138c = interfaceC16572q;
        this.f102139d = obj;
        this.f102140e = th2;
    }
}
