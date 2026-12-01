package p590r;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p002a1.C0064c;
import p022b0.AbstractC1440y0;
import p022b0.C1345b1;
import p270d0.C12936a;
import p293e0.C13228d;
import p293e0.C13238n;
import p293e0.InterfaceC13225a;
import p293e0.InterfaceC13227c;
import p518og.InterfaceFutureC16850n;
import p615s.C18270c0;
import p615s.C18279h;
import p628t.C18557k;
import p628t.C18563q;
import p630t1.C18595i;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.o4 */
/* JADX INFO: loaded from: classes.dex */
public class C17895o4 extends InterfaceC17858i4.c implements InterfaceC17858i4, InterfaceC17858i4.a {

    /* JADX INFO: renamed from: b */
    public final C17836f3 f91982b;

    /* JADX INFO: renamed from: c */
    public final Handler f91983c;

    /* JADX INFO: renamed from: d */
    public final Executor f91984d;

    /* JADX INFO: renamed from: e */
    public final ScheduledExecutorService f91985e;

    /* JADX INFO: renamed from: f */
    public InterfaceC17858i4.c f91986f;

    /* JADX INFO: renamed from: g */
    public C18279h f91987g;

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC16850n<Void> f91988h;

    /* JADX INFO: renamed from: i */
    public C0064c.a<Void> f91989i;

    /* JADX INFO: renamed from: j */
    public InterfaceFutureC16850n<List<Surface>> f91990j;

    /* JADX INFO: renamed from: a */
    public final Object f91981a = new Object();

    /* JADX INFO: renamed from: k */
    public List<AbstractC1440y0> f91991k = null;

    /* JADX INFO: renamed from: l */
    public boolean f91992l = false;

    /* JADX INFO: renamed from: m */
    public boolean f91993m = false;

    /* JADX INFO: renamed from: n */
    public boolean f91994n = false;

    /* JADX INFO: renamed from: r.o4$a */
    public class a implements InterfaceC13227c<Void> {
        public a() {
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            C17895o4.this.mo87287e();
            C17895o4 c17895o4 = C17895o4.this;
            c17895o4.f91982b.m87185i(c17895o4);
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }

