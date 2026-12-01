package p488n4;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import p416jg.C14880c;
import p631t2.C18598a;

/* JADX INFO: renamed from: n4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C16382a {

    /* JADX INFO: renamed from: a */
    public final int f85652a;

    /* JADX INFO: renamed from: b */
    public final int f85653b;

    /* JADX INFO: renamed from: c */
    public final int f85654c;

    /* JADX INFO: renamed from: d */
    public final int f85655d;

    /* JADX INFO: renamed from: e */
    public final int f85656e;

    /* JADX INFO: renamed from: f */
    public final int f85657f;

    public C16382a(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f85652a = i10;
        this.f85653b = i11;
        this.f85654c = i12;
        this.f85655d = i13;
        this.f85656e = i14;
        this.f85657f = i15;
    }

    /* JADX INFO: renamed from: a */
    public static C16382a m82503a(String str) {
        C18598a.m90012a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), SystemInfoUtil.COMMA);
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < strArrSplit.length; i15++) {
            String strM77251e = C14880c.m77251e(strArrSplit[i15].trim());
            strM77251e.getClass();
            switch (strM77251e) {
                case "end":
                    i12 = i15;
                    break;
                case "text":
                    i14 = i15;
                    break;
                case "layer":
                    i10 = i15;
                    break;
                case "start":
                    i11 = i15;
                    break;
                case "style":
                    i13 = i15;
                    break;
            }
        }
        if (i11 == -1 || i12 == -1 || i14 == -1) {
            return null;
        }
        return new C16382a(i10, i11, i12, i13, i14, strArrSplit.length);
    }
}
