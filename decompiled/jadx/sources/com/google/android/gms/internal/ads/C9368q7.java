package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.q7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9368q7 {

    /* JADX INFO: renamed from: a */
    public static final bd4 f54851a = bd4.m46922b(0, 2, 1);

    /* JADX INFO: renamed from: b */
    public static final bd4 f54852b = bd4.m46923c(0, 2, 1, 3, 4);

    /* JADX INFO: renamed from: c */
    public static final bd4 f54853c = bd4.m46924d(0, 2, 1, 5, 3, 4);

    /* JADX INFO: renamed from: d */
    public static final bd4 f54854d = bd4.m46925e(0, 2, 1, 6, 5, 3, 4);

    /* JADX INFO: renamed from: e */
    public static final bd4 f54855e = bd4.m46925e(0, 2, 1, 7, 5, 6, 3, 4);

    /* JADX INFO: renamed from: a */
    public static bd4 m54617a(int i10) {
        if (i10 == 3) {
            return f54851a;
        }
        if (i10 == 5) {
            return f54852b;
        }
        if (i10 == 6) {
            return f54853c;
        }
        if (i10 == 7) {
            return f54854d;
        }
        if (i10 != 8) {
            return null;
        }
        return f54855e;
    }

    /* JADX INFO: renamed from: b */
    public static C9524ue m54618b(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = (String) list.get(i10);
            String str2 = m93.f52494a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                t82.m56035c("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(C9108j9.m51185b(new rq2(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e10) {
                    t82.m56036d("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new C8999ga(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C9524ue(arrayList);
    }
}
