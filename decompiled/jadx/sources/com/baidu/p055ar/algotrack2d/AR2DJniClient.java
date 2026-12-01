package com.baidu.p055ar.algotrack2d;

import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3515x;
import com.baidu.p055ar.algo.ARAlgoJniClient;
import com.baidu.p055ar.algo.FrameType;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class AR2DJniClient {
    private static int sTrackerId;

    public static boolean arGetMarkerSize(int[] iArr) {
        return ARAlgoJniClient.getAlgoInstance().get2DMarkerSize(sTrackerId, iArr) == 0;
    }

    public static int arInit(int i10, int i11, float[] fArr, String str) {
        C3515x c3515xM15236d = C3515x.m15236d(i10, i11);
        if (ARAlgoJniClient.getAlgoInstance().createTrackingSystem(i10, i11, c3515xM15236d.m15237aw(), c3515xM15236d.m15238ax()) != 0) {
            return 0;
        }
        if (new File(str, "targets.mlist").exists()) {
            sTrackerId = ARAlgoJniClient.getAlgoInstance().addTracker2D(str);
        } else {
            sTrackerId = -1;
        }
        return sTrackerId < 0 ? -1 : 1;
    }

    public static int arRelease() {
        int iRelease = ARAlgoJniClient.getAlgoInstance().release();
        sTrackerId = -1;
        return iRelease;
    }

    public static int arTracking(ByteBuffer byteBuffer, float[] fArr) {
        int iTrackFrame = ARAlgoJniClient.getAlgoInstance().trackFrame(byteBuffer, System.currentTimeMillis() / 1000.0f, new float[16], FrameType.TYPE_YUV);
        int trackerPose = ARAlgoJniClient.getAlgoInstance().getTrackerPose(sTrackerId, fArr);
        C3264kf.m14459c("Track2D", sTrackerId + " arTracking " + iTrackFrame + " " + trackerPose);
        return trackerPose == 0 ? 1 : 0;
    }

    public static String getVersion() {
        return ARAlgoJniClient.getVersion();
    }
}
