package p045c7;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import no.InterfaceC16567l;
import p314eo.C13437h;
import p739xn.C20221e0;
import p739xn.C20233o;
import p766yo.C20876n;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: c7.m */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2148m<T extends View> extends InterfaceC2146k {

    /* JADX INFO: renamed from: c7.m$a */
    public static final class a implements InterfaceC16567l<Throwable, C20221e0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2148m<T> f9790a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewTreeObserver f9791b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f9792c;

        public a(InterfaceC2148m<T> interfaceC2148m, ViewTreeObserver viewTreeObserver, b bVar) {
            this.f9790a = interfaceC2148m;
            this.f9791b = viewTreeObserver;
            this.f9792c = bVar;
        }

        /* JADX INFO: renamed from: b */
        public final void m9142b(Throwable th2) {
            this.f9790a.m9141e(this.f9791b, this.f9792c);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m9142b(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: c7.m$b */
    public static final class b implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        public boolean f9793a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC2148m<T> f9794b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ViewTreeObserver f9795c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC20867l<C2144i> f9796d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC2148m<T> interfaceC2148m, ViewTreeObserver viewTreeObserver, InterfaceC20867l<? super C2144i> interfaceC20867l) {
            this.f9794b = interfaceC2148m;
            this.f9795c = viewTreeObserver;
            this.f9796d = interfaceC20867l;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            C2144i size = this.f9794b.getSize();
            if (size != null) {
                this.f9794b.m9141e(this.f9795c, this);
                if (!this.f9793a) {
                    this.f9793a = true;
                    this.f9796d.resumeWith(C20233o.m95611b(size));
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ <T extends View> Object m9138c(InterfaceC2148m<T> interfaceC2148m, InterfaceC2014e<? super C2144i> interfaceC2014e) {
        C2144i size = interfaceC2148m.getSize();
        if (size != null) {
            return size;
        }
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        ViewTreeObserver viewTreeObserver = interfaceC2148m.getView().getViewTreeObserver();
        b bVar = new b(interfaceC2148m, viewTreeObserver, c20876n);
        viewTreeObserver.addOnPreDrawListener(bVar);
        c20876n.mo75287q(new a(interfaceC2148m, viewTreeObserver, bVar));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    @Override // p045c7.InterfaceC2146k
    /* JADX INFO: renamed from: a */
    default Object mo9126a(InterfaceC2014e<? super C2144i> interfaceC2014e) {
        return m9138c(this, interfaceC2014e);
    }

    /* JADX INFO: renamed from: d */
    default InterfaceC2136a m9140d(int i10, int i11, int i12) {
        if (i10 == -2) {
            return InterfaceC2136a.b.f9766a;
        }
        int i13 = i10 - i12;
        if (i13 > 0) {
            return InterfaceC2136a.a.m9118a(C2137b.m9124a(i13));
        }
        int i14 = i11 - i12;
        if (i14 > 0) {
            return InterfaceC2136a.a.m9118a(C2137b.m9124a(i14));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    default void m9141e(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        } else {
            getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        }
    }

    /* JADX INFO: renamed from: f */
    default boolean mo9127f() {
        return true;
    }

    default InterfaceC2136a getHeight() {
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        return m9140d(layoutParams != null ? layoutParams.height : -1, getView().getHeight(), mo9127f() ? getView().getPaddingTop() + getView().getPaddingBottom() : 0);
    }

    default C2144i getSize() {
        InterfaceC2136a height;
        InterfaceC2136a width = getWidth();
        if (width == null || (height = getHeight()) == null) {
            return null;
        }
        return new C2144i(width, height);
    }

    T getView();

    default InterfaceC2136a getWidth() {
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        return m9140d(layoutParams != null ? layoutParams.width : -1, getView().getWidth(), mo9127f() ? getView().getPaddingLeft() + getView().getPaddingRight() : 0);
    }
}
