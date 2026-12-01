package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ye */
/* JADX INFO: loaded from: classes4.dex */
public final class C9673ye {

    /* JADX INFO: renamed from: d */
    public static final Pattern f60197d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e */
    public static final w94 f60198e = w94.m57301s("auto", "none");

    /* JADX INFO: renamed from: f */
    public static final w94 f60199f = w94.m57302t("dot", "sesame", "circle");

    /* JADX INFO: renamed from: g */
    public static final w94 f60200g = w94.m57301s("filled", NavigationLuaField.NAVI_LUA_NPC_OPEN);

    /* JADX INFO: renamed from: h */
    public static final w94 f60201h = w94.m57302t("after", "before", "outside");

    /* JADX INFO: renamed from: a */
    public final int f60202a;

    /* JADX INFO: renamed from: b */
    public final int f60203b;

    /* JADX INFO: renamed from: c */
    public final int f60204c;

    public C9673ye(int i10, int i11, int i12) {
        this.f60202a = i10;
        this.f60203b = i11;
        this.f60204c = i12;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX INFO: renamed from: a */
    public static C9673ye m58207a(String str) {
        int i10;
        if (str == null) {
            return null;
        }
        String strM53735a = o54.m53735a(str.trim());
        if (strM53735a.isEmpty()) {
            return null;
        }
        w94 w94VarM57308z = w94.m57308z(TextUtils.split(strM53735a, f60197d));
        String str2 = (String) aa4.m46135b(yb4.m58194a(f60201h, w94VarM57308z), "outside");
        int iHashCode = str2.hashCode();
        int i11 = 1;
        if (iHashCode != -1106037339) {
            if (iHashCode == 92734940 && str2.equals("after")) {
                i10 = 2;
            } else {
                i10 = 1;
            }
        } else if (str2.equals("outside")) {
            i10 = -2;
        } else {
            i10 = 1;
        }
        xb4 xb4VarM58194a = yb4.m58194a(f60198e, w94VarM57308z);
        int i12 = 0;
        if (xb4VarM58194a.isEmpty()) {
            xb4 xb4VarM58194a2 = yb4.m58194a(f60200g, w94VarM57308z);
            xb4 xb4VarM58194a3 = yb4.m58194a(f60199f, w94VarM57308z);
            if (xb4VarM58194a2.isEmpty() && xb4VarM58194a3.isEmpty()) {
                i11 = -1;
            } else {
                String str3 = (String) aa4.m46135b(xb4VarM58194a2, "filled");
                i12 = (str3.hashCode() == 3417674 && str3.equals(NavigationLuaField.NAVI_LUA_NPC_OPEN)) ? 2 : 1;
                String str4 = (String) aa4.m46135b(xb4VarM58194a3, "circle");
                int iHashCode2 = str4.hashCode();
                if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str4.equals("dot")) {
                        i11 = 2;
                    }
                } else if (str4.equals("sesame")) {
                    i11 = 3;
                }
            }
        } else {
            String str5 = (String) xb4VarM58194a.iterator().next();
            if (str5.hashCode() == 3387192 && str5.equals("none")) {
                i11 = 0;
            } else {
                i11 = -1;
            }
        }
        return new C9673ye(i11, i12, i10);
    }
}
