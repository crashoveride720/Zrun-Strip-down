package com.baidu.p055ar.arplay.core.engine3d;

import android.util.Log;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode;
import com.baidu.p055ar.arplay.representation.Matrixf4x4;
import com.baidu.p055ar.arplay.representation.Vector3f;
import com.baidu.p055ar.arplay.representation.Vector4f;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class ARPNode implements IARPNode {
    protected Lock lock;
    protected volatile long mNativeNodeAddr = -1;
    private HashMap<String, ARPNode> mNodeCache;

    public ARPNode() {
        init();
    }

    private void init() {
        this.lock = new ReentrantLock();
        nativeInit();
        this.mNodeCache = new HashMap<>();
    }

    private native void nativeInit();

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public void bindInternal(long j10) {
        this.mNativeNodeAddr = j10;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public ARPNode getChildARPNode(String str) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
            return null;
        }
        HashMap<String, ARPNode> map = this.mNodeCache;
        ARPNode aRPNode = map != null ? map.get(str) : null;
        if (aRPNode == null) {
            long jNativeGetChildNodeByName = nativeGetChildNodeByName(this.mNativeNodeAddr, str);
            if (jNativeGetChildNodeByName != -1) {
                ARPNode aRPNode2 = new ARPNode();
                aRPNode2.bindInternal(jNativeGetChildNodeByName);
                HashMap<String, ARPNode> map2 = this.mNodeCache;
                if (map2 != null) {
                    map2.put(str, aRPNode2);
                }
                return aRPNode2;
            }
        }
        return aRPNode;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public Vector3f getEulerAnges() {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
            return null;
        }
        this.lock.lock();
        float[] fArrNativeGetEulerAngles = nativeGetEulerAngles(this.mNativeNodeAddr);
        this.lock.unlock();
        if (fArrNativeGetEulerAngles == null || fArrNativeGetEulerAngles.length < 3) {
            return new Vector3f();
        }
        Vector3f vector3f = new Vector3f();
        vector3f.setXYZ(fArrNativeGetEulerAngles[0], fArrNativeGetEulerAngles[1], fArrNativeGetEulerAngles[2]);
        return vector3f;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public Matrixf4x4 getInitialTransform() {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
            return null;
        }
        this.lock.lock();
        float[] fArrNativeInitialTransform = nativeInitialTransform(this.mNativeNodeAddr);
        this.lock.unlock();
        if (fArrNativeInitialTransform == null || fArrNativeInitialTransform.length < 16) {
            return new Matrixf4x4();
        }
        Matrixf4x4 matrixf4x4 = new Matrixf4x4();
        matrixf4x4.setMatrix(fArrNativeInitialTransform);
        return matrixf4x4;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public String getName() {
        return nativeGetName(this.mNativeNodeAddr);
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public ARPNode getParentARPNode() {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
            return null;
        }
        long jNativeGetParentNodePtr = nativeGetParentNodePtr(this.mNativeNodeAddr);
        String strNativeGetName = nativeGetName(jNativeGetParentNodePtr);
        HashMap<String, ARPNode> map = this.mNodeCache;
        ARPNode aRPNode = map != null ? map.get(strNativeGetName) : null;
        if (aRPNode == null && jNativeGetParentNodePtr != -1) {
            aRPNode = new ARPNode();
            aRPNode.bindInternal(jNativeGetParentNodePtr);
            HashMap<String, ARPNode> map2 = this.mNodeCache;
            if (map2 != null) {
                map2.put(strNativeGetName, aRPNode);
            }
        }
        return aRPNode;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public Vector3f getPosition() {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
            return null;
        }
        this.lock.lock();
        float[] fArrNativeGetPosition = nativeGetPosition(this.mNativeNodeAddr);
        this.lock.unlock();
        if (fArrNativeGetPosition == null || fArrNativeGetPosition.length < 3) {
            return new Vector3f();
        }
        Vector3f vector3f = new Vector3f();
        vector3f.setXYZ(fArrNativeGetPosition[0], fArrNativeGetPosition[1], fArrNativeGetPosition[2]);
        return vector3f;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public Vector3f getRotateWorldAxis() {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
            return null;
        }
        this.lock.lock();
        float[] fArrNativeGetRotateWorldAxis = nativeGetRotateWorldAxis(this.mNativeNodeAddr);
        this.lock.unlock();
        if (fArrNativeGetRotateWorldAxis == null || fArrNativeGetRotateWorldAxis.length < 3) {
            return new Vector3f();
        }
        Vector3f vector3f = new Vector3f();
        vector3f.setXYZ(fArrNativeGetRotateWorldAxis[0], fArrNativeGetRotateWorldAxis[1], fArrNativeGetRotateWorldAxis[2]);
        return vector3f;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public Vector4f getRotation() {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
            return null;
        }
        this.lock.lock();
        float[] fArrNativeGetRotation = nativeGetRotation(this.mNativeNodeAddr);
        this.lock.unlock();
        if (fArrNativeGetRotation == null || fArrNativeGetRotation.length < 4) {
            return new Vector4f();
        }
        Vector4f vector4f = new Vector4f();
        vector4f.setXYZW(fArrNativeGetRotation[0], fArrNativeGetRotation[1], fArrNativeGetRotation[2], fArrNativeGetRotation[3]);
        return vector4f;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public Vector3f getScale() {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
            return null;
        }
        this.lock.lock();
        float[] fArrNativeGetScale = nativeGetScale(this.mNativeNodeAddr);
        this.lock.unlock();
        if (fArrNativeGetScale == null || fArrNativeGetScale.length < 3) {
            return new Vector3f();
        }
        Vector3f vector3f = new Vector3f();
        vector3f.setXYZ(fArrNativeGetScale[0], fArrNativeGetScale[1], fArrNativeGetScale[2]);
        return vector3f;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public Matrixf4x4 getTransform() {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
            return null;
        }
        this.lock.lock();
        float[] fArrNativeGetTransform = nativeGetTransform(this.mNativeNodeAddr);
        this.lock.unlock();
        Matrixf4x4 matrixf4x4 = new Matrixf4x4();
        if (fArrNativeGetTransform != null) {
            matrixf4x4.setMatrix(fArrNativeGetTransform);
        }
        return matrixf4x4;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public Vector3f getWorldPosition() {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
            return null;
        }
        this.lock.lock();
        float[] fArrNativeGetWorldPosition = nativeGetWorldPosition(this.mNativeNodeAddr);
        this.lock.unlock();
        if (fArrNativeGetWorldPosition == null || fArrNativeGetWorldPosition.length < 3) {
            return new Vector3f();
        }
        Vector3f vector3f = new Vector3f();
        vector3f.setXYZ(fArrNativeGetWorldPosition[0], fArrNativeGetWorldPosition[1], fArrNativeGetWorldPosition[2]);
        return vector3f;
    }

    public native long nativeGetChildNodeByName(long j10, String str);

    public native float[] nativeGetEulerAngles(long j10);

    public native String nativeGetName(long j10);

    public native long nativeGetParentNodePtr(long j10);

    public native float[] nativeGetPosition(long j10);

    public native float[] nativeGetRotateWorldAxis(long j10);

    public native float[] nativeGetRotation(long j10);

    public native float[] nativeGetScale(long j10);

    public native float[] nativeGetTransform(long j10);

    public native float[] nativeGetWorldPosition(long j10);

    public native float[] nativeGetWorldTransform(long j10);

    public native float[] nativeInitialTransform(long j10);

    public native void nativeSetEulerAngles(long j10, float[] fArr);

    public native void nativeSetName(long j10, String str);

    public native void nativeSetPosition(long j10, float[] fArr);

    public native void nativeSetRotateWorldAxis(long j10, float[] fArr);

    public native void nativeSetRotation(long j10, float[] fArr);

    public native void nativeSetTransform(long j10, float[] fArr);

    public native void nativeSetWorldPosition(long j10, float[] fArr);

    public native void nativeSetWorldTransForm(long j10, float[] fArr);

    public native void nativeUpdateUniform(long j10, String str, Object obj);

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public void setEulerAnges(Vector3f vector3f) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
        } else if (vector3f != null) {
            this.lock.lock();
            nativeSetEulerAngles(this.mNativeNodeAddr, vector3f.toArray());
            this.lock.unlock();
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public void setName(String str) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
        } else {
            nativeSetName(this.mNativeNodeAddr, str);
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public void setPosition(Vector3f vector3f) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
        } else if (vector3f != null) {
            this.lock.lock();
            nativeSetPosition(this.mNativeNodeAddr, vector3f.toArray());
            this.lock.unlock();
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public void setRotateWorldAxis(Vector3f vector3f) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
        } else if (vector3f != null) {
            this.lock.lock();
            nativeSetRotateWorldAxis(this.mNativeNodeAddr, vector3f.toArray());
            this.lock.unlock();
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public void setRotation(Vector4f vector4f) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
        } else if (vector4f != null) {
            this.lock.lock();
            nativeSetRotation(this.mNativeNodeAddr, vector4f.toArray());
            this.lock.unlock();
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public void setTransform(Matrixf4x4 matrixf4x4) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
        } else if (matrixf4x4 != null) {
            this.lock.lock();
            nativeSetTransform(this.mNativeNodeAddr, matrixf4x4.getMatrix());
            this.lock.unlock();
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public void setWorldPosition(Vector3f vector3f) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPNode.class.getSimpleName(), "node addr is error");
        } else if (vector3f != null) {
            this.lock.lock();
            nativeSetWorldPosition(this.mNativeNodeAddr, vector3f.toArray());
            this.lock.unlock();
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode
    public void updateUniform(String str, Object obj) {
        nativeUpdateUniform(this.mNativeNodeAddr, str, obj);
    }
}
