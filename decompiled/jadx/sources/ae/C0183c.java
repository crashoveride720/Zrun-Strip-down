package ae;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: renamed from: ae.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C0183c extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f759a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f760b;

    public C0183c(C0186f c0186f, Context context, String str) {
        this.f759a = context;
        this.f760b = str;
        Objects.requireNonNull(c0186f);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        new C0201u(this.f759a, null).m919b(this.f760b, null);
    }
}
