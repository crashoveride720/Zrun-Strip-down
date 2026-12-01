package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.C0668e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p022b0.AbstractC1391m;
import p022b0.InterfaceC1389l1;
import p022b0.InterfaceC1431w;
import p318f0.C13457c;
import p630t1.C18595i;
import p742y.C20281c;
import p742y.C20303h1;
import p742y.C20350v1;
import p742y.InterfaceC20358y0;

/* JADX INFO: renamed from: androidx.camera.core.e */
/* JADX INFO: loaded from: classes.dex */
public class C0668e implements InterfaceC1389l1, AbstractC0665b.a {

    /* JADX INFO: renamed from: a */
    public final Object f2890a;

    /* JADX INFO: renamed from: b */
    public AbstractC1391m f2891b;

    /* JADX INFO: renamed from: c */
    public int f2892c;

    /* JADX INFO: renamed from: d */
    public InterfaceC1389l1.a f2893d;

    /* JADX INFO: renamed from: e */
    public boolean f2894e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1389l1 f2895f;

    /* JADX INFO: renamed from: g */
    public InterfaceC1389l1.a f2896g;

    /* JADX INFO: renamed from: h */
    public Executor f2897h;

    /* JADX INFO: renamed from: i */
    public final LongSparseArray<InterfaceC20358y0> f2898i;

    /* JADX INFO: renamed from: j */
    public final LongSparseArray<InterfaceC0667d> f2899j;

    /* JADX INFO: renamed from: k */
    public int f2900k;

    /* JADX INFO: renamed from: l */
    public final List<InterfaceC0667d> f2901l;

    /* JADX INFO: renamed from: m */
    public final List<InterfaceC0667d> f2902m;

    /* JADX INFO: renamed from: androidx.camera.core.e$a */
    public class a extends AbstractC1391m {
        public a() {
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: b */
        public void mo3109b(int i10, InterfaceC1431w interfaceC1431w) {
            super.mo3109b(i10, interfaceC1431w);
            C0668e.this.m3108q(interfaceC1431w);
        }
    }

