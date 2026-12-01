package p451l5;

import p739xn.C20231m;

/* JADX INFO: renamed from: l5.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC15633b extends AutoCloseable {
    @Override // java.lang.AutoCloseable
    void close();

    /* JADX INFO: renamed from: t */
    default boolean mo73561t() {
        throw new C20231m(this + " does not implement inTransaction().");
    }

    /* JADX INFO: renamed from: t1 */
    InterfaceC15635d mo73562t1(String str);
}
