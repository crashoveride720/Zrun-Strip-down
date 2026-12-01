package p045c7;

import android.view.View;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: c7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2140e<T extends View> implements InterfaceC2148m<T> {

    /* JADX INFO: renamed from: c */
    public final T f9772c;

    /* JADX INFO: renamed from: d */
    public final boolean f9773d;

    public C2140e(T t10, boolean z10) {
        this.f9772c = t10;
        this.f9773d = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2140e)) {
            return false;
        }
        C2140e c2140e = (C2140e) obj;
        return C15526s.m79938b(this.f9772c, c2140e.f9772c) && this.f9773d == c2140e.f9773d;
    }

    @Override // p045c7.InterfaceC2148m
    /* JADX INFO: renamed from: f */
    public boolean mo9127f() {
        return this.f9773d;
    }

    @Override // p045c7.InterfaceC2148m
    public T getView() {
        return this.f9772c;
    }

    public int hashCode() {
        return (this.f9772c.hashCode() * 31) + Boolean.hashCode(this.f9773d);
    }

    public String toString() {
        return "RealViewSizeResolver(view=" + this.f9772c + ", subtractPadding=" + this.f9773d + ')';
    }
}
