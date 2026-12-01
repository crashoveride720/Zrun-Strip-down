package p022b0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import androidx.room.C1207l0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p381i0.C14434f;
import p490n6.C16412h0;
import p742y.C20286d0;
import p742y.C20303h1;

/* JADX INFO: renamed from: b0.n2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1398n2 {

    /* JADX INFO: renamed from: j */
    public static final List<Integer> f6424j = Arrays.asList(1, 5, 3);

    /* JADX INFO: renamed from: a */
    public final List<f> f6425a;

    /* JADX INFO: renamed from: b */
    public final f f6426b;

    /* JADX INFO: renamed from: c */
    public final List<CameraDevice.StateCallback> f6427c;

    /* JADX INFO: renamed from: d */
    public final List<CameraCaptureSession.StateCallback> f6428d;

    /* JADX INFO: renamed from: e */
    public final List<AbstractC1391m> f6429e;

    /* JADX INFO: renamed from: f */
    public final d f6430f;

    /* JADX INFO: renamed from: g */
    public final C1412r0 f6431g;

    /* JADX INFO: renamed from: h */
    public final int f6432h;

    /* JADX INFO: renamed from: i */
    public InputConfiguration f6433i;

    /* JADX INFO: renamed from: b0.n2$a */
    public static class a {

        /* JADX INFO: renamed from: f */
        public d f6439f;

        /* JADX INFO: renamed from: g */
        public InputConfiguration f6440g;

        /* JADX INFO: renamed from: i */
        public f f6442i;

        /* JADX INFO: renamed from: a */
        public final Set<f> f6434a = new LinkedHashSet();

        /* JADX INFO: renamed from: b */
        public final C1412r0.a f6435b = new C1412r0.a();

        /* JADX INFO: renamed from: c */
        public final List<CameraDevice.StateCallback> f6436c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public final List<CameraCaptureSession.StateCallback> f6437d = new ArrayList();

        /* JADX INFO: renamed from: e */
        public final List<AbstractC1391m> f6438e = new ArrayList();

        /* JADX INFO: renamed from: h */
        public int f6441h = 0;
    }

    /* JADX INFO: renamed from: b0.n2$b */
    public static class b extends a {
        /* JADX INFO: renamed from: p */
        public static b m7447p(InterfaceC1357d3<?> interfaceC1357d3, Size size) {
            e eVarM7258r = interfaceC1357d3.m7258r(null);
            if (eVarM7258r == null) {
                C1207l0.m6522a("Implementation is missing option unpacker for ", interfaceC1357d3.m72095t(interfaceC1357d3.toString()));
                return null;
            }
            b bVar = new b();
            eVarM7258r.mo7474a(size, interfaceC1357d3, bVar);
            return bVar;
        }

        /* JADX INFO: renamed from: a */
        public b m7448a(Collection<AbstractC1391m> collection) {
            for (AbstractC1391m abstractC1391m : collection) {
                this.f6435b.m7532c(abstractC1391m);
                if (!this.f6438e.contains(abstractC1391m)) {
                    this.f6438e.add(abstractC1391m);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m7449b(Collection<CameraDevice.StateCallback> collection) {
            Iterator<CameraDevice.StateCallback> it = collection.iterator();
            while (it.hasNext()) {
                m7453f(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m7450c(Collection<AbstractC1391m> collection) {
            this.f6435b.m7530a(collection);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m7451d(List<CameraCaptureSession.StateCallback> list) {
            Iterator<CameraCaptureSession.StateCallback> it = list.iterator();
            while (it.hasNext()) {
                m7458k(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m7452e(AbstractC1391m abstractC1391m) {
            this.f6435b.m7532c(abstractC1391m);
            if (!this.f6438e.contains(abstractC1391m)) {
                this.f6438e.add(abstractC1391m);
            }
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m7453f(CameraDevice.StateCallback stateCallback) {
            if (this.f6436c.contains(stateCallback)) {
                return this;
            }
            this.f6436c.add(stateCallback);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m7454g(InterfaceC1420t0 interfaceC1420t0) {
            this.f6435b.m7534e(interfaceC1420t0);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m7455h(AbstractC1440y0 abstractC1440y0) {
            return m7456i(abstractC1440y0, C20286d0.f100103d);
        }

        /* JADX INFO: renamed from: i */
        public b m7456i(AbstractC1440y0 abstractC1440y0, C20286d0 c20286d0) {
            this.f6434a.add(f.m7475a(abstractC1440y0).mo7319b(c20286d0).mo7318a());
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m7457j(AbstractC1391m abstractC1391m) {
            this.f6435b.m7532c(abstractC1391m);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public b m7458k(CameraCaptureSession.StateCallback stateCallback) {
            if (this.f6437d.contains(stateCallback)) {
                return this;
            }
            this.f6437d.add(stateCallback);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m7459l(AbstractC1440y0 abstractC1440y0) {
            return m7460m(abstractC1440y0, C20286d0.f100103d, null, -1);
        }

        /* JADX INFO: renamed from: m */
        public b m7460m(AbstractC1440y0 abstractC1440y0, C20286d0 c20286d0, String str, int i10) {
            this.f6434a.add(f.m7475a(abstractC1440y0).mo7321d(str).mo7319b(c20286d0).mo7320c(i10).mo7318a());
            this.f6435b.m7535f(abstractC1440y0);
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m7461n(String str, Object obj) {
            this.f6435b.m7536g(str, obj);
            return this;
        }

        /* JADX INFO: renamed from: o */
        public C1398n2 m7462o() {
            return new C1398n2(new ArrayList(this.f6434a), new ArrayList(this.f6436c), new ArrayList(this.f6437d), new ArrayList(this.f6438e), this.f6435b.m7537h(), this.f6439f, this.f6440g, this.f6441h, this.f6442i);
        }

        /* JADX INFO: renamed from: q */
        public List<AbstractC1391m> m7463q() {
            return Collections.unmodifiableList(this.f6438e);
        }

        /* JADX INFO: renamed from: r */
        public b m7464r(d dVar) {
            this.f6439f = dVar;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public b m7465s(Range<Integer> range) {
            this.f6435b.m7543p(range);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public b m7466t(InterfaceC1420t0 interfaceC1420t0) {
            this.f6435b.m7545r(interfaceC1420t0);
            return this;
        }

        /* JADX INFO: renamed from: u */
        public b m7467u(InputConfiguration inputConfiguration) {
            this.f6440g = inputConfiguration;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public b m7468v(AbstractC1440y0 abstractC1440y0) {
            this.f6442i = f.m7475a(abstractC1440y0).mo7318a();
            return this;
        }

        /* JADX INFO: renamed from: w */
        public b m7469w(int i10) {
            if (i10 != 0) {
                this.f6435b.m7547t(i10);
            }
            return this;
        }

        /* JADX INFO: renamed from: x */
        public b m7470x(int i10) {
            this.f6435b.m7548u(i10);
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m7471y(int i10) {
            if (i10 != 0) {
                this.f6435b.m7550w(i10);
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: b0.n2$c */
    public static final class c implements d {

        /* JADX INFO: renamed from: a */
        public final AtomicBoolean f6443a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b */
        public final d f6444b;

        public c(d dVar) {
            this.f6444b = dVar;
        }

        @Override // p022b0.C1398n2.d
        /* JADX INFO: renamed from: a */
        public void mo7472a(C1398n2 c1398n2, g gVar) {
            if (this.f6443a.get()) {
                return;
            }
            this.f6444b.mo7472a(c1398n2, gVar);
        }

        /* JADX INFO: renamed from: b */
        public void m7473b() {
            this.f6443a.set(true);
        }
    }

    /* JADX INFO: renamed from: b0.n2$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo7472a(C1398n2 c1398n2, g gVar);
    }

    /* JADX INFO: renamed from: b0.n2$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo7474a(Size size, InterfaceC1357d3<?> interfaceC1357d3, b bVar);
    }

    /* JADX INFO: renamed from: b0.n2$f */
    public static abstract class f {

        /* JADX INFO: renamed from: b0.n2$f$a */
        public static abstract class a {
            /* JADX INFO: renamed from: a */
            public abstract f mo7318a();

            /* JADX INFO: renamed from: b */
            public abstract a mo7319b(C20286d0 c20286d0);

            /* JADX INFO: renamed from: c */
            public abstract a mo7320c(int i10);

            /* JADX INFO: renamed from: d */
            public abstract a mo7321d(String str);

            /* JADX INFO: renamed from: e */
            public abstract a mo7322e(List<AbstractC1440y0> list);

            /* JADX INFO: renamed from: f */
            public abstract a mo7323f(int i10);
        }

        /* JADX INFO: renamed from: a */
        public static a m7475a(AbstractC1440y0 abstractC1440y0) {
            return new C1371h.b().m7324g(abstractC1440y0).mo7322e(Collections.EMPTY_LIST).mo7321d(null).mo7320c(-1).mo7323f(-1).mo7319b(C20286d0.f100103d);
        }

        /* JADX INFO: renamed from: b */
        public abstract C20286d0 mo7312b();

        /* JADX INFO: renamed from: c */
        public abstract int mo7313c();

        /* JADX INFO: renamed from: d */
        public abstract String mo7314d();

        /* JADX INFO: renamed from: e */
        public abstract List<AbstractC1440y0> mo7315e();

        /* JADX INFO: renamed from: f */
        public abstract AbstractC1440y0 mo7316f();

        /* JADX INFO: renamed from: g */
        public abstract int mo7317g();
    }

    /* JADX INFO: renamed from: b0.n2$g */
    public enum g {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    /* JADX INFO: renamed from: b0.n2$h */
    public static final class h extends a {

        /* JADX INFO: renamed from: j */
        public final C14434f f6448j = new C14434f();

        /* JADX INFO: renamed from: k */
        public boolean f6449k = true;

        /* JADX INFO: renamed from: l */
        public boolean f6450l = false;

        /* JADX INFO: renamed from: m */
        public List<d> f6451m = new ArrayList();

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m7477a(h hVar, C1398n2 c1398n2, g gVar) {
            Iterator<d> it = hVar.f6451m.iterator();
            while (it.hasNext()) {
                it.next().mo7472a(c1398n2, gVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m7478b(C1398n2 c1398n2) {
            C1412r0 c1412r0M7441k = c1398n2.m7441k();
            if (c1412r0M7441k.m7524k() != -1) {
                this.f6450l = true;
                this.f6435b.m7548u(C1398n2.m7433e(c1412r0M7441k.m7524k(), this.f6435b.m7541n()));
            }
            m7483g(c1412r0M7441k.m7518e());
            m7484h(c1412r0M7441k.m7521h());
            m7485i(c1412r0M7441k.m7525l());
            this.f6435b.m7531b(c1398n2.m7441k().m7523j());
            this.f6436c.addAll(c1398n2.m7434c());
            this.f6437d.addAll(c1398n2.m7442l());
            this.f6435b.m7530a(c1398n2.m7440j());
            this.f6438e.addAll(c1398n2.m7444n());
            if (c1398n2.m7435d() != null) {
                this.f6451m.add(c1398n2.m7435d());
            }
            if (c1398n2.m7437g() != null) {
                this.f6440g = c1398n2.m7437g();
            }
            this.f6434a.addAll(c1398n2.m7438h());
            this.f6435b.m7540m().addAll(c1412r0M7441k.m7522i());
            if (!m7481e().containsAll(this.f6435b.m7540m())) {
                C20303h1.m95784a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f6449k = false;
            }
            if (c1398n2.m7443m() != this.f6441h && c1398n2.m7443m() != 0 && this.f6441h != 0) {
                C20303h1.m95784a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.f6449k = false;
            } else if (c1398n2.m7443m() != 0) {
                this.f6441h = c1398n2.m7443m();
            }
            if (c1398n2.f6426b != null) {
                if (this.f6442i == c1398n2.f6426b || this.f6442i == null) {
                    this.f6442i = c1398n2.f6426b;
                } else {
                    C20303h1.m95784a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.f6449k = false;
                }
            }
            this.f6435b.m7534e(c1412r0M7441k.m7520g());
        }

        /* JADX INFO: renamed from: c */
        public C1398n2 m7479c() {
            if (!this.f6449k) {
                C16412h0.m82600a("Unsupported session configuration combination");
                return null;
            }
            ArrayList arrayList = new ArrayList(this.f6434a);
            this.f6448j.m75371c(arrayList);
            return new C1398n2(arrayList, new ArrayList(this.f6436c), new ArrayList(this.f6437d), new ArrayList(this.f6438e), this.f6435b.m7537h(), !this.f6451m.isEmpty() ? new d() { // from class: b0.o2
                @Override // p022b0.C1398n2.d
                /* JADX INFO: renamed from: a */
                public final void mo7472a(C1398n2 c1398n2, C1398n2.g gVar) {
                    C1398n2.h.m7477a(this.f6457a, c1398n2, gVar);
                }
            } : null, this.f6440g, this.f6441h, this.f6442i);
        }

        /* JADX INFO: renamed from: d */
        public void m7480d() {
            this.f6434a.clear();
            this.f6435b.m7538i();
        }

        /* JADX INFO: renamed from: e */
        public final List<AbstractC1440y0> m7481e() {
            ArrayList arrayList = new ArrayList();
            for (f fVar : this.f6434a) {
                arrayList.add(fVar.mo7316f());
                Iterator<AbstractC1440y0> it = fVar.mo7315e().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: f */
        public boolean m7482f() {
            return this.f6450l && this.f6449k;
        }

        /* JADX INFO: renamed from: g */
        public final void m7483g(Range<Integer> range) {
            Range<Integer> range2 = AbstractC1418s2.f6537a;
            if (range.equals(range2)) {
                return;
            }
            boolean zEquals = this.f6435b.m7539l().equals(range2);
            C1412r0.a aVar = this.f6435b;
            if (zEquals) {
                aVar.m7543p(range);
            } else {
                if (aVar.m7539l().equals(range)) {
                    return;
                }
                this.f6449k = false;
                C20303h1.m95784a("ValidatingBuilder", "Different ExpectedFrameRateRange values");
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m7484h(int i10) {
            if (i10 != 0) {
                this.f6435b.m7547t(i10);
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m7485i(int i10) {
            if (i10 != 0) {
                this.f6435b.m7550w(i10);
            }
        }
    }

    public C1398n2(List<f> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<AbstractC1391m> list4, C1412r0 c1412r0, d dVar, InputConfiguration inputConfiguration, int i10, f fVar) {
        this.f6425a = list;
        this.f6427c = Collections.unmodifiableList(list2);
        this.f6428d = Collections.unmodifiableList(list3);
        this.f6429e = Collections.unmodifiableList(list4);
        this.f6430f = dVar;
        this.f6431g = c1412r0;
        this.f6433i = inputConfiguration;
        this.f6432h = i10;
        this.f6426b = fVar;
    }

    /* JADX INFO: renamed from: b */
    public static C1398n2 m7432b() {
        return new C1398n2(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new C1412r0.a().m7537h(), null, null, 0, null);
    }

    /* JADX INFO: renamed from: e */
    public static int m7433e(int i10, int i11) {
        List<Integer> list = f6424j;
        return list.indexOf(Integer.valueOf(i10)) >= list.indexOf(Integer.valueOf(i11)) ? i10 : i11;
    }

    /* JADX INFO: renamed from: c */
    public List<CameraDevice.StateCallback> m7434c() {
        return this.f6427c;
    }

    /* JADX INFO: renamed from: d */
    public d m7435d() {
        return this.f6430f;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC1420t0 m7436f() {
        return this.f6431g.m7520g();
    }

    /* JADX INFO: renamed from: g */
    public InputConfiguration m7437g() {
        return this.f6433i;
    }

    /* JADX INFO: renamed from: h */
    public List<f> m7438h() {
        return this.f6425a;
    }

    /* JADX INFO: renamed from: i */
    public f m7439i() {
        return this.f6426b;
    }

    /* JADX INFO: renamed from: j */
    public List<AbstractC1391m> m7440j() {
        return this.f6431g.m7516c();
    }

    /* JADX INFO: renamed from: k */
    public C1412r0 m7441k() {
        return this.f6431g;
    }

    /* JADX INFO: renamed from: l */
    public List<CameraCaptureSession.StateCallback> m7442l() {
        return this.f6428d;
    }

    /* JADX INFO: renamed from: m */
    public int m7443m() {
        return this.f6432h;
    }

    /* JADX INFO: renamed from: n */
    public List<AbstractC1391m> m7444n() {
        return this.f6429e;
    }

    /* JADX INFO: renamed from: o */
    public List<AbstractC1440y0> m7445o() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f6425a) {
            arrayList.add(fVar.mo7316f());
            Iterator<AbstractC1440y0> it = fVar.mo7315e().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: p */
    public int m7446p() {
        return this.f6431g.m7524k();
    }
}
