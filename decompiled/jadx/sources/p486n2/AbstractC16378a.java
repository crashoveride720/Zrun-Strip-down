package p486n2;

import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.LifecycleOwner;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: n2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC16378a {
    /* JADX INFO: renamed from: b */
    public static <T extends LifecycleOwner & InterfaceC1018b1> AbstractC16378a m82479b(T t10) {
        return new C16379b(t10, t10.getViewModelStore());
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public abstract void mo82480a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* JADX INFO: renamed from: c */
    public abstract void mo82481c();
}