    public C0668e(InterfaceC1389l1 interfaceC1389l1) {
        this.f2890a = new Object();
        this.f2891b = new a();
        this.f2892c = 0;
        this.f2893d = new InterfaceC1389l1.a() { // from class: y.i1
            @Override // p022b0.InterfaceC1389l1.a
            /* JADX INFO: renamed from: a */
            public final void mo47a(InterfaceC1389l1 interfaceC1389l2) {
                C0668e.m3100i(this.f100150a, interfaceC1389l2);
            }
        };
        this.f2894e = false;
        this.f2898i = new LongSparseArray<>();
        this.f2899j = new LongSparseArray<>();
        this.f2902m = new ArrayList();
        this.f2895f = interfaceC1389l1;
        this.f2900k = 0;
        this.f2901l = new ArrayList(mo55f());
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m3099h(C0668e c0668e, InterfaceC1389l1.a aVar) {
        c0668e.getClass();
        aVar.mo47a(c0668e);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m3100i(C0668e c0668e, InterfaceC1389l1 interfaceC1389l1) {
        synchronized (c0668e.f2890a) {
            c0668e.f2892c++;
        }
        c0668e.m3105n(interfaceC1389l1);
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC1389l1 m3101j(int i10, int i11, int i12, int i13) {
        return new C20281c(ImageReader.newInstance(i10, i11, i12, i13));
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: a */
    public InterfaceC0667d mo51a() {
        synchronized (this.f2890a) {
            try {
                if (this.f2901l.isEmpty()) {
                    return null;
                }
                if (this.f2900k >= this.f2901l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f2901l.size() - 1; i10++) {
                    if (!this.f2902m.contains(this.f2901l.get(i10))) {
                        arrayList.add(this.f2901l.get(i10));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0667d) it.next()).close();
                }
                int size = this.f2901l.size();
                List<InterfaceC0667d> list = this.f2901l;
                this.f2900k = size;
                InterfaceC0667d interfaceC0667d = list.get(size - 1);
                this.f2902m.add(interfaceC0667d);
                return interfaceC0667d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.AbstractC0665b.a
    /* JADX INFO: renamed from: b */
    public void mo223b(InterfaceC0667d interfaceC0667d) {
        synchronized (this.f2890a) {
            m3102k(interfaceC0667d);
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: c */
    public int mo52c() {
        int iMo52c;
        synchronized (this.f2890a) {
            iMo52c = this.f2895f.mo52c();
        }
        return iMo52c;
    }

    @Override // p022b0.InterfaceC1389l1
    public void close() {
        synchronized (this.f2890a) {
            try {
                if (this.f2894e) {
                    return;
                }
                Iterator it = new ArrayList(this.f2901l).iterator();
                while (it.hasNext()) {
                    ((InterfaceC0667d) it.next()).close();
                }
                this.f2901l.clear();
                this.f2895f.close();
                this.f2894e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: d */
    public void mo53d() {
        synchronized (this.f2890a) {
            this.f2895f.mo53d();
            this.f2896g = null;
            this.f2897h = null;
            this.f2892c = 0;
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: e */
    public void mo54e(InterfaceC1389l1.a aVar, Executor executor) {
        synchronized (this.f2890a) {
            this.f2896g = (InterfaceC1389l1.a) C18595i.m90007g(aVar);
            this.f2897h = (Executor) C18595i.m90007g(executor);
            this.f2895f.mo54e(this.f2893d, executor);
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: f */
    public int mo55f() {
        int iMo55f;
        synchronized (this.f2890a) {
            iMo55f = this.f2895f.mo55f();
        }
        return iMo55f;
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: g */
    public InterfaceC0667d mo56g() {
        synchronized (this.f2890a) {
            try {
                if (this.f2901l.isEmpty()) {
                    return null;
                }
                if (this.f2900k >= this.f2901l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List<InterfaceC0667d> list = this.f2901l;
                int i10 = this.f2900k;
                this.f2900k = i10 + 1;
                InterfaceC0667d interfaceC0667d = list.get(i10);
                this.f2902m.add(interfaceC0667d);
                return interfaceC0667d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p022b0.InterfaceC1389l1
    public int getHeight() {
        int height;
        synchronized (this.f2890a) {
            height = this.f2895f.getHeight();
        }
        return height;
    }

    @Override // p022b0.InterfaceC1389l1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f2890a) {
            surface = this.f2895f.getSurface();
        }
        return surface;
    }

    @Override // p022b0.InterfaceC1389l1
    public int getWidth() {
        int width;
        synchronized (this.f2890a) {
            width = this.f2895f.getWidth();
        }
        return width;
    }

    /* JADX INFO: renamed from: k */
    public final void m3102k(InterfaceC0667d interfaceC0667d) {
        synchronized (this.f2890a) {
            try {
                int iIndexOf = this.f2901l.indexOf(interfaceC0667d);
                if (iIndexOf >= 0) {
                    this.f2901l.remove(iIndexOf);
                    int i10 = this.f2900k;
                    if (iIndexOf <= i10) {
                        this.f2900k = i10 - 1;
                    }
                }
                this.f2902m.remove(interfaceC0667d);
                if (this.f2892c > 0) {
                    m3105n(this.f2895f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3103l(C20350v1 c20350v1) {
        final InterfaceC1389l1.a aVar;
        Executor executor;
        synchronized (this.f2890a) {
            try {
                if (this.f2901l.size() < mo55f()) {
                    c20350v1.m3090c(this);
                    this.f2901l.add(c20350v1);
                    aVar = this.f2896g;
                    executor = this.f2897h;
                } else {
                    C20303h1.m95784a("TAG", "Maximum image number reached.");
                    c20350v1.close();
                    aVar = null;
                    executor = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: y.j1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0668e.m3099h(this.f100184a, aVar);
                    }
                });
            } else {
                aVar.mo47a(this);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public AbstractC1391m m3104m() {
        return this.f2891b;
    }

    /* JADX INFO: renamed from: n */
    public void m3105n(InterfaceC1389l1 interfaceC1389l1) {
        InterfaceC0667d interfaceC0667dMo56g;
        synchronized (this.f2890a) {
            try {
                if (this.f2894e) {
                    return;
                }
                int size = this.f2899j.size() + this.f2901l.size();
                if (size >= interfaceC1389l1.mo55f()) {
                    C20303h1.m95784a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        interfaceC0667dMo56g = interfaceC1389l1.mo56g();
                        if (interfaceC0667dMo56g != null) {
                            this.f2892c--;
                            size++;
                            this.f2899j.put(interfaceC0667dMo56g.mo160e1().getTimestamp(), interfaceC0667dMo56g);
                            m3106o();
                        }
                    } catch (IllegalStateException e10) {
                        C20303h1.m95785b("MetadataImageReader", "Failed to acquire next image.", e10);
                        interfaceC0667dMo56g = null;
                    }
                    if (interfaceC0667dMo56g == null || this.f2892c <= 0) {
                        break;
                    }
                } while (size < interfaceC1389l1.mo55f());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m3106o() {
        synchronized (this.f2890a) {
            try {
                for (int size = this.f2898i.size() - 1; size >= 0; size--) {
                    InterfaceC20358y0 interfaceC20358y0ValueAt = this.f2898i.valueAt(size);
                    long timestamp = interfaceC20358y0ValueAt.getTimestamp();
                    InterfaceC0667d interfaceC0667d = this.f2899j.get(timestamp);
                    if (interfaceC0667d != null) {
                        this.f2899j.remove(timestamp);
                        this.f2898i.removeAt(size);
                        m3103l(new C20350v1(interfaceC0667d, interfaceC20358y0ValueAt));
                    }
                }
                m3107p();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m3107p() {
        synchronized (this.f2890a) {
            try {
                if (this.f2899j.size() != 0 && this.f2898i.size() != 0) {
                    long jKeyAt = this.f2899j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f2898i.keyAt(0);
                    C18595i.m90001a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f2899j.size() - 1; size >= 0; size--) {
                            if (this.f2899j.keyAt(size) < jKeyAt2) {
                                this.f2899j.valueAt(size).close();
                                this.f2899j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f2898i.size() - 1; size2 >= 0; size2--) {
                            if (this.f2898i.keyAt(size2) < jKeyAt) {
                                this.f2898i.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m3108q(InterfaceC1431w interfaceC1431w) {
        synchronized (this.f2890a) {
            try {
                if (this.f2894e) {
                    return;
                }
                this.f2898i.put(interfaceC1431w.getTimestamp(), new C13457c(interfaceC1431w));
                m3106o();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C0668e(int i10, int i11, int i12, int i13) {
        this(m3101j(i10, i11, i12, i13));
    }
}
