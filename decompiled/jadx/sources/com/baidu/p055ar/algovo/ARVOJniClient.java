package com.baidu.p055ar.algovo;

import com.baidu.p055ar.algo.ARAlgoJniClient;
import com.baidu.p055ar.algo.FrameType;
import com.baidu.p055ar.slam.TrackModel;
import com.baidu.p055ar.slam.TrackParams;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ARVOJniClient {
    private static List<String> sModelIds;
    private static int sTrackerId;

    public static int calModelPosition(float[] fArr, float f10, float[] fArr2, float[] fArr3) {
        return ARAlgoJniClient.calModelPosition(fArr, f10, fArr2, fArr3);
    }

    public static synchronized ArrayList<TrackModel> fetchModelPose() {
        ArrayList<TrackModel> arrayList;
        arrayList = new ArrayList<>();
        List<String> list = sModelIds;
        if (list != null) {
            for (String str : list) {
                float[] fArr = new float[16];
                if (ARAlgoJniClient.getAlgoInstance().getModelPose(sTrackerId, str, fArr) == 0) {
                    TrackModel trackModel = new TrackModel();
                    trackModel.setId(str);
                    trackModel.setPose(fArr);
                    arrayList.add(trackModel);
                }
            }
        }
        return arrayList;
    }

    public static synchronized int insertModel(String str, int i10, int i11, float[] fArr, float f10) {
        int iInsertModel;
        try {
            iInsertModel = ARAlgoJniClient.getAlgoInstance().insertModel(sTrackerId, i10, i11, str, f10, fArr);
            if (iInsertModel == 0) {
                if (sModelIds == null) {
                    sModelIds = new ArrayList();
                }
                sModelIds.add(str);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return iInsertModel;
    }

    public static synchronized int removeAllModel() {
        int iRemoveAllModels;
        List<String> list;
        iRemoveAllModels = ARAlgoJniClient.getAlgoInstance().removeAllModels(sTrackerId);
        if (iRemoveAllModels == 0 && (list = sModelIds) != null) {
            list.clear();
        }
        return iRemoveAllModels;
    }

    public static synchronized int removeModel(String str) {
        int iRemoveModel;
        List<String> list;
        iRemoveModel = ARAlgoJniClient.getAlgoInstance().removeModel(sTrackerId, str);
        if (iRemoveModel == 0 && (list = sModelIds) != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (sModelIds.get(i10).equals(str)) {
                    sModelIds.remove(i10);
                    break;
                }
            }
        }
        return iRemoveModel;
    }

    public static synchronized void reset() {
        if (sTrackerId >= 0) {
            ARAlgoJniClient.getAlgoInstance().removeAllModels(sTrackerId);
        }
    }

    public static synchronized boolean start(int i10, int i11, float[] fArr, float[] fArr2) {
        if (ARAlgoJniClient.getAlgoInstance().createTrackingSystem(i10, i11, fArr, fArr2) != 0) {
            return false;
        }
        int iAddTrackerVO = ARAlgoJniClient.getAlgoInstance().addTrackerVO("");
        sTrackerId = iAddTrackerVO;
        return iAddTrackerVO >= 0;
    }

    public static synchronized void stop() {
        ARAlgoJniClient.getAlgoInstance().release();
        sModelIds = null;
    }

    public static synchronized TrackParams track(ByteBuffer byteBuffer, float[] fArr) {
        TrackParams trackParams;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iTrackFrame = ARAlgoJniClient.getAlgoInstance().trackFrame(byteBuffer, jCurrentTimeMillis * 1.0f, fArr, FrameType.TYPE_YUV);
        trackParams = new TrackParams();
        trackParams.processTime = System.currentTimeMillis() - jCurrentTimeMillis;
        trackParams.trackQuality = iTrackFrame;
        return trackParams;
    }
}
