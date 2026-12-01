package p766yo;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: yo.c2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20825c2 extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final transient InterfaceC20820b2 f102028a;

    public C20825c2(String str, Throwable th2, InterfaceC20820b2 interfaceC20820b2) {
        super(str);
        this.f102028a = interfaceC20820b2;
        if (th2 != null) {
            initCause(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC20820b2 m97792a() {
        InterfaceC20820b2 interfaceC20820b2 = this.f102028a;
        return interfaceC20820b2 == null ? C20883o2.f102108b : interfaceC20820b2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C20825c2)) {
            return false;
        }
        C20825c2 c20825c2 = (C20825c2) obj;
        return C15526s.m79938b(c20825c2.getMessage(), getMessage()) && C15526s.m79938b(c20825c2.m97792a(), m97792a()) && C15526s.m79938b(c20825c2.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        message.getClass();
        int iHashCode = message.hashCode() * 31;
        InterfaceC20820b2 interfaceC20820b2M97792a = m97792a();
        int iHashCode2 = (iHashCode + (interfaceC20820b2M97792a != null ? interfaceC20820b2M97792a.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + m97792a();
    }
}
