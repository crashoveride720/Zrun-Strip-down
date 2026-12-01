package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.os.Build;
import com.baidu.p055ar.camera.CameraManager;
import java.util.List;
import p273d3.C12989u;
import p273d3.C12990v;
import p273d3.C12992x;

/* JADX INFO: loaded from: classes4.dex */
public final class mw5 {
    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX INFO: renamed from: a */
    public static int m53168a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
            return 0;
        }
        int iM53170c = m53170c(supportedPerformancePoints, C12989u.m70114a(i10, i11, (int) d10));
        boolean z10 = true;
        if (iM53170c == 1 && ow5.f54096a == null) {
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 37) {
                z10 = false;
            } else {
                int iM53169b = m53169b(true);
                if (i12 < 35 ? !(m53169b(false) != 2 || iM53169b == 1) : iM53169b != 1) {
                    z10 = false;
                }
            }
            ow5.f54096a = Boolean.valueOf(z10);
            if (ow5.f54096a.booleanValue()) {
                return 0;
            }
        }
        return iM53170c;
    }

    /* JADX INFO: renamed from: b */
    public static int m53169b(boolean z10) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List supportedPerformancePoints;
        try {
            gt5 gt5Var = new gt5();
            gt5Var.m50022u0("video/avc");
            lv5 lv5VarM50013q = gt5Var.m50013q();
            if (lv5VarM50013q.f52281p != null) {
                List listM48953c = ex5.m48953c(ww5.f59400a, lv5VarM50013q, z10, false);
                for (int i10 = 0; i10 < listM48953c.size(); i10++) {
                    if (((lw5) listM48953c.get(i10)).f52312d != null && (videoCapabilities = ((lw5) listM48953c.get(i10)).f52312d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        C12990v.m70115a();
                        return m53170c(supportedPerformancePoints, C12989u.m70114a(1280, CameraManager.DEFAULTHEIGHT, 60));
                    }
                }
            }
        } catch (yw5 unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m53170c(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (C12992x.m70117a(list.get(i10)).covers(performancePoint)) {
                return 2;
            }
        }
        return 1;
    }
}
