package com.baidu.p055ar.arrender;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
import com.baidu.p055ar.C2987bh;
import com.baidu.p055ar.C2988bi;
import com.baidu.p055ar.C2990bk;
import com.baidu.p055ar.C2991bl;
import com.baidu.p055ar.EnumC3124fd;
import com.baidu.p055ar.InterfaceC3175h;
import com.baidu.p055ar.arplay.core.engine.ARPDataInteraction;
import com.baidu.p055ar.arplay.core.renderer.OnNeedCacheFrameListener;
import com.baidu.p055ar.arplay.core.renderer.TakePictureCallback;
import com.baidu.p055ar.arplay.representation.Matrixf4x4;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IARRenderer extends IRenderer {
    void addAlgoCache(int i10, boolean z10);

    void calibrationTouchAngle();

    void clearAlgoCache();

    void clearCaseLutFilter();

    void convertAlgo2ScreenPoint(PointF pointF, boolean z10);

    void enableSyncFaceLandmark(boolean z10);

    void enableSyncRender(boolean z10);

    String getCurrentCasePath();

    Matrixf4x4 getInitialTransform();

    InterfaceC3175h getLuaApplicationState();

    void getSnapShot(TakePictureCallback takePictureCallback);

    void initWorldAxis();

    boolean isDriverdByARPVersion();

    float[] location2ScreenPoint(float[] fArr);

    void pauseScene();

    void removeAlgoCache(int i10);

    void render(long j10);

    void resumeScene();

    void sceneRelocate();

    void sceneRotateToCamera();

    void sceneWorldPositionToOrigin();

    boolean set3DModelVisible(boolean z10);

    void setAlgoHandleData(long j10, String str);

    void setAvatarGestureConfig();

    void setBlendShape(HashMap<String, Double> map);

    void setCacheFrameListener(OnNeedCacheFrameListener onNeedCacheFrameListener);

    void setEnabledAbilities(List<String> list);

    void setEnvironmentDataPipKV(String str, Object obj);

    void setFieldOfView(float f10);

    void setGLWebViewUseable(Context context, ViewGroup viewGroup);

    void setImuType(EnumC3124fd enumC3124fd);

    void setInteractionCallback(ARPDataInteraction.InterfaceC2947b interfaceC2947b);

    void setNativeWebViewUseable(Context context, ViewGroup viewGroup);

    void setOffScreenGuideWork(boolean z10);

    void setRenderBlendInput(boolean z10);

    void setRootNodeEulerAngle(float f10, float f11, float f12);

    void setRootNodeRotation(float f10, float f11, float f12);

    void setSkeletonData(HashMap<String, List<Double>> map);

    void setSyncFrameTimestamp(long j10);

    void setTouchEnable(boolean z10);

    void updateDeviceOrientation();

    String updateFilterCase(String str);

    void updateFilterData(C2987bh c2987bh);

    void updateFilterNodeData(C2988bi c2988bi);

    void updateRenderCameraData(C2990bk c2990bk);

    void updateRenderNodeData(C2991bl c2991bl, boolean z10);

    void updateTransforms(Matrixf4x4 matrixf4x4);
}
