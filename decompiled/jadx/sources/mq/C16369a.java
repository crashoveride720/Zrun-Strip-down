package mq;

import java.io.File;
import xyz.xxin.silkdecoder.DecodeNative;

/* JADX INFO: renamed from: mq.a */
/* JADX INFO: loaded from: classes6.dex */
public class C16369a {
    /* JADX INFO: renamed from: a */
    public static boolean m82461a(String str, String str2) {
        return m82462b(str, str2, 24000, 128);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m82462b(String str, String str2, int i10, int i11) {
        File file = new File(str);
        if (!file.exists() || file.isDirectory()) {
            return false;
        }
        String strM82463c = m82463c(str);
        boolean zSilk2mp3 = DecodeNative.silk2mp3(str, strM82463c, str2, i10, i11);
        new File(strM82463c).delete();
        return zSilk2mp3;
    }

    /* JADX INFO: renamed from: c */
    public static String m82463c(String str) {
        return str + "__decode_temp.pcm";
    }
}
