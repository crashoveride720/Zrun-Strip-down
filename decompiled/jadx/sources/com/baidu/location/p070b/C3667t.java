package com.baidu.location.p070b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.jni.nativeif.JNICloudDataInterface;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.location.b.t */
/* JADX INFO: loaded from: classes2.dex */
public class C3667t {

    /* JADX INFO: renamed from: a */
    private static final double[] f17311a = {1999.0d, 8.0d, 22.0d, 0.0d, 0.0d, 0.0d};

    /* JADX INFO: renamed from: b */
    private HashMap<String, c> f17312b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private HashMap<String, String> f17313c = new HashMap<>();

    /* JADX INFO: renamed from: com.baidu.location.b.t$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static C3667t f17314a = new C3667t();
    }

    /* JADX INFO: renamed from: com.baidu.location.b.t$b */
    public class b {

        /* JADX INFO: renamed from: a */
        int f17315a = 0;

        /* JADX INFO: renamed from: b */
        double f17316b = 0.0d;

        public b() {
        }
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: a */
    public void m16042a(GnssNavigationMessage gnssNavigationMessage, long j10) {
        String str;
        HashMap<String, c> map;
        int svid = gnssNavigationMessage.getSvid();
        int type = gnssNavigationMessage.getType();
        if (type == 257) {
            str = "G";
        } else if (type == 769) {
            str = "R";
        } else if (type == 1537) {
            str = "E";
        } else if (type != 1281) {
            str = type != 1282 ? "none" : "CT";
        } else {
            str = "CO";
        }
        String str2 = str + svid;
        if (str2.contains("none") || (map = this.f17312b) == null) {
            return;
        }
        if (!map.containsKey(str2)) {
            this.f17312b.put(str2, new c(svid, type));
        }
        this.f17312b.get(str2).m16051a(gnssNavigationMessage, j10);
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<String> m16043b() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (Map.Entry<String, c> entry : this.f17312b.entrySet()) {
            String key = entry.getKey();
            String strM16057c = entry.getValue().m16057c();
            if (strM16057c != null && strM16057c.length() != 0) {
                boolean zContainsKey = this.f17313c.containsKey(key);
                HashMap<String, String> map = this.f17313c;
                if (zContainsKey) {
                    if (strM16057c.substring(0, 100).equals(map.get(key).substring(0, 100))) {
                    }
                } else {
                    map.put(key, strM16057c);
                }
                arrayList.add(key + '|' + strM16057c);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.baidu.location.b.t$c */
    public class c {

        /* JADX INFO: renamed from: b */
        private boolean f17319b;

        /* JADX INFO: renamed from: c */
        private boolean f17320c;

        /* JADX INFO: renamed from: d */
        private long f17321d;

        /* JADX INFO: renamed from: e */
        private int f17322e;

        /* JADX INFO: renamed from: f */
        private int f17323f;

        /* JADX INFO: renamed from: g */
        private ArrayList<String> f17324g;

        /* JADX INFO: renamed from: h */
        private ArrayList<Integer> f17325h;

        /* JADX INFO: renamed from: i */
        private int f17326i;

        /* JADX INFO: renamed from: j */
        private double f17327j;

        /* JADX INFO: renamed from: k */
        private double f17328k;

        /* JADX INFO: renamed from: l */
        private double f17329l;

        /* JADX INFO: renamed from: m */
        private int f17330m;

        /* JADX INFO: renamed from: n */
        private int f17331n;

        /* JADX INFO: renamed from: o */
        private b f17332o;

        public c(int i10, int i11) {
            m16050a(i10, i11);
            this.f17326i = 0;
            this.f17327j = 0.0d;
            this.f17328k = 0.0d;
            this.f17329l = 0.0d;
            this.f17330m = 0;
            this.f17331n = 0;
            this.f17332o = C3667t.this.new b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @TargetApi(24)
        /* JADX INFO: renamed from: a */
        public void m16051a(GnssNavigationMessage gnssNavigationMessage, long j10) {
            int type = gnssNavigationMessage.getType();
            int svid = gnssNavigationMessage.getSvid();
            int submessageId = gnssNavigationMessage.getSubmessageId();
            byte[] data = gnssNavigationMessage.getData();
            if (j10 - this.f17321d > JNICloudDataInterface.CloudDataDataId.DYNAMIC_NAVI_PANEL_UI || this.f17319b || this.f17324g.size() == 0 || type != this.f17323f || svid != this.f17322e) {
                m16050a(svid, type);
            }
            if ((type == 1282 || type == 1281) && !m16056b()) {
                m16050a(svid, type);
            }
            if (this.f17324g.size() == 0) {
                return;
            }
            int i10 = this.f17323f;
            boolean z10 = true;
            int i11 = i10 == 1537 ? 0 : 1;
            if (i10 == 1282) {
                if (submessageId != 1) {
                    return;
                }
                m16061e(m16054b(gnssNavigationMessage));
                submessageId = this.f17330m;
            }
            int i12 = submessageId - i11;
            if (i12 >= this.f17324g.size()) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : data) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append(',');
                }
                sb2.append((int) b10);
            }
            this.f17324g.set(i12, sb2.toString());
            if (type == 1281 || type == 1282) {
                this.f17325h.add(Integer.valueOf(i12));
            }
            if (this.f17323f == 1537) {
                m16053a(m16047a(gnssNavigationMessage));
            }
            m16049a();
            this.f17321d = j10;
        }

        @TargetApi(24)
        /* JADX INFO: renamed from: b */
        private String m16054b(GnssNavigationMessage gnssNavigationMessage) {
            StringBuilder sb2 = new StringBuilder();
            byte[] data = gnssNavigationMessage.getData();
            int length = data.length;
            for (int i10 = 0; i10 < length; i10++) {
                String strReplace = String.format("%8s", Integer.toBinaryString(data[i10] & 255)).replace(' ', '0');
                if (i10 % 4 == 0) {
                    strReplace = strReplace.substring(2, 8);
                }
                sb2.append(strReplace);
            }
            return sb2.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public String m16057c() {
            StringBuilder sb2 = new StringBuilder();
            if (!this.f17320c) {
                return sb2.toString();
            }
            if (this.f17323f == 1537) {
                m16059d();
            }
            sb2.append(this.f17332o.f17315a);
            sb2.append('|');
            boolean z10 = true;
            for (int i10 = 0; i10 < this.f17324g.size(); i10++) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append(',');
                }
                sb2.append(this.f17324g.get(i10));
            }
            this.f17319b = true;
            return sb2.toString();
        }

        /* JADX INFO: renamed from: d */
        private void m16059d() {
            int i10;
            b bVarM16045a = m16045a(this.f17326i, this.f17327j);
            b bVarM16045a2 = m16045a(this.f17326i, this.f17328k);
            double d10 = (((double) (bVarM16045a2.f17315a - bVarM16045a.f17315a)) + bVarM16045a2.f17316b) - bVarM16045a.f17316b;
            if (d10 <= 302400.0d) {
                if (d10 < -302400.0d) {
                    i10 = this.f17326i + 1;
                }
                this.f17332o = m16045a(this.f17326i, this.f17329l);
                this.f17331n = this.f17326i + 1024;
            }
            i10 = this.f17326i - 1;
            this.f17326i = i10;
            this.f17332o = m16045a(this.f17326i, this.f17329l);
            this.f17331n = this.f17326i + 1024;
        }

        /* JADX INFO: renamed from: e */
        private void m16061e(String str) {
            this.f17330m = Integer.parseInt(str.substring(42, 46), 2);
        }

        /* JADX INFO: renamed from: b */
        private void m16055b(String str) {
            this.f17326i = Integer.parseInt(str.substring(96, 108), 2);
            this.f17327j = Long.parseLong(str.substring(108, 128), 2);
        }

        /* JADX INFO: renamed from: b */
        private boolean m16056b() {
            if (this.f17325h == null) {
                return false;
            }
            for (int i10 = 0; i10 < this.f17325h.size(); i10++) {
                if (this.f17325h.get(i10).intValue() != i10) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: d */
        private void m16060d(String str) {
            this.f17329l = Long.parseLong(str.substring(54, 68), 2) * 60;
        }

        /* JADX INFO: renamed from: c */
        private void m16058c(String str) {
            this.f17328k = Long.parseLong(str.substring(16, 30), 2) * 60.0d;
        }

        /* JADX INFO: renamed from: a */
        private b m16046a(double[] dArr) {
            int[] iArr = {1, 32, 60, 91, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, 152, 182, Command.CMD_GET_LOW_LATENCY_SETTINGS, 244, BNMapObserver.EventMapView.EVENT_MAP_ZOOM_UPDATE, 305, 335};
            b bVar = C3667t.this.new b();
            int i10 = 0;
            int i11 = (int) dArr[0];
            int i12 = (int) dArr[1];
            int i13 = (int) dArr[2];
            if (i11 >= 1970 && 2099 >= i11 && i12 >= 1 && 12 >= i12) {
                int i14 = (((((i11 - 1970) * 365) + ((i11 - 1969) / 4)) + iArr[i12 - 1]) + i13) - 2;
                if (i11 % 4 == 0 && i12 >= 3) {
                    i10 = 1;
                }
                int iFloor = (int) Math.floor(dArr[5]);
                bVar.f17315a = ((i14 + i10) * 86400) + (((int) dArr[3]) * 3600) + (((int) dArr[4]) * 60) + iFloor;
                bVar.f17316b = dArr[5] - ((double) iFloor);
            }
            return bVar;
        }

        @TargetApi(24)
        /* JADX INFO: renamed from: a */
        private String m16047a(GnssNavigationMessage gnssNavigationMessage) {
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : gnssNavigationMessage.getData()) {
                sb2.append(String.format("%8s", Integer.toBinaryString(b10 & 255)).replace(' ', '0'));
            }
            return sb2.toString();
        }

        /* JADX INFO: renamed from: a */
        private void m16049a() {
            if (this.f17324g.size() != 0) {
                for (int i10 = 0; i10 < this.f17324g.size(); i10++) {
                    if (!this.f17324g.get(i10).contains("None")) {
                    }
                }
                this.f17320c = true;
                return;
            }
            this.f17320c = false;
        }

        /* JADX INFO: renamed from: a */
        private void m16050a(int i10, int i11) {
            int i12 = this.f17323f;
            int i13 = 5;
            if (i12 != 257 && i12 != 769) {
                if (i12 == 1537) {
                    i13 = 6;
                } else if (i12 != 1281) {
                    i13 = i12 != 1282 ? 0 : 10;
                } else {
                    i13 = 3;
                }
            }
            ArrayList<String> arrayList = this.f17324g;
            if (arrayList != null) {
                arrayList.clear();
            } else {
                this.f17324g = new ArrayList<>();
            }
            ArrayList<Integer> arrayList2 = this.f17325h;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                this.f17325h = new ArrayList<>();
            }
            for (int i14 = 0; i14 < i13; i14++) {
                this.f17324g.add("None");
            }
            this.f17322e = i10;
            this.f17323f = i11;
            this.f17319b = false;
            this.f17320c = false;
            this.f17321d = 0L;
        }

        /* JADX INFO: renamed from: a */
        private b m16045a(int i10, double d10) {
            b bVarM16046a = m16046a(C3667t.f17311a);
            if (d10 < -1.0E9d || 1.0E9d < d10) {
                d10 = 0.0d;
            }
            int i11 = (int) d10;
            bVarM16046a.f17315a += (i10 * 604800) + i11;
            bVarM16046a.f17316b = d10 - ((double) i11);
            return bVarM16046a;
        }

        /* JADX INFO: renamed from: a */
        private void m16053a(String str) {
            String strSubstring;
            int i10;
            char cCharAt = str.charAt(0);
            char cCharAt2 = str.charAt(UMErrorCode.E_UM_BE_NOT_MAINPROCESS);
            if (cCharAt == '1' && cCharAt2 == '0') {
                strSubstring = str.substring(2, 18);
                i10 = 234;
            } else {
                if (cCharAt != '0' || cCharAt2 != '1') {
                    return;
                }
                strSubstring = str.substring(2, 114);
                i10 = 138;
            }
            String strConcat = strSubstring.concat(str.substring(UMErrorCode.E_UM_BE_ERROR_WORK_MODE, i10));
            int i11 = Integer.parseInt(strConcat.substring(0, 6), 2);
            if (i11 == 0) {
                m16055b(strConcat);
            } else if (i11 == 1) {
                m16058c(strConcat);
            } else if (i11 == 4) {
                m16060d(strConcat);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3667t m16040a() {
        return a.f17314a;
    }
}
