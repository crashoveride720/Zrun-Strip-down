package p402j1;

import android.content.Context;
import android.os.Process;
import p382i1.C14442h;
import p630t1.C18589c;

/* JADX INFO: renamed from: j1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C14718d {
    /* JADX INFO: renamed from: a */
    public static int m76436a(Context context, String str, int i10, int i11, String str2) {
        if (context.checkPermission(str, i10, i11) == -1) {
            return -1;
        }
        String strM75409c = C14442h.m75409c(str);
        if (strM75409c == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i11);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return ((Process.myUid() != i11 || !C18589c.m89993a(context.getPackageName(), str2)) ? C14442h.m75408b(context, strM75409c, str2) : C14442h.m75407a(context, i11, strM75409c, str2)) == 0 ? 0 : -2;
    }

    /* JADX INFO: renamed from: b */
    public static int m76437b(Context context, String str) {
        return m76436a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
