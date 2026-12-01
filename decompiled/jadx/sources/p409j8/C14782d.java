package p409j8;

import android.content.res.Resources;
import com.baidu.p055ar.constants.HttpConstants;

/* JADX INFO: renamed from: j8.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C14782d {
    /* JADX INFO: renamed from: a */
    public static int m76619a() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE);
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m76620b() {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE));
    }
}
