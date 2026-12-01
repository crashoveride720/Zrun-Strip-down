package p476m7;

import android.content.Context;
import com.zijun.voicelib.llm.LlmConfig;
import p676v7.C19239x;

/* JADX INFO: renamed from: m7.c */
/* JADX INFO: loaded from: classes.dex */
public class C15918c implements InterfaceC15917b {
    @Override // p476m7.InterfaceC15917b
    /* JADX INFO: renamed from: a */
    public EnumC15916a mo81360a(Context context) {
        return (context == null || C19239x.m92872f(context) != LlmConfig.TEMPERATURE_MIN) ? EnumC15916a.STANDARD_MOTION : EnumC15916a.REDUCED_MOTION;
    }
}
