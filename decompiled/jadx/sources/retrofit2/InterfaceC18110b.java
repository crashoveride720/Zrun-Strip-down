package retrofit2;

import okhttp3.Request;

/* JADX INFO: renamed from: retrofit2.b */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC18110b<T> extends Cloneable {
    void cancel();

    /* JADX INFO: renamed from: clone */
    InterfaceC18110b<T> mo99809clone();

    /* JADX INFO: renamed from: e */
    void mo88301e(InterfaceC18114d<T> interfaceC18114d);

    boolean isCanceled();

    Request request();
}
