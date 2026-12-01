package p414jd;

import android.graphics.Color;
import p456ld.C15703m0;

/* JADX INFO: renamed from: jd.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C14851g {
    /* JADX INFO: renamed from: a */
    public static String m77167a(String str) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 5 + String.valueOf(str).length());
        sb2.append(".");
        sb2.append(str);
        sb2.append(",.");
        sb2.append(str);
        sb2.append(" *");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m77168b(int i10) {
        return C15703m0.m80666z("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i10)), Integer.valueOf(Color.green(i10)), Integer.valueOf(Color.blue(i10)), Double.valueOf(((double) Color.alpha(i10)) / 255.0d));
    }
}
