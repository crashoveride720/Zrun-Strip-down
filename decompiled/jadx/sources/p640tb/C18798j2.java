package p640tb;

import java.io.IOException;

/* JADX INFO: renamed from: tb.j2 */
/* JADX INFO: loaded from: classes3.dex */
public class C18798j2 extends IOException {

    /* JADX INFO: renamed from: a */
    public final boolean f95417a;

    /* JADX INFO: renamed from: b */
    public final int f95418b;

    public C18798j2(String str, Throwable th2, boolean z10, int i10) {
        super(str, th2);
        this.f95417a = z10;
        this.f95418b = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C18798j2 m91184a(String str, Throwable th2) {
        return new C18798j2(str, th2, true, 1);
    }

    /* JADX INFO: renamed from: b */
    public static C18798j2 m91185b(String str, Throwable th2) {
        return new C18798j2(str, th2, true, 0);
    }

    /* JADX INFO: renamed from: c */
    public static C18798j2 m91186c(String str) {
        return new C18798j2(str, null, false, 1);
    }
}
