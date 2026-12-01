package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p742y.InterfaceC20358y0;

/* JADX INFO: renamed from: androidx.camera.core.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0665b implements InterfaceC0667d {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0667d f2881b;

    /* JADX INFO: renamed from: a */
    public final Object f2880a = new Object();

    /* JADX INFO: renamed from: c */
    public final Set<a> f2882c = new HashSet();

    /* JADX INFO: renamed from: androidx.camera.core.b$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo223b(InterfaceC0667d interfaceC0667d);
    }

    public AbstractC0665b(InterfaceC0667d interfaceC0667d) {
        this.f2881b = interfaceC0667d;
    }

    @Override // androidx.camera.core.InterfaceC0667d
    /* JADX INFO: renamed from: V */
    public void mo159V(Rect rect) {
        this.f2881b.mo159V(rect);
    }

    /* JADX INFO: renamed from: c */
    public void m3090c(a aVar) {
        synchronized (this.f2880a) {
            this.f2882c.add(aVar);
        }
    }

    @Override // androidx.camera.core.InterfaceC0667d, java.lang.AutoCloseable
    public void close() {
        this.f2881b.close();
        m3091g();
    }

    @Override // androidx.camera.core.InterfaceC0667d
    /* JADX INFO: renamed from: e1 */
    public InterfaceC20358y0 mo160e1() {
        return this.f2881b.mo160e1();
    }

    /* JADX INFO: renamed from: g */
    public void m3091g() {
        HashSet hashSet;
        synchronized (this.f2880a) {
            hashSet = new HashSet(this.f2882c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo223b(this);
        }
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public int getFormat() {
        return this.f2881b.getFormat();
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public int getHeight() {
        return this.f2881b.getHeight();
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public Image getImage() {
        return this.f2881b.getImage();
    }

    @Override // androidx.camera.core.InterfaceC0667d
    public int getWidth() {
        return this.f2881b.getWidth();
    }

    @Override // androidx.camera.core.InterfaceC0667d
    /* JADX INFO: renamed from: z0 */
    public InterfaceC0667d.a[] mo162z0() {
        return this.f2881b.mo162z0();
    }
}
