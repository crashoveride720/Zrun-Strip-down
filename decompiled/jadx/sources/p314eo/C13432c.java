package p314eo;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;

/* JADX INFO: renamed from: eo.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13432c implements InterfaceC2014e<Object> {

    /* JADX INFO: renamed from: a */
    public static final C13432c f75343a = new C13432c();

    @Override // bo.InterfaceC2014e
    public InterfaceC2018i getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // bo.InterfaceC2014e
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
