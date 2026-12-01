package p421jl;

import cc.imorning.silk.AudioConfig;
import cc.imorning.silk.SilkEncoder;
import com.zijun.zrun.MyApp;
import java.io.File;

/* JADX INFO: renamed from: jl.r2 */
/* JADX INFO: loaded from: classes5.dex */
public class C15025r2 {

    /* JADX INFO: renamed from: jl.r2$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C15025r2 f81498a = new C15025r2();
    }

    /* JADX INFO: renamed from: c */
    public static C15025r2 m77815c() {
        return a.f81498a;
    }

    /* JADX INFO: renamed from: a */
    public void m77816a(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e10) {
            C14997m.m77532b("WeChatVoiceManager", "deleteTempSilkFile: error " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public String m77817b(String str) {
        if (str == null || str.isEmpty()) {
            C14997m.m77532b("WeChatVoiceManager", "encodePcmToSilk: pcm path is empty");
            return null;
        }
        if (!new File(str).exists()) {
            C14997m.m77532b("WeChatVoiceManager", "encodePcmToSilk: pcm file not exists: ".concat(str));
            return null;
        }
        File file = new File(MyApp.f69527f.m66896a().getFilesDir(), "wechat_voice");
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            String strDoEncode = SilkEncoder.INSTANCE.doEncode(str, new File(file, "wechat_reply_" + System.currentTimeMillis() + ".silk").getAbsolutePath(), AudioConfig.AudioSampleRate.SAMPLE_RATE_16K);
            if (strDoEncode != null && !strDoEncode.isEmpty()) {
                C14997m.m77533c("WeChatVoiceManager", "encodePcmToSilk: success -> ".concat(strDoEncode));
                return strDoEncode;
            }
            C14997m.m77532b("WeChatVoiceManager", "encodePcmToSilk: encode failed");
            return null;
        } catch (Exception e10) {
            C14997m.m77532b("WeChatVoiceManager", "encodePcmToSilk: error " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public int m77818d(String str, int i10, int i11, int i12) {
        if (str != null && !str.isEmpty()) {
            File file = new File(str);
            if (file.exists() && file.length() != 0) {
                long j10 = ((i10 * i11) * i12) / 8;
                if (j10 == 0) {
                    return 0;
                }
                return (int) ((file.length() * 1000) / j10);
            }
        }
        return 0;
    }

    public C15025r2() {
    }
}
