package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.camera.CameraManager;
import com.baidu.platform.comapi.UIMsg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p022b0.InterfaceC1356d2;
import p742y.C20303h1;

/* JADX INFO: loaded from: classes.dex */
public class ExcludedSupportedSizesQuirk implements InterfaceC1356d2 {
    /* JADX INFO: renamed from: j */
    public static boolean m2889j() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "HWANE".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m2890k() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m2891l() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m2892m() {
        return "REDMI".equalsIgnoreCase(Build.BRAND) && "joyeuse".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m2893n() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "J7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m2894o() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m2895p() {
        return m2890k() || m2891l() || m2889j() || m2894o() || m2893n() || m2892m();
    }

    /* JADX INFO: renamed from: c */
    public List<Size> m2896c(String str, int i10) {
        if (m2890k()) {
            return m2898e(str, i10);
        }
        if (m2891l()) {
            return m2899f(str, i10);
        }
        if (m2889j()) {
            return m2897d(str, i10, null);
        }
        if (m2894o()) {
            return m2902i(str, i10, null);
        }
        if (m2893n()) {
            return m2901h(str, i10, null);
        }
        if (m2892m()) {
            return m2900g(str, i10);
        }
        C20303h1.m95795l("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: d */
    public final List<Size> m2897d(String str, int i10, Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && (i10 == 34 || i10 == 35 || cls != null)) {
            arrayList.add(new Size(CameraManager.DEFAULTHEIGHT, CameraManager.DEFAULTHEIGHT));
            arrayList.add(new Size(UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final List<Size> m2898e(String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i10 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final List<Size> m2899f(String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i10 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, 3000));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final List<Size> m2900g(String str, int i10) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i10 == 256) {
            arrayList.add(new Size(9280, 6944));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final List<Size> m2901h(String str, int i10, Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0")) {
            if (i10 == 34 || cls != null) {
                arrayList.add(new Size(4128, 3096));
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(ScreenUtil.DEFAULT_HEIGHT, ScreenUtil.DEFAULT_WIDTH));
                return arrayList;
            }
            if (i10 == 35) {
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(ScreenUtil.DEFAULT_HEIGHT, ScreenUtil.DEFAULT_WIDTH));
                return arrayList;
            }
        } else if (str.equals("1") && (i10 == 34 || i10 == 35 || cls != null)) {
            arrayList.add(new Size(2576, 1932));
            arrayList.add(new Size(2560, 1440));
            arrayList.add(new Size(ScreenUtil.DEFAULT_HEIGHT, ScreenUtil.DEFAULT_HEIGHT));
            arrayList.add(new Size(2048, 1536));
            arrayList.add(new Size(2048, 1152));
            arrayList.add(new Size(ScreenUtil.DEFAULT_HEIGHT, ScreenUtil.DEFAULT_WIDTH));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final List<Size> m2902i(String str, int i10, Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0")) {
            if (i10 == 34 || cls != null) {
                arrayList.add(new Size(4128, 3096));
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(ScreenUtil.DEFAULT_HEIGHT, ScreenUtil.DEFAULT_WIDTH));
                return arrayList;
            }
            if (i10 == 35) {
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(ScreenUtil.DEFAULT_HEIGHT, ScreenUtil.DEFAULT_WIDTH));
                return arrayList;
            }
        } else if (str.equals("1") && (i10 == 34 || i10 == 35 || cls != null)) {
            arrayList.add(new Size(3264, 2448));
            arrayList.add(new Size(3264, 1836));
            arrayList.add(new Size(2448, 2448));
            arrayList.add(new Size(ScreenUtil.DEFAULT_HEIGHT, ScreenUtil.DEFAULT_HEIGHT));
            arrayList.add(new Size(2048, 1536));
            arrayList.add(new Size(2048, 1152));
            arrayList.add(new Size(ScreenUtil.DEFAULT_HEIGHT, ScreenUtil.DEFAULT_WIDTH));
        }
        return arrayList;
    }
}
