package p671v2;

import com.zijun.voicelib.common.VoiceErrorCode;

/* JADX INFO: renamed from: v2.u */
/* JADX INFO: loaded from: classes.dex */
public final class C19197u extends C19196t {

    /* JADX INFO: renamed from: d */
    public final String f97089d;

    public C19197u(String str, C19189m c19189m) {
        super("Invalid content type: " + str, c19189m, VoiceErrorCode.ASR_RECOGNITION_FAILED, 1);
        this.f97089d = str;
    }
}
