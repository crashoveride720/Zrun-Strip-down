package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class pd4 {

    /* JADX INFO: renamed from: b */
    public static final pd4 f54428b = new pd4(new C9337a("Failure occurred while trying to finish a future."));

    /* JADX INFO: renamed from: a */
    public final Throwable f54429a;

    /* JADX INFO: renamed from: com.google.android.gms.internal.ads.pd4$a */
    public class C9337a extends Throwable {
        public C9337a(String str) {
            super("Failure occurred while trying to finish a future.");
        }

        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            return this;
        }
    }

    public pd4(Throwable th2) {
        th2.getClass();
        this.f54429a = th2;
    }
}
