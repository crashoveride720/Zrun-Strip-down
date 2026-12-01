package com.baidu.p055ar.arplay.core.engine3d;

import android.util.Log;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ARPScene implements IARPScene {
    private HashMap<String, ARPNode> mNodeCache;
    private long mScenePtr = -1;

    public ARPScene() {
        init();
    }

    private IARPNode arpNodeFromInternalNode(long j10) {
        String strNativeGetNodeName = nativeGetNodeName(j10);
        ARPNode aRPNode = this.mNodeCache.get(strNativeGetNodeName);
        if (aRPNode != null) {
            return aRPNode;
        }
        ARPNode aRPNode2 = new ARPNode();
        aRPNode2.bindInternal(j10);
        this.mNodeCache.put(strNativeGetNodeName, aRPNode2);
        return aRPNode2;
    }

    private void init() {
        this.mNodeCache = new HashMap<>();
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene
    public IARPCamera getActiveCamera() {
        long jNativeGetActiveCamera = nativeGetActiveCamera(this.mScenePtr);
        ARPCamera defaultCamera = ARPCamera.getDefaultCamera();
        defaultCamera.bindInternal(jNativeGetActiveCamera);
        return defaultCamera;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene
    public String getName(long j10) {
        return nativeGetName(j10);
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene
    public IARPNode getNodeByName(String str) {
        long j10 = this.mScenePtr;
        if (j10 != -1) {
            return arpNodeFromInternalNode(nativeGetNodeByName(j10, str));
        }
        Log.e(ARPScene.class.getSimpleName(), "node addr is error");
        return null;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene
    public IARPNode getRootNode() {
        long j10 = this.mScenePtr;
        if (j10 != -1) {
            return arpNodeFromInternalNode(nativeGetRootNode(j10));
        }
        Log.e(ARPScene.class.getSimpleName(), "node addr is error");
        return null;
    }

    public native long nativeGetActiveCamera(long j10);

    public native String nativeGetName(long j10);

    public native long nativeGetNodeByName(long j10, String str);

    public native String nativeGetNodeName(long j10);

    public native long nativeGetRootNode(long j10);

    public native void nativeRelocate(long j10);

    public native float[] nativeSceneProject(long j10, float[] fArr);

    public native void nativeSetOffScreenGuideWork(long j10, boolean z10);

    public native void nativeSetVisible(long j10, boolean z10);

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene
    public void relocate() {
        long j10 = this.mScenePtr;
        if (j10 == -1) {
            Log.e(ARPScene.class.getSimpleName(), "node addr is error");
        } else {
            nativeRelocate(j10);
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene
    public float[] sceneProject(float[] fArr) {
        long j10 = this.mScenePtr;
        if (j10 != -1) {
            return nativeSceneProject(j10, fArr);
        }
        Log.e(ARPScene.class.getSimpleName(), "node addr is error");
        return null;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene
    public void setInternal(long j10) {
        this.mScenePtr = j10;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene
    public void setOffScreenGuideWork(boolean z10) {
        long j10 = this.mScenePtr;
        if (j10 == -1) {
            Log.e(ARPScene.class.getSimpleName(), "node addr is error");
        } else {
            nativeSetOffScreenGuideWork(j10, z10);
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene
    public boolean setVisible(boolean z10) {
        long j10 = this.mScenePtr;
        if (j10 == -1) {
            Log.e(ARPScene.class.getSimpleName(), "node addr is error");
            return false;
        }
        nativeSetVisible(j10, z10);
        return true;
    }
}
