package p591r0;

import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.InterfaceC0667d;
import androidx.camera.extensions.internal.compat.quirk.CaptureOutputSurfaceOccupiedQuirk;
import p022b0.InterfaceC1389l1;
import p270d0.C12936a;
import p565q0.C17529b;
import p742y.C20287d1;
import p742y.C20303h1;

/* JADX INFO: renamed from: r0.b */
/* JADX INFO: loaded from: classes.dex */
public class C17963b {

    /* JADX INFO: renamed from: b */
    public final ImageWriter f92184b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1389l1 f92185c;

    /* JADX INFO: renamed from: e */
    public final Surface f92187e;

    /* JADX INFO: renamed from: f */
    public final boolean f92188f;

    /* JADX INFO: renamed from: g */
    public final boolean f92189g;

    /* JADX INFO: renamed from: a */
    public final Object f92183a = new Object();

    /* JADX INFO: renamed from: d */
    public boolean f92186d = false;

    /* JADX INFO: renamed from: h */
    public long f92190h = -1;

    /* JADX INFO: renamed from: r0.b$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m87574a(Image image, long j10) {
            image.setTimestamp(j10);
        }
    }

    /* JADX INFO: renamed from: r0.b$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static void m87575a(ImageWriter imageWriter) {
            imageWriter.close();
        }

        /* JADX INFO: renamed from: b */
        public static ImageWriter m87576b(Surface surface, int i10, int i11) {
            return ImageWriter.newInstance(surface, i10, i11);
        }

        /* JADX INFO: renamed from: c */
        public static void m87577c(ImageWriter imageWriter, Image image) {
            imageWriter.queueInputImage(image);
        }
    }

    public C17963b(Surface surface, Size size, boolean z10) {
        this.f92189g = z10;
        boolean z11 = C17529b.m85560b(CaptureOutputSurfaceOccupiedQuirk.class) != null || z10;
        this.f92188f = z11;
        if (Build.VERSION.SDK_INT < 29 || !z11) {
            this.f92187e = surface;
            this.f92185c = null;
            this.f92184b = null;
        } else {
            C20303h1.m95784a("CaptureOutputSurface", "Enabling intermediate surface");
            InterfaceC1389l1 interfaceC1389l1M95759a = C20287d1.m95759a(size.getWidth(), size.getHeight(), 35, 2);
            this.f92185c = interfaceC1389l1M95759a;
            this.f92187e = interfaceC1389l1M95759a.getSurface();
            this.f92184b = b.m87576b(surface, 2, 35);
            interfaceC1389l1M95759a.mo54e(new InterfaceC1389l1.a() { // from class: r0.a
                @Override // p022b0.InterfaceC1389l1.a
                /* JADX INFO: renamed from: a */
                public final void mo47a(InterfaceC1389l1 interfaceC1389l1) {
                    C17963b.m87570a(this.f92182a, interfaceC1389l1);
                }
            }, C12936a.m69824a());
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m87570a(C17963b c17963b, InterfaceC1389l1 interfaceC1389l1) {
        Image image;
        synchronized (c17963b.f92183a) {
            try {
                if (c17963b.f92186d) {
                    return;
                }
                InterfaceC0667d interfaceC0667dMo56g = interfaceC1389l1.mo56g();
                if (interfaceC0667dMo56g != null && (image = interfaceC0667dMo56g.getImage()) != null) {
                    if (c17963b.f92189g) {
                        long j10 = c17963b.f92190h;
                        if (j10 != -1) {
                            a.m87574a(image, j10);
                        }
                    }
                    b.m87577c(c17963b.f92184b, image);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m87571b() {
        synchronized (this.f92183a) {
            try {
                this.f92186d = true;
                if (Build.VERSION.SDK_INT >= 29 && this.f92188f) {
                    this.f92185c.mo53d();
                    this.f92185c.close();
                    b.m87575a(this.f92184b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public Surface m87572c() {
        return this.f92187e;
    }

    /* JADX INFO: renamed from: d */
    public void m87573d(long j10) {
        if (this.f92189g) {
            this.f92190h = j10;
        }
    }
}
