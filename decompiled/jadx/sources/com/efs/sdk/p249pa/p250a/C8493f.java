package com.efs.sdk.p249pa.p250a;

import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.efs.sdk.p249pa.C8495b;
import com.efs.sdk.p249pa.PAMsgListener;
import java.io.BufferedOutputStream;

/* JADX INFO: renamed from: com.efs.sdk.pa.a.f */
/* JADX INFO: loaded from: classes3.dex */
final class C8493f implements InterfaceC8491d {

    /* JADX INFO: renamed from: a */
    PAMsgListener f41383a;

    /* JADX INFO: renamed from: b */
    boolean f41384b;

    /* JADX INFO: renamed from: c */
    String f41385c;

    /* JADX INFO: renamed from: d */
    BufferedOutputStream f41386d;

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX INFO: renamed from: b */
    private static C8495b m44792b(String str, long j10, long j11) {
        String strSubstring;
        int i10;
        String strSubstring2;
        int iLastIndexOf;
        int i11;
        int i12;
        if (str == null) {
            return null;
        }
        C8495b c8495b = new C8495b();
        try {
            int iIndexOf = str.indexOf(SystemInfoUtil.COLON);
            String strSubstring3 = "";
            if (iIndexOf != -1) {
                int i13 = iIndexOf + 2;
                if (i13 < str.length()) {
                    strSubstring = str.substring(i13, str.length());
                } else {
                    strSubstring = "";
                }
            } else {
                strSubstring = "";
            }
            c8495b.f41390a = strSubstring;
            if (str.contains("(") && str.contains(")")) {
                int iIndexOf2 = str.indexOf("(");
                int iIndexOf3 = str.indexOf(")");
                if (iIndexOf2 == -1 || iIndexOf3 == -1 || (i12 = iIndexOf2 + 1) >= str.length() || iIndexOf3 <= i12) {
                    strSubstring2 = "";
                } else {
                    strSubstring2 = str.substring(i12, iIndexOf3);
                }
            } else if (str.contains("{") && str.contains("}")) {
                int iIndexOf4 = str.indexOf("{");
                int iIndexOf5 = str.indexOf("}");
                if (iIndexOf4 == -1 || iIndexOf5 == -1 || (i10 = iIndexOf4 + 1) >= str.length() || iIndexOf5 <= i10) {
                    strSubstring2 = "";
                } else {
                    strSubstring2 = str.substring(i10, iIndexOf5);
                }
            } else {
                strSubstring2 = "";
            }
            c8495b.f41391b = strSubstring2;
            if (!str.contains("null") && str.contains("}") && (iLastIndexOf = str.lastIndexOf("}")) != -1 && (i11 = iLastIndexOf + 1) < str.length()) {
                strSubstring3 = str.substring(i11, str.length());
            }
            c8495b.f41392c = strSubstring3;
            c8495b.f41393d = j10;
            c8495b.f41394e = j11;
            return c8495b;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // com.efs.sdk.p249pa.p250a.InterfaceC8491d
    /* JADX INFO: renamed from: a */
    public final void mo44791a(String str, long j10, long j11) {
        C8495b c8495bM44792b = m44792b(str, j10, j11);
        if (c8495bM44792b != null) {
            if (this.f41384b) {
                Log.e("PerformanceAnalyze", c8495bM44792b.toString());
            }
            if (this.f41385c != null) {
                try {
                    this.f41386d.write((c8495bM44792b.toString() + "\n").getBytes());
                } catch (Exception unused) {
                }
            }
            this.f41383a.msg(c8495bM44792b);
        }
    }
}
