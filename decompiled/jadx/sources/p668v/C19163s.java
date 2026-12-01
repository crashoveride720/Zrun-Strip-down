package p668v;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import p002a1.C0064c;
import p270d0.C12936a;
import p293e0.C13238n;
import p483n.InterfaceC16370a;
import p518og.InterfaceFutureC16850n;
import p590r.C17933v0;

/* JADX INFO: renamed from: v.s */
/* JADX INFO: loaded from: classes.dex */
public class C19163s {

    /* JADX INFO: renamed from: a */
    public final boolean f96966a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceFutureC16850n<Void>> f96967b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: v.s$a */
    public static class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a */
        public final InterfaceFutureC16850n<Void> f96968a = C0064c.m261a(new C0064c.c() { // from class: v.r
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C19163s.a.m92657a(this.f96965a, aVar);
            }
        });

        /* JADX INFO: renamed from: b */
        public C0064c.a<Void> f96969b;

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Object m92657a(a aVar, C0064c.a aVar2) {
            aVar.f96969b = aVar2;
            return "RequestCompleteListener[" + aVar + "]";
        }

        /* JADX INFO: renamed from: b */
        public final void m92658b() {
            C0064c.a<Void> aVar = this.f96969b;
            if (aVar != null) {
                aVar.m264c(null);
                this.f96969b = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            m92658b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            m92658b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            m92658b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            m92658b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            m92658b();
        }
    }

    public C19163s(boolean z10) {
        this.f96966a = z10;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m92650a(C19163s c19163s, a aVar, InterfaceFutureC16850n interfaceFutureC16850n) {
        c19163s.getClass();
        Log.d("RequestMonitor", "RequestListener " + aVar + " done " + c19163s);
        c19163s.f96967b.remove(interfaceFutureC16850n);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Void m92651b(List list) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final CameraCaptureSession.CaptureCallback m92652c() {
        final a aVar = new a();
        final InterfaceFutureC16850n<Void> interfaceFutureC16850n = aVar.f96968a;
        this.f96967b.add(interfaceFutureC16850n);
        Log.d("RequestMonitor", "RequestListener " + aVar + " monitoring " + this);
        interfaceFutureC16850n.mo245e(new Runnable() { // from class: v.p
            @Override // java.lang.Runnable
            public final void run() {
                C19163s.m92650a(this.f96962a, aVar, interfaceFutureC16850n);
            }
        }, C12936a.m69824a());
        return aVar;
    }

    /* JADX INFO: renamed from: d */
    public CameraCaptureSession.CaptureCallback m92653d(CameraCaptureSession.CaptureCallback captureCallback) {
        return m92655f() ? C17933v0.m87543b(m92652c(), captureCallback) : captureCallback;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceFutureC16850n<Void> m92654e() {
        return this.f96967b.isEmpty() ? C13238n.m71009p(null) : C13238n.m71012s(C13238n.m71017x(C13238n.m71016w(new ArrayList(this.f96967b)), new InterfaceC16370a() { // from class: v.q
            @Override // p483n.InterfaceC16370a
            public final Object apply(Object obj) {
                return C19163s.m92651b((List) obj);
            }
        }, C12936a.m69824a()));
    }

    /* JADX INFO: renamed from: f */
    public boolean m92655f() {
        return this.f96966a;
    }

    /* JADX INFO: renamed from: g */
    public void m92656g() {
        LinkedList linkedList = new LinkedList(this.f96967b);
        while (!linkedList.isEmpty()) {
            InterfaceFutureC16850n interfaceFutureC16850n = (InterfaceFutureC16850n) linkedList.poll();
            Objects.requireNonNull(interfaceFutureC16850n);
            interfaceFutureC16850n.cancel(true);
        }
    }
}
