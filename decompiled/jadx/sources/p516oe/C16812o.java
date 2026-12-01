package p516oe;

import com.google.android.gms.common.api.C8624b;
import com.google.android.gms.common.api.Status;
import p306ef.C13351j;

/* JADX INFO: renamed from: oe.o */
/* JADX INFO: loaded from: classes3.dex */
public class C16812o {
    /* JADX INFO: renamed from: a */
    public static <TResult> void m84112a(Status status, TResult tresult, C13351j<TResult> c13351j) {
        if (status.isSuccess()) {
            c13351j.m71778c(tresult);
        } else {
            c13351j.m71777b(new C8624b(status));
        }
    }
}
