package p742y;

import androidx.camera.core.AbstractC0665b;
import androidx.camera.core.InterfaceC0667d;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: y.w1 */
/* JADX INFO: loaded from: classes.dex */
public final class C20353w1 extends AbstractC0665b {

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f100342d;

    public C20353w1(InterfaceC0667d interfaceC0667d) {
        super(interfaceC0667d);
        this.f100342d = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.AbstractC0665b, androidx.camera.core.InterfaceC0667d, java.lang.AutoCloseable
    public void close() {
        if (this.f100342d.getAndSet(true)) {
            return;
        }
        super.close();
    }
}
