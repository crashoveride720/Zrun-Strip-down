package p339fq;

import java.io.IOException;
import okhttp3.Request;

/* JADX INFO: renamed from: fq.c */
/* JADX INFO: loaded from: classes6.dex */
public class C13798c extends IOException {

    /* JADX INFO: renamed from: a */
    public final Throwable f76754a;

    public C13798c(String str, Throwable th2) {
        super(str);
        this.f76754a = th2;
        setStackTrace(th2.getStackTrace());
    }

    @Override // java.lang.Throwable
    public String toString() {
        return this.f76754a.toString() + ", " + getMessage();
    }

    public C13798c(Request request, Throwable th2) {
        this(request.url().toString(), th2);
    }
}
