package androidx.lifecycle;

import android.app.Application;

/* JADX INFO: renamed from: androidx.lifecycle.a */
/* JADX INFO: loaded from: classes.dex */
public class C1013a extends AbstractC1062w0 {
    private final Application application;

    public C1013a(Application application) {
        application.getClass();
        this.application = application;
    }

    public <T extends Application> T getApplication() {
        T t10 = (T) this.application;
        t10.getClass();
        return t10;
    }
}
