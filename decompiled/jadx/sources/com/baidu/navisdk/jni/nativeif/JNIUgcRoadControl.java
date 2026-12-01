package com.baidu.navisdk.jni.nativeif;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class JNIUgcRoadControl {
    public static JNIUgcRoadControl sInstance = new JNIUgcRoadControl();

    private JNIUgcRoadControl() {
    }

    public native boolean add(int i10);

    public native boolean addLinkItemInGuide(int i10);

    public native boolean addLinkItemInGuideEnd(int i10, int i11);

    public native boolean batchRemove(ArrayList<String> arrayList, int i10);

    public native boolean getAllItems(ArrayList<Bundle> arrayList, int i10);

    public native String getCurSelectLinkName();

    public native int getCurSelectYawPointIdx();

    public native boolean getCurYawPoint(ArrayList<Bundle> arrayList, int i10);

    public native boolean login(String str);

    public native boolean modify(String str, int i10);

    public native boolean remove(String str);

    public native boolean selectLink(int i10, int i11);

    public native boolean setCurSelectYawPointIdx(int i10);

    public native boolean submitAddUGCInGuideEnd();

    public native boolean syncData();
}
