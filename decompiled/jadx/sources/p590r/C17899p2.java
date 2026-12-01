package p590r;

import android.hardware.camera2.CameraCharacteristics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p022b0.InterfaceC1364f0;
import p615s.C18277g;
import p615s.C18294o0;
import p742y.C20295f1;
import p742y.C20345u;
import p742y.C20351w;
import p742y.InterfaceC20336r;

/* JADX INFO: renamed from: r.p2 */
/* JADX INFO: loaded from: classes.dex */
public class C17899p2 {
    /* JADX INFO: renamed from: a */
    public static String m87420a(C18294o0 c18294o0, Integer num, List<String> list) throws C18277g {
        if (num != null && list.contains("0") && list.contains("1")) {
            if (num.intValue() == 1) {
                if (((Integer) c18294o0.m88859c("0").m88811a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return "1";
                }
            } else if (num.intValue() == 0 && ((Integer) c18294o0.m88859c("1").m88811a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return "0";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m87421b(C17944x c17944x, C20345u c20345u) throws C20295f1 {
        String strM87420a;
        try {
            ArrayList arrayList = new ArrayList();
            List<String> listAsList = Arrays.asList(c17944x.mo7264c().m88860d());
            if (c20345u == null) {
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
            } else {
                try {
                    strM87420a = m87420a(c17944x.mo7264c(), c20345u.m95981d(), listAsList);
                } catch (IllegalStateException unused) {
                    strM87420a = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : listAsList) {
                    if (!str.equals(strM87420a)) {
                        arrayList2.add(c17944x.m87548f(str));
                    }
                }
                Iterator<InterfaceC20336r> it2 = c20345u.m95979b(arrayList2).iterator();
                while (it2.hasNext()) {
                    arrayList.add(((InterfaceC1364f0) it2.next()).mo7276b());
                }
            }
            return arrayList;
        } catch (C18277g e10) {
            throw new C20295f1(C17911r2.m87426a(e10));
        } catch (C20351w e11) {
            throw new C20295f1(e11);
        }
    }
}
