package p736xk;

import fo.C13782b;
import fo.InterfaceC13781a;

/* JADX INFO: renamed from: xk.b */
/* JADX INFO: loaded from: classes5.dex */
public enum EnumC20203b {
    IDLE,
    LOADING,
    READY,
    PROCESSING,
    SUCCESS,
    FAILED;


    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ InterfaceC13781a f99964h = C13782b.m73170a(m95535a());

    /* JADX INFO: renamed from: b */
    public final boolean m95536b() {
        return this == READY || this == SUCCESS || this == FAILED;
    }
}
