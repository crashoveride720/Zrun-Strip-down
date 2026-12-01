package com.baidu.navisdk.util.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.ccg.C11902a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.q0 */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"NewApi"})
public class C7285q0 {

    /* JADX INFO: renamed from: j */
    public static String f34819j = "BaiduNavi";

    /* JADX INFO: renamed from: k */
    private static String f34820k;

    /* JADX INFO: renamed from: a */
    String f34821a;

    /* JADX INFO: renamed from: b */
    String f34822b;

    /* JADX INFO: renamed from: c */
    private String f34823c;

    /* JADX INFO: renamed from: d */
    private String f34824d;

    /* JADX INFO: renamed from: e */
    private String f34825e;

    /* JADX INFO: renamed from: f */
    private String f34826f;

    /* JADX INFO: renamed from: g */
    private String f34827g;

    /* JADX INFO: renamed from: h */
    private String f34828h;

    /* JADX INFO: renamed from: i */
    private Context f34829i;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.q0$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C7285q0 f34830a = new C7285q0();
    }

    private C7285q0() {
        this.f34821a = "";
        this.f34822b = "";
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e0 A[LOOP:0: B:58:0x00da->B:60:0x00e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e4 A[EDGE_INSN: B:76:0x00e4->B:61:0x00e4 BREAK  A[LOOP:0: B:58:0x00da->B:60:0x00e0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private void m38235a(AssetManager assetManager, String str) throws Exception {
        boolean z10;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        int i10;
        RandomAccessFile randomAccessFile;
        InputStream inputStreamOpen2;
        boolean z11;
        int i11;
        boolean z12;
        String str2 = m38247c() + WatchConstant.FAT_FS_ROOT + str;
        File file = new File(str2);
        boolean z13 = true;
        if (file.exists()) {
            InputStream inputStream = null;
            inputStream = null;
            inputStream = null;
            InputStream inputStream2 = null;
            try {
                try {
                    randomAccessFile = new RandomAccessFile(str2, "r");
                    try {
                        byte[] bArr2 = new byte[24];
                        randomAccessFile.read(bArr2, 0, 24);
                        String str3 = new String(bArr2, "UTF-8");
                        String strSubstring = !TextUtils.isEmpty(str3) ? str3.substring(str3.indexOf(SystemInfoUtil.COLON) + 1, str3.indexOf(SystemInfoUtil.COMMA)) : null;
                        int i12 = -1;
                        try {
                            if (!TextUtils.isEmpty(strSubstring)) {
                                i12 = Integer.parseInt(strSubstring);
                            }
                        } catch (Exception unused) {
                        }
                        inputStreamOpen2 = assetManager.open(str);
                        try {
                            try {
                                byte[] bArr3 = new byte[24];
                                inputStreamOpen2.read(bArr3, 0, 24);
                                String str4 = new String(bArr3, "UTF-8");
                                try {
                                    i11 = Integer.parseInt(str4.length() > 0 ? str4.substring(str4.indexOf(SystemInfoUtil.COLON) + 1, str4.indexOf(SystemInfoUtil.COMMA)) : null);
                                } catch (Exception unused2) {
                                    i11 = -2;
                                }
                                if (i12 == i11) {
                                    z12 = false;
                                    z13 = false;
                                } else {
                                    z12 = true;
                                }
                                randomAccessFile.close();
                                z11 = z12;
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = inputStreamOpen2;
                                randomAccessFile.close();
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            inputStream2 = inputStreamOpen2;
                            LogUtil.m37974e("", e.toString());
                            randomAccessFile.close();
                            if (inputStream2 != null) {
                                inputStreamOpen2 = inputStream2;
                                z11 = false;
                            } else {
                                z10 = false;
                            }
                            if (z13) {
                                file.delete();
                            }
                            if (z13) {
                                file.createNewFile();
                                inputStreamOpen = assetManager.open(str);
                                fileOutputStream = new FileOutputStream(file);
                                bArr = new byte[BmLocated.HALF_RIGHT_BOTTOM];
                                while (true) {
                                    i10 = inputStreamOpen.read(bArr);
                                    if (i10 > 0) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, i10);
                                    }
                                }
                                inputStreamOpen.close();
                                fileOutputStream.close();
                                if (z10) {
                                    m38239i();
                                }
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e12) {
                e = e12;
                randomAccessFile = null;
            } catch (Throwable th4) {
                th = th4;
                randomAccessFile = null;
            }
            inputStreamOpen2.close();
            z10 = z11;
            if (z13) {
                file.delete();
            }
        } else {
            z10 = false;
        }
        if (z13) {
            file.createNewFile();
            inputStreamOpen = assetManager.open(str);
            fileOutputStream = new FileOutputStream(file);
            bArr = new byte[BmLocated.HALF_RIGHT_BOTTOM];
            while (true) {
                i10 = inputStreamOpen.read(bArr);
                if (i10 > 0) {
                    break;
                    break;
                }
                fileOutputStream.write(bArr, 0, i10);
            }
            inputStreamOpen.close();
            fileOutputStream.close();
            if (z10) {
                m38239i();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m38236b(AssetManager assetManager) throws Exception {
        m38235a(assetManager, "naviDataCfg.dat");
        m38235a(assetManager, "naviDataCfg_i18n.dat");
    }

    /* JADX INFO: renamed from: c */
    private void m38237c(String str) {
        try {
            if (new File(str).exists()) {
                File file = new File(str + File.separator + ".nomedia");
                if (file.exists()) {
                    return;
                }
                file.createNewFile();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private void m38238d(String str) {
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* JADX INFO: renamed from: i */
    private void m38239i() {
        if (this.f34829i == null) {
            return;
        }
        LogUtil.m37974e("SysOSAPI", "BNDownloadUIManager: isFirstShow checkDataVerNotMatch");
        C7269i0.m38129a(this.f34829i).m38144b("SP_KEY_SHOW_TOAST_FOR_LINKID", true);
    }

    /* JADX INFO: renamed from: j */
    public static C7285q0 m38240j() {
        return b.f34830a;
    }

    /* JADX INFO: renamed from: e */
    public String m38249e() {
        return this.f34826f;
    }

    /* JADX INFO: renamed from: f */
    public String m38250f() {
        return this.f34825e;
    }

    /* JADX INFO: renamed from: g */
    public void m38251g() {
        Context context = this.f34829i;
        if (context == null) {
            return;
        }
        try {
            AssetManager assets = context.getResources().getAssets();
            m38236b(assets);
            m38234a(assets);
        } catch (Exception e10) {
            LogUtil.m37974e("", e10.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    public Bundle m38252h() {
        Bundle bundle = new Bundle();
        bundle.putString(C11807bt.f67115w, "");
        bundle.putString("resid", "01");
        bundle.putString("channel", C7261e0.f34697g);
        bundle.putString("glr", this.f34821a);
        bundle.putString("glv", this.f34822b);
        bundle.putString("mb", C7261e0.f34691a);
        bundle.putString("sv", C7261e0.f34693c);
        bundle.putString(C11807bt.f67116x, C7261e0.f34692b);
        bundle.putInt("dpi_x", ScreenUtil.getInstance().getDPI());
        bundle.putInt("dpi_y", ScreenUtil.getInstance().getDPI());
        bundle.putString("net", C7257c0.m38014b(this.f34829i));
        bundle.putString("imrand", C7261e0.m38056f());
        bundle.putByteArray(C11902a.f67839x, C7261e0.m38061h());
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public void m38246b(String str) {
        f34820k = str;
    }

    /* JADX INFO: renamed from: b */
    public String m38245b() {
        return this.f34827g;
    }

    /* JADX INFO: renamed from: d */
    public String m38248d() {
        return f34820k;
    }

    /* JADX INFO: renamed from: c */
    public String m38247c() {
        return this.f34828h;
    }

    /* JADX INFO: renamed from: a */
    public void m38242a(Context context) {
        this.f34823c = context.getFilesDir().getAbsolutePath() + "/nmap";
        this.f34824d = context.getFilesDir().getAbsolutePath();
        this.f34825e = context.getCacheDir().getAbsolutePath();
        m38238d(this.f34823c);
        m38238d(this.f34824d);
        m38238d(this.f34825e);
    }

    /* JADX INFO: renamed from: a */
    public void m38244a(String str) {
        this.f34826f = str;
        String str2 = f34820k;
        if (str2 != null && !TextUtils.isEmpty(str2)) {
            f34819j = f34820k + "/bnav";
        }
        String str3 = str + WatchConstant.FAT_FS_ROOT + f34819j;
        m38238d(str3);
        m38237c(str3);
        this.f34828h = str3;
        String str4 = this.f34828h + "/cache";
        this.f34827g = str4;
        m38238d(str4);
    }

    /* JADX INFO: renamed from: a */
    public void m38243a(Context context, String str, String str2) {
        this.f34829i = context;
        m38242a(context);
        m38246b(str2);
        m38244a(str);
        SDKDebugFileUtil.setSDCardPath(m38247c());
        SDKDebugFileUtil.setModuleFileName(m38241a());
    }

    /* JADX INFO: renamed from: a */
    private void m38234a(AssetManager assetManager) throws Exception {
        File file = new File(m38247c());
        if (!file.exists()) {
            file.mkdirs();
            LogUtil.m37974e("SysOSAPI", " init root path");
        }
        try {
            File file2 = new File(m38247c() + "/navi/pub");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            String[] strArr = {"catalog.dat", "district.dat", "guidance_polyphone.dat", "rg.tpl"};
            String[] strArr2 = {"/navi/pub/catalog.dat", "/navi/pub/district.dat", "/navi/pub/guidance_polyphone.dat", "/navi/pub/rg.tpl"};
            long jM38040a = C7261e0.m38040a();
            for (int i10 = 0; i10 < 4; i10++) {
                InputStream inputStreamOpen = assetManager.open(strArr[i10]);
                long jAvailable = inputStreamOpen.available();
                File file3 = new File(m38247c() + strArr2[i10]);
                if (file3.exists() && file3.lastModified() > jM38040a && jAvailable == file3.length()) {
                    inputStreamOpen.close();
                } else {
                    byte[] bArr = new byte[(int) jAvailable];
                    inputStreamOpen.read(bArr);
                    inputStreamOpen.close();
                    if (file3.exists()) {
                        file3.delete();
                    }
                    file3.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                }
            }
        } catch (Exception e10) {
            LogUtil.m37974e("", e10.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public String m38241a() {
        return this.f34824d;
    }
}
