package p409j8;

import android.graphics.Point;
import android.view.WindowManager;
import com.blankj.utilcode.util.C8196h;

/* JADX INFO: renamed from: j8.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C14797s {
    /* JADX INFO: renamed from: a */
    public static int m76690a() {
        WindowManager windowManager = (WindowManager) C8196h.m43469a().getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        return point.x;
    }
}
