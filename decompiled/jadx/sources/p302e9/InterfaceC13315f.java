package p302e9;

/* JADX INFO: renamed from: e9.f */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC13315f {

    /* JADX INFO: renamed from: e9.f$a */
    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);


        /* JADX INFO: renamed from: a */
        public final boolean f75002a;

        a(boolean z10) {
            this.f75002a = z10;
        }

        /* JADX INFO: renamed from: b */
        public boolean m71661b() {
            return this.f75002a;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo71644a();

    /* JADX INFO: renamed from: b */
    void mo71645b(InterfaceC13314e interfaceC13314e);

    /* JADX INFO: renamed from: c */
    void mo71646c(InterfaceC13314e interfaceC13314e);

    /* JADX INFO: renamed from: e */
    boolean mo71648e(InterfaceC13314e interfaceC13314e);

    /* JADX INFO: renamed from: f */
    boolean mo71649f(InterfaceC13314e interfaceC13314e);

    InterfaceC13315f getRoot();

    /* JADX INFO: renamed from: i */
    boolean mo71652i(InterfaceC13314e interfaceC13314e);
}
