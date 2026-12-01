package com.baidu.p055ar.arplay.core.engine.engine3d;

/* JADX INFO: loaded from: classes.dex */
public interface IARPScene {
    IARPCamera getActiveCamera();

    String getName(long j10);

    IARPNode getNodeByName(String str);

    IARPNode getRootNode();

    void relocate();

    float[] sceneProject(float[] fArr);

    void setInternal(long j10);

    void setOffScreenGuideWork(boolean z10);

    boolean setVisible(boolean z10);
}
