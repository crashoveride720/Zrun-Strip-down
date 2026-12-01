package com.baidu.location.p070b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC3747f;
import com.baidu.location.p071c.C3674a;
import com.baidu.location.p071c.C3716d;
import com.baidu.location.p071c.C3718f;
import com.baidu.location.p071c.C3723k;
import com.baidu.location.p075e.AbstractC3744f;
import com.baidu.location.p075e.C3738b;
import com.baidu.location.p075e.C3742d;
import com.baidu.location.p075e.C3746h;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.b.k */
/* JADX INFO: loaded from: classes2.dex */
public class C3658k {

    /* JADX INFO: renamed from: d */
    private static C3658k f17175d;

    /* JADX INFO: renamed from: c */
    private static Object f17174c = new Object();

    /* JADX INFO: renamed from: e */
    private static final String f17176e = C3746h.m16494g() + "/hst.db";

    /* JADX INFO: renamed from: f */
    private SQLiteDatabase f17179f = null;

    /* JADX INFO: renamed from: g */
    private boolean f17180g = false;

    /* JADX INFO: renamed from: a */
    a f17177a = null;

    /* JADX INFO: renamed from: b */
    a f17178b = null;

    /* JADX INFO: renamed from: h */
    private String f17181h = null;

    /* JADX INFO: renamed from: i */
    private int f17182i = -2;

    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x00d0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x00e9, please report this as an issue */
    /* JADX INFO: renamed from: a */
    private String m15918a(boolean z10) {
        String strM16365o;
        int iM16478b;
        String string;
        String[] strArrSplit;
        String[] strArrSplit2;
        C3674a c3674aM16356f = C3718f.m16318a().m16356f();
        C3723k c3723kM16368r = C3718f.m16318a().m16368r();
        StringBuffer stringBuffer = new StringBuffer(1024);
        if (c3674aM16356f != null && c3674aM16356f.m16115b()) {
            stringBuffer.append(C3718f.m16318a().m16348b(c3674aM16356f));
        }
        if (c3723kM16368r == null || c3723kM16368r.m16399a() <= 1) {
            strM16365o = C3718f.m16318a().m16365o();
            if (strM16365o != null) {
            }
            if (z10) {
                stringBuffer.append("&imo=1");
            }
            stringBuffer.append(C3716d.m16239a().m16312m());
            stringBuffer.append(C3738b.m16430a().m16432a(false));
            stringBuffer.append(C3649b.m15771a().m15785c());
            stringBuffer.append(C3652e.m15824a().m15835c());
            stringBuffer.append(C3746h.m16487d(ServiceC3747f.getServiceContext()));
            iM16478b = C3746h.m16478b(ServiceC3747f.getServiceContext());
            if (iM16478b >= 0) {
                stringBuffer.append("&lmd=");
                stringBuffer.append(iM16478b);
            }
            stringBuffer.append("&cnloc=");
            stringBuffer.append(C3659l.m15931a().m15936b());
            string = stringBuffer.toString();
            if (string.length() > C3746h.f17834aN) {
                return string;
            }
            strArrSplit = string.split("&cl_list=");
            if (strArrSplit.length == 2) {
                return string;
            }
            strArrSplit2 = strArrSplit[1].split("&", 2);
            if (strArrSplit2.length == 2) {
                return strArrSplit[0] + "&cl_list=null";
            }
            return strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
        }
        strM16365o = C3718f.m16318a().m16338a(15, false, c3723kM16368r, C3746h.f17871ay);
        stringBuffer.append(strM16365o);
        if (z10) {
            stringBuffer.append("&imo=1");
        }
        stringBuffer.append(C3716d.m16239a().m16312m());
        stringBuffer.append(C3738b.m16430a().m16432a(false));
        stringBuffer.append(C3649b.m15771a().m15785c());
        stringBuffer.append(C3652e.m15824a().m15835c());
        stringBuffer.append(C3746h.m16487d(ServiceC3747f.getServiceContext()));
        iM16478b = C3746h.m16478b(ServiceC3747f.getServiceContext());
        if (iM16478b >= 0) {
            stringBuffer.append("&lmd=");
            stringBuffer.append(iM16478b);
        }
        stringBuffer.append("&cnloc=");
        stringBuffer.append(C3659l.m15931a().m15936b());
        string = stringBuffer.toString();
        if (string.length() > C3746h.f17834aN) {
            return string;
        }
        strArrSplit = string.split("&cl_list=");
        if (strArrSplit.length == 2) {
            return string;
        }
        strArrSplit2 = strArrSplit[1].split("&", 2);
        if (strArrSplit2.length == 2) {
            return strArrSplit[0] + "&cl_list=null";
        }
        return strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m15924f() {
        Bundle bundle = new Bundle();
        bundle.putInt("hotspot", -1);
        m15919a(bundle);
    }

    /* JADX INFO: renamed from: b */
    public void m15926b() {
        try {
            File file = new File(f17176e);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f17179f = sQLiteDatabaseOpenOrCreateDatabase;
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS hstdata(id Long PRIMARY KEY,hst INT,tt INT);");
                this.f17179f.setVersion(1);
            }
        } catch (Exception unused) {
            this.f17179f = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m15927c() {
        SQLiteDatabase sQLiteDatabase = this.f17179f;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } finally {
                this.f17179f = null;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized int m15928d() {
        int i10;
        int i11 = -3;
        if (this.f17180g) {
            return -3;
        }
        try {
            if (C3718f.m16318a().m16362l() && this.f17179f != null) {
                WifiInfo wifiInfoM16366p = C3718f.m16318a().m16366p();
                Cursor cursorRawQuery = null;
                String strM16339a = C3718f.m16318a().m16339a(wifiInfoM16366p, (String) null);
                if (wifiInfoM16366p != null && strM16339a != null) {
                    String strReplace = strM16339a.replace(SystemInfoUtil.COLON, "");
                    Long lEncode3 = Jni.encode3(strReplace);
                    String str = this.f17181h;
                    if (str == null || !strReplace.equals(str) || (i10 = this.f17182i) <= -2) {
                        try {
                            cursorRawQuery = this.f17179f.rawQuery("select * from hstdata where id = ?", new String[]{String.valueOf(lEncode3)});
                            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                                i11 = -2;
                            } else {
                                i11 = cursorRawQuery.getInt(1);
                                this.f17181h = strReplace;
                                this.f17182i = i11;
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                        } catch (Exception unused) {
                            if (cursorRawQuery != null) {
                            }
                        } catch (Throwable th2) {
                            if (cursorRawQuery != null) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Exception unused2) {
                                }
                            }
                            throw th2;
                        }
                    } else {
                        i11 = i10;
                    }
                }
            }
        } catch (Exception unused3) {
        }
        this.f17182i = i11;
        return i11;
    }

    /* JADX INFO: renamed from: e */
    public void m15929e() {
        WifiInfo wifiInfoM16366p;
        if (this.f17180g) {
            return;
        }
        try {
            if (!C3718f.m16318a().m16362l() || this.f17179f == null || (wifiInfoM16366p = C3718f.m16318a().m16366p()) == null || wifiInfoM16366p.getBSSID() == null) {
                m15924f();
                return;
            }
            String strReplace = wifiInfoM16366p.getBSSID().replace(SystemInfoUtil.COLON, "");
            Cursor cursorRawQuery = null;
            boolean z10 = false;
            try {
                cursorRawQuery = this.f17179f.rawQuery("select * from hstdata where id = ?", new String[]{String.valueOf(Jni.encode3(strReplace))});
                if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                    z10 = true;
                } else {
                    int i10 = cursorRawQuery.getInt(1);
                    if ((System.currentTimeMillis() / 1000) - ((long) cursorRawQuery.getInt(2)) > 259200) {
                        z10 = true;
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("mac", strReplace.getBytes());
                        bundle.putInt("hotspot", i10);
                        m15919a(bundle);
                    }
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th2) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th2;
            }
            if (z10) {
                if (this.f17177a == null) {
                    this.f17177a = new a();
                }
                a aVar = this.f17177a;
                if (aVar != null) {
                    aVar.m15930a(strReplace, m15918a(true));
                }
            }
        } catch (Exception unused4) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3658k m15917a() {
        C3658k c3658k;
        synchronized (f17174c) {
            try {
                if (f17175d == null) {
                    f17175d = new C3658k();
                }
                c3658k = f17175d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3658k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15919a(Bundle bundle) {
        C3649b.m15771a().m15778a(bundle, 406);
    }

    /* JADX INFO: renamed from: a */
    public void m15925a(String str) {
        if (this.f17180g) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.has("content") ? jSONObject.getJSONObject("content") : null;
            if (jSONObject2 == null || !jSONObject2.has("imo")) {
                return;
            }
            Long lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
            int i10 = jSONObject2.getJSONObject("imo").getInt("mv");
            ContentValues contentValues = new ContentValues();
            contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
            contentValues.put("hst", Integer.valueOf(i10));
            if (this.f17179f.update("hstdata", contentValues, "id = \"" + lValueOf + "\"", null) <= 0) {
                contentValues.put("id", lValueOf);
                this.f17179f.insert("hstdata", null, contentValues);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.b.k$a */
    public class a extends AbstractC3744f {

        /* JADX INFO: renamed from: b */
        private String f17184b = null;

        /* JADX INFO: renamed from: c */
        private String f17185c = null;

        /* JADX INFO: renamed from: d */
        private boolean f17186d = true;

        /* JADX INFO: renamed from: e */
        private boolean f17187e = false;

        public a() {
            this.f17767el = new HashMap();
        }

        /* JADX WARN: Code duplicated, block: B:16:0x003e A[Catch: Exception -> 0x00fc, PHI: r12
          0x003e: PHI (r12v6 java.lang.String) = 
          (r12v5 java.lang.String)
          (r12v5 java.lang.String)
          (r12v5 java.lang.String)
          (r12v5 java.lang.String)
          (r12v17 java.lang.String)
         binds: [B:7:0x0016, B:9:0x0020, B:15:0x003b, B:11:0x002b, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x00fc, blocks: (B:6:0x0012, B:8:0x0018, B:15:0x003b, B:16:0x003e, B:18:0x0046, B:19:0x004a, B:21:0x004e, B:23:0x005a, B:26:0x0062, B:28:0x0068, B:30:0x0090, B:34:0x00da, B:10:0x0022, B:12:0x002d), top: B:46:0x0012, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:18:0x0046 A[Catch: Exception -> 0x00fc, TryCatch #0 {Exception -> 0x00fc, blocks: (B:6:0x0012, B:8:0x0018, B:15:0x003b, B:16:0x003e, B:18:0x0046, B:19:0x004a, B:21:0x004e, B:23:0x005a, B:26:0x0062, B:28:0x0068, B:30:0x0090, B:34:0x00da, B:10:0x0022, B:12:0x002d), top: B:46:0x0012, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x004e A[Catch: Exception -> 0x00fc, TryCatch #0 {Exception -> 0x00fc, blocks: (B:6:0x0012, B:8:0x0018, B:15:0x003b, B:16:0x003e, B:18:0x0046, B:19:0x004a, B:21:0x004e, B:23:0x005a, B:26:0x0062, B:28:0x0068, B:30:0x0090, B:34:0x00da, B:10:0x0022, B:12:0x002d), top: B:46:0x0012, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x005a A[Catch: Exception -> 0x00fc, TryCatch #0 {Exception -> 0x00fc, blocks: (B:6:0x0012, B:8:0x0018, B:15:0x003b, B:16:0x003e, B:18:0x0046, B:19:0x004a, B:21:0x004e, B:23:0x005a, B:26:0x0062, B:28:0x0068, B:30:0x0090, B:34:0x00da, B:10:0x0022, B:12:0x002d), top: B:46:0x0012, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x005f  */
        /* JADX WARN: Code duplicated, block: B:26:0x0062 A[Catch: Exception -> 0x00fc, TryCatch #0 {Exception -> 0x00fc, blocks: (B:6:0x0012, B:8:0x0018, B:15:0x003b, B:16:0x003e, B:18:0x0046, B:19:0x004a, B:21:0x004e, B:23:0x005a, B:26:0x0062, B:28:0x0068, B:30:0x0090, B:34:0x00da, B:10:0x0022, B:12:0x002d), top: B:46:0x0012, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0090 A[Catch: Exception -> 0x00fc, TRY_LEAVE, TryCatch #0 {Exception -> 0x00fc, blocks: (B:6:0x0012, B:8:0x0018, B:15:0x003b, B:16:0x003e, B:18:0x0046, B:19:0x004a, B:21:0x004e, B:23:0x005a, B:26:0x0062, B:28:0x0068, B:30:0x0090, B:34:0x00da, B:10:0x0022, B:12:0x002d), top: B:46:0x0012, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00cc A[Catch: Exception -> 0x00da, TRY_LEAVE, TryCatch #1 {Exception -> 0x00da, blocks: (B:31:0x00af, B:33:0x00cc), top: B:48:0x00af }] */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
        
            r12 = r11.f17765ej;
         */
        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo15756a(boolean z10) {
            String strM16488d;
            JSONObject jSONObject;
            JSONObject jSONObject2;
            Long lValueOf;
            int i10;
            ContentValues contentValues;
            if (z10 && strM16488d != null) {
                try {
                    if (strM16488d.contains("enc") && C3661n.m15948a().m15951b()) {
                        try {
                            JSONObject jSONObject3 = new JSONObject(strM16488d);
                            if (jSONObject3.has("enc")) {
                                strM16488d = C3661n.m15948a().m15950b(jSONObject3.getString("enc"));
                                if (strM16488d.contains("enc3")) {
                                    strM16488d = C3746h.m16488d(strM16488d);
                                }
                                if (this.f17186d) {
                                    jSONObject = new JSONObject(strM16488d);
                                    if (jSONObject.has("content")) {
                                        jSONObject2 = jSONObject.getJSONObject("content");
                                    } else {
                                        jSONObject2 = null;
                                    }
                                    if (jSONObject2 != null) {
                                        lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
                                        i10 = jSONObject2.getJSONObject("imo").getInt("mv");
                                        if (Jni.encode3(this.f17184b).longValue() == lValueOf.longValue()) {
                                            contentValues = new ContentValues();
                                            contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                            contentValues.put("hst", Integer.valueOf(i10));
                                            if (C3658k.this.f17179f.update("hstdata", contentValues, "id = \"" + lValueOf + "\"", null) <= 0) {
                                                contentValues.put("id", lValueOf);
                                                C3658k.this.f17179f.insert("hstdata", null, contentValues);
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putByteArray("mac", this.f17184b.getBytes());
                                            bundle.putInt("hotspot", i10);
                                            C3658k.this.m15919a(bundle);
                                        }
                                    }
                                }
                            } else {
                                if (strM16488d.contains("enc3")) {
                                    strM16488d = C3746h.m16488d(strM16488d);
                                }
                                if (this.f17186d) {
                                    jSONObject = new JSONObject(strM16488d);
                                    if (jSONObject.has("content")) {
                                        jSONObject2 = jSONObject.getJSONObject("content");
                                    } else {
                                        jSONObject2 = null;
                                    }
                                    if (jSONObject2 != null) {
                                        lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
                                        i10 = jSONObject2.getJSONObject("imo").getInt("mv");
                                        if (Jni.encode3(this.f17184b).longValue() == lValueOf.longValue()) {
                                            contentValues = new ContentValues();
                                            contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                            contentValues.put("hst", Integer.valueOf(i10));
                                            if (C3658k.this.f17179f.update("hstdata", contentValues, "id = \"" + lValueOf + "\"", null) <= 0) {
                                                contentValues.put("id", lValueOf);
                                                C3658k.this.f17179f.insert("hstdata", null, contentValues);
                                            }
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putByteArray("mac", this.f17184b.getBytes());
                                            bundle2.putInt("hotspot", i10);
                                            C3658k.this.m15919a(bundle2);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        if (strM16488d.contains("enc3")) {
                            strM16488d = C3746h.m16488d(strM16488d);
                        }
                        if (this.f17186d) {
                            jSONObject = new JSONObject(strM16488d);
                            if (jSONObject.has("content")) {
                                jSONObject2 = jSONObject.getJSONObject("content");
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 != null && jSONObject2.has("imo")) {
                                lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
                                i10 = jSONObject2.getJSONObject("imo").getInt("mv");
                                if (Jni.encode3(this.f17184b).longValue() == lValueOf.longValue()) {
                                    contentValues = new ContentValues();
                                    contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                    contentValues.put("hst", Integer.valueOf(i10));
                                    try {
                                        if (C3658k.this.f17179f.update("hstdata", contentValues, "id = \"" + lValueOf + "\"", null) <= 0) {
                                            contentValues.put("id", lValueOf);
                                            C3658k.this.f17179f.insert("hstdata", null, contentValues);
                                        }
                                    } catch (Exception unused) {
                                    }
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putByteArray("mac", this.f17184b.getBytes());
                                    bundle3.putInt("hotspot", i10);
                                    C3658k.this.m15919a(bundle3);
                                }
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
            } else if (this.f17186d) {
                C3658k.this.m15924f();
            }
            Map<String, Object> map = this.f17767el;
            if (map != null) {
                map.clear();
            }
            C3658k.this.f17180g = false;
        }

        /* JADX INFO: renamed from: a */
        public void m15930a(String str, String str2) {
            if (C3658k.this.f17180g) {
                return;
            }
            C3658k.this.f17180g = true;
            this.f17184b = str;
            if (C3661n.m15948a().m15951b()) {
                this.f17185c = str2 + "&enc=2";
            } else {
                this.f17185c = str2;
            }
            ExecutorService executorServiceM16083c = C3671x.m16081a().m16083c();
            if (executorServiceM16083c != null) {
                m16458a(executorServiceM16083c, C3742d.f17733e);
            } else {
                m16460b(C3742d.f17733e);
            }
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15754a() {
            this.f17764ei = 1;
            String strM16367q = C3718f.m16318a().m16367q();
            if (strM16367q != null) {
                this.f17773er = Jni.encodeTp4(strM16367q);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f17185c);
            this.f17185c = null;
            this.f17767el.put("bloc", strEncodeTp4);
        }
    }
}
