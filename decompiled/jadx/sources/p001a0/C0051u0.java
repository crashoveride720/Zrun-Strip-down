package p001a0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.InterfaceC0667d;
import java.nio.ByteBuffer;
import java.util.Objects;
import p022b0.C1434w2;
import p038c0.C2074h;
import p401j0.C14711b;
import p425k0.AbstractC15126b0;
import p630t1.C18595i;
import p742y.InterfaceC20358y0;

/* JADX INFO: renamed from: a0.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0051u0 implements InterfaceC0667d {

    /* JADX INFO: renamed from: a */
    public final Object f111a;

    /* JADX INFO: renamed from: b */
    public final int f112b;

    /* JADX INFO: renamed from: c */
    public final int f113c;

    /* JADX INFO: renamed from: d */
    public final Rect f114d;

    /* JADX INFO: renamed from: e */
    public InterfaceC0667d.a[] f115e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC20358y0 f116f;

    /* JADX INFO: renamed from: a0.u0$a */
    public class a implements InterfaceC0667d.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f117a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f118b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ByteBuffer f119c;

        public a(int i10, int i11, ByteBuffer byteBuffer) {
            this.f117a = i10;
            this.f118b = i11;
            this.f119c = byteBuffer;
        }

        @Override // androidx.camera.core.InterfaceC0667d.a
        /* JADX INFO: renamed from: q */
        public ByteBuffer mo163q() {
            return this.f119c;
        }

        @Override // androidx.camera.core.InterfaceC0667d.a
        /* JADX INFO: renamed from: r */
        public int mo164r() {
            return this.f117a;
        }

        @Override // androidx.camera.core.InterfaceC0667d.a
        /* JADX INFO: renamed from: s */
        public int mo165s() {
            return this.f118b;
        }
    }

    /* JADX INFO: renamed from: a0.u0$b */
    public class b implements InterfaceC20358y0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f120a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f121b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Matrix f122c;

        public b(long j10, int i10, Matrix matrix) {
            this.f120a = j10;
            this.f121b = i10;
            this.f122c = matrix;
        }

        @Override // p742y.InterfaceC20358y0
        /* JADX INFO: renamed from: a */
        public void mo166a(C2074h.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @Override // p742y.InterfaceC20358y0
        /* JADX INFO: renamed from: b */
        public C1434w2 mo167b() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // p742y.InterfaceC20358y0
        /* JADX INFO: renamed from: c */
        public int mo168c() {
            return this.f121b;
        }

        @Override // p742y.InterfaceC20358y0
        public long getTimestamp() {
            return this.f120a;
        }
    }

    public C0051u0(ByteBuffer byteBuffer, int i10, int i11, int i12, Rect rect, int i13, Matrix matrix, long j10) {
        this.f111a = new Object();
        this.f112b = i11;
        this.f113c = i12;
        this.f114d = rect;
        this.f116f = m157j(j10, i13, matrix);
        byteBuffer.rewind();
        this.f115e = new InterfaceC0667d.a[]{m158k(byteBuffer, i11 * i10, i10)};
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC20358y0 m157j(long j10, int i10, Matrix matrix) {
        return new b(j10, i10, matrix);
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC0667d.a m158k(ByteBuffer byteBuffer, int i10, int i11) {
        return new a(i10, i11, byteBuffer);
    }

    @Override // androidx.camera.core.InterfaceC0667d
    /* JADX INFO: renamed from: V */
    public void mo159V(Rect rect) {
        synchronized (this.f111a) {
            try {
                m161g();
                if (rect != null) {
                    this.f114d.set(rect);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.InterfaceC0667d, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f111a) {
            m161g();
            this.f115e = null;
        }
    }

    @Override // androidx.camera.core.InterfaceC0667d
    /* JADX INFO: renamed from: e1 */
    public InterfaceC20358y0 mo160e1() {
        InterfaceC20358y0 interfaceC20358y0;
        synchronized (this.f111a) {
            m161g();
            interfaceC20358y0 = this.f116f;
        }
        return interfaceC20358y0;
    }

    /* JADX INFO: renamed from: g */
    public final void m161g() {
        synchronized (this.f111a) {
            C18595i.m90010j(this.f115e != null, "The image is closed.");
        }
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public int getFormat() {
        synchronized (this.f111a) {
            m161g();
        }
        return 1;
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public int getHeight() {
        int i10;
        synchronized (this.f111a) {
            m161g();
            i10 = this.f113c;
        }
        return i10;
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public Image getImage() {
        synchronized (this.f111a) {
            m161g();
        }
        return null;
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public int getWidth() {
        int i10;
        synchronized (this.f111a) {
            m161g();
            i10 = this.f112b;
        }
        return i10;
    }

    @Override // androidx.camera.core.InterfaceC0667d
    /* JADX INFO: renamed from: z0 */
    public InterfaceC0667d.a[] mo162z0() {
        InterfaceC0667d.a[] aVarArr;
        synchronized (this.f111a) {
            m161g();
            InterfaceC0667d.a[] aVarArr2 = this.f115e;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    public C0051u0(Bitmap bitmap, Rect rect, int i10, Matrix matrix, long j10) {
        this(C14711b.m76404f(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public C0051u0(AbstractC15126b0<Bitmap> abstractC15126b0) {
        this(abstractC15126b0.mo78203c(), abstractC15126b0.mo78202b(), abstractC15126b0.mo78206f(), abstractC15126b0.mo78207g(), abstractC15126b0.mo78201a().getTimestamp());
    }
}
