package p451l5;

/* JADX INFO: renamed from: l5.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC15635d extends AutoCloseable {
    /* JADX INFO: renamed from: G */
    void mo73563G(int i10, String str);

    /* JADX INFO: renamed from: P0 */
    default boolean mo73564P0(int i10) {
        return getLong(i10) != 0;
    }

    /* JADX INFO: renamed from: a1 */
    String mo73565a1(int i10);

    /* JADX INFO: renamed from: b */
    void mo73566b(int i10, double d10);

    @Override // java.lang.AutoCloseable
    void close();

    int getColumnCount();

    String getColumnName(int i10);

    double getDouble(int i10);

    long getLong(int i10);

    /* JADX INFO: renamed from: i */
    void mo73567i(int i10, long j10);

    boolean isNull(int i10);

    /* JADX INFO: renamed from: r1 */
    boolean mo73568r1();

    void reset();

    /* JADX INFO: renamed from: s */
    void mo73569s(int i10);

    /* JADX INFO: renamed from: u */
    void mo73570u();
}
