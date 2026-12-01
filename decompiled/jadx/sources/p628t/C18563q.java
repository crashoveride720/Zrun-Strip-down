package p628t;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p614rp.C18237m;

/* JADX INFO: renamed from: t.q */
/* JADX INFO: loaded from: classes.dex */
public final class C18563q {

    /* JADX INFO: renamed from: a */
    public final c f94360a;

    /* JADX INFO: renamed from: t.q$b */
    public static final class b implements c {

        /* JADX INFO: renamed from: a */
        public final List<C18557k> f94363a;

        /* JADX INFO: renamed from: b */
        public final CameraCaptureSession.StateCallback f94364b;

        /* JADX INFO: renamed from: c */
        public final Executor f94365c;

        /* JADX INFO: renamed from: d */
        public final int f94366d;

        /* JADX INFO: renamed from: e */
        public C18556j f94367e = null;

        /* JADX INFO: renamed from: f */
        public CaptureRequest f94368f = null;

        public b(int i10, List<C18557k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f94366d = i10;
            this.f94363a = Collections.unmodifiableList(new ArrayList(list));
            this.f94364b = stateCallback;
            this.f94365c = executor;
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: a */
        public C18556j mo89975a() {
            return this.f94367e;
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: b */
        public List<C18557k> mo89976b() {
            return this.f94363a;
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: c */
        public Executor mo89977c() {
            return this.f94365c;
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: d */
        public CameraCaptureSession.StateCallback mo89978d() {
            return this.f94364b;
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: e */
        public Object mo89979e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.f94367e, bVar.f94367e) && this.f94366d == bVar.f94366d && this.f94363a.size() == bVar.f94363a.size()) {
                    for (int i10 = 0; i10 < this.f94363a.size(); i10++) {
                        if (!this.f94363a.get(i10).equals(bVar.f94363a.get(i10))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: f */
        public int mo89980f() {
            return this.f94366d;
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: g */
        public void mo89981g(C18556j c18556j) {
            if (this.f94366d != 1) {
                this.f94367e = c18556j;
            } else {
                C18237m.m88688a("Method not supported for high speed session types");
            }
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: h */
        public void mo89982h(CaptureRequest captureRequest) {
            this.f94368f = captureRequest;
        }

        public int hashCode() {
            int iHashCode = this.f94363a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            C18556j c18556j = this.f94367e;
            int iHashCode2 = (c18556j == null ? 0 : c18556j.hashCode()) ^ i10;
            return this.f94366d ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    /* JADX INFO: renamed from: t.q$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        C18556j mo89975a();

        /* JADX INFO: renamed from: b */
        List<C18557k> mo89976b();

        /* JADX INFO: renamed from: c */
        Executor mo89977c();

        /* JADX INFO: renamed from: d */
        CameraCaptureSession.StateCallback mo89978d();

        /* JADX INFO: renamed from: e */
        Object mo89979e();

        /* JADX INFO: renamed from: f */
        int mo89980f();

        /* JADX INFO: renamed from: g */
        void mo89981g(C18556j c18556j);

        /* JADX INFO: renamed from: h */
        void mo89982h(CaptureRequest captureRequest);
    }

    public C18563q(int i10, List<C18557k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f94360a = new b(i10, list, executor, stateCallback);
        } else {
            this.f94360a = new a(i10, list, executor, stateCallback);
        }
    }

    /* JADX INFO: renamed from: h */
    public static List<OutputConfiguration> m89965h(List<C18557k> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C18557k> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) it.next().m89953i());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static List<C18557k> m89966i(List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OutputConfiguration> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C18557k.m89944j(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public Executor m89967a() {
        return this.f94360a.mo89977c();
    }

    /* JADX INFO: renamed from: b */
    public C18556j m89968b() {
        return this.f94360a.mo89975a();
    }

    /* JADX INFO: renamed from: c */
    public List<C18557k> m89969c() {
        return this.f94360a.mo89976b();
    }

    /* JADX INFO: renamed from: d */
    public int m89970d() {
        return this.f94360a.mo89980f();
    }

    /* JADX INFO: renamed from: e */
    public CameraCaptureSession.StateCallback m89971e() {
        return this.f94360a.mo89978d();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C18563q) {
            return this.f94360a.equals(((C18563q) obj).f94360a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m89972f(C18556j c18556j) {
        this.f94360a.mo89981g(c18556j);
    }

    /* JADX INFO: renamed from: g */
    public void m89973g(CaptureRequest captureRequest) {
        this.f94360a.mo89982h(captureRequest);
    }

    public int hashCode() {
        return this.f94360a.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public Object m89974j() {
        return this.f94360a.mo89979e();
    }

    /* JADX INFO: renamed from: t.q$a */
    public static final class a implements c {

        /* JADX INFO: renamed from: a */
        public final SessionConfiguration f94361a;

        /* JADX INFO: renamed from: b */
        public final List<C18557k> f94362b;

        public a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f94361a = sessionConfiguration;
            this.f94362b = Collections.unmodifiableList(C18563q.m89966i(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: a */
        public C18556j mo89975a() {
            return C18556j.m89941b(this.f94361a.getInputConfiguration());
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: b */
        public List<C18557k> mo89976b() {
            return this.f94362b;
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: c */
        public Executor mo89977c() {
            return this.f94361a.getExecutor();
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: d */
        public CameraCaptureSession.StateCallback mo89978d() {
            return this.f94361a.getStateCallback();
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: e */
        public Object mo89979e() {
            return this.f94361a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.f94361a, ((a) obj).f94361a);
            }
            return false;
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: f */
        public int mo89980f() {
            return this.f94361a.getSessionType();
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: g */
        public void mo89981g(C18556j c18556j) {
            this.f94361a.setInputConfiguration((InputConfiguration) c18556j.m89942a());
        }

        @Override // p628t.C18563q.c
        /* JADX INFO: renamed from: h */
        public void mo89982h(CaptureRequest captureRequest) {
            this.f94361a.setSessionParameters(captureRequest);
        }

        public int hashCode() {
            return this.f94361a.hashCode();
        }

        public a(int i10, List<C18557k> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i10, C18563q.m89965h(list), executor, stateCallback));
        }
    }
}
