package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.p055ar.util.SystemInfoUtil;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qe */
/* JADX INFO: loaded from: classes4.dex */
public final class C9375qe {

    /* JADX INFO: renamed from: a */
    public final int f54924a;

    /* JADX INFO: renamed from: b */
    public final int f54925b;

    /* JADX INFO: renamed from: c */
    public final int f54926c;

    /* JADX INFO: renamed from: d */
    public final int f54927d;

    /* JADX INFO: renamed from: e */
    public final int f54928e;

    /* JADX INFO: renamed from: f */
    public final int f54929f;

    public C9375qe(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f54924a = i10;
        this.f54925b = i11;
        this.f54926c = i12;
        this.f54927d = i13;
        this.f54928e = i14;
        this.f54929f = i15;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static C9375qe m54673a(String str) {
        g64.m49630a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), SystemInfoUtil.COMMA);
        int i10 = 0;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        while (true) {
            int length = strArrSplit.length;
            if (i10 >= length) {
                if (i12 == -1 || i13 == -1 || i15 == -1) {
                    return null;
                }
                return new C9375qe(i11, i12, i13, i14, i15, length);
            }
            String strM53735a = o54.m53735a(strArrSplit[i10].trim());
            switch (strM53735a.hashCode()) {
                case 100571:
                    if (strM53735a.equals("end")) {
                        i13 = i10;
                    }
                    break;
                case 3556653:
                    if (strM53735a.equals(TextBundle.TEXT_ENTRY)) {
                        i15 = i10;
                    }
                    break;
                case 102749521:
                    if (strM53735a.equals("layer")) {
                        i11 = i10;
                    }
                    break;
                case 109757538:
                    if (strM53735a.equals("start")) {
                        i12 = i10;
                    }
                    break;
                case 109780401:
                    if (strM53735a.equals(StyleAttr.NAME_STYLE)) {
                        i14 = i10;
                    }
                    break;
            }
            i10++;
        }
    }
}
