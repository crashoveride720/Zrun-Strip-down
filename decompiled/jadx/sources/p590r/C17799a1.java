package p590r;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.InterfaceC0667d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import p001a0.InterfaceC0030k;
import p002a1.C0064c;
import p022b0.AbstractC1391m;
import p022b0.C1374h2;
import p022b0.C1399o;
import p022b0.C1412r0;
import p022b0.C1424u0;
import p022b0.C1435x;
import p022b0.InterfaceC1431w;
import p270d0.C12936a;
import p293e0.C13228d;
import p293e0.C13238n;
import p293e0.InterfaceC13225a;
import p483n.InterfaceC16370a;
import p518og.InterfaceFutureC16850n;
import p564q.C17527a;
import p615s.C18268b0;
import p668v.C19144a0;
import p668v.C19146b0;
import p668v.C19151g;
import p668v.C19158n;
import p742y.C20303h1;
import p742y.C20355x0;

/* JADX INFO: renamed from: r.a1 */
/* JADX INFO: loaded from: classes.dex */
public class C17799a1 {

    /* JADX INFO: renamed from: a */
    public final C17932v f91572a;

    /* JADX INFO: renamed from: b */
    public final C19146b0 f91573b;

    /* JADX INFO: renamed from: c */
    public final boolean f91574c;

    /* JADX INFO: renamed from: d */
    public final C1374h2 f91575d;

    /* JADX INFO: renamed from: e */
    public final Executor f91576e;

    /* JADX INFO: renamed from: f */
    public final ScheduledExecutorService f91577f;

    /* JADX INFO: renamed from: g */
    public final boolean f91578g;

    /* JADX INFO: renamed from: h */
    public int f91579h = 1;

    /* JADX INFO: renamed from: r.a1$a */
    public static class a implements e {

        /* JADX INFO: renamed from: a */
        public final C17932v f91580a;

        /* JADX INFO: renamed from: b */
        public final C19158n f91581b;

        /* JADX INFO: renamed from: c */
        public final int f91582c;

        /* JADX INFO: renamed from: d */
        public boolean f91583d = false;

