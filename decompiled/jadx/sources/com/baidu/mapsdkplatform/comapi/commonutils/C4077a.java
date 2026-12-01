package com.baidu.mapsdkplatform.comapi.commonutils;

import android.text.TextUtils;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.engine.NAEngine;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4077a {

    /* JADX INFO: renamed from: a */
    private static boolean f20302a = true;

    /* JADX INFO: renamed from: b */
    private static boolean f20303b = false;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f20304a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f20305b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f20306c;

        public a(c cVar, String str, String str2) {
            this.f20304a = cVar;
            this.f20305b = str;
            this.f20306c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NAEngine.m42472a(this.f20304a.ordinal(), this.f20305b, this.f20306c);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.a$b */
    public enum b {
        eMonitorConsole(1),
        eMonitorNative(2),
        eMonitorNet(4);


        /* JADX INFO: renamed from: e */
        private int f20312e;

        b(int i10) {
            this.f20312e = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m17518a() {
            return this.f20312e;
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.a$c */
    public enum c {
        eNone,
        eMonitorVerbose,
        eMonitorDebug,
        eMonitorInfo,
        eMonitorWarn,
        eMonitorError,
        eMonitorRealTime
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.a$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private static final C4077a f20321a = new C4077a(null);
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.a$e */
    public enum e {
        SDK_MAP,
        Net,
        Engine
    }

    public /* synthetic */ C4077a(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    private void m17513a(c cVar, String str, String str2) {
        if (f20302a) {
            MapTaskManager.getSingleThreadPool().submit(new a(cVar, str, str2));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m17514d() {
        NAEngine.m42475a(new String[]{e.SDK_MAP.name(), e.Engine.name()});
    }

    /* JADX INFO: renamed from: b */
    public void m17516b() {
        boolean zIsMapLogEnable = OpenLogUtil.isMapLogEnable();
        f20302a = zIsMapLogEnable;
        if (!zIsMapLogEnable || f20303b) {
            return;
        }
        String mapLogFilePath = OpenLogUtil.getMapLogFilePath();
        if (TextUtils.isEmpty(mapLogFilePath)) {
            mapLogFilePath = SysOSUtil.getInstance().getExternalFilesDir();
        }
        NAEngine.m42474a(false);
        NAEngine.m42473a(mapLogFilePath);
        NAEngine.m42477b(b.eMonitorNative.m17518a());
        NAEngine.m42471a(c.eMonitorError.ordinal());
        m17514d();
        NAEngine.m42474a(true);
        f20303b = true;
    }

    /* JADX INFO: renamed from: c */
    public void m17517c() {
        if (f20302a && f20303b) {
            f20303b = false;
            f20302a = false;
            NAEngine.m42474a(false);
        }
    }

    private C4077a() {
    }

    /* JADX INFO: renamed from: a */
    public void m17515a(String str) {
        m17513a(c.eMonitorRealTime, e.SDK_MAP.name(), str);
    }

    /* JADX INFO: renamed from: a */
    public static C4077a m17512a() {
        return d.f20321a;
    }
}
