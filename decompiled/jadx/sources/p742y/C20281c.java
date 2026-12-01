package p742y;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import androidx.camera.core.C0664a;
import androidx.camera.core.InterfaceC0667d;
import java.util.concurrent.Executor;
import p022b0.InterfaceC1389l1;
import p038c0.C2078l;

/* JADX INFO: renamed from: y.c */
/* JADX INFO: loaded from: classes.dex */
public class C20281c implements InterfaceC1389l1 {

    /* JADX INFO: renamed from: a */
    public final ImageReader f100096a;

    /* JADX INFO: renamed from: b */
    public final Object f100097b = new Object();

    /* JADX INFO: renamed from: c */
    public boolean f100098c = true;

    public C20281c(ImageReader imageReader) {
        this.f100096a = imageReader;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m95748b(final C20281c c20281c, Executor executor, final InterfaceC1389l1.a aVar, ImageReader imageReader) {
        synchronized (c20281c.f100097b) {
            try {
                if (!c20281c.f100098c) {
                    executor.execute(new Runnable() { // from class: y.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            C20281c.m95749h(this.f100080a, aVar);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m95749h(C20281c c20281c, InterfaceC1389l1.a aVar) {
        c20281c.getClass();
        aVar.mo47a(c20281c);
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: a */
    public InterfaceC0667d mo51a() {
        Image imageAcquireLatestImage;
        synchronized (this.f100097b) {
            try {
                imageAcquireLatestImage = this.f100096a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (!m95750i(e10)) {
                    throw e10;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new C0664a(imageAcquireLatestImage);
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: c */
    public int mo52c() {
        int imageFormat;
        synchronized (this.f100097b) {
            imageFormat = this.f100096a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // p022b0.InterfaceC1389l1
    public void close() {
        synchronized (this.f100097b) {
            this.f100096a.close();
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: d */
    public void mo53d() {
        synchronized (this.f100097b) {
            this.f100098c = true;
            this.f100096a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: e */
    public void mo54e(final InterfaceC1389l1.a aVar, final Executor executor) {
        synchronized (this.f100097b) {
            this.f100098c = false;
            this.f100096a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: y.a
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    C20281c.m95748b(this.f100051a, executor, aVar, imageReader);
                }
            }, C2078l.m8926a());
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: f */
    public int mo55f() {
        int maxImages;
        synchronized (this.f100097b) {
            maxImages = this.f100096a.getMaxImages();
        }
        return maxImages;
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: g */
    public InterfaceC0667d mo56g() {
        Image imageAcquireNextImage;
        synchronized (this.f100097b) {
            try {
                imageAcquireNextImage = this.f100096a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (!m95750i(e10)) {
                    throw e10;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new C0664a(imageAcquireNextImage);
        }
    }

    @Override // p022b0.InterfaceC1389l1
    public int getHeight() {
        int height;
        synchronized (this.f100097b) {
            height = this.f100096a.getHeight();
        }
        return height;
    }

    @Override // p022b0.InterfaceC1389l1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f100097b) {
            surface = this.f100096a.getSurface();
        }
        return surface;
    }

    @Override // p022b0.InterfaceC1389l1
    public int getWidth() {
        int width;
        synchronized (this.f100097b) {
            width = this.f100096a.getWidth();
        }
        return width;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m95750i(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }
}
