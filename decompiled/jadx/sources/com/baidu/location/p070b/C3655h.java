package com.baidu.location.p070b;

import android.location.Location;
import android.os.Bundle;
import com.baidu.location.p071c.C3716d;
import com.baidu.location.p075e.p077b.C3740b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.location.b.h */
/* JADX INFO: loaded from: classes2.dex */
public class C3655h {

    /* JADX INFO: renamed from: b */
    private static String f17108b = "NULL";

    /* JADX INFO: renamed from: a */
    private boolean f17109a = false;

    /* JADX INFO: renamed from: c */
    private long f17110c = -1;

    /* JADX INFO: renamed from: d */
    private int f17111d = -1;

    /* JADX INFO: renamed from: com.baidu.location.b.h$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C3655h f17112a = new C3655h();
    }

    /* JADX INFO: renamed from: b */
    private String m15875b(Location location) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(location.getAccuracy());
        sb2.append("|");
        sb2.append(C3716d.f17488a);
        sb2.append("|");
        Bundle extras = location.getExtras();
        if (extras == null || !extras.containsKey("meanCn0")) {
            sb2.append("-1|");
        } else {
            sb2.append(extras.get("meanCn0"));
            sb2.append("|");
        }
        if (extras == null || !extras.containsKey("SourceType")) {
            sb2.append("-1|");
        } else {
            sb2.append(extras.get("SourceType"));
            sb2.append("|");
        }
        sb2.append(f17108b);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    private void m15876d() {
        String strM16440a = C3740b.m16439a().m16440a(C3740b.b.GPS_CHECKER_STATUS);
        if (strM16440a != null && C3651d.m15821a(strM16440a, C3650c.m15807b().f16943ca) == 0) {
            this.f17109a = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15878a(ArrayList<ArrayList<Float>> arrayList) {
        String string;
        StringBuilder sb2 = new StringBuilder();
        if (arrayList.size() == 0) {
            string = "NULL";
        } else {
            boolean z10 = true;
            for (ArrayList<Float> arrayList2 : arrayList) {
                if (arrayList2.size() == 6) {
                    if (z10) {
                        z10 = false;
                    } else {
                        sb2.append(";");
                    }
                    sb2.append(String.format("%.1f,", arrayList2.get(2)));
                    sb2.append(String.format("%.0f", arrayList2.get(3)));
                }
            }
            string = sb2.toString();
        }
        f17108b = string;
    }

    /* JADX INFO: renamed from: c */
    public void m15880c() {
        C3651d.m15823b();
        this.f17109a = false;
        f17108b = "";
        this.f17110c = -1L;
        this.f17111d = -1;
    }

    /* JADX INFO: renamed from: b */
    public boolean m15879b() {
        return this.f17109a;
    }

    /* JADX INFO: renamed from: a */
    private int m15873a(String str) {
        return C3651d.m15820a(str);
    }

    /* JADX INFO: renamed from: a */
    public static C3655h m15874a() {
        return a.f17112a;
    }

    /* JADX INFO: renamed from: a */
    public int m15877a(Location location) {
        if (location == null) {
            return -1;
        }
        this.f17110c = System.currentTimeMillis() / 1000;
        if (!m15879b()) {
            m15876d();
        }
        int iM15873a = m15879b() ? m15873a(m15875b(location)) : -1;
        this.f17111d = iM15873a;
        return iM15873a;
    }
}
