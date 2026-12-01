package com.baidu.navisdk.module.carlogo.datas;

import android.text.TextUtils;
import com.baidu.navisdk.module.carlogo.C5007a;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.LogUtil;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.datas.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5014c extends C5015d {

    /* JADX INFO: renamed from: n */
    public int f23978n;

    /* JADX INFO: renamed from: o */
    public String f23979o;

    /* JADX INFO: renamed from: p */
    public int f23980p = 2;

    /* JADX INFO: renamed from: q */
    public int f23981q = 0;

    /* JADX INFO: renamed from: a */
    public boolean m23024a(JSONObject jSONObject, boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDModel", "handleData: " + jSONObject + ", isRecommend:" + z10);
        }
        if (jSONObject == null) {
            return false;
        }
        boolean zM23033a = m23033a(jSONObject);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDModel", "handleData: " + zM23033a);
        }
        if (!zM23033a) {
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDModel", "handleData: " + super.toString());
        }
        if (!m23036d()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("ThreeDModel", "handleData !isValid() ");
            }
            return false;
        }
        if (z10) {
            this.f23987f = true;
        }
        String strM22923d = C5007a.m22923d(this.f23990i, "");
        if (TextUtils.isEmpty(strM22923d)) {
            this.f23980p = 2;
            this.f23979o = null;
        } else {
            this.f23980p = 1;
            this.f23979o = strM22923d;
            m23030j();
        }
        this.f23978n = m23031a();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public String m23025e() {
        C5012a[] c5012aArr = this.f23994m;
        String str = null;
        if (c5012aArr == null || c5012aArr.length == 0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("ThreeDModel", "getClickedConfigName gifArrays == null ");
            }
            return null;
        }
        for (C5012a c5012a : c5012aArr) {
            if (c5012a != null && c5012a.f23971c == this.f23978n) {
                str = c5012a.f23973e;
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDModel", "getClickedConfigName: " + str);
        }
        return str;
    }

    /* JADX INFO: renamed from: f */
    public String m23026f() {
        return m23032a(this.f23978n);
    }

    /* JADX INFO: renamed from: g */
    public boolean m23027g() {
        return this.f23980p == 1;
    }

    /* JADX INFO: renamed from: h */
    public boolean m23028h() {
        return this.f23980p == 3;
    }

    /* JADX INFO: renamed from: i */
    public boolean m23029i() {
        if (this.f23987f) {
            return !m23035c() || m23034b() == this.f23978n;
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public void m23030j() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDModel", "updateDownloadedGifPath: " + this.f23994m);
        }
        C5012a[] c5012aArr = this.f23994m;
        if (c5012aArr == null) {
            return;
        }
        for (C5012a c5012a : c5012aArr) {
            if (c5012a != null) {
                if (c5012a.f23969a.contains(this.f23979o)) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("ThreeDModel", "updateDownloadedGifPath gifPath had contains unzipFilePath");
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f23979o);
                String str = File.separator;
                sb2.append(str);
                sb2.append(c5012a.f23969a);
                c5012a.f23969a = sb2.toString();
                c5012a.f23970b = this.f23979o + str + c5012a.f23970b;
            }
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.datas.C5015d
    public String toString() {
        return "ThreeDModel{originalModel=" + super.toString() + ", userClickedColorValue=" + this.f23978n + ", unzipFilePath='" + this.f23979o + "', downloadStatus=" + this.f23980p + ", downloadProgress=" + this.f23981q + '}';
    }

    /* JADX INFO: renamed from: a */
    public String m23023a(boolean z10) {
        C5012a[] c5012aArr;
        C5012a c5012a;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDModel", "getCurrentGifUrl isDay: " + z10);
        }
        if (TextUtils.isEmpty(this.f23979o) || this.f23980p != 1 || (c5012aArr = this.f23994m) == null || c5012aArr.length == 0) {
            return z10 ? this.f23992k : this.f23993l;
        }
        int length = c5012aArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                c5012a = null;
                break;
            }
            c5012a = c5012aArr[i10];
            if (c5012a != null && c5012a.f23971c == this.f23978n) {
                break;
            }
            i10++;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDModel", "getCurrentGifUrl: " + c5012a);
        }
        if (c5012a == null) {
            return z10 ? this.f23992k : this.f23993l;
        }
        if (z10) {
            return c5012a.f23969a;
        }
        if (!TextUtils.isEmpty(c5012a.f23970b) && C7294v.m38316c(c5012a.f23970b)) {
            return c5012a.f23970b;
        }
        return c5012a.f23969a;
    }
}
