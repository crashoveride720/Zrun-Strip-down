package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.camera.CameraManager;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedOutputSizeQuirk implements InterfaceC1356d2 {
    /* JADX INFO: renamed from: e */
    public static boolean m2906e() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m2907f() {
        return m2906e();
    }

    /* JADX INFO: renamed from: c */
    public Size[] m2908c(int i10) {
        return (i10 == 34 && m2906e()) ? m2909d() : new Size[0];
    }

    /* JADX INFO: renamed from: d */
    public final Size[] m2909d() {
        return new Size[]{new Size(1440, ScreenUtil.DEFAULT_WIDTH), new Size(960, CameraManager.DEFAULTHEIGHT)};
    }
}
