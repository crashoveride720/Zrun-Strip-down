package p742y;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: y.g1 */
/* JADX INFO: loaded from: classes.dex */
public class C20299g1 {

    /* JADX INFO: renamed from: f */
    public static final C20299g1 f100125f = new b().m95774b(1.0f).m95776d(LlmConfig.TEMPERATURE_MIN).m95777e(LlmConfig.TEMPERATURE_MIN).m95778f(1.0f).m95775c(1.0f).m95773a();

    /* JADX INFO: renamed from: a */
    public final float f100126a;

    /* JADX INFO: renamed from: b */
    public final float f100127b;

    /* JADX INFO: renamed from: c */
    public final float f100128c;

    /* JADX INFO: renamed from: d */
    public final float f100129d;

    /* JADX INFO: renamed from: e */
    public final float f100130e;

    /* JADX INFO: renamed from: y.g1$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public float f100131a = 1.0f;

        /* JADX INFO: renamed from: b */
        public float f100132b = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: c */
        public float f100133c = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: d */
        public float f100134d = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: e */
        public float f100135e = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: a */
        public C20299g1 m95773a() {
            return new C20299g1(this.f100131a, this.f100132b, this.f100133c, this.f100134d, this.f100135e);
        }

        /* JADX INFO: renamed from: b */
        public b m95774b(float f10) {
            this.f100131a = f10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m95775c(float f10) {
            this.f100135e = f10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m95776d(float f10) {
            this.f100132b = f10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m95777e(float f10) {
            this.f100133c = f10;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m95778f(float f10) {
            this.f100134d = f10;
            return this;
        }
    }

    public C20299g1(float f10, float f11, float f12, float f13, float f14) {
        this.f100126a = f10;
        this.f100127b = f11;
        this.f100128c = f12;
        this.f100129d = f13;
        this.f100130e = f14;
    }

    /* JADX INFO: renamed from: a */
    public float m95768a() {
        return this.f100126a;
    }

    /* JADX INFO: renamed from: b */
    public float m95769b() {
        return this.f100130e;
    }

    /* JADX INFO: renamed from: c */
    public float m95770c() {
        return this.f100127b;
    }

    /* JADX INFO: renamed from: d */
    public float m95771d() {
        return this.f100128c;
    }

    /* JADX INFO: renamed from: e */
    public float m95772e() {
        return this.f100129d;
    }
}
