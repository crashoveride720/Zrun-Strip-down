package p567q2;

import java.io.IOException;

/* JADX INFO: renamed from: q2.d0 */
/* JADX INFO: loaded from: classes.dex */
public class C17555d0 extends IOException {

    /* JADX INFO: renamed from: a */
    public final boolean f89428a;

    /* JADX INFO: renamed from: b */
    public final int f89429b;

    public C17555d0(String str, Throwable th2, boolean z10, int i10) {
        super(str, th2);
        this.f89428a = z10;
        this.f89429b = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C17555d0 m85644a(String str, Throwable th2) {
        return new C17555d0(str, th2, true, 1);
    }

    /* JADX INFO: renamed from: b */
    public static C17555d0 m85645b(String str, Throwable th2) {
        return new C17555d0(str, th2, true, 0);
    }

    /* JADX INFO: renamed from: c */
    public static C17555d0 m85646c(String str) {
        return new C17555d0(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(message != null ? message.concat(" ") : "");
        sb2.append("{contentIsMalformed=");
        sb2.append(this.f89428a);
        sb2.append(", dataType=");
        sb2.append(this.f89429b);
        sb2.append("}");
        return sb2.toString();
    }
}
