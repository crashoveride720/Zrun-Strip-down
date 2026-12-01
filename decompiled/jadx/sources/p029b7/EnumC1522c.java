package p029b7;

import fo.C13782b;
import fo.InterfaceC13781a;

/* JADX INFO: renamed from: b7.c */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1522c {
    ENABLED(true, true),
    READ_ONLY(true, false),
    WRITE_ONLY(false, true),
    DISABLED(false, false);


    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ InterfaceC13781a f7012h = C13782b.m73170a(m8008a());

    /* JADX INFO: renamed from: a */
    public final boolean f7013a;

    /* JADX INFO: renamed from: b */
    public final boolean f7014b;

    EnumC1522c(boolean z10, boolean z11) {
        this.f7013a = z10;
        this.f7014b = z11;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8009b() {
        return this.f7013a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8010c() {
        return this.f7014b;
    }
}
