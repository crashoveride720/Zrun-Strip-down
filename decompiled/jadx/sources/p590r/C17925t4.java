package p590r;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p615s.C18267b;
import p615s.C18271d;

/* JADX INFO: renamed from: r.t4 */
/* JADX INFO: loaded from: classes.dex */
public final class C17925t4 extends InterfaceC17858i4.c {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC17858i4.c> f92074a;

    public C17925t4(List<InterfaceC17858i4.c> list) {
        ArrayList arrayList = new ArrayList();
        this.f92074a = arrayList;
        arrayList.addAll(list);
    }

    /* JADX INFO: renamed from: w */
    public static InterfaceC17858i4.c m87475w(InterfaceC17858i4.c... cVarArr) {
        return new C17925t4(Arrays.asList(cVarArr));
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: o */
    public void mo87299o(InterfaceC17858i4 interfaceC17858i4) {
        Iterator<InterfaceC17858i4.c> it = this.f92074a.iterator();
        while (it.hasNext()) {
            it.next().mo87299o(interfaceC17858i4);
        }
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: p */
    public void mo87300p(InterfaceC17858i4 interfaceC17858i4) {
        Iterator<InterfaceC17858i4.c> it = this.f92074a.iterator();
        while (it.hasNext()) {
            it.next().mo87300p(interfaceC17858i4);
        }
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: q */
    public void mo87301q(InterfaceC17858i4 interfaceC17858i4) {
        Iterator<InterfaceC17858i4.c> it = this.f92074a.iterator();
        while (it.hasNext()) {
            it.next().mo87301q(interfaceC17858i4);
        }
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: r */
    public void mo87109r(InterfaceC17858i4 interfaceC17858i4) {
        Iterator<InterfaceC17858i4.c> it = this.f92074a.iterator();
        while (it.hasNext()) {
            it.next().mo87109r(interfaceC17858i4);
        }
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: s */
    public void mo87110s(InterfaceC17858i4 interfaceC17858i4) {
        Iterator<InterfaceC17858i4.c> it = this.f92074a.iterator();
        while (it.hasNext()) {
            it.next().mo87110s(interfaceC17858i4);
        }
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: t */
    public void mo87111t(InterfaceC17858i4 interfaceC17858i4) {
        Iterator<InterfaceC17858i4.c> it = this.f92074a.iterator();
        while (it.hasNext()) {
            it.next().mo87111t(interfaceC17858i4);
        }
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: u */
    public void mo87112u(InterfaceC17858i4 interfaceC17858i4) {
        Iterator<InterfaceC17858i4.c> it = this.f92074a.iterator();
        while (it.hasNext()) {
            it.next().mo87112u(interfaceC17858i4);
        }
    }

    @Override // p590r.InterfaceC17858i4.c
    /* JADX INFO: renamed from: v */
    public void mo87302v(InterfaceC17858i4 interfaceC17858i4, Surface surface) {
        Iterator<InterfaceC17858i4.c> it = this.f92074a.iterator();
        while (it.hasNext()) {
            it.next().mo87302v(interfaceC17858i4, surface);
        }
    }

    /* JADX INFO: renamed from: r.t4$a */
    public static class a extends InterfaceC17858i4.c {

        /* JADX INFO: renamed from: a */
        public final CameraCaptureSession.StateCallback f92075a;

        public a(List<CameraCaptureSession.StateCallback> list) {
            this(C17881m2.m87312a(list));
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: o */
        public void mo87299o(InterfaceC17858i4 interfaceC17858i4) {
            this.f92075a.onActive(interfaceC17858i4.mo87292k().m88835c());
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: p */
        public void mo87300p(InterfaceC17858i4 interfaceC17858i4) {
            C18271d.m88824a(this.f92075a, interfaceC17858i4.mo87292k().m88835c());
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: q */
        public void mo87301q(InterfaceC17858i4 interfaceC17858i4) {
            this.f92075a.onClosed(interfaceC17858i4.mo87292k().m88835c());
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: r */
        public void mo87109r(InterfaceC17858i4 interfaceC17858i4) {
            this.f92075a.onConfigureFailed(interfaceC17858i4.mo87292k().m88835c());
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: s */
        public void mo87110s(InterfaceC17858i4 interfaceC17858i4) {
            this.f92075a.onConfigured(interfaceC17858i4.mo87292k().m88835c());
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: t */
        public void mo87111t(InterfaceC17858i4 interfaceC17858i4) {
            this.f92075a.onReady(interfaceC17858i4.mo87292k().m88835c());
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: u */
        public void mo87112u(InterfaceC17858i4 interfaceC17858i4) {
        }

        @Override // p590r.InterfaceC17858i4.c
        /* JADX INFO: renamed from: v */
        public void mo87302v(InterfaceC17858i4 interfaceC17858i4, Surface surface) {
            C18267b.m88809a(this.f92075a, interfaceC17858i4.mo87292k().m88835c(), surface);
        }

        public a(CameraCaptureSession.StateCallback stateCallback) {
            this.f92075a = stateCallback;
        }
    }
}
