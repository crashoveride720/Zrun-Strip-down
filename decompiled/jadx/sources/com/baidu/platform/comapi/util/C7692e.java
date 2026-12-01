package com.baidu.platform.comapi.util;

import android.os.Build;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p233vi.VIContext;
import com.baidu.platform.comjni.map.commonmemcache.NACommonMemCache;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;

/* JADX INFO: renamed from: com.baidu.platform.comapi.util.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7692e {

    /* JADX INFO: renamed from: a */
    private static NACommonMemCache f37268a = new NACommonMemCache();

    /* JADX INFO: renamed from: a */
    public static void m40981a() {
        m40983c();
    }

    /* JADX INFO: renamed from: b */
    public static NACommonMemCache m40982b() {
        return f37268a;
    }

    /* JADX INFO: renamed from: c */
    private static void m40983c() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        f37268a.m42501b(SyncSysInfo.initPhoneInfo());
        m40984d();
        jsonBuilder.reset();
        jsonBuilder.object();
        jsonBuilder.putStringValue("cuid", SyncSysInfo.getCid());
        jsonBuilder.putStringValue("app", "1");
        jsonBuilder.putStringValue("path", VIContext.getContext().getCacheDir().getAbsolutePath() + WatchConstant.FAT_FS_ROOT);
        jsonBuilder.putStringValue("domain", "");
        jsonBuilder.endObject();
        f37268a.m42502b("longlink", jsonBuilder.getJson());
    }

    /* JADX INFO: renamed from: d */
    public static void m40984d() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        jsonBuilder.key("sw").value(SysOSUtil.getInstance().getScreenWidth());
        jsonBuilder.key("sh").value(SysOSUtil.getInstance().getScreenHeight());
        jsonBuilder.putStringValue("ver", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        jsonBuilder.putStringValue("pd", "mapsdk");
        jsonBuilder.putStringValue(C11807bt.f67116x, HttpConstants.OS_TYPE_VALUE);
        jsonBuilder.putStringValue("sv", SyncSysInfo.getSoftWareVer());
        jsonBuilder.putStringValue("ov", AnalyticsConstants.SDK_TYPE + Build.VERSION.SDK_INT);
        jsonBuilder.putStringValue("cuid", SyncSysInfo.getCid());
        jsonBuilder.putStringValue("ch", "mapsdk");
        jsonBuilder.putStringValue("channel", "mapsdk");
        jsonBuilder.putStringValue("mb", SyncSysInfo.getPhoneType());
        jsonBuilder.putStringValue("path", SysOSUtil.getInstance().getExternalFilesDir());
        jsonBuilder.endObject();
        f37268a.m42502b("logstatistics", jsonBuilder.getJson());
    }
}
