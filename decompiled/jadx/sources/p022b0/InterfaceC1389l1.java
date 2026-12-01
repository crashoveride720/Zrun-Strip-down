package p022b0;

import android.view.Surface;
import androidx.camera.core.InterfaceC0667d;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: b0.l1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1389l1 {

    /* JADX INFO: renamed from: b0.l1$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo47a(InterfaceC1389l1 interfaceC1389l1);
    }

    /* JADX INFO: renamed from: a */
    InterfaceC0667d mo51a();

    /* JADX INFO: renamed from: c */
    int mo52c();

    void close();

    /* JADX INFO: renamed from: d */
    void mo53d();

    /* JADX INFO: renamed from: e */
    void mo54e(a aVar, Executor executor);

    /* JADX INFO: renamed from: f */
    int mo55f();

    /* JADX INFO: renamed from: g */
    InterfaceC0667d mo56g();

    int getHeight();

    Surface getSurface();

    int getWidth();
}
