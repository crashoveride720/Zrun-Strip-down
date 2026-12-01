package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.camera.CameraManager;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p022b0.AbstractC1426u2;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class ExtraCroppingQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final Map<String, Range<Integer>> f2807a;

    /* JADX INFO: renamed from: androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk$a */
    public static /* synthetic */ class C0653a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2808a;

        static {
            int[] iArr = new int[AbstractC1426u2.b.values().length];
            f2808a = iArr;
            try {
                iArr[AbstractC1426u2.b.PRIV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2808a[AbstractC1426u2.b.YUV.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2808a[AbstractC1426u2.b.JPEG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        HashMap map = new HashMap();
        f2807a = map;
        map.put("SM-T580", null);
        map.put("SM-J710MN", new Range(21, 26));
        map.put("SM-A320FL", null);
        map.put("SM-G570M", null);
        map.put("SM-G610F", null);
        map.put("SM-G610M", new Range(21, 26));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2903d() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        Map<String, Range<Integer>> map = f2807a;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        if (!map.containsKey(str.toUpperCase(locale))) {
            return false;
        }
        Range<Integer> range = map.get(str.toUpperCase(locale));
        if (range == null) {
            return true;
        }
        return range.contains(Integer.valueOf(Build.VERSION.SDK_INT));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2904e() {
        return m2903d();
    }

    /* JADX INFO: renamed from: c */
    public Size m2905c(AbstractC1426u2.b bVar) {
        if (!m2903d()) {
            return null;
        }
        int i10 = C0653a.f2808a[bVar.ordinal()];
        if (i10 == 1) {
            return new Size(ScreenUtil.DEFAULT_HEIGHT, ScreenUtil.DEFAULT_WIDTH);
        }
        if (i10 == 2) {
            return new Size(1280, CameraManager.DEFAULTHEIGHT);
        }
        if (i10 != 3) {
            return null;
        }
        return new Size(3264, 1836);
    }
}
