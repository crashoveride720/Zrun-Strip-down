package p590r;

import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p022b0.AbstractC1440y0;
import p022b0.C1393m1;
import p022b0.C1398n2;
import p022b0.C1425u1;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1381j1;
import p022b0.InterfaceC1420t0;
import p270d0.C12936a;
import p293e0.C13238n;
import p293e0.InterfaceC13227c;
import p318f0.InterfaceC13467m;
import p615s.C18268b0;
import p668v.C19167w;
import p742y.AbstractC20312j2;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.x3 */
/* JADX INFO: loaded from: classes.dex */
public class C17948x3 {

    /* JADX INFO: renamed from: a */
    public AbstractC1440y0 f92147a;

    /* JADX INFO: renamed from: b */
    public C1398n2 f92148b;

    /* JADX INFO: renamed from: d */
    public final Size f92150d;

    /* JADX INFO: renamed from: f */
    public final c f92152f;

    /* JADX INFO: renamed from: e */
    public final C19167w f92151e = new C19167w();

    /* JADX INFO: renamed from: g */
    public C1398n2.c f92153g = null;

    /* JADX INFO: renamed from: c */
    public final b f92149c = new b();

    /* JADX INFO: renamed from: r.x3$a */
    public class a implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Surface f92154a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ SurfaceTexture f92155b;

        public a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f92154a = surface;
            this.f92155b = surfaceTexture;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th2);
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f92154a.release();
            this.f92155b.release();
        }
    }

    /* JADX INFO: renamed from: r.x3$b */
    public static class b implements InterfaceC1357d3<AbstractC20312j2> {

        /* JADX INFO: renamed from: I */
        public final InterfaceC1420t0 f92157I;

        public b() {
            C1425u1 c1425u1M7593b0 = C1425u1.m7593b0();
            c1425u1M7593b0.mo7586v(InterfaceC1357d3.f6281v, new C17863j2());
            c1425u1M7593b0.mo7586v(InterfaceC1381j1.f6377h, 34);
            m87560Y(c1425u1M7593b0);
            this.f92157I = c1425u1M7593b0;
        }

        @Override // p022b0.InterfaceC1357d3
        /* JADX INFO: renamed from: O */
        public InterfaceC1362e3.b mo7255O() {
            return InterfaceC1362e3.b.METERING_REPEATING;
        }

        /* JADX INFO: renamed from: Y */
        public final void m87560Y(C1425u1 c1425u1) {
            c1425u1.mo7586v(InterfaceC13467m.f75434G, C17948x3.class);
            c1425u1.mo7586v(InterfaceC13467m.f75433F, C17948x3.class.getCanonicalName() + "-" + UUID.randomUUID());
        }

        @Override // p022b0.InterfaceC1378i2
        /* JADX INFO: renamed from: q */
        public InterfaceC1420t0 mo7186q() {
            return this.f92157I;
        }
    }

    /* JADX INFO: renamed from: r.x3$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo87134a();
    }

    public C17948x3(C18268b0 c18268b0, C17850h3 c17850h3, c cVar) {
        this.f92152f = cVar;
        Size sizeM87556g = m87556g(c18268b0, c17850h3);
        this.f92150d = sizeM87556g;
        C20303h1.m95784a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + sizeM87556g);
        this.f92148b = m87553d();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m87550a(C17948x3 c17948x3, C1398n2 c1398n2, C1398n2.g gVar) {
        c17948x3.f92148b = c17948x3.m87553d();
        c cVar = c17948x3.f92152f;
        if (cVar != null) {
            cVar.mo87134a();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m87552c() {
        C20303h1.m95784a("MeteringRepeating", "MeteringRepeating clear!");
        AbstractC1440y0 abstractC1440y0 = this.f92147a;
        if (abstractC1440y0 != null) {
            abstractC1440y0.mo7631d();
        }
        this.f92147a = null;
    }

    /* JADX INFO: renamed from: d */
    public C1398n2 m87553d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.f92150d.getWidth(), this.f92150d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        C1398n2.b bVarM7447p = C1398n2.b.m7447p(this.f92149c, this.f92150d);
        bVarM7447p.m7470x(1);
        C1393m1 c1393m1 = new C1393m1(surface);
        this.f92147a = c1393m1;
        C13238n.m71003j(c1393m1.m7638k(), new a(surface, surfaceTexture), C12936a.m69824a());
        bVarM7447p.m7459l(this.f92147a);
        C1398n2.c cVar = this.f92153g;
        if (cVar != null) {
            cVar.m7473b();
        }
        C1398n2.c cVar2 = new C1398n2.c(new C1398n2.d() { // from class: r.v3
            @Override // p022b0.C1398n2.d
            /* JADX INFO: renamed from: a */
            public final void mo7472a(C1398n2 c1398n2, C1398n2.g gVar) {
                C17948x3.m87550a(this.f92126a, c1398n2, gVar);
            }
        });
        this.f92153g = cVar2;
        bVarM7447p.m7464r(cVar2);
        return bVarM7447p.m7462o();
    }

    /* JADX INFO: renamed from: e */
    public Size m87554e() {
        return this.f92150d;
    }

    /* JADX INFO: renamed from: f */
    public String m87555f() {
        return "MeteringRepeating";
    }

    /* JADX INFO: renamed from: g */
    public final Size m87556g(C18268b0 c18268b0, C17850h3 c17850h3) {
        Size[] sizeArrM88884c = c18268b0.m88812b().m88884c(34);
        if (sizeArrM88884c == null) {
            C20303h1.m95786c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] sizeArrM92662a = this.f92151e.m92662a(sizeArrM88884c);
        List listAsList = Arrays.asList(sizeArrM92662a);
        Collections.sort(listAsList, new Comparator() { // from class: r.w3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
            }
        });
        Size sizeM87216f = c17850h3.m87216f();
        long jMin = Math.min(((long) sizeM87216f.getWidth()) * ((long) sizeM87216f.getHeight()), 307200L);
        int length = sizeArrM92662a.length;
        Size size = null;
        int i10 = 0;
        while (i10 < length) {
            Size size2 = sizeArrM92662a[i10];
            long width = ((long) size2.getWidth()) * ((long) size2.getHeight());
            if (width == jMin) {
                return size2;
            }
            if (width > jMin) {
                if (size == null) {
                    break;
                }
                return size;
            }
            i10++;
            size = size2;
        }
        return (Size) listAsList.get(0);
    }

    /* JADX INFO: renamed from: h */
    public C1398n2 m87557h() {
        return this.f92148b;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC1357d3<?> m87558i() {
        return this.f92149c;
    }
}
