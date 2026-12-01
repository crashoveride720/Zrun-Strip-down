package p283dd;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import p416jg.C14880c;
import p456ld.C15678a;

/* JADX INFO: renamed from: dd.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13061b {

    /* JADX INFO: renamed from: a */
    public final int f73679a;

    /* JADX INFO: renamed from: b */
    public final int f73680b;

    /* JADX INFO: renamed from: c */
    public final int f73681c;

    /* JADX INFO: renamed from: d */
    public final int f73682d;

    /* JADX INFO: renamed from: e */
    public final int f73683e;

    public C13061b(int i10, int i11, int i12, int i13, int i14) {
        this.f73679a = i10;
        this.f73680b = i11;
        this.f73681c = i12;
        this.f73682d = i13;
        this.f73683e = i14;
    }

    /* JADX INFO: renamed from: a */
    public static C13061b m70341a(String str) {
        C15678a.m80389a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), SystemInfoUtil.COMMA);
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            String strM77251e = C14880c.m77251e(strArrSplit[i14].trim());
            strM77251e.getClass();
            switch (strM77251e) {
                case "end":
                    i11 = i14;
                    break;
                case "text":
                    i13 = i14;
                    break;
                case "start":
                    i10 = i14;
                    break;
                case "style":
                    i12 = i14;
                    break;
            }
        }
        if (i10 == -1 || i11 == -1 || i13 == -1) {
            return null;
        }
        return new C13061b(i10, i11, i12, i13, strArrSplit.length);
    }
}
