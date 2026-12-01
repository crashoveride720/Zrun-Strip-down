package p567q2;

import android.util.Pair;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: q2.c0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC17553c0 {

    /* JADX INFO: renamed from: a */
    public static final Pair<Float, Float> f89425a;

    /* JADX INFO: renamed from: b */
    public static final Pair<Float, Float> f89426b;

    /* JADX INFO: renamed from: c */
    public static final Pair<Float, Float> f89427c;

    static {
        Float fValueOf = Float.valueOf(LlmConfig.TEMPERATURE_MIN);
        f89425a = Pair.create(fValueOf, fValueOf);
        f89426b = Pair.create(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(1.0f);
        f89427c = Pair.create(fValueOf2, fValueOf2);
    }

    /* JADX INFO: renamed from: c */
    default float m85639c() {
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: d */
    default float m85640d() {
        return 1.0f;
    }

    /* JADX INFO: renamed from: e */
    default Pair<Float, Float> m85641e() {
        return f89425a;
    }

    /* JADX INFO: renamed from: f */
    default Pair<Float, Float> m85642f() {
        return f89426b;
    }

    default Pair<Float, Float> getScale() {
        return f89427c;
    }
}
