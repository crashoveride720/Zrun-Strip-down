package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import p022b0.C1434w2;
import p742y.AbstractC20291e1;
import p742y.InterfaceC20358y0;

/* JADX INFO: renamed from: androidx.camera.core.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0664a implements InterfaceC0667d {

    /* JADX INFO: renamed from: a */
    public final Image f2876a;

    /* JADX INFO: renamed from: b */
    public final a[] f2877b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20358y0 f2878c;

    /* JADX INFO: renamed from: androidx.camera.core.a$a */
    public static final class a implements InterfaceC0667d.a {

        /* JADX INFO: renamed from: a */
        public final Image.Plane f2879a;

        public a(Image.Plane plane) {
            this.f2879a = plane;
        }

        @Override // androidx.camera.core.InterfaceC0667d.a
        /* JADX INFO: renamed from: q */
        public ByteBuffer mo163q() {
            return this.f2879a.getBuffer();
        }

        @Override // androidx.camera.core.InterfaceC0667d.a
        /* JADX INFO: renamed from: r */
        public int mo164r() {
            return this.f2879a.getRowStride();
        }

        @Override // androidx.camera.core.InterfaceC0667d.a
        /* JADX INFO: renamed from: s */
        public int mo165s() {
            return this.f2879a.getPixelStride();
        }
    }

    public C0664a(Image image) {
        this.f2876a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f2877b = new a[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.f2877b[i10] = new a(planes[i10]);
            }
        } else {
            this.f2877b = new a[0];
        }
        this.f2878c = AbstractC20291e1.m95762d(C1434w2.m7618b(), image.getTimestamp(), 0, new Matrix());
    }

    @Override // androidx.camera.core.InterfaceC0667d
    /* JADX INFO: renamed from: V */
    public void mo159V(Rect rect) {
        this.f2876a.setCropRect(rect);
    }

    @Override // androidx.camera.core.InterfaceC0667d, java.lang.AutoCloseable
    public void close() {
        this.f2876a.close();
    }

    @Override // androidx.camera.core.InterfaceC0667d
    /* JADX INFO: renamed from: e1 */
    public InterfaceC20358y0 mo160e1() {
        return this.f2878c;
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public int getFormat() {
        return this.f2876a.getFormat();
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public int getHeight() {
        return this.f2876a.getHeight();
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public Image getImage() {
        return this.f2876a;
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public int getWidth() {
        return this.f2876a.getWidth();
    }

    @Override // androidx.camera.core.InterfaceC0667d
    /* JADX INFO: renamed from: z0 */
    public InterfaceC0667d.a[] mo162z0() {
        return this.f2877b;
    }
}
