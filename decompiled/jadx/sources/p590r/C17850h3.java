package p590r;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import com.baidu.navisdk.util.common.ScreenUtil;
import p401j0.C14713d;
import p490n6.C16412h0;
import p668v.C19148d;
import p668v.C19155k;

/* JADX INFO: renamed from: r.h3 */
/* JADX INFO: loaded from: classes.dex */
public class C17850h3 {

    /* JADX INFO: renamed from: e */
    public static final Size f91763e = new Size(ScreenUtil.DEFAULT_HEIGHT, ScreenUtil.DEFAULT_WIDTH);

    /* JADX INFO: renamed from: f */
    public static final Size f91764f = new Size(320, 240);

    /* JADX INFO: renamed from: g */
    public static final Size f91765g = new Size(ScreenUtil.SCREEN_SIZE_Y_LARGE, 480);

    /* JADX INFO: renamed from: h */
    public static final Object f91766h = new Object();

    /* JADX INFO: renamed from: i */
    public static volatile C17850h3 f91767i;

    /* JADX INFO: renamed from: a */
    public final DisplayManager f91768a;

    /* JADX INFO: renamed from: b */
    public volatile Size f91769b = null;

    /* JADX INFO: renamed from: c */
    public final C19155k f91770c = new C19155k();

    /* JADX INFO: renamed from: d */
    public final C19148d f91771d = new C19148d();

    public C17850h3(Context context) {
        this.f91768a = (DisplayManager) context.getSystemService("display");
    }

    /* JADX INFO: renamed from: c */
    public static C17850h3 m87211c(Context context) {
        if (f91767i == null) {
            synchronized (f91766h) {
                try {
                    if (f91767i == null) {
                        f91767i = new C17850h3(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f91767i;
    }

    /* JADX INFO: renamed from: a */
    public final Size m87212a() {
        Size sizeM87213b = m87213b();
        int width = sizeM87213b.getWidth() * sizeM87213b.getHeight();
        Size size = f91763e;
        if (width > size.getWidth() * size.getHeight()) {
            sizeM87213b = size;
        }
        return this.f91770c.m92641a(sizeM87213b);
    }

    /* JADX INFO: renamed from: b */
    public final Size m87213b() {
        Point point = new Point();
        m87214d(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (C14713d.m76417c(size, f91764f) && (size = this.f91771d.m92629a()) == null) {
            size = f91765g;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    /* JADX INFO: renamed from: d */
    public Display m87214d(boolean z10) {
        Display[] displays = this.f91768a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display displayM87215e = m87215e(displays, z10);
        if (displayM87215e == null && z10) {
            displayM87215e = m87215e(displays, false);
        }
        if (displayM87215e != null) {
            return displayM87215e;
        }
        C16412h0.m82600a("No display can be found from the input display manager!");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final Display m87215e(Display[] displayArr, boolean z10) {
        Display display = null;
        int i10 = -1;
        for (Display display2 : displayArr) {
            if (!z10 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i11 = point.x;
                int i12 = point.y;
                if (i11 * i12 > i10) {
                    display = display2;
                    i10 = i11 * i12;
                }
            }
        }
        return display;
    }

    /* JADX INFO: renamed from: f */
    public Size m87216f() {
        if (this.f91769b != null) {
            return this.f91769b;
        }
        this.f91769b = m87212a();
        return this.f91769b;
    }

    /* JADX INFO: renamed from: g */
    public void m87217g() {
        this.f91769b = m87212a();
    }
}
