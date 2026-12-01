package androidx.lifecycle;

import java.io.Closeable;
import java.util.Arrays;
import p471m2.C15856f;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: androidx.lifecycle.w0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1062w0 {
    private final C15856f impl;

    public AbstractC1062w0(InterfaceC20877n0 interfaceC20877n0, AutoCloseable... autoCloseableArr) {
        interfaceC20877n0.getClass();
        autoCloseableArr.getClass();
        this.impl = new C15856f(interfaceC20877n0, (AutoCloseable[]) Arrays.copyOf(autoCloseableArr, autoCloseableArr.length));
    }

    public final void addCloseable(String str, AutoCloseable autoCloseable) {
        str.getClass();
        autoCloseable.getClass();
        C15856f c15856f = this.impl;
        if (c15856f != null) {
            c15856f.m81091e(str, autoCloseable);
        }
    }

    public final void clear$lifecycle_viewmodel_release() {
        C15856f c15856f = this.impl;
        if (c15856f != null) {
            c15856f.m81092f();
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String str) {
        str.getClass();
        C15856f c15856f = this.impl;
        if (c15856f != null) {
            return (T) c15856f.m81094h(str);
        }
        return null;
    }

    public void onCleared() {
    }

    public void addCloseable(AutoCloseable autoCloseable) {
        autoCloseable.getClass();
        C15856f c15856f = this.impl;
        if (c15856f != null) {
            c15856f.m81090d(autoCloseable);
        }
    }

    public /* synthetic */ void addCloseable(Closeable closeable) {
        closeable.getClass();
        C15856f c15856f = this.impl;
        if (c15856f != null) {
            c15856f.m81090d(closeable);
        }
    }

    public AbstractC1062w0(InterfaceC20877n0 interfaceC20877n0) {
        interfaceC20877n0.getClass();
        this.impl = new C15856f(interfaceC20877n0);
    }

    public AbstractC1062w0(AutoCloseable... autoCloseableArr) {
        autoCloseableArr.getClass();
        this.impl = new C15856f((AutoCloseable[]) Arrays.copyOf(autoCloseableArr, autoCloseableArr.length));
    }

    public AbstractC1062w0() {
        this.impl = new C15856f();
    }

    public /* synthetic */ AbstractC1062w0(Closeable... closeableArr) {
        closeableArr.getClass();
        this.impl = new C15856f((AutoCloseable[]) Arrays.copyOf(closeableArr, closeableArr.length));
    }
}
