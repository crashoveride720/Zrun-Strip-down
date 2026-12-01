package p619s3;

import p472m3.InterfaceC15888o0;
import p567q2.C17555d0;
import p631t2.C18615i0;

/* JADX INFO: renamed from: s3.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18352e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15888o0 f93697a;

    /* JADX INFO: renamed from: s3.e$a */
    public static final class a extends C17555d0 {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    public AbstractC18352e(InterfaceC15888o0 interfaceC15888o0) {
        this.f93697a = interfaceC15888o0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m89060a(C18615i0 c18615i0, long j10) throws C17555d0 {
        return mo89038b(c18615i0) && mo89039c(c18615i0, j10);
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo89038b(C18615i0 c18615i0) throws C17555d0;

    /* JADX INFO: renamed from: c */
    public abstract boolean mo89039c(C18615i0 c18615i0, long j10) throws C17555d0;
}
