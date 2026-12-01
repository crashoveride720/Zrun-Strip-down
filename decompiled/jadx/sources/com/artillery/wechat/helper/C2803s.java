package com.artillery.wechat.helper;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import ao.C1301a;
import com.artillery.wechat.helper.C2803s;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.C2923a0;
import com.jieli.watchtool.tool.upgrade.OTAManager;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import jo.C15098b;
import jo.C15099c;
import p687vo.C19605c;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.artillery.wechat.helper.s */
/* JADX INFO: loaded from: classes.dex */
public final class C2803s {

    /* JADX INFO: renamed from: a */
    public static final C2803s f13462a = new C2803s();

    /* JADX INFO: renamed from: com.artillery.wechat.helper.s$a */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C1301a.m6936a(((File) obj).getName(), ((File) obj2).getName());
        }
    }

    /* JADX INFO: renamed from: a */
    public final C2801r m12416a(Context context, List list, long j10) throws IOException {
        context.getClass();
        list.getClass();
        File file = new File(context.getCacheDir(), "wechat_sdk_log_exports");
        if (!file.exists() && !file.mkdirs()) {
            C2923a0.m12816a("无法创建日志导出目录");
            return null;
        }
        if (!file.isDirectory()) {
            C2923a0.m12816a("日志导出路径不是目录");
            return null;
        }
        m12418a(file, j10);
        String str = new SimpleDateFormat("yyyyMMdd-HHmmss-SSS", Locale.US).format(new Date(j10));
        String string = UUID.randomUUID().toString();
        string.getClass();
        File file2 = new File(file, "WeChatSDK-logs-" + str + "-" + C19618i0.m93942u1(string, 8) + OTAManager.OTA_ZIP_SUFFIX);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((File) obj).isFile()) {
                arrayList.add(obj);
            }
        }
        List listM97555u0 = C20771a0.m97555u0(arrayList, new a());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file2)));
            try {
                C2803s c2803s = f13462a;
                c2803s.m12419a(zipOutputStream, "export_info.txt", c2803s.m12417a(context, listM97555u0.size(), j10), j10);
                int i10 = 0;
                for (Object obj2 : listM97555u0) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C20803r.m97734u();
                    }
                    File file3 = (File) obj2;
                    String name = file3.getName();
                    name.getClass();
                    String strM93976h = new C19626o("[^A-Za-z0-9._-]").m93976h(name, JNISearchConst.LAYER_ID_DIVIDER);
                    ZipEntry zipEntry = new ZipEntry("logs/" + C19614g0.m93933x0(String.valueOf(i10), 2, '0') + "-" + strM93976h);
                    zipEntry.setTime(file3.lastModified());
                    zipOutputStream.putNextEntry(zipEntry);
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file3), 8192);
                    try {
                        C15098b.m78091b(bufferedInputStream, zipOutputStream, 0, 2, null);
                        C15099c.m78093a(bufferedInputStream, null);
                        zipOutputStream.closeEntry();
                        i10 = i11;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C15099c.m78093a(bufferedInputStream, th2);
                            throw th3;
                        }
                    }
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(zipOutputStream, null);
                if (file2.isFile() && file2.length() != 0) {
                    return new C2801r(file2, listM97555u0.size());
                }
                C2923a0.m12816a("日志压缩包生成失败");
                return null;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    C15099c.m78093a(zipOutputStream, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            file2.delete();
            throw th6;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2801r m12414a(C2803s c2803s, Context context, List list, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = System.currentTimeMillis();
        }
        return c2803s.m12416a(context, list, j10);
    }

    /* JADX INFO: renamed from: a */
    public final void m12419a(ZipOutputStream zipOutputStream, String str, String str2, long j10) throws IOException {
        ZipEntry zipEntry = new ZipEntry(str);
        zipEntry.setTime(j10);
        zipOutputStream.putNextEntry(zipEntry);
        byte[] bytes = str2.getBytes(C19605c.f98122b);
        bytes.getClass();
        zipOutputStream.write(bytes);
        zipOutputStream.closeEntry();
    }

    /* JADX INFO: renamed from: a */
    public final String m12417a(Context context, int i10, long j10) {
        Object objM95611b;
        Object objValueOf;
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(context.getPackageManager().getPackageInfo(context.getPackageName(), 0));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = null;
        }
        PackageInfo packageInfo = (PackageInfo) objM95611b;
        if (packageInfo != null) {
            objValueOf = Long.valueOf(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
        } else {
            objValueOf = null;
        }
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS Z", Locale.US).format(new Date(j10));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("exportedAt=" + str);
        sb2.append("\nsdkVersion=WX_1.0.0.65_mlt\n");
        sb2.append("packageName=" + context.getPackageName());
        sb2.append('\n');
        String str2 = packageInfo != null ? packageInfo.versionName : null;
        if (str2 == null) {
            str2 = "";
        }
        sb2.append("appVersionName=".concat(str2));
        sb2.append('\n');
        if (objValueOf == null) {
            objValueOf = "";
        }
        sb2.append("appVersionCode=" + objValueOf);
        sb2.append('\n');
        sb2.append("androidVersion=" + Build.VERSION.RELEASE);
        sb2.append('\n');
        sb2.append("androidSdk=" + Build.VERSION.SDK_INT);
        sb2.append('\n');
        sb2.append("device=" + Build.MANUFACTURER + " " + Build.MODEL);
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder("logFileCount=");
        sb3.append(i10);
        sb2.append(sb3.toString());
        sb2.append('\n');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m12418a(File file, long j10) {
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: i8.f0
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return C2803s.m12415a(file2);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file2 : fileArrListFiles) {
            if (j10 - file2.lastModified() > 259200000) {
                file2.delete();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m12415a(File file) {
        if (file.isFile()) {
            String name = file.getName();
            name.getClass();
            if (C19606c0.m93828U(name, "WeChatSDK-logs-", false, 2, null)) {
                String name2 = file.getName();
                name2.getClass();
                if (C19606c0.m93814G(name2, OTAManager.OTA_ZIP_SUFFIX, false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }
}
