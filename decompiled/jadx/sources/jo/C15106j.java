package jo;

import java.io.File;
import p687vo.C19614g0;

/* JADX INFO: renamed from: jo.j */
/* JADX INFO: loaded from: classes5.dex */
public class C15106j {
    /* JADX INFO: renamed from: a */
    public static final int m78109a(String str) {
        int iM93917l0;
        char c10 = File.separatorChar;
        int iM93917l1 = C19614g0.m93917l0(str, c10, 0, false, 4, null);
        if (iM93917l1 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c10 || (iM93917l0 = C19614g0.m93917l0(str, c10, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iM93917l2 = C19614g0.m93917l0(str, c10, iM93917l0 + 1, false, 4, null);
            return iM93917l2 >= 0 ? iM93917l2 + 1 : str.length();
        }
        if (iM93917l1 > 0 && str.charAt(iM93917l1 - 1) == ':') {
            return iM93917l1 + 1;
        }
        if (iM93917l1 == -1 && C19614g0.m93901d0(str, ':', false, 2, null)) {
            return str.length();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m78110b(File file) {
        file.getClass();
        String path = file.getPath();
        path.getClass();
        return m78109a(path) > 0;
    }
}
