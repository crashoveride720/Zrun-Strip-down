package com.baidu.navisdk.util.logic;

import android.location.GnssStatus;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C7371m {

    /* JADX INFO: renamed from: a */
    private final Object f35190a;

    static {
        new a(null);
    }

    public C7371m(Object obj) {
        this.f35190a = obj;
    }

    /* JADX INFO: renamed from: a */
    public final String m38782a(int i10) {
        switch (i10) {
            case 0:
                return "UNKNOWN";
            case 1:
                return "GPS";
            case 2:
                return "SBAS";
            case 3:
                return "GLONASS";
            case 4:
                return "QZSS";
            case 5:
                return "BEIDOU";
            case 6:
                return "GALILEO";
            case 7:
                return "IRNSS";
            default:
                return String.valueOf(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final float m38783b(int i10) {
        Object obj = this.f35190a;
        return obj instanceof GnssStatus ? ((GnssStatus) obj).getAzimuthDegrees(i10) : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: c */
    public final float m38784c(int i10) {
        Object obj = this.f35190a;
        return obj instanceof GnssStatus ? ((GnssStatus) obj).getCn0DbHz(i10) : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: d */
    public final int m38785d(int i10) {
        Object obj = this.f35190a;
        if (obj instanceof GnssStatus) {
            return ((GnssStatus) obj).getConstellationType(i10);
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final float m38786e(int i10) {
        Object obj = this.f35190a;
        return obj instanceof GnssStatus ? ((GnssStatus) obj).getElevationDegrees(i10) : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m38787f(int i10) {
        Object obj = this.f35190a;
        if (obj instanceof GnssStatus) {
            return ((GnssStatus) obj).hasAlmanacData(i10);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m38788g(int i10) {
        Object obj = this.f35190a;
        if (obj instanceof GnssStatus) {
            return ((GnssStatus) obj).hasEphemerisData(i10);
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m38789h(int i10) {
        Object obj = this.f35190a;
        if (obj instanceof GnssStatus) {
            return ((GnssStatus) obj).usedInFix(i10);
        }
        return false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.m$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m38781a() {
        Object obj = this.f35190a;
        if (obj instanceof GnssStatus) {
            return ((GnssStatus) obj).getSatelliteCount();
        }
        return 0;
    }
}
