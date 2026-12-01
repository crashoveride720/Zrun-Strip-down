package p615s;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;
import p490n6.C16412h0;
import p668v.C19157m;

/* JADX INFO: renamed from: s.b0 */
/* JADX INFO: loaded from: classes.dex */
public class C18268b0 {

    /* JADX INFO: renamed from: b */
    public final a f93422b;

    /* JADX INFO: renamed from: c */
    public final String f93423c;

    /* JADX INFO: renamed from: a */
    public final Map<CameraCharacteristics.Key<?>, Object> f93421a = new HashMap();

    /* JADX INFO: renamed from: d */
    public C18304t0 f93424d = null;

    /* JADX INFO: renamed from: s.b0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        <T> T mo88815a(CameraCharacteristics.Key<T> key);
    }

    public C18268b0(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f93422b = new C18311y(cameraCharacteristics);
        } else {
            this.f93422b = new C18312z(cameraCharacteristics);
        }
        this.f93423c = str;
    }

    /* JADX INFO: renamed from: e */
    public static C18268b0 m88810e(CameraCharacteristics cameraCharacteristics, String str) {
        return new C18268b0(cameraCharacteristics, str);
    }

    /* JADX INFO: renamed from: a */
    public <T> T m88811a(CameraCharacteristics.Key<T> key) {
        if (m88813c(key)) {
            return (T) this.f93422b.mo88815a(key);
        }
        synchronized (this) {
            try {
                T t10 = (T) this.f93421a.get(key);
                if (t10 != null) {
                    return t10;
                }
                T t11 = (T) this.f93422b.mo88815a(key);
                if (t11 != null) {
                    this.f93421a.put((CameraCharacteristics.Key<?>) key, t11);
                }
                return t11;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public C18304t0 m88812b() {
        if (this.f93424d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) m88811a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    C16412h0.m82600a("StreamConfigurationMap is null!");
                    return null;
                }
                this.f93424d = C18304t0.m88881e(streamConfigurationMap, new C19157m(this.f93423c));
            } catch (AssertionError | NullPointerException e10) {
                C16412h0.m82600a(e10.getMessage());
                return null;
            }
        }
        return this.f93424d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m88813c(CameraCharacteristics.Key<?> key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    /* JADX INFO: renamed from: d */
    public boolean m88814d() {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 34 && (iArr = (int[]) this.f93422b.mo88815a(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES)) != null) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
