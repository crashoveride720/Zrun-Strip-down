package p401j0;

import android.util.Size;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.camera.CameraManager;

/* JADX INFO: renamed from: j0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C14713d {

    /* JADX INFO: renamed from: a */
    public static final Size f80316a = new Size(0, 0);

    /* JADX INFO: renamed from: b */
    public static final Size f80317b = new Size(320, 240);

    /* JADX INFO: renamed from: c */
    public static final Size f80318c = new Size(ScreenUtil.SCREEN_SIZE_Y_LARGE, 480);

    /* JADX INFO: renamed from: d */
    public static final Size f80319d = new Size(CameraManager.DEFAULTHEIGHT, 480);

    /* JADX INFO: renamed from: e */
    public static final Size f80320e = new Size(1280, CameraManager.DEFAULTHEIGHT);

    /* JADX INFO: renamed from: f */
    public static final Size f80321f = new Size(ScreenUtil.DEFAULT_HEIGHT, ScreenUtil.DEFAULT_WIDTH);

    /* JADX INFO: renamed from: g */
    public static final Size f80322g = new Size(ScreenUtil.DEFAULT_HEIGHT, 1440);

    /* JADX INFO: renamed from: a */
    public static int m76415a(int i10, int i11) {
        return i10 * i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m76416b(Size size) {
        return m76415a(size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m76417c(Size size, Size size2) {
        return m76416b(size) < m76416b(size2);
    }
}
