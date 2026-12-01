package p474m5;

import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: renamed from: m5.c */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC15907c extends Closeable {
    /* JADX INFO: renamed from: G0 */
    InterfaceC15911g mo75785G0(String str);

    /* JADX INFO: renamed from: I */
    boolean mo75786I();

    /* JADX INFO: renamed from: J */
    void mo75787J();

    /* JADX INFO: renamed from: K */
    void mo75788K(String str, Object[] objArr) throws SQLException;

    /* JADX INFO: renamed from: L */
    void mo75789L();

    /* JADX INFO: renamed from: L0 */
    default void mo81345L0() {
        mo75796v();
    }

    /* JADX INFO: renamed from: M */
    Cursor mo75790M(InterfaceC15910f interfaceC15910f, CancellationSignal cancellationSignal);

    /* JADX INFO: renamed from: R */
    void mo75791R();

    /* JADX INFO: renamed from: W0 */
    Cursor mo75792W0(String str);

    String getPath();

    int getVersion();

    boolean isOpen();

    /* JADX INFO: renamed from: o1 */
    boolean mo75794o1();

    /* JADX INFO: renamed from: t */
    boolean mo75795t();

    /* JADX INFO: renamed from: v */
    void mo75796v();

    /* JADX INFO: renamed from: w */
    List<Pair<String, String>> mo75797w();

    /* JADX INFO: renamed from: w0 */
    Cursor mo75798w0(InterfaceC15910f interfaceC15910f);

    /* JADX INFO: renamed from: y */
    void mo75799y();

    /* JADX INFO: renamed from: z */
    void mo75800z(String str) throws SQLException;
}
