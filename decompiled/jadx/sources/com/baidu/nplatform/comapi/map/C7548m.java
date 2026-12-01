package com.baidu.nplatform.comapi.map;

import android.graphics.Bitmap;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.jni.nativeif.JNISDKMap;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.util.common.LogUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.m */
/* JADX INFO: loaded from: classes3.dex */
public class C7548m {

    /* JADX INFO: renamed from: a */
    private static final String f36337a = "m";

    /* JADX INFO: renamed from: a */
    public boolean m40170a(Bitmap bitmap, int i10) {
        if (m40168a() != null && bitmap != null && C5098a.m23421a()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int byteCount = (bitmap.getByteCount() * 8) / (width * height);
            byte[] bArrM40167a = m40167a(bitmap);
            if (bArrM40167a != null && bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && byteCount > 0) {
                return m40166a(width, height, bArrM40167a, bitmap.getByteCount(), byteCount, i10);
            }
            LogUtil.m37974e(f36337a, "setDIYImageToMap --> width=" + width + ", height= " + height + ", bits=" + byteCount + ", length=" + bitmap.getByteCount());
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m40173b() {
    }

    /* JADX INFO: renamed from: c */
    public void m40174c() {
    }

    /* JADX INFO: renamed from: a */
    public JNISDKMap m40168a() {
        return DefaultJniNavControl.sInstance.getSdkMapInterface();
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m40167a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused) {
        }
        return byteArray;
    }

    /* JADX INFO: renamed from: a */
    private boolean m40166a(int i10, int i11, byte[] bArr, int i12, int i13, int i14) {
        JNISDKMap jNISDKMapM40168a = m40168a();
        if (jNISDKMapM40168a == null || !C5098a.m23421a()) {
            return false;
        }
        boolean dIYImageToMap = jNISDKMapM40168a.setDIYImageToMap(i10, i11, bArr, i12, i13, i14);
        LogUtil.m37974e(f36337a, "setRouteSearchStatus: imgWidth = " + i10 + ", imgHeight = " + i11 + ", imageData = , imageLen = " + i12 + ", bits = " + i13 + ", imageType = " + i14 + ",result = " + dIYImageToMap);
        return dIYImageToMap;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40169a(int i10) {
        JNISDKMap jNISDKMapM40168a = m40168a();
        if (jNISDKMapM40168a == null || !C5098a.m23421a()) {
            return false;
        }
        boolean zClearDIYImage = jNISDKMapM40168a.clearDIYImage(i10);
        LogUtil.m37974e(f36337a, "setRouteSearchStatus: imageType = " + i10 + ",result = " + zClearDIYImage);
        return zClearDIYImage;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40172a(boolean z10, int i10) {
        JNISDKMap jNISDKMapM40168a = m40168a();
        if (jNISDKMapM40168a == null || !C5098a.m23421a()) {
            return false;
        }
        boolean dIYImageStatus = jNISDKMapM40168a.setDIYImageStatus(z10, i10);
        LogUtil.m37974e(f36337a, "setRouteSearchStatus: status = " + z10 + ", imageType = " + i10 + ",result = " + dIYImageStatus);
        return dIYImageStatus;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40171a(boolean z10) {
        JNISDKMap jNISDKMapM40168a = m40168a();
        if (jNISDKMapM40168a == null || !C5098a.m23421a()) {
            return false;
        }
        boolean preOrderMode = jNISDKMapM40168a.setPreOrderMode(z10);
        LogUtil.m37974e(f36337a, "setPreOrderMode: preOrderMode = " + z10);
        return preOrderMode;
    }
}
