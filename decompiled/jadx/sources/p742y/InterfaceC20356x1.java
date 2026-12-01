package p742y;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import p022b0.InterfaceC1368g0;
import p630t1.InterfaceC18587a;

/* JADX INFO: renamed from: y.x1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20356x1 extends Closeable {

    /* JADX INFO: renamed from: y.x1$a */
    public static abstract class a {
        /* JADX INFO: renamed from: f */
        public static a m95991f(Size size, Rect rect, InterfaceC1368g0 interfaceC1368g0, int i10, boolean z10) {
            return new C20301h(size, rect, interfaceC1368g0, i10, z10);
        }

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC1368g0 mo95779a();

        /* JADX INFO: renamed from: b */
        public abstract Rect mo95780b();

        /* JADX INFO: renamed from: c */
        public abstract Size mo95781c();

        /* JADX INFO: renamed from: d */
        public abstract boolean mo95782d();

        /* JADX INFO: renamed from: e */
        public abstract int mo95783e();
    }

    /* JADX INFO: renamed from: y.x1$b */
    public static abstract class b {
        /* JADX INFO: renamed from: c */
        public static b m95992c(int i10, InterfaceC20356x1 interfaceC20356x1) {
            return new C20305i(i10, interfaceC20356x1);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo95797a();

        /* JADX INFO: renamed from: b */
        public abstract InterfaceC20356x1 mo95798b();
    }

    /* JADX INFO: renamed from: D0 */
    void mo78253D0(float[] fArr, float[] fArr2);

    /* JADX INFO: renamed from: F0 */
    Surface mo78254F0(Executor executor, InterfaceC18587a<b> interfaceC18587a);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    default int getFormat() {
        return 34;
    }

    Size getSize();

    /* JADX INFO: renamed from: o */
    default void mo78257o(float[] fArr, float[] fArr2, boolean z10) {
    }
}
