package com.baidu.p055ar.arplay.core.engine3d;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.arplay.core.engine.engine3d.AbstractARPEngine3D;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene;
import com.baidu.p055ar.arplay.representation.Matrix;
import com.baidu.p055ar.arplay.representation.Matrixf4x4;
import com.baidu.p055ar.arplay.representation.Quaternion;
import com.baidu.p055ar.arplay.representation.Vector3f;
import com.baidu.p055ar.arplay.representation.Vector4f;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARPEngine3D extends AbstractARPEngine3D {
    private static final String LOWEST_VERSION_KEY = "compatible_version";
    private static final String TAG = "ARPEngine3D";

    private IARPScene getCurrentSceneInner() {
        long jNativeGetCurrentScene = nativeGetCurrentScene();
        if (jNativeGetCurrentScene == -1) {
            return null;
        }
        ARPScene aRPScene = new ARPScene();
        aRPScene.setInternal(jNativeGetCurrentScene);
        return aRPScene;
    }

    private native long nativeGetCurrentScene();

    private native void nativeSetBlendShape(String[] strArr, double[] dArr);

    private static native void nativeSetMovePlane(float f10, float f11, float f12, float f13);

    private native void nativeSetSkeletonData(String[] strArr, double[][] dArr);

    public static void setMovePlane(Vector3f vector3f, float f10) {
        nativeSetMovePlane(vector3f.getX(), vector3f.getY(), vector3f.getZ(), f10);
    }

    @Override // com.baidu.p055ar.InterfaceC2937an
    public void destroy() {
        ARPCamera.destory();
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPEngine3D
    public IARPScene getCurrentScene() {
        return getCurrentSceneInner();
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPEngine3D
    public void initWorldAxis() {
        Vector3f vector3f;
        IARPScene currentSceneInner = getCurrentSceneInner();
        if (currentSceneInner != null) {
            IARPNode rootNode = currentSceneInner.getRootNode();
            if (this.mIsActiveByARPlayVersionCase) {
                vector3f = new Vector3f(LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN);
                if (rootNode == null) {
                    return;
                }
            } else {
                setMovePlane(new Vector3f(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f), LlmConfig.TEMPERATURE_MIN);
                vector3f = new Vector3f(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
                if (rootNode == null) {
                    return;
                }
            }
            rootNode.setRotateWorldAxis(vector3f);
        }
    }

    public void pause() {
    }

    public void resume() {
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPEngine3D
    public void sceneRotateToCamera() {
        IARPScene currentScene = getCurrentScene();
        if (currentScene == null) {
            return;
        }
        IARPCamera activeCamera = currentScene.getActiveCamera();
        Matrixf4x4 matrixf4x4 = new Matrixf4x4();
        matrixf4x4.setMatrixValues(activeCamera.getViewMatrix());
        Matrixf4x4 matrixf4x5 = new Matrixf4x4();
        Matrix.invertM(matrixf4x5.getMatrix(), 0, matrixf4x4.getMatrix(), 0);
        IARPNode rootNode = currentScene.getRootNode();
        if (rootNode == null) {
            Log.e("sceneRotateToCamera", "current scene root node is null!");
            return;
        }
        Vector3f vector3f = new Vector3f(LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN);
        if (this.mIsActiveByARPlayVersionCase) {
            vector3f.setXYZ(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        }
        Vector4f rotation = rootNode.getRotation();
        Quaternion quaternion = new Quaternion();
        quaternion.setAxisAngleRad(new Vector3f(rotation.m13008x(), rotation.m13010y(), rotation.m13012z()), rotation.getW());
        Matrixf4x4 matrixf4x6 = new Matrixf4x4();
        matrixf4x6.setMatrixValues(quaternion.getMatrix4x4().getMatrix());
        Vector3f vector3f2 = new Vector3f();
        Matrix.multiplyMV3(vector3f2.toArray(), matrixf4x6.getMatrix(), vector3f.toArray(), 1.0f);
        Vector3f vector3f3 = new Vector3f();
        Vector3f vector3f4 = new Vector3f(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f);
        matrixf4x5.setW0(LlmConfig.TEMPERATURE_MIN);
        matrixf4x5.setW1(LlmConfig.TEMPERATURE_MIN);
        matrixf4x5.setW2(LlmConfig.TEMPERATURE_MIN);
        matrixf4x5.setW3(1.0f);
        Matrix.multiplyMV3(vector3f3.toArray(), matrixf4x5.getMatrix(), vector3f4.toArray(), 1.0f);
        Vector3f vector3f5 = new Vector3f();
        if (this.mIsActiveByARPlayVersionCase) {
            vector3f3.setY(LlmConfig.TEMPERATURE_MIN);
            vector3f5.setXYZ(LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN);
        } else {
            vector3f3.setZ(LlmConfig.TEMPERATURE_MIN);
            vector3f5.setXYZ(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        }
        vector3f3.normalize();
        vector3f3.multiplyByScalar(-1.0f);
        Quaternion quaternionRotationBetweenVector = ARPNumber.rotationBetweenVector(vector3f2, vector3f3);
        quaternionRotationBetweenVector.multiplyByQuat(quaternion);
        Vector4f vector4f = new Vector4f();
        quaternionRotationBetweenVector.toAxisAngle(vector4f);
        vector4f.setW((float) Math.toRadians(vector4f.m13006w()));
        rootNode.setRotation(vector4f);
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPEngine3D
    public void sceneWorldPositionToOrigin() {
        IARPScene currentScene = getCurrentScene();
        if (currentScene == null) {
            return;
        }
        IARPNode rootNode = currentScene.getRootNode();
        Vector3f vector3f = new Vector3f(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        if (rootNode != null) {
            rootNode.setWorldPosition(vector3f);
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPEngine3D
    public void setBlendShape(HashMap<String, Double> map) {
        int size = map.size();
        String[] strArr = new String[size];
        double[] dArr = new double[size];
        int i10 = 0;
        for (Map.Entry<String, Double> entry : map.entrySet()) {
            strArr[i10] = entry.getKey();
            dArr[i10] = entry.getValue().doubleValue();
            i10++;
        }
        nativeSetBlendShape(strArr, dArr);
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPEngine3D
    public void setSkeletionData(HashMap<String, List<Double>> map) {
        int size = map.size();
        String[] strArr = new String[size];
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 9);
        int i10 = 0;
        for (Map.Entry<String, List<Double>> entry : map.entrySet()) {
            strArr[i10] = entry.getKey();
            List<Double> value = entry.getValue();
            for (int i11 = 0; i11 < value.size(); i11++) {
                dArr[i10][i11] = value.get(i11).doubleValue();
            }
            i10++;
        }
        nativeSetSkeletonData(strArr, dArr);
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPEngine3D
    public void updateNodeUniform(String str, HashMap<String, Object> map) {
        IARPScene currentScene = getCurrentScene();
        if (currentScene == null || TextUtils.isEmpty(str) || map == null) {
            return;
        }
        IARPNode nodeByName = currentScene.getNodeByName(str);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            nodeByName.updateUniform(entry.getKey(), entry.getValue());
        }
    }
}
