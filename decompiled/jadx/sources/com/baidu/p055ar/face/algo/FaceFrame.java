package com.baidu.p055ar.face.algo;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FaceFrame {
    static final int FACE_ANIMATION_POINTS_COUNT = 95;
    static final int FACE_LANDMARKS_COUNT = 190;
    static final int FACE_MAX_COUNT = 4;
    float[] animatePointsArray;
    List<FAUPoint2D[]> animatePointsList;
    List<float[]> animationValuesList;
    List<FAUFaceBox> faceBoxes;
    float[] faceBoxesArray;
    int[] faceIDList;
    List<float[]> headPoses;
    int mProcessResult;
    float[] trackedPointsArray;
    List<FAUPoint2D[]> trackedPointsList;
    List<String[]> triggersList;

    public List<FAUPoint2D[]> getAnimatePointsList() {
        if (this.animatePointsArray != null) {
            this.animatePointsList = new ArrayList();
            int length = this.animatePointsArray.length / FACE_LANDMARKS_COUNT;
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * FACE_LANDMARKS_COUNT;
                FAUPoint2D[] fAUPoint2DArr = new FAUPoint2D[FACE_ANIMATION_POINTS_COUNT];
                for (int i12 = 0; i12 < FACE_ANIMATION_POINTS_COUNT; i12++) {
                    FAUPoint2D fAUPoint2D = new FAUPoint2D();
                    FAUPoint2D fAUPoint2D2 = fAUPoint2DArr[i12];
                    float[] fArr = this.animatePointsArray;
                    int i13 = (i12 * 2) + i11;
                    fAUPoint2D2.f14848x = fArr[i13];
                    fAUPoint2D2.f14849y = fArr[i13 + 1];
                    fAUPoint2DArr[i12] = fAUPoint2D;
                }
                this.animatePointsList.add(fAUPoint2DArr);
            }
            this.animatePointsArray = null;
        }
        return this.animatePointsList;
    }

    public List<float[]> getAnimationValuesList() {
        return this.animationValuesList;
    }

    public List<FAUFaceBox> getFaceBoxes() {
        if (this.faceBoxesArray != null) {
            this.faceBoxes = new ArrayList();
            int length = this.faceBoxesArray.length / 5;
            for (int i10 = 0; i10 < length; i10++) {
                float[] fArr = this.faceBoxesArray;
                int i11 = i10 * 5;
                this.faceBoxes.add(new FAUFaceBox(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3], fArr[i11 + 4]));
            }
            this.faceBoxesArray = null;
        }
        return this.faceBoxes;
    }

    public int[] getFaceIDList() {
        return this.faceIDList;
    }

    public List<float[]> getHeadPoses() {
        return this.headPoses;
    }

    public int getProcessResult() {
        return this.mProcessResult;
    }

    public float[] getTrackedPointsArray() {
        return this.trackedPointsArray;
    }

    public List<FAUPoint2D[]> getTrackedPointsList() {
        if (this.trackedPointsArray != null) {
            this.trackedPointsList = new ArrayList();
            int length = this.trackedPointsArray.length / 380;
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 380;
                FAUPoint2D[] fAUPoint2DArr = new FAUPoint2D[FACE_LANDMARKS_COUNT];
                for (int i12 = 0; i12 < FACE_LANDMARKS_COUNT; i12++) {
                    FAUPoint2D fAUPoint2D = new FAUPoint2D();
                    float[] fArr = this.trackedPointsArray;
                    int i13 = (i12 * 2) + i11;
                    fAUPoint2D.f14848x = fArr[i13];
                    fAUPoint2D.f14849y = fArr[i13 + 1];
                    fAUPoint2DArr[i12] = fAUPoint2D;
                }
                this.trackedPointsList.add(fAUPoint2DArr);
            }
            this.trackedPointsArray = null;
        }
        return this.trackedPointsList;
    }

    public List<String[]> getTriggersList() {
        return this.triggersList;
    }
}
