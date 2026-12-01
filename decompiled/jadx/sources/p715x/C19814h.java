package p715x;

import p022b0.InterfaceC1364f0;
import p590r.C17849h2;
import p590r.C17927u0;
import p630t1.C18595i;
import p742y.InterfaceC20336r;

/* JADX INFO: renamed from: x.h */
/* JADX INFO: loaded from: classes.dex */
public final class C19814h {

    /* JADX INFO: renamed from: a */
    public C17927u0 f98608a;

    /* JADX INFO: renamed from: b */
    public C17849h2 f98609b;

    public C19814h(C17927u0 c17927u0) {
        this.f98608a = c17927u0;
    }

    /* JADX INFO: renamed from: a */
    public static C19814h m94457a(InterfaceC20336r interfaceC20336r) {
        if (interfaceC20336r instanceof C17849h2) {
            return ((C17849h2) interfaceC20336r).m87210l();
        }
        InterfaceC1364f0 implementation = ((InterfaceC1364f0) interfaceC20336r).getImplementation();
        C18595i.m90002b(implementation instanceof C17927u0, "CameraInfo doesn't contain Camera2 implementation.");
        return ((C17927u0) implementation).m87476l();
    }

    /* JADX INFO: renamed from: b */
    public String m94458b() {
        return this.f98608a.mo7276b();
    }
}
