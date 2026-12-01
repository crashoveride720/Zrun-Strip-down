package com.baidu.navisdk.util.drivertool;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7317d {

    /* JADX INFO: renamed from: a */
    public static boolean f34946a = true;

    /* JADX INFO: renamed from: b */
    public static boolean f34947b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f34948c = false;

    /* JADX INFO: renamed from: d */
    public static boolean f34949d = false;

    /* JADX INFO: renamed from: e */
    public static boolean f34950e = false;

    /* JADX INFO: renamed from: f */
    public static int f34951f;

    /* JADX INFO: renamed from: g */
    public static long f34952g;

    /* JADX WARN: Code duplicated, block: B:30:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: a */
    public static File m38465a(String str, int i10, int i11) throws Throwable {
        IOException e10;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = m38463a(options, i10, i11);
        LogUtil.m37974e("drivingTool", "sample size is " + options.inSampleSize);
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 40, byteArrayOutputStream);
        ?? sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("-compress");
        File file = new File(sb2.toString());
        ?? r10 = 0;
        try {
            try {
                try {
                    sb2 = new FileOutputStream(file);
                    try {
                        sb2.write(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.toByteArray().length);
                        sb2.flush();
                        sb2.close();
                        return file;
                    } catch (IOException e11) {
                        e10 = e11;
                        e10.printStackTrace();
                        if (sb2 != 0) {
                            sb2.close();
                        }
                        return file;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r10 = sb2;
                    if (r10 != 0) {
                        try {
                            r10.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e13) {
                sb2 = 0;
                e10 = e13;
            } catch (Throwable th3) {
                th = th3;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (IOException e14) {
            e14.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m38473b(int i10) {
        return m38477d() + File.separator + m38466a(i10);
    }

    /* JADX INFO: renamed from: c */
    public static String m38476c(int i10) {
        if (i10 == 3 || i10 == 2) {
            return ".png";
        }
        if (i10 == 1) {
            return ".mp4";
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static String m38477d() {
        File file = new File(C7285q0.m38240j().m38247c() + File.separator + "DrivingTool");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: e */
    public static String m38478e() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(C7255b0.m37988b());
        stringBuffer.append("-");
        stringBuffer.append(C7315b.m38433n().f34888B);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: f */
    public static void m38479f() {
        Map<String, String> map;
        String key;
        String str = C7315b.m38433n().f34911p;
        if (TextUtils.isEmpty(str) || (map = C7315b.m38433n().f34907l) == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue().equals(str)) {
                key = entry.getKey();
                BNSettingManager.setLastDrivingInfo(str + SystemInfoUtil.COMMA + key);
                LogUtil.m37974e("drivingTool", "taskid ,taskname " + str + ", " + key);
            }
        }
        key = null;
        BNSettingManager.setLastDrivingInfo(str + SystemInfoUtil.COMMA + key);
        LogUtil.m37974e("drivingTool", "taskid ,taskname " + str + ", " + key);
    }

    /* JADX INFO: renamed from: c */
    public static String m38475c() {
        return C7316c.f34938a.format(new Date(f34952g));
    }

    /* JADX INFO: renamed from: b */
    public static int m38472b() {
        return (C7318e.m38488l().f34958c == 1 || C7318e.m38488l().f34958c == 2) ? 2 : 1;
    }

    /* JADX INFO: renamed from: b */
    public static void m38474b(String str) {
        TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), str);
    }

    /* JADX INFO: renamed from: a */
    public static void m38470a(boolean z10) {
        f34949d = z10;
        f34950e = z10;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m38464a(Bitmap bitmap, String str, String str2, Object obj) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint(BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED);
        if (obj != null) {
            paint.setTextSize(8.0f);
        } else {
            paint.setTextSize(30.0f);
        }
        paint.setColor(-256);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setShadowLayer(3.0f, 1.0f, 1.0f, -65536);
        double d10 = height;
        canvas.drawText(str, width / 10, (float) (0.7d * d10), paint);
        canvas.drawText(str2, width / 8, (float) (d10 * 0.9d), paint);
        canvas.save();
        canvas.restore();
        return bitmap;
    }

    /* JADX INFO: renamed from: a */
    public static String m38467a(long j10) {
        return C7316c.f34938a.format(new Date(j10)).replaceAll(SystemInfoUtil.COLON, "").replace(" ", "-");
    }

    /* JADX INFO: renamed from: a */
    public static String m38466a(int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        if (i10 == 3) {
            stringBuffer.append("JP-");
        } else if (i10 == 2) {
            stringBuffer.append("ZP-");
        } else if (i10 == 1) {
            stringBuffer.append("LX-");
        }
        stringBuffer.append(C7315b.m38433n().f34919x);
        stringBuffer.append("-");
        stringBuffer.append(m38467a(Long.parseLong(C7315b.m38433n().m38454h().f34986l)));
        C7315b.m38433n().f34917v = stringBuffer.toString();
        String strM38476c = m38476c(i10);
        if (strM38476c != null) {
            stringBuffer.append(strM38476c);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m38469a(String str) {
        if (BNSettingManager.isShowJavaLog()) {
            String str2 = m38477d() + File.separator + "dtLog.txt";
            String str3 = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss", Locale.getDefault()).format(new Date()) + " " + m38468a("drivingTool", str, new Throwable().getStackTrace()[1]) + "\r\n";
            try {
                FileWriter fileWriter = new FileWriter(str2, true);
                fileWriter.write(str3);
                fileWriter.flush();
                fileWriter.close();
            } catch (IOException e10) {
                LogUtil.m37974e("", e10.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m38468a(String str, String str2, StackTraceElement stackTraceElement) {
        return ("[" + str + "]-" + stackTraceElement.getFileName() + "(" + stackTraceElement.getLineNumber() + "): ") + str2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38471a() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a == null) {
            return false;
        }
        if (C7257c0.m38017d(contextM20959a)) {
            if (C7315b.m38433n().f34918w.booleanValue()) {
                if (!C7255b0.m38006t()) {
                    return true;
                }
                m38474b("请在导航前设置");
                return false;
            }
            m38474b("请登录后再试");
            return false;
        }
        m38474b("请开启网络后再试");
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static int m38463a(BitmapFactory.Options options, int i10, int i11) {
        int i12 = options.outHeight;
        int i13 = options.outWidth;
        if (i12 <= i11 && i13 <= i10) {
            return 1;
        }
        int iRound = Math.round(i12 / i11);
        int iRound2 = Math.round(i13 / i10);
        return iRound < iRound2 ? iRound : iRound2;
    }
}