        public a(C17932v c17932v, int i10, C19158n c19158n) {
            this.f91580a = c17932v;
            this.f91582c = i10;
            this.f91581b = c19158n;
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ Object m87034e(a aVar, C0064c.a aVar2) {
            aVar.f91580a.m87533z().m87451y(aVar2);
            aVar.f91581b.m92646b();
            return "AePreCapture";
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC16850n<Boolean> mo87035a(TotalCaptureResult totalCaptureResult) {
            if (!C17799a1.m87025e(this.f91582c, totalCaptureResult)) {
                return C13238n.m71009p(Boolean.FALSE);
            }
            C20303h1.m95784a("Camera2CapturePipeline", "Trigger AE");
            this.f91583d = true;
            return C13228d.m70989a(C0064c.m261a(new C0064c.c() { // from class: r.y0
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C17799a1.a.m87034e(this.f92162a, aVar);
                }
            })).m70992d(new InterfaceC16370a() { // from class: r.z0
                @Override // p483n.InterfaceC16370a
                public final Object apply(Object obj) {
                    return Boolean.TRUE;
                }
            }, C12936a.m69824a());
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: b */
        public boolean mo87036b() {
            return this.f91582c == 0;
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: c */
        public void mo87037c() {
            if (this.f91583d) {
                C20303h1.m95784a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.f91580a.m87533z().m87434h(false, true);
                this.f91581b.m92645a();
            }
        }
    }

    /* JADX INFO: renamed from: r.a1$b */
    public static class b implements e {

        /* JADX INFO: renamed from: a */
        public final C17932v f91584a;

        /* JADX INFO: renamed from: b */
        public boolean f91585b = false;

        public b(C17932v c17932v) {
            this.f91584a = c17932v;
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC16850n<Boolean> mo87035a(TotalCaptureResult totalCaptureResult) {
            Integer num;
            int iIntValue;
            InterfaceFutureC16850n<Boolean> interfaceFutureC16850nM71009p = C13238n.m71009p(Boolean.TRUE);
            if (totalCaptureResult != null && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 2)) {
                C20303h1.m95784a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    C20303h1.m95784a("Camera2CapturePipeline", "Trigger AF");
                    this.f91585b = true;
                    this.f91584a.m87533z().m87452z(null, false);
                }
            }
            return interfaceFutureC16850nM71009p;
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: b */
        public boolean mo87036b() {
            return true;
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: c */
        public void mo87037c() {
            if (this.f91585b) {
                C20303h1.m95784a("Camera2CapturePipeline", "cancel TriggerAF");
                this.f91584a.m87533z().m87434h(true, false);
            }
        }
    }

    /* JADX INFO: renamed from: r.a1$c */
    public static class c implements InterfaceC0030k {

        /* JADX INFO: renamed from: a */
        public final Executor f91586a;

        /* JADX INFO: renamed from: b */
        public final d f91587b;

        /* JADX INFO: renamed from: c */
        public int f91588c;

        public c(d dVar, Executor executor, int i10) {
            this.f91587b = dVar;
            this.f91586a = executor;
            this.f91588c = i10;
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ Object m87038c(c cVar, C0064c.a aVar) {
            cVar.f91587b.m87049j();
            aVar.m264c(null);
            return "invokePostCaptureFuture";
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ Void m87039d(TotalCaptureResult totalCaptureResult) {
            return null;
        }

        @Override // p001a0.InterfaceC0030k
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC16850n<Void> mo97a() {
            C20303h1.m95784a("Camera2CapturePipeline", "invokePreCapture");
            return C13228d.m70989a(this.f91587b.m87050k(this.f91588c)).m70992d(new InterfaceC16370a() { // from class: r.c1
                @Override // p483n.InterfaceC16370a
                public final Object apply(Object obj) {
                    return C17799a1.c.m87039d((TotalCaptureResult) obj);
                }
            }, this.f91586a);
        }

        @Override // p001a0.InterfaceC0030k
        /* JADX INFO: renamed from: b */
        public InterfaceFutureC16850n<Void> mo98b() {
            return C0064c.m261a(new C0064c.c() { // from class: r.b1
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C17799a1.c.m87038c(this.f91626a, aVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: r.a1$d */
    public static class d {

        /* JADX INFO: renamed from: j */
        public static final long f91589j = 1000000000;

        /* JADX INFO: renamed from: k */
        public static final long f91590k = 5000000000L;

        /* JADX INFO: renamed from: a */
        public final int f91591a;

        /* JADX INFO: renamed from: b */
        public final Executor f91592b;

        /* JADX INFO: renamed from: c */
        public final ScheduledExecutorService f91593c;

        /* JADX INFO: renamed from: d */
        public final C17932v f91594d;

        /* JADX INFO: renamed from: e */
        public final C19158n f91595e;

        /* JADX INFO: renamed from: f */
        public final boolean f91596f;

        /* JADX INFO: renamed from: g */
        public long f91597g = f91589j;

        /* JADX INFO: renamed from: h */
        public final List<e> f91598h = new ArrayList();

        /* JADX INFO: renamed from: i */
        public final e f91599i = new a();

        /* JADX INFO: renamed from: r.a1$d$a */
        public class a implements e {
            public a() {
            }

            @Override // p590r.C17799a1.e
            /* JADX INFO: renamed from: a */
            public InterfaceFutureC16850n<Boolean> mo87035a(TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                Iterator<e> it = d.this.f91598h.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().mo87035a(totalCaptureResult));
                }
                return C13238n.m71017x(C13238n.m71004k(arrayList), new InterfaceC16370a() { // from class: r.j1
                    @Override // p483n.InterfaceC16370a
                    public final Object apply(Object obj) {
                        return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
                    }
                }, C12936a.m69824a());
            }

            @Override // p590r.C17799a1.e
            /* JADX INFO: renamed from: b */
            public boolean mo87036b() {
                Iterator<e> it = d.this.f91598h.iterator();
                while (it.hasNext()) {
                    if (it.next().mo87036b()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // p590r.C17799a1.e
            /* JADX INFO: renamed from: c */
            public void mo87037c() {
                Iterator<e> it = d.this.f91598h.iterator();
                while (it.hasNext()) {
                    it.next().mo87037c();
                }
            }
        }

        /* JADX INFO: renamed from: r.a1$d$b */
        public class b extends AbstractC1391m {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0064c.a f91601a;

            public b(C0064c.a aVar) {
                this.f91601a = aVar;
            }

            @Override // p022b0.AbstractC1391m
            /* JADX INFO: renamed from: a */
            public void mo7404a(int i10) {
                this.f91601a.m267f(new C20355x0(3, "Capture request is cancelled because camera is closed", null));
            }

            @Override // p022b0.AbstractC1391m
            /* JADX INFO: renamed from: b */
            public void mo3109b(int i10, InterfaceC1431w interfaceC1431w) {
                this.f91601a.m264c(null);
            }

            @Override // p022b0.AbstractC1391m
            /* JADX INFO: renamed from: c */
            public void mo7405c(int i10, C1399o c1399o) {
                this.f91601a.m267f(new C20355x0(2, "Capture request failed with reason " + c1399o.m7487b(), null));
            }
        }

        public d(int i10, Executor executor, ScheduledExecutorService scheduledExecutorService, C17932v c17932v, boolean z10, C19158n c19158n) {
            this.f91591a = i10;
            this.f91592b = executor;
            this.f91593c = scheduledExecutorService;
            this.f91594d = c17932v;
            this.f91596f = z10;
            this.f91595e = c19158n;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceFutureC16850n m87040a(d dVar, int i10, TotalCaptureResult totalCaptureResult) {
            dVar.getClass();
            if (C17799a1.m87025e(i10, totalCaptureResult)) {
                dVar.m87051l(f91590k);
            }
            return dVar.f91599i.mo87035a(totalCaptureResult);
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ InterfaceFutureC16850n m87043d(d dVar, Boolean bool) {
            dVar.getClass();
            return Boolean.TRUE.equals(bool) ? C17799a1.m87026i(dVar.f91597g, dVar.f91593c, dVar.f91594d, new f.a() { // from class: r.g1
                @Override // p590r.C17799a1.f.a
                /* JADX INFO: renamed from: a */
                public final boolean mo87057a(TotalCaptureResult totalCaptureResult) {
                    return C17799a1.m87024d(totalCaptureResult, false);
                }
            }) : C13238n.m71009p(null);
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ Object m87044e(d dVar, C1412r0.a aVar, C0064c.a aVar2) {
            dVar.getClass();
            aVar.m7532c(dVar.new b(aVar2));
            return "submitStillCapture";
        }

        /* JADX INFO: renamed from: f */
        public void m87045f(e eVar) {
            this.f91598h.add(eVar);
        }

        /* JADX INFO: renamed from: g */
        public final void m87046g(C1412r0.a aVar) {
            C17527a.a aVar2 = new C17527a.a();
            aVar2.m85557f(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.m7534e(aVar2.m85554c());
        }

        /* JADX INFO: renamed from: h */
        public final void m87047h(C1412r0.a aVar, C1412r0 c1412r0) {
            int i10;
            if (this.f91591a != 3 || this.f91596f) {
                i10 = (c1412r0.m7524k() == -1 || c1412r0.m7524k() == 5) ? 2 : -1;
            } else {
                i10 = 4;
            }
            if (i10 != -1) {
                aVar.m7548u(i10);
            }
        }

        /* JADX INFO: renamed from: i */
        public InterfaceFutureC16850n<List<Void>> m87048i(final List<C1412r0> list, final int i10) {
            C13228d c13228dM70993f = C13228d.m70989a(m87050k(i10)).m70993f(new InterfaceC13225a() { // from class: r.h1
                @Override // p293e0.InterfaceC13225a
                public final InterfaceFutureC16850n apply(Object obj) {
                    return this.f91760a.m87052m(list, i10);
                }
            }, this.f91592b);
            c13228dM70993f.mo245e(new Runnable() { // from class: r.i1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91812a.m87049j();
                }
            }, this.f91592b);
            return c13228dM70993f;
        }

        /* JADX INFO: renamed from: j */
        public void m87049j() {
            this.f91599i.mo87037c();
        }

        /* JADX INFO: renamed from: k */
        public InterfaceFutureC16850n<TotalCaptureResult> m87050k(final int i10) {
            InterfaceFutureC16850n<TotalCaptureResult> interfaceFutureC16850nM71009p = C13238n.m71009p(null);
            if (this.f91598h.isEmpty()) {
                return interfaceFutureC16850nM71009p;
            }
            return C13228d.m70989a(this.f91599i.mo87036b() ? C17799a1.m87027j(this.f91594d, null) : C13238n.m71009p(null)).m70993f(new InterfaceC13225a() { // from class: r.e1
                @Override // p293e0.InterfaceC13225a
                public final InterfaceFutureC16850n apply(Object obj) {
                    return C17799a1.d.m87040a(this.f91724a, i10, (TotalCaptureResult) obj);
                }
            }, this.f91592b).m70993f(new InterfaceC13225a() { // from class: r.f1
                @Override // p293e0.InterfaceC13225a
                public final InterfaceFutureC16850n apply(Object obj) {
                    return C17799a1.d.m87043d(this.f91730a, (Boolean) obj);
                }
            }, this.f91592b);
        }

        /* JADX INFO: renamed from: l */
        public final void m87051l(long j10) {
            this.f91597g = j10;
        }

        /* JADX INFO: renamed from: m */
        public InterfaceFutureC16850n<List<Void>> m87052m(List<C1412r0> list, int i10) {
            InterfaceC0667d interfaceC0667dMo87158e;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (C1412r0 c1412r0 : list) {
                final C1412r0.a aVarM7529k = C1412r0.a.m7529k(c1412r0);
                InterfaceC1431w interfaceC1431wM7622a = (c1412r0.m7524k() != 5 || this.f91594d.m87512K().mo87160g() || this.f91594d.m87512K().mo87155b() || (interfaceC0667dMo87158e = this.f91594d.m87512K().mo87158e()) == null || !this.f91594d.m87512K().mo87159f(interfaceC0667dMo87158e)) ? null : C1435x.m7622a(interfaceC0667dMo87158e.mo160e1());
                if (interfaceC1431wM7622a != null) {
                    aVarM7529k.m7542o(interfaceC1431wM7622a);
                } else {
                    m87047h(aVarM7529k, c1412r0);
                }
                if (this.f91595e.m92647c(i10)) {
                    m87046g(aVarM7529k);
                }
                arrayList.add(C0064c.m261a(new C0064c.c() { // from class: r.d1
                    @Override // p002a1.C0064c.c
                    /* JADX INFO: renamed from: a */
                    public final Object mo138a(C0064c.a aVar) {
                        return C17799a1.d.m87044e(this.f91688a, aVarM7529k, aVar);
                    }
                }));
                arrayList2.add(aVarM7529k.m7537h());
            }
            this.f91594d.m87524Y(arrayList2);
            return C13238n.m71004k(arrayList);
        }
    }

    /* JADX INFO: renamed from: r.a1$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        InterfaceFutureC16850n<Boolean> mo87035a(TotalCaptureResult totalCaptureResult);

        /* JADX INFO: renamed from: b */
        boolean mo87036b();

        /* JADX INFO: renamed from: c */
        void mo87037c();
    }

    /* JADX INFO: renamed from: r.a1$f */
    public static class f implements C17932v.c {

        /* JADX INFO: renamed from: a */
        public C0064c.a<TotalCaptureResult> f91603a;

        /* JADX INFO: renamed from: b */
        public final InterfaceFutureC16850n<TotalCaptureResult> f91604b = C0064c.m261a(new C0064c.c() { // from class: r.k1
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C17799a1.f.m87054b(this.f91855a, aVar);
            }
        });

        /* JADX INFO: renamed from: c */
        public final a f91605c;

        /* JADX INFO: renamed from: r.a1$f$a */
        public interface a {
            /* JADX INFO: renamed from: a */
            boolean mo87057a(TotalCaptureResult totalCaptureResult);
        }

        public f(a aVar) {
            this.f91605c = aVar;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Object m87054b(f fVar, C0064c.a aVar) {
            fVar.f91603a = aVar;
            return "waitFor3AResult";
        }

        @Override // p590r.C17932v.c
        /* JADX INFO: renamed from: a */
        public boolean mo87055a(TotalCaptureResult totalCaptureResult) {
            a aVar = this.f91605c;
            if (aVar != null && !aVar.mo87057a(totalCaptureResult)) {
                return false;
            }
            this.f91603a.m264c(totalCaptureResult);
            return true;
        }

        /* JADX INFO: renamed from: c */
        public InterfaceFutureC16850n<TotalCaptureResult> m87056c() {
            return this.f91604b;
        }
    }

    /* JADX INFO: renamed from: r.a1$g */
    public static class g implements e {

        /* JADX INFO: renamed from: f */
        public static final long f91606f = 2000000000;

        /* JADX INFO: renamed from: a */
        public final C17932v f91607a;

        /* JADX INFO: renamed from: b */
        public final Executor f91608b;

        /* JADX INFO: renamed from: c */
        public final ScheduledExecutorService f91609c;

        /* JADX INFO: renamed from: d */
        public final ImageCapture.InterfaceC0661g f91610d;

        /* JADX INFO: renamed from: e */
        public final C19144a0 f91611e;

        public g(C17932v c17932v, Executor executor, ScheduledExecutorService scheduledExecutorService, C19144a0 c19144a0) {
            this.f91607a = c17932v;
            this.f91608b = executor;
            this.f91609c = scheduledExecutorService;
            this.f91611e = c19144a0;
            ImageCapture.InterfaceC0661g interfaceC0661gM87503A = c17932v.m87503A();
            Objects.requireNonNull(interfaceC0661gM87503A);
            this.f91610d = interfaceC0661gM87503A;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m87058d(g gVar, AtomicReference atomicReference, C0064c.a aVar) {
            gVar.getClass();
            C20303h1.m95784a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
            gVar.f91610d.mo3073a(System.currentTimeMillis() + 3000, (ImageCapture.InterfaceC0662h) atomicReference.get());
            aVar.m264c(null);
        }

        /* JADX INFO: renamed from: h */
        public static /* synthetic */ InterfaceFutureC16850n m87062h(final g gVar, Void r10) {
            gVar.getClass();
            return C0064c.m261a(new C0064c.c() { // from class: r.m1
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C17799a1.g.m87066l(this.f91880a, aVar);
                }
            });
        }

        /* JADX INFO: renamed from: j */
        public static /* synthetic */ Object m87064j(final g gVar, final AtomicReference atomicReference, final C0064c.a aVar) {
            gVar.getClass();
            C12936a.m69827d().execute(new Runnable() { // from class: r.n1
                @Override // java.lang.Runnable
                public final void run() {
                    C17799a1.g.m87058d(this.f91968a, atomicReference, aVar);
                }
            });
            return "OnScreenFlashStart";
        }

        /* JADX INFO: renamed from: k */
        public static /* synthetic */ void m87065k(C0064c.a aVar) {
            C20303h1.m95784a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
            aVar.m264c(null);
        }

        /* JADX INFO: renamed from: l */
        public static /* synthetic */ Object m87066l(g gVar, C0064c.a aVar) {
            if (!gVar.f91611e.m92626a()) {
                aVar.m264c(null);
                return "EnableTorchInternal";
            }
            C20303h1.m95784a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
            gVar.f91607a.m87531x(true);
            aVar.m264c(null);
            return "EnableTorchInternal";
        }

        /* JADX INFO: renamed from: n */
        public static /* synthetic */ Object m87068n(AtomicReference atomicReference, final C0064c.a aVar) {
            atomicReference.set(new ImageCapture.InterfaceC0662h() { // from class: r.p1
                @Override // androidx.camera.core.ImageCapture.InterfaceC0662h
                public final void onCompleted() {
                    C17799a1.g.m87065k(aVar);
                }
            });
            return "OnScreenFlashUiApplied";
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC16850n<Boolean> mo87035a(TotalCaptureResult totalCaptureResult) {
            C20303h1.m95784a("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
            final AtomicReference atomicReference = new AtomicReference();
            final InterfaceFutureC16850n interfaceFutureC16850nM261a = C0064c.m261a(new C0064c.c() { // from class: r.r1
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C17799a1.g.m87068n(atomicReference, aVar);
                }
            });
            return C13228d.m70989a(C0064c.m261a(new C0064c.c() { // from class: r.s1
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C17799a1.g.m87064j(this.f92054a, atomicReference, aVar);
                }
            })).m70993f(new InterfaceC13225a() { // from class: r.t1
                @Override // p293e0.InterfaceC13225a
                public final InterfaceFutureC16850n apply(Object obj) {
                    return this.f92070a.f91607a.m87533z().m87440n(true);
                }
            }, this.f91608b).m70993f(new InterfaceC13225a() { // from class: r.u1
                @Override // p293e0.InterfaceC13225a
                public final InterfaceFutureC16850n apply(Object obj) {
                    return C17799a1.g.m87062h(this.f92092a, (Void) obj);
                }
            }, this.f91608b).m70993f(new InterfaceC13225a() { // from class: r.v1
                @Override // p293e0.InterfaceC13225a
                public final InterfaceFutureC16850n apply(Object obj) {
                    return C13238n.m71010q(3000L, this.f92124a.f91609c, null, true, interfaceFutureC16850nM261a);
                }
            }, this.f91608b).m70993f(new InterfaceC13225a() { // from class: r.w1
                @Override // p293e0.InterfaceC13225a
                public final InterfaceFutureC16850n apply(Object obj) {
                    return this.f92132a.f91607a.m87533z().m87450x();
                }
            }, this.f91608b).m70993f(new InterfaceC13225a() { // from class: r.x1
                @Override // p293e0.InterfaceC13225a
                public final InterfaceFutureC16850n apply(Object obj) {
                    C17799a1.g gVar = this.f92145a;
                    return C17799a1.m87026i(C17799a1.g.f91606f, gVar.f91609c, gVar.f91607a, new C17799a1.f.a() { // from class: r.o1
                        @Override // p590r.C17799a1.f.a
                        /* JADX INFO: renamed from: a */
                        public final boolean mo87057a(TotalCaptureResult totalCaptureResult2) {
                            return C17799a1.m87024d(totalCaptureResult2, false);
                        }
                    });
                }
            }, this.f91608b).m70992d(new InterfaceC16370a() { // from class: r.y1
                @Override // p483n.InterfaceC16370a
                public final Object apply(Object obj) {
                    return Boolean.FALSE;
                }
            }, C12936a.m69824a());
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: b */
        public boolean mo87036b() {
            return false;
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: c */
        public void mo87037c() {
            C20303h1.m95784a("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
            if (this.f91611e.m92626a()) {
                this.f91607a.m87531x(false);
            }
            this.f91607a.m87533z().m87440n(false).mo245e(new Runnable() { // from class: r.l1
                @Override // java.lang.Runnable
                public final void run() {
                    Log.d("Camera2CapturePipeline", "enableExternalFlashAeMode disabled");
                }
            }, this.f91608b);
            this.f91607a.m87533z().m87434h(false, true);
            ScheduledExecutorService scheduledExecutorServiceM69827d = C12936a.m69827d();
            final ImageCapture.InterfaceC0661g interfaceC0661g = this.f91610d;
            Objects.requireNonNull(interfaceC0661g);
            scheduledExecutorServiceM69827d.execute(new Runnable() { // from class: r.q1
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC0661g.clear();
                }
            });
        }
    }

    /* JADX INFO: renamed from: r.a1$h */
    public static class h implements e {

        /* JADX INFO: renamed from: g */
        public static final long f91612g = 2000000000;

        /* JADX INFO: renamed from: a */
        public final C17932v f91613a;

        /* JADX INFO: renamed from: b */
        public final int f91614b;

        /* JADX INFO: renamed from: c */
        public boolean f91615c = false;

        /* JADX INFO: renamed from: d */
        public final Executor f91616d;

        /* JADX INFO: renamed from: e */
        public final ScheduledExecutorService f91617e;

        /* JADX INFO: renamed from: f */
        public final boolean f91618f;

        public h(C17932v c17932v, int i10, Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z10) {
            this.f91613a = c17932v;
            this.f91614b = i10;
            this.f91616d = executor;
            this.f91617e = scheduledExecutorService;
            this.f91618f = z10;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ InterfaceFutureC16850n m87071d(h hVar, Void r10) {
            return hVar.f91618f ? hVar.f91613a.m87533z().m87450x() : C13238n.m71009p(null);
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ Object m87072e(h hVar, C0064c.a aVar) {
            hVar.f91613a.m87509H().m87565e(aVar, true);
            return "TorchOn";
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC16850n<Boolean> mo87035a(TotalCaptureResult totalCaptureResult) {
            C20303h1.m95784a("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + C17799a1.m87025e(this.f91614b, totalCaptureResult));
            if (C17799a1.m87025e(this.f91614b, totalCaptureResult)) {
                if (!this.f91613a.m87516Q()) {
                    C20303h1.m95784a("Camera2CapturePipeline", "Turn on torch");
                    this.f91615c = true;
                    return C13228d.m70989a(C0064c.m261a(new C0064c.c() { // from class: r.z1
                        @Override // p002a1.C0064c.c
                        /* JADX INFO: renamed from: a */
                        public final Object mo138a(C0064c.a aVar) {
                            return C17799a1.h.m87072e(this.f92176a, aVar);
                        }
                    })).m70993f(new InterfaceC13225a() { // from class: r.a2
                        @Override // p293e0.InterfaceC13225a
                        public final InterfaceFutureC16850n apply(Object obj) {
                            return C17799a1.h.m87071d(this.f91619a, (Void) obj);
                        }
                    }, this.f91616d).m70993f(new InterfaceC13225a() { // from class: r.b2
                        @Override // p293e0.InterfaceC13225a
                        public final InterfaceFutureC16850n apply(Object obj) {
                            C17799a1.h hVar = this.f91627a;
                            return C17799a1.m87026i(C17799a1.h.f91612g, hVar.f91617e, hVar.f91613a, new C17799a1.f.a() { // from class: r.d2
                                @Override // p590r.C17799a1.f.a
                                /* JADX INFO: renamed from: a */
                                public final boolean mo87057a(TotalCaptureResult totalCaptureResult2) {
                                    return C17799a1.m87024d(totalCaptureResult2, true);
                                }
                            });
                        }
                    }, this.f91616d).m70992d(new InterfaceC16370a() { // from class: r.c2
                        @Override // p483n.InterfaceC16370a
                        public final Object apply(Object obj) {
                            return Boolean.FALSE;
                        }
                    }, C12936a.m69824a());
                }
                C20303h1.m95784a("Camera2CapturePipeline", "Torch already on, not turn on");
            }
            return C13238n.m71009p(Boolean.FALSE);
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: b */
        public boolean mo87036b() {
            return this.f91614b == 0;
        }

        @Override // p590r.C17799a1.e
        /* JADX INFO: renamed from: c */
        public void mo87037c() {
            if (this.f91615c) {
                this.f91613a.m87509H().m87565e(null, false);
                C20303h1.m95784a("Camera2CapturePipeline", "Turning off torch");
                if (this.f91618f) {
                    this.f91613a.m87533z().m87434h(false, true);
                }
            }
        }
    }

    public C17799a1(C17932v c17932v, C18268b0 c18268b0, C1374h2 c1374h2, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f91572a = c17932v;
        Integer num = (Integer) c18268b0.m88811a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f91578g = num != null && num.intValue() == 2;
        this.f91576e = executor;
        this.f91577f = scheduledExecutorService;
        this.f91575d = c1374h2;
        this.f91573b = new C19146b0(c1374h2);
        this.f91574c = C19151g.m92632a(new C17915s0(c18268b0));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m87024d(TotalCaptureResult totalCaptureResult, boolean z10) {
        if (totalCaptureResult == null) {
            return false;
        }
        return C1424u0.m7592a(new C17846h(totalCaptureResult), z10);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m87025e(int i10, TotalCaptureResult totalCaptureResult) {
        C20303h1.m95784a("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i10);
        if (i10 == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            C20303h1.m95784a("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
            return num != null && num.intValue() == 4;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                return false;
            }
            if (i10 != 3) {
                throw new AssertionError(i10);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceFutureC16850n<TotalCaptureResult> m87026i(long j10, ScheduledExecutorService scheduledExecutorService, C17932v c17932v, f.a aVar) {
        return C13238n.m71010q(j10 / 1000000, scheduledExecutorService, null, true, m87027j(c17932v, aVar));
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceFutureC16850n<TotalCaptureResult> m87027j(final C17932v c17932v, f.a aVar) {
        final f fVar = new f(aVar);
        c17932v.m87528u(fVar);
        InterfaceFutureC16850n<TotalCaptureResult> interfaceFutureC16850nM87056c = fVar.m87056c();
        interfaceFutureC16850nM87056c.mo245e(new Runnable() { // from class: r.x0
            @Override // java.lang.Runnable
            public final void run() {
                c17932v.m87517R(fVar);
            }
        }, c17932v.f92095c);
        return interfaceFutureC16850nM87056c;
    }

    /* JADX INFO: renamed from: b */
    public d m87028b(int i10, int i11, int i12) {
        int i13;
        C19158n c19158n = new C19158n(this.f91575d);
        d dVar = new d(this.f91579h, this.f91576e, this.f91577f, this.f91572a, this.f91578g, c19158n);
        if (i10 == 0) {
            dVar.m87045f(new b(this.f91572a));
        }
        if (i11 != 3) {
            if (this.f91574c) {
                if (m87030f(i12)) {
                    i13 = i11;
                    dVar.m87045f(new h(this.f91572a, i13, this.f91576e, this.f91577f, (this.f91573b.m92628a() || this.f91572a.m87515N()) ? false : true));
                } else {
                    i13 = i11;
                    dVar.m87045f(new a(this.f91572a, i13, c19158n));
                }
            }
            C20303h1.m95784a("Camera2CapturePipeline", "createPipeline: captureMode = " + i10 + ", flashMode = " + i13 + ", flashType = " + i12 + ", pipeline tasks = " + dVar.f91598h);
            return dVar;
        }
        dVar.m87045f(new g(this.f91572a, this.f91576e, this.f91577f, new C19144a0(this.f91575d)));
        i13 = i11;
        C20303h1.m95784a("Camera2CapturePipeline", "createPipeline: captureMode = " + i10 + ", flashMode = " + i13 + ", flashType = " + i12 + ", pipeline tasks = " + dVar.f91598h);
        return dVar;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC0030k m87029c(int i10, int i11, int i12) {
        return new c(m87028b(i10, i11, i12), this.f91576e, i11);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m87030f(int i10) {
        return this.f91573b.m92628a() || this.f91579h == 3 || i10 == 1;
    }

    /* JADX INFO: renamed from: g */
    public void m87031g(int i10) {
        this.f91579h = i10;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC16850n<List<Void>> m87032h(List<C1412r0> list, int i10, int i11, int i12) {
        return C13238n.m71012s(m87028b(i10, i11, i12).m87048i(list, i11));
    }
}
