package xyz.xxin.silkdecoder;

/* JADX INFO: loaded from: classes6.dex */
public class DecodeNative {
    static {
        System.loadLibrary("decoder");
    }

    public static native boolean silk2mp3(String str, String str2, String str3, int i10, int i11);

    public static native boolean silk2pcm(String str, String str2, int i10);

    public static native boolean silk2wav(String str, String str2, String str3, int i10);
}
