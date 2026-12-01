package p022b0;

import android.graphics.Rect;
import androidx.camera.core.ImageCapture;
import java.util.Collections;
import java.util.List;
import p001a0.InterfaceC0030k;
import p293e0.C13238n;
import p518og.InterfaceFutureC16850n;
import p742y.InterfaceC20321m;

/* JADX INFO: renamed from: b0.c0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1349c0 extends InterfaceC20321m {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1349c0 f6258a = new b();

    /* JADX INFO: renamed from: b0.c0$a */
    public class a implements InterfaceC0030k {
        public a() {
        }

        @Override // p001a0.InterfaceC0030k
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC16850n<Void> mo97a() {
            return C13238n.m71009p(null);
        }

        @Override // p001a0.InterfaceC0030k
        /* JADX INFO: renamed from: b */
        public InterfaceFutureC16850n<Void> mo98b() {
            return C13238n.m71009p(null);
        }
    }

    /* JADX INFO: renamed from: b0.c0$b */
    public class b implements InterfaceC1349c0 {
        @Override // p022b0.InterfaceC1349c0
        /* JADX INFO: renamed from: a */
        public void mo7200a(C1398n2.b bVar) {
        }

        @Override // p022b0.InterfaceC1349c0
        /* JADX INFO: renamed from: b */
        public InterfaceFutureC16850n<List<Void>> mo7201b(List<C1412r0> list, int i10, int i11) {
            return C13238n.m71009p(Collections.EMPTY_LIST);
        }

        @Override // p022b0.InterfaceC1349c0
        /* JADX INFO: renamed from: c */
        public void mo7202c(InterfaceC1420t0 interfaceC1420t0) {
        }

        @Override // p022b0.InterfaceC1349c0
        /* JADX INFO: renamed from: d */
        public Rect mo7203d() {
            return new Rect();
        }

        @Override // p022b0.InterfaceC1349c0
        /* JADX INFO: renamed from: e */
        public void mo7204e(int i10) {
        }

        @Override // p742y.InterfaceC20321m
        /* JADX INFO: renamed from: f */
        public InterfaceFutureC16850n<Void> mo7209f(boolean z10) {
            return C13238n.m71009p(null);
        }

        @Override // p022b0.InterfaceC1349c0
        /* JADX INFO: renamed from: g */
        public InterfaceC1420t0 mo7205g() {
            return null;
        }

        @Override // p022b0.InterfaceC1349c0
        /* JADX INFO: renamed from: j */
        public void mo7208j() {
        }
    }

    /* JADX INFO: renamed from: b0.c0$c */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: a */
        public C1399o f6260a;

        public c(C1399o c1399o) {
            this.f6260a = c1399o;
        }
    }

    /* JADX INFO: renamed from: b0.c0$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo7210a();

        /* JADX INFO: renamed from: b */
        void mo7211b(List<C1412r0> list);
    }

    /* JADX INFO: renamed from: a */
    void mo7200a(C1398n2.b bVar);

    /* JADX INFO: renamed from: b */
    InterfaceFutureC16850n<List<Void>> mo7201b(List<C1412r0> list, int i10, int i11);

    /* JADX INFO: renamed from: c */
    void mo7202c(InterfaceC1420t0 interfaceC1420t0);

    /* JADX INFO: renamed from: d */
    Rect mo7203d();

    /* JADX INFO: renamed from: e */
    void mo7204e(int i10);

    /* JADX INFO: renamed from: g */
    InterfaceC1420t0 mo7205g();

    /* JADX INFO: renamed from: h */
    default InterfaceFutureC16850n<InterfaceC0030k> mo7206h(int i10, int i11) {
        return C13238n.m71009p(new a());
    }

    /* JADX INFO: renamed from: i */
    default void mo7207i(ImageCapture.InterfaceC0661g interfaceC0661g) {
    }

    /* JADX INFO: renamed from: j */
    void mo7208j();
}
