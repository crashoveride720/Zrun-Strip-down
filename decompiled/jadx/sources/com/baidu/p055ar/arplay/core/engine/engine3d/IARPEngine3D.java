package com.baidu.p055ar.arplay.core.engine.engine3d;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IARPEngine3D {
    IARPScene getCurrentScene();

    void initWorldAxis();

    void sceneRotateToCamera();

    void sceneWorldPositionToOrigin();

    void setBlendShape(HashMap<String, Double> map);

    void setSkeletionData(HashMap<String, List<Double>> map);

    void updateNodeUniform(String str, HashMap<String, Object> map);
}
