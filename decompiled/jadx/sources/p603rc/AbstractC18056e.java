package p603rc;

import android.os.Handler;
import com.google.android.exoplayer2.drm.InterfaceC8539e;
import java.io.IOException;
import java.util.HashMap;
import p438kd.InterfaceC15313k0;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.AbstractC18809l3;

/* JADX INFO: renamed from: rc.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18056e<T> extends AbstractC18048a {

    /* JADX INFO: renamed from: h */
    public final HashMap<T, b<T>> f92822h = new HashMap<>();

    /* JADX INFO: renamed from: i */
    public Handler f92823i;

    /* JADX INFO: renamed from: j */
    public InterfaceC15313k0 f92824j;

    /* JADX INFO: renamed from: rc.e$a */
    public final class a implements InterfaceC18089x, InterfaceC8539e {

        /* JADX INFO: renamed from: a */
        public final T f92825a;

        /* JADX INFO: renamed from: b */
        public InterfaceC18089x.a f92826b;

        /* JADX INFO: renamed from: c */
        public InterfaceC8539e.a f92827c;

        public a(T t10) {
            this.f92826b = AbstractC18056e.this.m87993s(null);
            this.f92827c = AbstractC18056e.this.m87991q(null);
            this.f92825a = t10;
        }

        /* JADX INFO: renamed from: p */
        private boolean m88096p(int i10, InterfaceC18082r.b bVar) {
            InterfaceC18082r.b bVarMo88091B;
            if (bVar != null) {
                bVarMo88091B = AbstractC18056e.this.mo88091B(this.f92825a, bVar);
                if (bVarMo88091B == null) {
                    return false;
                }
            } else {
                bVarMo88091B = null;
            }
            int iM88093D = AbstractC18056e.this.m88093D(this.f92825a, i10);
            InterfaceC18089x.a aVar = this.f92826b;
            if (aVar.f92993a != iM88093D || !C15703m0.m80620c(aVar.f92994b, bVarMo88091B)) {
                this.f92826b = AbstractC18056e.this.m87992r(iM88093D, bVarMo88091B, 0L);
            }
            InterfaceC8539e.a aVar2 = this.f92827c;
            if (aVar2.f41843a == iM88093D && C15703m0.m80620c(aVar2.f41844b, bVarMo88091B)) {
                return true;
            }
            this.f92827c = AbstractC18056e.this.m87990p(iM88093D, bVarMo88091B);
            return true;
        }

        @Override // p603rc.InterfaceC18089x
        /* JADX INFO: renamed from: A */
        public void mo88097A(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o) {
            if (m88096p(i10, bVar)) {
                this.f92826b.m88246q(c18070l, m88100I(c18076o));
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: B */
        public void mo45158B(int i10, InterfaceC18082r.b bVar) {
            if (m88096p(i10, bVar)) {
                this.f92827c.m45174j();
            }
        }

        @Override // p603rc.InterfaceC18089x
        /* JADX INFO: renamed from: C */
        public void mo88098C(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o) {
            if (m88096p(i10, bVar)) {
                this.f92826b.m88240k(c18070l, m88100I(c18076o));
            }
        }

        @Override // p603rc.InterfaceC18089x
        /* JADX INFO: renamed from: E */
        public void mo88099E(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o, IOException iOException, boolean z10) {
            if (m88096p(i10, bVar)) {
                this.f92826b.m88244o(c18070l, m88100I(c18076o), iOException, z10);
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: H */
        public void mo45160H(int i10, InterfaceC18082r.b bVar) {
            if (m88096p(i10, bVar)) {
                this.f92827c.m45172h();
            }
        }

        /* JADX INFO: renamed from: I */
        public final C18076o m88100I(C18076o c18076o) {
            long jM88092C = AbstractC18056e.this.m88092C(this.f92825a, c18076o.f92954f);
            long jM88092C2 = AbstractC18056e.this.m88092C(this.f92825a, c18076o.f92955g);
            return (jM88092C == c18076o.f92954f && jM88092C2 == c18076o.f92955g) ? c18076o : new C18076o(c18076o.f92949a, c18076o.f92950b, c18076o.f92951c, c18076o.f92952d, c18076o.f92953e, jM88092C, jM88092C2);
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: q */
        public void mo45161q(int i10, InterfaceC18082r.b bVar) {
            if (m88096p(i10, bVar)) {
                this.f92827c.m45177m();
            }
        }

        @Override // p603rc.InterfaceC18089x
        /* JADX INFO: renamed from: r */
        public void mo88101r(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o) {
            if (m88096p(i10, bVar)) {
                this.f92826b.m88242m(c18070l, m88100I(c18076o));
            }
        }

        @Override // p603rc.InterfaceC18089x
        /* JADX INFO: renamed from: s */
        public void mo88102s(int i10, InterfaceC18082r.b bVar, C18076o c18076o) {
            if (m88096p(i10, bVar)) {
                this.f92826b.m88238i(m88100I(c18076o));
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: w */
        public void mo45162w(int i10, InterfaceC18082r.b bVar, Exception exc) {
            if (m88096p(i10, bVar)) {
                this.f92827c.m45176l(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: y */
        public void mo45163y(int i10, InterfaceC18082r.b bVar, int i11) {
            if (m88096p(i10, bVar)) {
                this.f92827c.m45175k(i11);
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: z */
        public void mo45164z(int i10, InterfaceC18082r.b bVar) {
            if (m88096p(i10, bVar)) {
                this.f92827c.m45173i();
            }
        }
    }

    /* JADX INFO: renamed from: rc.e$b */
    public static final class b<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18082r f92829a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18082r.c f92830b;

        /* JADX INFO: renamed from: c */
        public final AbstractC18056e<T>.a f92831c;

        public b(InterfaceC18082r interfaceC18082r, InterfaceC18082r.c cVar, AbstractC18056e<T>.a aVar) {
            this.f92829a = interfaceC18082r;
            this.f92830b = cVar;
            this.f92831c = aVar;
        }
    }

    /* JADX INFO: renamed from: B */
    public abstract InterfaceC18082r.b mo88091B(T t10, InterfaceC18082r.b bVar);

    /* JADX INFO: renamed from: C */
    public long m88092C(T t10, long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: D */
    public int m88093D(T t10, int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: E */
    public abstract void mo88094E(T t10, InterfaceC18082r interfaceC18082r, AbstractC18809l3 abstractC18809l3);

    /* JADX INFO: renamed from: F */
    public final void m88095F(final T t10, InterfaceC18082r interfaceC18082r) {
        C15678a.m80389a(!this.f92822h.containsKey(t10));
        InterfaceC18082r.c cVar = new InterfaceC18082r.c() { // from class: rc.d
            @Override // p603rc.InterfaceC18082r.c
            /* JADX INFO: renamed from: a */
            public final void mo88080a(InterfaceC18082r interfaceC18082r2, AbstractC18809l3 abstractC18809l3) {
                this.f92801a.mo88094E(t10, interfaceC18082r2, abstractC18809l3);
            }
        };
        a aVar = new a(t10);
        this.f92822h.put(t10, new b<>(interfaceC18082r, cVar, aVar));
        interfaceC18082r.mo87989o((Handler) C15678a.m80393e(this.f92823i), aVar);
        interfaceC18082r.mo87984j((Handler) C15678a.m80393e(this.f92823i), aVar);
        interfaceC18082r.mo87988n(cVar, this.f92824j, m87996v());
        if (m87997w()) {
            return;
        }
        interfaceC18082r.mo87983h(cVar);
    }

    @Override // p603rc.AbstractC18048a
    /* JADX INFO: renamed from: t */
    public void mo87994t() {
        for (b<T> bVar : this.f92822h.values()) {
            bVar.f92829a.mo87983h(bVar.f92830b);
        }
    }

    @Override // p603rc.AbstractC18048a
    /* JADX INFO: renamed from: u */
    public void mo87995u() {
        for (b<T> bVar : this.f92822h.values()) {
            bVar.f92829a.mo87985k(bVar.f92830b);
        }
    }

    @Override // p603rc.AbstractC18048a
    /* JADX INFO: renamed from: x */
    public void mo87998x(InterfaceC15313k0 interfaceC15313k0) {
        this.f92824j = interfaceC15313k0;
        this.f92823i = C15703m0.m80656u();
    }

    @Override // p603rc.AbstractC18048a
    /* JADX INFO: renamed from: z */
    public void mo88000z() {
        for (b<T> bVar : this.f92822h.values()) {
            bVar.f92829a.mo87982g(bVar.f92830b);
            bVar.f92829a.mo87987m(bVar.f92831c);
            bVar.f92829a.mo87986l(bVar.f92831c);
        }
        this.f92822h.clear();
    }
}
