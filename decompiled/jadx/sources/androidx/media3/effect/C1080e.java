package androidx.media3.effect;

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.SparseArray;
import androidx.media3.effect.C1080e;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import kg.AbstractC15407z;
import kg.C15369i0;
import p416jg.InterfaceC14893p;
import p567q2.C17564i;
import p567q2.C17581q0;
import p567q2.C17586t;
import p567q2.InterfaceC17553c0;
import p567q2.InterfaceC17579p0;
import p567q2.InterfaceC17584s;
import p631t2.C18598a;
import p631t2.C18617j0;
import p631t2.C18630q;
import p631t2.C18632r;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.C18646y;
import p718x2.C19869j2;
import p718x2.C19914v;
import p718x2.C19929y2;
import p718x2.C19933z2;

/* JADX INFO: renamed from: androidx.media3.effect.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1080e implements InterfaceC1092q {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1092q.a f4869a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1085j.a f4870b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17584s f4871c;

    /* JADX INFO: renamed from: d */
    public final a f4872d;

    /* JADX INFO: renamed from: e */
    public final C1093r f4873e;

    /* JADX INFO: renamed from: g */
    public boolean f4875g;

    /* JADX INFO: renamed from: h */
    public final C19929y2 f4876h;

    /* JADX INFO: renamed from: i */
    public final C18646y f4877i;

    /* JADX INFO: renamed from: j */
    public final C18646y f4878j;

    /* JADX INFO: renamed from: l */
    public C17564i f4880l;

    /* JADX INFO: renamed from: m */
    public EGLDisplay f4881m;

    /* JADX INFO: renamed from: n */
    public EGLSurface f4882n;

    /* JADX INFO: renamed from: o */
    public int f4883o = -1;

    /* JADX INFO: renamed from: f */
    public final SparseArray<c> f4874f = new SparseArray<>();

    /* JADX INFO: renamed from: k */
    public InterfaceC17579p0 f4879k = InterfaceC17579p0.f89701a;

    /* JADX INFO: renamed from: androidx.media3.effect.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f4884a;

        /* JADX INFO: renamed from: b */
        public final C19869j2 f4885b = new C19869j2();

        /* JADX INFO: renamed from: c */
        public C18630q f4886c;

        public a(Context context) {
            this.f4884a = context;
        }

        /* JADX INFO: renamed from: a */
        public final void m5631a(b bVar) throws C18632r.a {
            C18630q c18630q = (C18630q) C18598a.m90016e(this.f4886c);
            C17586t c17586t = bVar.f4888b.f98832a;
            c18630q.m90258p("uTexSampler", c17586t.f89708a, 0);
            c18630q.m90255m("uTransformationMatrix", this.f4885b.m94499b(new C18617j0(c17586t.f89711d, c17586t.f89712e), bVar.f4889c));
            c18630q.m90254l("uAlphaScale", bVar.f4889c.m85640d());
            c18630q.m90250e();
            GLES20.glDrawArrays(5, 0, 4);
            C18632r.m90294d();
        }

        /* JADX INFO: renamed from: b */
        public void m5632b(List<b> list, C17586t c17586t) throws C17581q0, C18632r.a {
            m5633c();
            C18632r.m90274D(c17586t.f89709b, c17586t.f89711d, c17586t.f89712e);
            this.f4885b.m94498a(new C18617j0(c17586t.f89711d, c17586t.f89712e));
            C18632r.m90296f();
            ((C18630q) C18598a.m90016e(this.f4886c)).m90260r();
            GLES20.glEnable(3042);
            GLES20.glBlendFuncSeparate(770, 771, 1, 771);
            C18632r.m90294d();
            for (int size = list.size() - 1; size >= 0; size--) {
                m5631a(list.get(size));
            }
            GLES20.glDisable(3042);
            C18632r.m90294d();
        }

        /* JADX INFO: renamed from: c */
        public final void m5633c() throws C17581q0, C18632r.a {
            if (this.f4886c != null) {
                return;
            }
            try {
                C18630q c18630q = new C18630q(this.f4884a, "shaders/vertex_shader_transformation_es2.glsl", "shaders/fragment_shader_alpha_scale_es2.glsl");
                this.f4886c = c18630q;
                c18630q.m90252j("aFramePosition", C18632r.m90281K(), 4);
                this.f4886c.m90255m("uTexTransformationMatrix", C18632r.m90297g());
            } catch (IOException e10) {
                throw new C17581q0(e10);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m5634d() {
            try {
                C18630q c18630q = this.f4886c;
                if (c18630q != null) {
                    c18630q.m90251f();
                }
            } catch (C18632r.a e10) {
                C18642w.m90340e("CompositorGlProgram", "Error releasing GL Program", e10);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.e$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC1085j f4887a;

        /* JADX INFO: renamed from: b */
        public final C19933z2 f4888b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC17553c0 f4889c;

        public b(InterfaceC1085j interfaceC1085j, C19933z2 c19933z2, InterfaceC17553c0 interfaceC17553c0) {
            this.f4887a = interfaceC1085j;
            this.f4888b = c19933z2;
            this.f4889c = interfaceC17553c0;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.e$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final Queue<b> f4890a = new ArrayDeque();

        /* JADX INFO: renamed from: b */
        public boolean f4891b;
    }

    public C1080e(Context context, InterfaceC17584s interfaceC17584s, ExecutorService executorService, final InterfaceC1092q.a aVar, InterfaceC1085j.a aVar2, int i10) {
        this.f4869a = aVar;
        this.f4870b = aVar2;
        this.f4871c = interfaceC17584s;
        this.f4872d = new a(context);
        this.f4876h = new C19929y2(false, i10);
        this.f4877i = new C18646y(i10);
        this.f4878j = new C18646y(i10);
        Objects.requireNonNull(aVar);
        C1093r c1093r = new C1093r(executorService, false, new C1093r.a() { // from class: x2.y
            @Override // androidx.media3.effect.C1093r.a
            /* JADX INFO: renamed from: b */
            public final void mo5769b(C17581q0 c17581q0) {
                aVar.mo5731b(c17581q0);
            }
        });
        this.f4873e = c1093r;
        c1093r.m5764j(new C1093r.b() { // from class: x2.z
            @Override // androidx.media3.effect.C1093r.b
            public final void run() throws C18632r.a {
                this.f98829a.m5630r();
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m5614e(long j10, b bVar) {
        return bVar.f4888b.f98833b <= j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public synchronized void m5618q(long j10) throws C17581q0, C18632r.a {
        while (this.f4876h.m94552h() < this.f4876h.m94545a() && this.f4877i.m90474d() <= j10) {
            try {
                this.f4876h.m94550f();
                this.f4877i.m90476f();
                C18632r.m90314x(this.f4878j.m90476f());
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m5623j();
    }

    @Override // androidx.media3.effect.InterfaceC1092q
    /* JADX INFO: renamed from: b */
    public synchronized void mo5619b(int i10) {
        C18598a.m90018g(!C18643w0.m90440p(this.f4874f, i10));
        this.f4874f.put(i10, new c());
        if (this.f4883o == -1) {
            this.f4883o = i10;
        }
    }

    @Override // androidx.media3.effect.InterfaceC1092q
    /* JADX INFO: renamed from: c */
    public synchronized void mo5620c(int i10, InterfaceC1085j interfaceC1085j, C17586t c17586t, C17564i c17564i, long j10) {
        try {
            C18598a.m90018g(C18643w0.m90440p(this.f4874f, i10));
            c cVar = this.f4874f.get(i10);
            C18598a.m90018g(!cVar.f4891b);
            C18598a.m90021j(Boolean.valueOf(!C17564i.m85714i(c17564i)), "HDR input is not supported.");
            if (this.f4880l == null) {
                this.f4880l = c17564i;
            }
            C18598a.m90019h(this.f4880l.equals(c17564i), "Mixing different ColorInfos is not supported.");
            cVar.f4890a.add(new b(interfaceC1085j, new C19933z2(c17586t, j10), this.f4879k.mo85836a(i10, j10)));
            if (i10 == this.f4883o) {
                m5625l();
            } else {
                m5627n(cVar);
            }
            this.f4873e.m5764j(new C19914v(this));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // androidx.media3.effect.InterfaceC1092q
    /* JADX INFO: renamed from: d */
    public synchronized void mo5621d(int i10) {
        try {
            C18598a.m90018g(C18643w0.m90440p(this.f4874f, i10));
            boolean z10 = false;
            C18598a.m90018g(this.f4883o != -1);
            this.f4874f.get(i10).f4891b = true;
            int i11 = 0;
            while (true) {
                if (i11 >= this.f4874f.size()) {
                    z10 = true;
                    break;
                } else if (!this.f4874f.valueAt(i11).f4891b) {
                    break;
                } else {
                    i11++;
                }
            }
            this.f4875g = z10;
            if (this.f4874f.get(this.f4883o).f4890a.isEmpty()) {
                if (i10 == this.f4883o) {
                    m5625l();
                }
                if (z10) {
                    this.f4869a.mo5732c();
                    return;
                }
            }
            if (i10 != this.f4883o && this.f4874f.get(i10).f4890a.size() == 1) {
                this.f4873e.m5764j(new C19914v(this));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final synchronized AbstractC15407z<b> m5622i() {
        if (this.f4876h.m94552h() == 0) {
            return AbstractC15407z.m79719C();
        }
        for (int i10 = 0; i10 < this.f4874f.size(); i10++) {
            if (this.f4874f.valueAt(i10).f4890a.isEmpty()) {
                return AbstractC15407z.m79719C();
            }
        }
        AbstractC15407z.a aVar = new AbstractC15407z.a();
        b bVarElement = this.f4874f.get(this.f4883o).f4890a.element();
        aVar.mo79454a(bVarElement);
        for (int i11 = 0; i11 < this.f4874f.size(); i11++) {
            if (this.f4874f.keyAt(i11) != this.f4883o) {
                c cVarValueAt = this.f4874f.valueAt(i11);
                if (cVarValueAt.f4890a.size() == 1 && !cVarValueAt.f4891b) {
                    return AbstractC15407z.m79719C();
                }
                Iterator<b> it = cVarValueAt.f4890a.iterator();
                long j10 = Long.MAX_VALUE;
                b bVar = null;
                while (it.hasNext()) {
                    b next = it.next();
                    long j11 = next.f4888b.f98833b;
                    long jAbs = Math.abs(j11 - bVarElement.f4888b.f98833b);
                    if (jAbs < j10) {
                        bVar = next;
                        j10 = jAbs;
                    }
                    if (j11 > bVarElement.f4888b.f98833b || (!it.hasNext() && cVarValueAt.f4891b)) {
                        aVar.mo79454a((b) C18598a.m90016e(bVar));
                        break;
                    }
                }
            }
        }
        AbstractC15407z<b> abstractC15407zM79747m = aVar.m79747m();
        if (abstractC15407zM79747m.size() == this.f4874f.size()) {
            return abstractC15407zM79747m;
        }
        return AbstractC15407z.m79719C();
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m5623j() throws Throwable {
        try {
            try {
                AbstractC15407z<b> abstractC15407zM5622i = m5622i();
                if (abstractC15407zM5622i.isEmpty()) {
                    return;
                }
                b bVar = abstractC15407zM5622i.get(this.f4883o);
                AbstractC15407z.a aVar = new AbstractC15407z.a();
                for (int i10 = 0; i10 < abstractC15407zM5622i.size(); i10++) {
                    C17586t c17586t = abstractC15407zM5622i.get(i10).f4888b.f98832a;
                    aVar.mo79454a(new C18617j0(c17586t.f89711d, c17586t.f89712e));
                }
                C18617j0 c18617j0Mo85837b = this.f4879k.mo85837b(aVar.m79747m());
                this.f4876h.m94548d(this.f4871c, c18617j0Mo85837b.m90172b(), c18617j0Mo85837b.m90171a());
                C17586t c17586tM94557m = this.f4876h.m94557m();
                long j10 = bVar.f4888b.f98833b;
                this.f4877i.m90471a(j10);
                this.f4872d.m5632b(abstractC15407zM5622i, c17586tM94557m);
                long jM90306p = C18632r.m90306p();
                this.f4878j.m90471a(jM90306p);
                this.f4870b.mo5687a(this, c17586tM94557m, j10, jM90306p);
                c cVar = this.f4874f.get(this.f4883o);
                m5628o(cVar, 1);
                m5625l();
                if (this.f4875g && cVar.f4890a.isEmpty()) {
                    this.f4869a.mo5732c();
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // androidx.media3.effect.InterfaceC1085j
    /* JADX INFO: renamed from: k */
    public void mo5624k(final long j10) {
        this.f4873e.m5764j(new C1093r.b() { // from class: x2.u
            @Override // androidx.media3.effect.C1093r.b
            public final void run() throws C17581q0, C18632r.a {
                this.f98808a.m5618q(j10);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m5625l() {
        for (int i10 = 0; i10 < this.f4874f.size(); i10++) {
            if (this.f4874f.keyAt(i10) != this.f4883o) {
                m5627n(this.f4874f.valueAt(i10));
            }
        }
    }

    @Override // androidx.media3.effect.InterfaceC1092q
    /* JADX INFO: renamed from: m */
    public void mo5626m(InterfaceC17579p0 interfaceC17579p0) {
        this.f4879k = interfaceC17579p0;
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m5627n(c cVar) {
        c cVar2 = this.f4874f.get(this.f4883o);
        if (cVar2.f4890a.isEmpty() && cVar2.f4891b) {
            m5628o(cVar, cVar.f4890a.size());
            return;
        }
        b bVarPeek = cVar2.f4890a.peek();
        final long j10 = bVarPeek != null ? bVarPeek.f4888b.f98833b : -9223372036854775807L;
        m5628o(cVar, Math.max(C15369i0.m79518k(C15369i0.m79511d(cVar.f4890a, new InterfaceC14893p() { // from class: x2.w
            @Override // p416jg.InterfaceC14893p
            public final boolean apply(Object obj) {
                return C1080e.m5614e(j10, (C1080e.b) obj);
            }
        })) - 1, 0));
    }

    /* JADX INFO: renamed from: o */
    public final synchronized void m5628o(c cVar, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            b bVarRemove = cVar.f4890a.remove();
            bVarRemove.f4887a.mo5624k(bVarRemove.f4888b.f98833b);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m5629p() {
        try {
            this.f4872d.m5634d();
            this.f4876h.m94547c();
            C18632r.m90272B(this.f4881m, this.f4882n);
        } catch (C18632r.a e10) {
            C18642w.m90340e("DefaultVideoCompositor", "Error releasing GL resources", e10);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m5630r() throws C18632r.a {
        EGLDisplay eGLDisplayM90279I = C18632r.m90279I();
        this.f4881m = eGLDisplayM90279I;
        this.f4882n = this.f4871c.mo5737c(this.f4871c.mo5738d(eGLDisplayM90279I, 2, C18632r.f94518a), this.f4881m);
    }

    @Override // androidx.media3.effect.InterfaceC1092q
    public synchronized void release() {
        try {
            this.f4873e.m5763i(new C1093r.b() { // from class: x2.x
                @Override // androidx.media3.effect.C1093r.b
                public final void run() {
                    this.f98820a.m5629p();
                }
            });
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e10);
        }
    }
}
