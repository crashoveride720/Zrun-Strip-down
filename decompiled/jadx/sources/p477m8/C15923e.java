package p477m8;

import java.io.IOException;

/* JADX INFO: renamed from: m8.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C15923e extends IOException {

    /* JADX INFO: renamed from: a */
    public final int f84419a;

    public C15923e(String str, int i10, Throwable th2) {
        super(str + ", status code: " + i10, th2);
        this.f84419a = i10;
    }

    public C15923e(String str, int i10) {
        this(str, i10, null);
    }

    public C15923e(int i10) {
        this("Http request failed", i10);
    }
}
