package com.jieli.jl_fatfs.tool;

import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_fatfs.model.PackFileInfo;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class PackResFormat {

    /* JADX INFO: renamed from: b */
    public static final String f64819b = "PackResFormat";

    /* JADX INFO: renamed from: a */
    public volatile long f64820a;

    static {
        try {
            System.loadLibrary("jl_pack_format");
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public PackResFormat() {
        this.f64820a = 0L;
        this.f64820a = libInit();
        if (this.f64820a != 0) {
            return;
        }
        C3552j.m15396a("init lib failed.");
        throw null;
    }

    public void destroy() {
        libDestroy(this.f64820a);
        this.f64820a = 0L;
    }

    public native byte[] getFileData(long j10, String str);

    public byte[] getFileData(byte[] bArr, String str) {
        ArrayList<PackFileInfo> arrayListUncompressPackDataFile = uncompressPackDataFile(bArr);
        if (arrayListUncompressPackDataFile == null || arrayListUncompressPackDataFile.isEmpty()) {
            JL_Log.m62987e(f64819b, "getFileData", "Did not extract the file.");
            return null;
        }
        JL_Log.m62990i(f64819b, "getFileData", RcspUtil.formatString("========= Unzip file :[%d], target : %s =========", Integer.valueOf(arrayListUncompressPackDataFile.size()), str));
        int size = arrayListUncompressPackDataFile.size();
        int i10 = 0;
        while (i10 < size) {
            PackFileInfo packFileInfo = arrayListUncompressPackDataFile.get(i10);
            i10++;
            JL_Log.m62984d(f64819b, "getFileData", packFileInfo.toString());
        }
        JL_Log.m62990i(f64819b, "getFileData", "================= Unzip file End ===============");
        return getFileData(str);
    }

    public native void libDestroy(long j10);

    public native long libInit();

    public native ArrayList<PackFileInfo> uncompressData(long j10, byte[] bArr);

    public ArrayList<PackFileInfo> uncompressPackDataFile(byte[] bArr) {
        return uncompressData(this.f64820a, bArr);
    }

    public byte[] getFileData(String str) {
        return getFileData(this.f64820a, str);
    }
}
