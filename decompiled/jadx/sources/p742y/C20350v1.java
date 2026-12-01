package p742y;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.AbstractC0665b;
import androidx.camera.core.InterfaceC0667d;

/* JADX INFO: renamed from: y.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class C20350v1 extends AbstractC0665b {

    /* JADX INFO: renamed from: d */
    public final Object f100336d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20358y0 f100337e;

    /* JADX INFO: renamed from: f */
    public Rect f100338f;

    /* JADX INFO: renamed from: g */
    public final int f100339g;

    /* JADX INFO: renamed from: h */
    public final int f100340h;

    public C20350v1(InterfaceC0667d interfaceC0667d, Size size, InterfaceC20358y0 interfaceC20358y0) {
        super(interfaceC0667d);
        this.f100336d = new Object();
        if (size == null) {
            this.f100339g = super.getWidth();
            this.f100340h = super.getHeight();
        } else {
            this.f100339g = size.getWidth();
            this.f100340h = size.getHeight();
        }
        this.f100337e = interfaceC20358y0;
    }

    @Override // androidx.camera.core.AbstractC0665b, androidx.camera.core.InterfaceC0667d
    /* JADX INFO: renamed from: V */
    public void mo159V(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f100336d) {
            this.f100338f = rect;
        }
    }

    @Override // androidx.camera.core.AbstractC0665b, androidx.camera.core.InterfaceC0667d
    /* JADX INFO: renamed from: e1 */
    public InterfaceC20358y0 mo160e1() {
        return this.f100337e;
    }

    @Override // androidx.camera.core.AbstractC0665b, androidx.camera.core.InterfaceC0667d
    public int getHeight() {
        return this.f100340h;
    }

    @Override // androidx.camera.core.AbstractC0665b, androidx.camera.core.InterfaceC0667d
    public int getWidth() {
        return this.f100339g;
    }

    public C20350v1(InterfaceC0667d interfaceC0667d, InterfaceC20358y0 interfaceC20358y0) {
        this(interfaceC0667d, null, interfaceC20358y0);
    }
}
