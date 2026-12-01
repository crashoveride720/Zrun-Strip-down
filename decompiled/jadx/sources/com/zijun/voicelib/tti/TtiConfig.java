package com.zijun.voicelib.tti;

import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.camera.CameraManager;
import com.p259uc.crashsdk.export.LogType;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import p739xn.C20232n;
import p739xn.C20238t;
import p765yn.C20795m0;

/* JADX INFO: loaded from: classes5.dex */
public final class TtiConfig {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_HEIGHT = 512;
    public static final int DEFAULT_WIDTH = 512;
    private static final Map<C20232n<Integer, Integer>, Integer> SUPPORTED_RESOLUTIONS;
    private final int height;
    private final int maxToken;
    private final float temperature;
    private final int timeout;
    private final int topK;
    private final int width;

    static {
        C20232n c20232nM95628a = C20238t.m95628a(C20238t.m95628a(512, 512), 6);
        Integer numValueOf = Integer.valueOf(ScreenUtil.SCREEN_SIZE_Y_LARGE);
        C20232n c20232nM95628a2 = C20238t.m95628a(C20238t.m95628a(numValueOf, 360), 6);
        C20232n c20232nM95628a3 = C20238t.m95628a(C20238t.m95628a(numValueOf, 480), 6);
        C20232n c20232nM95628a4 = C20238t.m95628a(C20238t.m95628a(numValueOf, numValueOf), 7);
        C20232n c20232nM95628a5 = C20238t.m95628a(C20238t.m95628a(680, 512), 7);
        C20232n c20232nM95628a6 = C20238t.m95628a(C20238t.m95628a(512, 680), 7);
        Integer numValueOf2 = Integer.valueOf(LogType.UNEXP_OTHER);
        C20232n c20232nM95628a7 = C20238t.m95628a(C20238t.m95628a(numValueOf2, numValueOf2), 8);
        Integer numValueOf3 = Integer.valueOf(CameraManager.DEFAULTHEIGHT);
        SUPPORTED_RESOLUTIONS = C20795m0.m97645k(c20232nM95628a, c20232nM95628a2, c20232nM95628a3, c20232nM95628a4, c20232nM95628a5, c20232nM95628a6, c20232nM95628a7, C20238t.m95628a(C20238t.m95628a(numValueOf3, 1280), 12), C20238t.m95628a(C20238t.m95628a(1280, numValueOf3), 12), C20238t.m95628a(C20238t.m95628a(1024, 1024), 14));
    }

    public /* synthetic */ TtiConfig(int i10, int i11, int i12, float f10, int i13, int i14, int i15, C15509j c15509j) {
        this((i15 & 1) != 0 ? 512 : i10, (i15 & 2) != 0 ? 512 : i11, (i15 & 4) != 0 ? 2048 : i12, (i15 & 8) != 0 ? 0.5f : f10, (i15 & 16) != 0 ? 4 : i13, (i15 & 32) != 0 ? UMErrorCode.E_UM_BE_NOT_MAINPROCESS : i14);
    }

    public static /* synthetic */ TtiConfig copy$default(TtiConfig ttiConfig, int i10, int i11, int i12, float f10, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i10 = ttiConfig.width;
        }
        if ((i15 & 2) != 0) {
            i11 = ttiConfig.height;
        }
        if ((i15 & 4) != 0) {
            i12 = ttiConfig.maxToken;
        }
        if ((i15 & 8) != 0) {
            f10 = ttiConfig.temperature;
        }
        if ((i15 & 16) != 0) {
            i13 = ttiConfig.topK;
        }
        if ((i15 & 32) != 0) {
            i14 = ttiConfig.timeout;
        }
        int i16 = i13;
        int i17 = i14;
        return ttiConfig.copy(i10, i11, i12, f10, i16, i17);
    }

    public final int component1() {
        return this.width;
    }

    public final int component2() {
        return this.height;
    }

    public final int component3() {
        return this.maxToken;
    }

    public final float component4() {
        return this.temperature;
    }

    public final int component5() {
        return this.topK;
    }

    public final int component6() {
        return this.timeout;
    }

    public final TtiConfig copy(int i10, int i11, int i12, float f10, int i13, int i14) {
        return new TtiConfig(i10, i11, i12, f10, i13, i14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TtiConfig)) {
            return false;
        }
        TtiConfig ttiConfig = (TtiConfig) obj;
        return this.width == ttiConfig.width && this.height == ttiConfig.height && this.maxToken == ttiConfig.maxToken && Float.compare(this.temperature, ttiConfig.temperature) == 0 && this.topK == ttiConfig.topK && this.timeout == ttiConfig.timeout;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getMaxToken() {
        return this.maxToken;
    }

    public final float getTemperature() {
        return this.temperature;
    }

    public final int getTimeout() {
        return this.timeout;
    }

    public final int getTopK() {
        return this.topK;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.maxToken)) * 31) + Float.hashCode(this.temperature)) * 31) + Integer.hashCode(this.topK)) * 31) + Integer.hashCode(this.timeout);
    }

    public String toString() {
        return "TtiConfig(width=" + this.width + ", height=" + this.height + ", maxToken=" + this.maxToken + ", temperature=" + this.temperature + ", topK=" + this.topK + ", timeout=" + this.timeout + ")";
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final Integer getPointCost(int i10, int i11) {
            return getSUPPORTED_RESOLUTIONS().get(C20238t.m95628a(Integer.valueOf(i10), Integer.valueOf(i11)));
        }

        public final Map<C20232n<Integer, Integer>, Integer> getSUPPORTED_RESOLUTIONS() {
            return TtiConfig.SUPPORTED_RESOLUTIONS;
        }

        public final boolean isResolutionSupported(int i10, int i11) {
            return getSUPPORTED_RESOLUTIONS().containsKey(C20238t.m95628a(Integer.valueOf(i10), Integer.valueOf(i11)));
        }

        private Companion() {
        }
    }

    public TtiConfig(int i10, int i11, int i12, float f10, int i13, int i14) {
        this.width = i10;
        this.height = i11;
        this.maxToken = i12;
        this.temperature = f10;
        this.topK = i13;
        this.timeout = i14;
    }

    public TtiConfig() {
        this(0, 0, 0, LlmConfig.TEMPERATURE_MIN, 0, 0, 63, null);
    }
}
