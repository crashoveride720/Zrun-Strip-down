package com.baidu.mapsdkplatform.comapi.p083a.p084a;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.a.a.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4070c implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        try {
            return ((File) obj2).getName().split(JNISearchConst.LAYER_ID_DIVIDER)[2].compareTo(((File) obj).getName().split(JNISearchConst.LAYER_ID_DIVIDER)[2]);
        } catch (Exception unused) {
            return 0;
        }
    }
}
