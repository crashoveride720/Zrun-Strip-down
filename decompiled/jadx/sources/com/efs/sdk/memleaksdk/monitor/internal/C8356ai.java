package com.efs.sdk.memleaksdk.monitor.internal;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ai */
/* JADX INFO: loaded from: classes3.dex */
public class C8356ai {

    /* JADX INFO: renamed from: a */
    public static final C8356ai f40384a;

    /* JADX INFO: renamed from: b */
    public static final C8356ai f40385b;

    /* JADX INFO: renamed from: c */
    public static final C8356ai f40386c;

    static {
        byte b10 = 0;
        f40384a = new a(b10);
        f40385b = new b(b10);
        f40386c = new c(b10);
    }

    public /* synthetic */ C8356ai(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public float m44132a(int i10) {
        return mo44133a(i10);
    }

    /* JADX INFO: renamed from: b */
    public float mo44134b(long j10) {
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ai$a */
    public static class a extends C8356ai {
        private a() {
            super((byte) 0);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C8356ai
        /* JADX INFO: renamed from: a */
        public float mo44133a(long j10) {
            return j10;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C8356ai
        /* JADX INFO: renamed from: b */
        public float mo44134b(long j10) {
            return (j10 / 1024.0f) / 1024.0f;
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ai$b */
    public static class b extends C8356ai {
        private b() {
            super((byte) 0);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C8356ai
        /* JADX INFO: renamed from: a */
        public float mo44133a(long j10) {
            return j10 * 1024.0f;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C8356ai
        /* JADX INFO: renamed from: b */
        public float mo44134b(long j10) {
            return j10 / 1024.0f;
        }

        public /* synthetic */ b(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ai$c */
    public static class c extends C8356ai {
        private c() {
            super((byte) 0);
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C8356ai
        /* JADX INFO: renamed from: a */
        public float mo44133a(long j10) {
            return j10 * 1024.0f * 1024.0f;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C8356ai
        /* JADX INFO: renamed from: b */
        public float mo44134b(long j10) {
            return j10;
        }

        public /* synthetic */ c(byte b10) {
            this();
        }
    }

    private C8356ai() {
    }

    /* JADX INFO: renamed from: a */
    public float mo44133a(long j10) {
        return LlmConfig.TEMPERATURE_MIN;
    }
}
