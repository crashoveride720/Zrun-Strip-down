package p495nd;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import md.InterfaceC15962k;
import p456ld.C15678a;
import p456ld.C15695i0;
import p456ld.C15704n;
import p640tb.C18822o1;

/* JADX INFO: renamed from: nd.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C16458i implements InterfaceC15962k, InterfaceC16450a {

    /* JADX INFO: renamed from: i */
    public int f85903i;

    /* JADX INFO: renamed from: j */
    public SurfaceTexture f85904j;

    /* JADX INFO: renamed from: m */
    public byte[] f85907m;

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f85895a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f85896b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c */
    public final C16456g f85897c = new C16456g();

    /* JADX INFO: renamed from: d */
    public final C16452c f85898d = new C16452c();

    /* JADX INFO: renamed from: e */
    public final C15695i0<Long> f85899e = new C15695i0<>();

    /* JADX INFO: renamed from: f */
    public final C15695i0<C16454e> f85900f = new C15695i0<>();

    /* JADX INFO: renamed from: g */
    public final float[] f85901g = new float[16];

    /* JADX INFO: renamed from: h */
    public final float[] f85902h = new float[16];

    /* JADX INFO: renamed from: k */
    public volatile int f85905k = 0;

    /* JADX INFO: renamed from: l */
    public int f85906l = -1;

    @Override // p495nd.InterfaceC16450a
    /* JADX INFO: renamed from: b */
    public void mo82711b(long j10, float[] fArr) {
        this.f85898d.m82719e(j10, fArr);
    }

    /* JADX INFO: renamed from: c */
    public void m82747c(float[] fArr, boolean z10) {
        GLES20.glClear(16384);
        C15704n.m80674g();
        if (this.f85895a.compareAndSet(true, false)) {
            ((SurfaceTexture) C15678a.m80393e(this.f85904j)).updateTexImage();
            C15704n.m80674g();
            if (this.f85896b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f85901g, 0);
            }
            long timestamp = this.f85904j.getTimestamp();
            Long lM80536g = this.f85899e.m80536g(timestamp);
            if (lM80536g != null) {
                this.f85898d.m82717c(this.f85901g, lM80536g.longValue());
            }
            C16454e c16454eM80539j = this.f85900f.m80539j(timestamp);
            if (c16454eM80539j != null) {
                this.f85897c.m82741d(c16454eM80539j);
            }
        }
        Matrix.multiplyMM(this.f85902h, 0, fArr, 0, this.f85901g, 0);
        this.f85897c.m82739a(this.f85903i, this.f85902h, z10);
    }

    /* JADX INFO: renamed from: d */
    public SurfaceTexture m82748d() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        C15704n.m80674g();
        this.f85897c.m82740b();
        C15704n.m80674g();
        this.f85903i = C15704n.m80677j();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f85903i);
        this.f85904j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: nd.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f85894a.f85895a.set(true);
            }
        });
        return this.f85904j;
    }

    @Override // p495nd.InterfaceC16450a
    /* JADX INFO: renamed from: e */
    public void mo82712e() {
        this.f85899e.m80533c();
        this.f85898d.m82718d();
        this.f85896b.set(true);
    }

    /* JADX INFO: renamed from: f */
    public void m82749f(int i10) {
        this.f85905k = i10;
    }

    @Override // md.InterfaceC15962k
    /* JADX INFO: renamed from: g */
    public void mo81530g(long j10, long j11, C18822o1 c18822o1, MediaFormat mediaFormat) {
        this.f85899e.m80531a(j11, Long.valueOf(j10));
        m82750h(c18822o1.f95624v, c18822o1.f95625w, j11);
    }

    /* JADX INFO: renamed from: h */
    public final void m82750h(byte[] bArr, int i10, long j10) {
        byte[] bArr2 = this.f85907m;
        int i11 = this.f85906l;
        this.f85907m = bArr;
        if (i10 == -1) {
            i10 = this.f85905k;
        }
        this.f85906l = i10;
        if (i11 == i10 && Arrays.equals(bArr2, this.f85907m)) {
            return;
        }
        byte[] bArr3 = this.f85907m;
        C16454e c16454eM82731a = bArr3 != null ? C16455f.m82731a(bArr3, this.f85906l) : null;
        if (c16454eM82731a == null || !C16456g.m82738c(c16454eM82731a)) {
            c16454eM82731a = C16454e.m82727b(this.f85906l);
        }
        this.f85900f.m80531a(j10, c16454eM82731a);
    }
}
