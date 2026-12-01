package com.efs.sdk.p249pa;

import android.content.Context;
import android.util.Log;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.p249pa.config.ConfigManager;
import com.efs.sdk.p249pa.config.IEfsReporter;
import com.efs.sdk.p249pa.config.PackageLevel;
import com.efs.sdk.p249pa.p250a.C8490c;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class PAFactory {
    private static final long DEFAULT_TIME_OUT_TIME = 2000;
    private static final long INVALID_TIME_OUT_TIME = 0;
    private static final long MAX_TIME_OUT_TIME = 4000;
    private static final String TAG = "pafactory";
    static final ThreadLocal<InterfaceC8485PA> sThreadLocal = new ThreadLocal<>();
    private ConfigManager mConfigManager;
    private Context mContext;
    private HashMap<String, String> mExtend;
    private IPaClient mPaClient;
    private EfsReporter mReporter;
    private IEfsReporter mReporterFactory;
    private String mSerial;
    private String mSver;
    private long mTimeOutTime;
    private PATraceListener mTraceListener;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private PackageLevel f41331a;

        /* JADX INFO: renamed from: b */
        private IEfsReporter f41332b;

        /* JADX INFO: renamed from: c */
        private boolean f41333c;

        /* JADX INFO: renamed from: d */
        private Context f41334d;

        /* JADX INFO: renamed from: e */
        private String f41335e;

        /* JADX INFO: renamed from: f */
        private HashMap<String, String> f41336f;

        /* JADX INFO: renamed from: g */
        private String f41337g;

        /* JADX INFO: renamed from: h */
        private long f41338h = PAFactory.DEFAULT_TIME_OUT_TIME;

        /* JADX INFO: renamed from: i */
        private PATraceListener f41339i;

        /* JADX INFO: renamed from: j */
        private IPaClient f41340j;

        public Builder(Context context, IEfsReporter iEfsReporter) {
            if (context == null) {
                C3552j.m15396a("context Should Not null");
                throw null;
            }
            if (iEfsReporter == null) {
                C3552j.m15396a("reporter Should Not Empty");
                throw null;
            }
            this.f41332b = iEfsReporter;
            this.f41334d = context;
        }

        public PAFactory build() {
            if (this.f41331a != null) {
                return new PAFactory(this.f41334d, this.f41331a, this.f41332b, this.f41333c, this.f41335e, this.f41336f, this.f41337g, this.f41338h, this.f41339i, this.f41340j);
            }
            throw new RuntimeException(String.format("%s Should Not Null", ""));
        }

        public Builder extendLogInfo(HashMap<String, String> map) {
            this.f41336f = map;
            return this;
        }

        public Builder isNewInstall(boolean z10) {
            this.f41333c = z10;
            return this;
        }

        public Builder packageLevel(PackageLevel packageLevel) {
            this.f41331a = packageLevel;
            return this;
        }

        public Builder serial(String str) {
            this.f41335e = str;
            return this;
        }

        public Builder setPaClient(IPaClient iPaClient) {
            this.f41340j = iPaClient;
            return this;
        }

        public Builder sver(String str) {
            this.f41337g = str;
            return this;
        }

        public Builder timeoutTime(long j10) {
            if (j10 <= 0) {
                Log.w(PAFactory.TAG, "Timeout time is invalid, and the default value 2s will be used");
                this.f41338h = PAFactory.DEFAULT_TIME_OUT_TIME;
                return this;
            }
            if (j10 <= PAFactory.MAX_TIME_OUT_TIME) {
                this.f41338h = j10;
                return this;
            }
            Log.w(PAFactory.TAG, "Timeout time over 4s is not recommended, and the default value 2s will be used");
            this.f41338h = PAFactory.DEFAULT_TIME_OUT_TIME;
            return this;
        }

        public Builder traceListener(PATraceListener pATraceListener) {
            this.f41339i = pATraceListener;
            return this;
        }
    }

    private PAFactory(Context context, PackageLevel packageLevel, IEfsReporter iEfsReporter, boolean z10, String str, HashMap<String, String> map, String str2, long j10, PATraceListener pATraceListener, IPaClient iPaClient) {
        this.mReporterFactory = iEfsReporter;
        this.mSerial = str;
        this.mExtend = map;
        this.mSver = str2;
        this.mContext = context;
        this.mTraceListener = pATraceListener;
        this.mPaClient = iPaClient;
        this.mTimeOutTime = j10;
        this.mConfigManager = new ConfigManager(context, packageLevel, iEfsReporter, z10);
    }

    public ConfigManager getConfigManager() {
        return this.mConfigManager;
    }

    public Context getContext() {
        return this.mContext;
    }

    public HashMap<String, String> getExtend() {
        return this.mExtend;
    }

    public IPaClient getPaClient() {
        return this.mPaClient;
    }

    public synchronized InterfaceC8485PA getPaInstance() {
        InterfaceC8485PA c8490c;
        ThreadLocal<InterfaceC8485PA> threadLocal = sThreadLocal;
        c8490c = threadLocal.get();
        if (c8490c == null) {
            c8490c = new C8490c(this.mConfigManager.enableTracer());
            c8490c.registerPAANRListener(this.mContext, new C8487a(this), this.mTimeOutTime);
            threadLocal.set(c8490c);
        }
        return c8490c;
    }

    public EfsReporter getReporter() {
        if (this.mReporter == null) {
            IEfsReporter iEfsReporter = this.mReporterFactory;
            this.mReporter = iEfsReporter != null ? iEfsReporter.getReporter() : null;
        }
        return this.mReporter;
    }

    public String getSerial() {
        return this.mSerial;
    }

    public String getSver() {
        return this.mSver;
    }

    public PATraceListener getTraceListener() {
        return this.mTraceListener;
    }
}
