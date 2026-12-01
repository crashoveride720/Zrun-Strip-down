package p290dp;

import bo.InterfaceC2018i;

/* JADX INFO: renamed from: dp.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13190h extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final transient InterfaceC2018i f74289a;

    public C13190h(InterfaceC2018i interfaceC2018i) {
        this.f74289a = interfaceC2018i;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return String.valueOf(this.f74289a);
    }
}
