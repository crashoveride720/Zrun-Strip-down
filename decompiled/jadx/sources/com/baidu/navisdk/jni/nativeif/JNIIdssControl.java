package com.baidu.navisdk.jni.nativeif;

import android.os.Bundle;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;

/* JADX INFO: loaded from: classes2.dex */
public class JNIIdssControl {

    public static class InstanceHolder {
        private static final JNIIdssControl INSTANCE = new JNIIdssControl();

        private InstanceHolder() {
        }
    }

    private JNIIdssInterface getIdssInterface() {
        return DefaultJniNavControl.sInstance.getIdssInterface();
    }

    public static JNIIdssControl getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public void registerCallback(int i10, JNIIdssInterface.IdssResponseCallback idssResponseCallback) {
        JNIIdssInterface idssInterface = getIdssInterface();
        if (idssInterface == null) {
            return;
        }
        idssInterface.registerCallback(i10, idssResponseCallback);
    }

    public boolean request(int i10, int i11, Bundle bundle) {
        JNIIdssInterface idssInterface = getIdssInterface();
        if (idssInterface == null) {
            return false;
        }
        return idssInterface.request(i10, i11, bundle);
    }

    public void unRegisterCallback(int i10) {
        JNIIdssInterface idssInterface = getIdssInterface();
        if (idssInterface == null) {
            return;
        }
        idssInterface.unRegisterCallback(i10);
    }

    private JNIIdssControl() {
    }
}
