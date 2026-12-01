package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import p742y.InterfaceC20358y0;

/* JADX INFO: renamed from: androidx.camera.core.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0667d extends AutoCloseable {

    /* JADX INFO: renamed from: androidx.camera.core.d$a */
    public interface a {
        /* JADX INFO: renamed from: q */
        ByteBuffer mo163q();

        /* JADX INFO: renamed from: r */
        int mo164r();

        /* JADX INFO: renamed from: s */
        int mo165s();
    }

    /* JADX INFO: renamed from: V */
    void mo159V(Rect rect);

    @Override // java.lang.AutoCloseable
    void close();

    /* JADX INFO: renamed from: e1 */
    InterfaceC20358y0 mo160e1();

    int getFormat();

    int getHeight();

    Image getImage();

    int getWidth();

    @SuppressLint({"ArrayReturn"})
    /* JADX INFO: renamed from: z0 */
    a[] mo162z0();
}
