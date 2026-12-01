package p273d3;

import android.media.MediaCodecInfo;
import android.os.Build;
import androidx.media3.common.C1072a;
import com.baidu.p055ar.camera.CameraManager;
import java.util.List;

/* JADX INFO: renamed from: d3.z */
/* JADX INFO: loaded from: classes.dex */
public final class C12994z {

    /* JADX INFO: renamed from: a */
    public static Boolean f73467a;

    /* JADX INFO: renamed from: d3.z$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static int m70122a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            C12990v.m70115a();
            int iM70124c = m70124c(supportedPerformancePoints, C12989u.m70114a(i10, i11, (int) d10));
            if (iM70124c == 1 && C12994z.f73467a == null) {
                Boolean unused = C12994z.f73467a = Boolean.valueOf(m70125d());
                if (C12994z.f73467a.booleanValue()) {
                    return 0;
                }
            }
            return iM70124c;
        }

        /* JADX INFO: renamed from: b */
        public static int m70123b(boolean z10) {
            MediaCodecInfo.VideoCapabilities videoCapabilities;
            List supportedPerformancePoints;
            try {
                C1072a c1072aM5454P = new C1072a.b().m5489y0("video/avc").m5454P();
                if (c1072aM5454P.f4704o != null) {
                    List<C12988t> listM70057n = C12980o0.m70057n(InterfaceC12960e0.f73381a, c1072aM5454P, z10, false);
                    for (int i10 = 0; i10 < listM70057n.size(); i10++) {
                        if (listM70057n.get(i10).f73455d != null && (videoCapabilities = listM70057n.get(i10).f73455d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            C12990v.m70115a();
                            return m70124c(supportedPerformancePoints, C12989u.m70114a(1280, CameraManager.DEFAULTHEIGHT, 60));
                        }
                    }
                }
            } catch (C12980o0.c unused) {
            }
            return 0;
        }

        /* JADX INFO: renamed from: c */
        public static int m70124c(List<MediaCodecInfo.VideoCapabilities.PerformancePoint> list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (C12992x.m70117a(list.get(i10)).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }

        /* JADX INFO: renamed from: d */
        public static boolean m70125d() {
            if (Build.VERSION.SDK_INT >= 35) {
                return false;
            }
            int iM70123b = m70123b(false);
            int iM70123b2 = m70123b(true);
            if (iM70123b == 0) {
                return true;
            }
            if (iM70123b2 == 0) {
                return iM70123b != 2;
            }
            return (iM70123b == 2 && iM70123b2 == 2) ? false : true;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m70121c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        if (Build.VERSION.SDK_INT < 29) {
            return 0;
        }
        Boolean bool = f73467a;
        if (bool == null || !bool.booleanValue()) {
            return a.m70122a(videoCapabilities, i10, i11, d10);
        }
        return 0;
    }
}