    /* JADX INFO: renamed from: r.o4$b */
    public class b extends CameraCaptureSession.StateCallback {
        public b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            C17895o4.this.m87415B(cameraCaptureSession);
            C17895o4 c17895o4 = C17895o4.this;
            c17895o4.mo87299o(c17895o4);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
            C17895o4.this.m87415B(cameraCaptureSession);
            C17895o4 c17895o4 = C17895o4.this;
            c17895o4.mo87300p(c17895o4);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            C17895o4.this.m87415B(cameraCaptureSession);
            C17895o4 c17895o4 = C17895o4.this;
            c17895o4.mo87301q(c17895o4);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            C0064c.a<Void> aVar;
            try {
                C17895o4.this.m87415B(cameraCaptureSession);
                C17895o4 c17895o4 = C17895o4.this;
                c17895o4.mo87109r(c17895o4);
                synchronized (C17895o4.this.f91981a) {
                    C18595i.m90008h(C17895o4.this.f91989i, "OpenCaptureSession completer should not null");
                    C17895o4 c17895o5 = C17895o4.this;
                    aVar = c17895o5.f91989i;
                    c17895o5.f91989i = null;
                }
            } finally {
                synchronized (C17895o4.this.f91981a) {
                    C18595i.m90008h(C17895o4.this.f91989i, "OpenCaptureSession completer should not null");
                    C17895o4 c17895o6 = C17895o4.this;
                    aVar = c17895o6.f91989i;
                    c17895o6.f91989i = null;
                    aVar.m267f(new IllegalStateException("onConfigureFailed"));
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            C0064c.a<Void> aVar;
            try {
                C17895o4.this.m87415B(cameraCaptureSession);
                C17895o4 c17895o4 = C17895o4.this;
                c17895o4.mo87110s(c17895o4);
                synchronized (C17895o4.this.f91981a) {
                    C18595i.m90008h(C17895o4.this.f91989i, "OpenCaptureSession completer should not null");
                    C17895o4 c17895o5 = C17895o4.this;
                    aVar = c17895o5.f91989i;
                    c17895o5.f91989i = null;
                }
            } finally {
                synchronized (C17895o4.this.f91981a) {
                    C18595i.m90008h(C17895o4.this.f91989i, "OpenCaptureSession completer should not null");
                    C17895o4 c17895o6 = C17895o4.this;
                    aVar = c17895o6.f91989i;
                    c17895o6.f91989i = null;
                    aVar.m264c(null);
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            C17895o4.this.m87415B(cameraCaptureSession);
            C17895o4 c17895o4 = C17895o4.this;
            c17895o4.mo87111t(c17895o4);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
            C17895o4.this.m87415B(cameraCaptureSession);
            C17895o4 c17895o4 = C17895o4.this;
            c17895o4.mo87302v(c17895o4, surface);
        }
    }

    public C17895o4(C17836f3 c17836f3, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.f91982b = c17836f3;
        this.f91983c = handler;
        this.f91984d = executor;
        this.f91985e = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m87411w(C17895o4 c17895o4, InterfaceC17858i4 interfaceC17858i4) {
        c17895o4.f91982b.m87183g(c17895o4);
        c17895o4.m87410A(interfaceC17858i4);
        if (c17895o4.f91987g != null) {
            Objects.requireNonNull(c17895o4.f91986f);
            c17895o4.f91986f.mo87301q(interfaceC17858i4);
        } else {
            C20303h1.m95795l("SyncCaptureSessionBase", "[" + c17895o4 + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
        }
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ Object m87412x(C17895o4 c17895o4, List list, C18270c0 c18270c0, C18563q c18563q, C0064c.a aVar) {
        String str;
        synchronized (c17895o4.f91981a) {
            c17895o4.m87416C(list);
            C18595i.m90010j(c17895o4.f91989i == null, "The openCaptureSessionCompleter can only set once!");
            c17895o4.f91989i = aVar;
            c18270c0.m88818a(c18563q);
            str = "openCaptureSession[session=" + c17895o4 + "]";
        }
        return str;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m87413y(C17895o4 c17895o4, InterfaceC17858i4 interfaceC17858i4) {
        Objects.requireNonNull(c17895o4.f91986f);
        c17895o4.f91986f.m87410A(interfaceC17858i4);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ InterfaceFutureC16850n m87414z(C17895o4 c17895o4, List list, List list2) {
        c17895o4.getClass();
        C20303h1.m95784a("SyncCaptureSessionBase", "[" + c17895o4 + "] getSurface done with results: " + list2);
        if (list2.isEmpty()) {
            return C13238n.m71007n(new IllegalArgumentException("Unable to open capture session without surfaces"));
        }
        return list2.contains(null) ? C13238n.m71007n(new AbstractC1440y0.a("Surface closed", (AbstractC1440y0) list.get(list2.indexOf(null)))) : C13238n.m71009p(list2);
    }

    /* JADX INFO: renamed from: B */
    public void m87415B(CameraCaptureSession cameraCaptureSession) {
        if (this.f91987g == null) {
            this.f91987g = C18279h.m88832d(cameraCaptureSession, this.f91983c);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m87416C(List<AbstractC1440y0> list) throws AbstractC1440y0.a {
        synchronized (this.f91981a) {
            m87418E();
            C1345b1.m7190d(list);
            this.f91991k = list;
        }
    }

    /* JADX INFO: renamed from: D */
    public boolean m87417D() {
        boolean z10;
        synchronized (this.f91981a) {
            z10 = this.f91988h != null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: E */
    public void m87418E() {
        synchronized (this.f91981a) {
            try {
                List<AbstractC1440y0> list = this.f91991k;
                if (list != null) {
                    C1345b1.m7189c(list);
                    this.f91991k = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: a */
    public void mo87284a() throws CameraAccessException {
        C18595i.m90008h(this.f91987g, "Need to call openCaptureSession before using this API.");
        this.f91987g.m88835c().stopRepeating();
    }

    @Override // p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: b */
    public void mo87285b() throws CameraAccessException {
        C18595i.m90008h(this.f91987g, "Need to call openCaptureSession before using this API.");
        this.f91987g.m88835c().abortCaptures();
    }

    @Override // p590r.InterfaceC17858i4.a
    /* JADX INFO: renamed from: c */
    public Executor mo87294c() {
        return this.f91984d;
    }

    @Override // p590r.InterfaceC17858i4
    public void close() {
        C18595i.m90008h(this.f91987g, "Need to call openCaptureSession before using this API.");
        this.f91982b.m87184h(this);
        this.f91987g.m88835c().close();
        mo87294c().execute(new Runnable() { // from class: r.k4
            @Override // java.lang.Runnable
            public final void run() {
                C17895o4 c17895o4 = this.f91860a;
                c17895o4.m87410A(c17895o4);
            }
        });
    }

    @Override // p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: d */
    public InterfaceC17858i4.c mo87286d() {
        return this;
    }

    @Override // p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: e */
    public void mo87287e() {
        m87418E();
    }

    @Override // p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: f */
    public void mo87288f(int i10) {
    }

    @Override // p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: g */
    public CameraDevice mo87289g() {
        C18595i.m90007g(this.f91987g);
        return this.f91987g.m88835c().getDevice();
    }

    @Override // p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: h */
    public int mo87290h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        C18595i.m90008h(this.f91987g, "Need to call openCaptureSession before using this API.");
        return this.f91987g.m88834b(captureRequest, mo87294c(), captureCallback);
    }

    @Override // p590r.InterfaceC17858i4.a
    /* JADX INFO: renamed from: i */
    public InterfaceFutureC16850n<List<Surface>> mo87295i(final List<AbstractC1440y0> list, long j10) {
        synchronized (this.f91981a) {
            try {
                if (this.f91993m) {
                    return C13238n.m71007n(new CancellationException("Opener is disabled"));
                }
                C13228d c13228dM70993f = C13228d.m70989a(C1345b1.m7191e(list, false, j10, mo87294c(), this.f91985e)).m70993f(new InterfaceC13225a() { // from class: r.n4
                    @Override // p293e0.InterfaceC13225a
                    public final InterfaceFutureC16850n apply(Object obj) {
                        return C17895o4.m87414z(this.f91975a, list, (List) obj);
                    }
                }, mo87294c());
                this.f91990j = c13228dM70993f;
                return C13238n.m71012s(c13228dM70993f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: j */
    public int mo87291j(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        C18595i.m90008h(this.f91987g, "Need to call openCaptureSession before using this API.");
        return this.f91987g.m88833a(list, mo87294c(), captureCallback);
    }

    @Override // p590r.InterfaceC17858i4
    /* JADX INFO: renamed from: k */
    public C18279h mo87292k() {
        C18595i.m90007g(this.f91987g);
        return this.f91987g;
    }

    @Override // p590r.InterfaceC17858i4.a
    /* JADX INFO: renamed from: m */
    public InterfaceFutureC16850n<Void> mo87296m(CameraDevice cameraDevice, final C18563q c18563q, final List<AbstractC1440y0> list) {
        synchronized (this.f91981a) {
            try {
                if (this.f91993m) {
                    return C13238n.m71007n(new CancellationException("Opener is disabled"));
                }
                this.f91982b.m87187k(this);
                final C18270c0 c18270c0M88817b = C18270c0.m88817b(cameraDevice, this.f91983c);
                InterfaceFutureC16850n<Void> interfaceFutureC16850nM261a = C0064c.m261a(new C0064c.c() { // from class: r.l4
                    @Override // p002a1.C0064c.c
                    /* JADX INFO: renamed from: a */
                    public final Object mo138a(C0064c.a aVar) {
                        return C17895o4.m87412x(this.f91874a, list, c18270c0M88817b, c18563q, aVar);
                    }
                });
                this.f91988h = interfaceFutureC16850nM261a;
                C13238n.m71003j(interfaceFutureC16850nM261a, new a(), C12936a.m69824a());
                return C13238n.m71012s(this.f91988h);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p590r.InterfaceC17858i4.a
    /* JADX INFO: renamed from: n */
    public C18563q mo87297n(int i10, List<C18557k> list, InterfaceC17858i4.c cVar) {
        this.f91986f = cVar;
        return new C18563q(i10, list, mo87294c(), new b());
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: o */
    public void mo87299o(InterfaceC17858i4 interfaceC17858i4) {
        Objects.requireNonNull(this.f91986f);
        this.f91986f.mo87299o(interfaceC17858i4);
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: p */
    public void mo87300p(InterfaceC17858i4 interfaceC17858i4) {
        Objects.requireNonNull(this.f91986f);
        this.f91986f.mo87300p(interfaceC17858i4);
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: q */
    public void mo87301q(final InterfaceC17858i4 interfaceC17858i4) {
        InterfaceFutureC16850n<Void> interfaceFutureC16850n;
        synchronized (this.f91981a) {
            try {
                if (this.f91992l) {
                    interfaceFutureC16850n = null;
                } else {
                    this.f91992l = true;
                    C18595i.m90008h(this.f91988h, "Need to call openCaptureSession before using this API.");
                    interfaceFutureC16850n = this.f91988h;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        mo87287e();
        if (interfaceFutureC16850n != null) {
            interfaceFutureC16850n.mo245e(new Runnable() { // from class: r.m4
                @Override // java.lang.Runnable
                public final void run() {
                    C17895o4.m87411w(this.f91883a, interfaceC17858i4);
                }
            }, C12936a.m69824a());
        }
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: r */
    public void mo87109r(InterfaceC17858i4 interfaceC17858i4) {
        Objects.requireNonNull(this.f91986f);
        mo87287e();
        this.f91982b.m87185i(this);
        this.f91986f.mo87109r(interfaceC17858i4);
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: s */
    public void mo87110s(InterfaceC17858i4 interfaceC17858i4) {
        Objects.requireNonNull(this.f91986f);
        this.f91982b.m87186j(this);
        this.f91986f.mo87110s(interfaceC17858i4);
    }

    @Override // p590r.InterfaceC17858i4.a
    public boolean stop() {
        boolean z10;
        InterfaceFutureC16850n<List<Surface>> interfaceFutureC16850n = null;
        try {
            synchronized (this.f91981a) {
                try {
                    if (!this.f91993m) {
                        InterfaceFutureC16850n<List<Surface>> interfaceFutureC16850n2 = this.f91990j;
                        interfaceFutureC16850n = interfaceFutureC16850n2 != null ? interfaceFutureC16850n2 : null;
                        this.f91993m = true;
                    }
                    z10 = !m87417D();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (interfaceFutureC16850n != null) {
                interfaceFutureC16850n.cancel(true);
            }
            return z10;
        } catch (Throwable th3) {
            if (interfaceFutureC16850n != null) {
                interfaceFutureC16850n.cancel(true);
            }
            throw th3;
        }
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: t */
    public void mo87111t(InterfaceC17858i4 interfaceC17858i4) {
        Objects.requireNonNull(this.f91986f);
        this.f91986f.mo87111t(interfaceC17858i4);
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void m87410A(final InterfaceC17858i4 interfaceC17858i4) {
        InterfaceFutureC16850n<Void> interfaceFutureC16850n;
        synchronized (this.f91981a) {
            try {
                if (this.f91994n) {
                    interfaceFutureC16850n = null;
                } else {
                    this.f91994n = true;
                    C18595i.m90008h(this.f91988h, "Need to call openCaptureSession before using this API.");
                    interfaceFutureC16850n = this.f91988h;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (interfaceFutureC16850n != null) {
            interfaceFutureC16850n.mo245e(new Runnable() { // from class: r.j4
                @Override // java.lang.Runnable
                public final void run() {
                    C17895o4.m87413y(this.f91846a, interfaceC17858i4);
                }
            }, C12936a.m69824a());
        }
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: v */
    public void mo87302v(InterfaceC17858i4 interfaceC17858i4, Surface surface) {
        Objects.requireNonNull(this.f91986f);
        this.f91986f.mo87302v(interfaceC17858i4, surface);
    }
}
