package p022b0;

import android.os.Handler;
import com.baidu.p057b.C3582i;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: b0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1348c extends AbstractC1400o0 {

    /* JADX INFO: renamed from: a */
    public final Executor f6256a;

    /* JADX INFO: renamed from: b */
    public final Handler f6257b;

    public C1348c(Executor executor, Handler handler) {
        if (executor == null) {
            C3582i.m15514a("Null cameraExecutor");
            throw null;
        }
        this.f6256a = executor;
        if (handler != null) {
            this.f6257b = handler;
        } else {
            C3582i.m15514a("Null schedulerHandler");
            throw null;
        }
    }

    @Override // p022b0.AbstractC1400o0
    /* JADX INFO: renamed from: b */
    public Executor mo7198b() {
        return this.f6256a;
    }

    @Override // p022b0.AbstractC1400o0
    /* JADX INFO: renamed from: c */
    public Handler mo7199c() {
        return this.f6257b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1400o0) {
            AbstractC1400o0 abstractC1400o0 = (AbstractC1400o0) obj;
            if (this.f6256a.equals(abstractC1400o0.mo7198b()) && this.f6257b.equals(abstractC1400o0.mo7199c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f6256a.hashCode() ^ 1000003) * 1000003) ^ this.f6257b.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f6256a + ", schedulerHandler=" + this.f6257b + "}";
    }
}
