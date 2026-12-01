package p009a8;

import com.arthenica.ffmpegkit.AbiDetect;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.component.audio.AudioConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: a8.l */
/* JADX INFO: loaded from: classes.dex */
public class C0158l {

    /* JADX INFO: renamed from: a */
    public static final List<String> f648a;

    static {
        ArrayList arrayList = new ArrayList();
        f648a = arrayList;
        arrayList.add("dav1d");
        arrayList.add("fontconfig");
        arrayList.add("freetype");
        arrayList.add("fribidi");
        arrayList.add("gmp");
        arrayList.add("gnutls");
        arrayList.add("kvazaar");
        arrayList.add("mp3lame");
        arrayList.add("libass");
        arrayList.add("iconv");
        arrayList.add("libilbc");
        arrayList.add("libtheora");
        arrayList.add("libvidstab");
        arrayList.add("libvorbis");
        arrayList.add("libvpx");
        arrayList.add("libwebp");
        arrayList.add("libxml2");
        arrayList.add("opencore-amr");
        arrayList.add("openh264");
        arrayList.add("openssl");
        arrayList.add("opus");
        arrayList.add("rubberband");
        arrayList.add("sdl2");
        arrayList.add("shine");
        arrayList.add("snappy");
        arrayList.add("soxr");
        arrayList.add("speex");
        arrayList.add("srt");
        arrayList.add("tesseract");
        arrayList.add("twolame");
        arrayList.add("x264");
        arrayList.add("x265");
        arrayList.add("xvid");
        arrayList.add("zimg");
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m779a() {
        String nativeBuildConf = AbiDetect.getNativeBuildConf();
        ArrayList arrayList = new ArrayList();
        for (String str : f648a) {
            if (!nativeBuildConf.contains("enable-" + str)) {
                if (nativeBuildConf.contains("enable-lib" + str)) {
                }
            }
            arrayList.add(str);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static String m780b() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        List<String> listM779a = m779a();
        boolean zContains = listM779a.contains("speex");
        boolean zContains2 = listM779a.contains("fribidi");
        boolean zContains3 = listM779a.contains("gnutls");
        boolean zContains4 = listM779a.contains("xvid");
        boolean z15 = true;
        boolean z16 = false;
        if (!zContains || !zContains2) {
            if (zContains) {
                z11 = true;
                z10 = false;
                z13 = false;
            } else {
                if (zContains2) {
                    z10 = true;
                    z11 = false;
                } else if (!zContains4) {
                    if (zContains3) {
                        z12 = true;
                        z10 = false;
                        z11 = false;
                        z13 = false;
                        z15 = false;
                    } else {
                        z10 = false;
                        z11 = false;
                    }
                    z14 = z15;
                } else if (zContains3) {
                    z13 = true;
                    z10 = false;
                    z11 = false;
                    z12 = false;
                    z15 = z12;
                    z14 = z15;
                } else {
                    z14 = true;
                    z10 = false;
                    z11 = false;
                    z13 = false;
                    z12 = false;
                    z15 = false;
                }
                z13 = z11;
            }
            z12 = z13;
            z15 = z12;
            z14 = z15;
        } else if (zContains4) {
            z10 = false;
            z11 = false;
            z13 = false;
            z12 = false;
            z14 = false;
        } else {
            z10 = false;
            z11 = false;
            z13 = false;
            z12 = false;
            z14 = false;
            z16 = true;
            z15 = false;
        }
        boolean z17 = z10;
        boolean z18 = z11;
        boolean z19 = z13;
        boolean z20 = z12;
        boolean z21 = z16;
        boolean z22 = z14;
        if (z15) {
            return (listM779a.contains("dav1d") && listM779a.contains("fontconfig") && listM779a.contains("freetype") && listM779a.contains("fribidi") && listM779a.contains("gmp") && listM779a.contains("gnutls") && listM779a.contains("kvazaar") && listM779a.contains("mp3lame") && listM779a.contains("libass") && listM779a.contains("iconv") && listM779a.contains("libilbc") && listM779a.contains("libtheora") && listM779a.contains("libvidstab") && listM779a.contains("libvorbis") && listM779a.contains("libvpx") && listM779a.contains("libwebp") && listM779a.contains("libxml2") && listM779a.contains("opencore-amr") && listM779a.contains("opus") && listM779a.contains("shine") && listM779a.contains("snappy") && listM779a.contains("soxr") && listM779a.contains("speex") && listM779a.contains("twolame") && listM779a.contains("x264") && listM779a.contains("x265") && listM779a.contains("xvid") && listM779a.contains("zimg")) ? "full-gpl" : "custom";
        }
        if (z21) {
            return (listM779a.contains("dav1d") && listM779a.contains("fontconfig") && listM779a.contains("freetype") && listM779a.contains("fribidi") && listM779a.contains("gmp") && listM779a.contains("gnutls") && listM779a.contains("kvazaar") && listM779a.contains("mp3lame") && listM779a.contains("libass") && listM779a.contains("iconv") && listM779a.contains("libilbc") && listM779a.contains("libtheora") && listM779a.contains("libvorbis") && listM779a.contains("libvpx") && listM779a.contains("libwebp") && listM779a.contains("libxml2") && listM779a.contains("opencore-amr") && listM779a.contains("opus") && listM779a.contains("shine") && listM779a.contains("snappy") && listM779a.contains("soxr") && listM779a.contains("speex") && listM779a.contains("twolame") && listM779a.contains("zimg")) ? "full" : "custom";
        }
        if (z17) {
            return (listM779a.contains("dav1d") && listM779a.contains("fontconfig") && listM779a.contains("freetype") && listM779a.contains("fribidi") && listM779a.contains("kvazaar") && listM779a.contains("libass") && listM779a.contains("iconv") && listM779a.contains("libtheora") && listM779a.contains("libvpx") && listM779a.contains("libwebp") && listM779a.contains("snappy") && listM779a.contains("zimg")) ? "video" : "custom";
        }
        if (z18) {
            return (listM779a.contains("mp3lame") && listM779a.contains("libilbc") && listM779a.contains("libvorbis") && listM779a.contains("opencore-amr") && listM779a.contains("opus") && listM779a.contains("shine") && listM779a.contains("soxr") && listM779a.contains("speex") && listM779a.contains("twolame")) ? AudioConfig.DIR_AUDIO : "custom";
        }
        if (z19) {
            return (listM779a.contains("gmp") && listM779a.contains("gnutls") && listM779a.contains("libvidstab") && listM779a.contains("x264") && listM779a.contains("x265") && listM779a.contains("xvid")) ? "https-gpl" : "custom";
        }
        if (z20) {
            return (listM779a.contains("gmp") && listM779a.contains("gnutls")) ? SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS : "custom";
        }
        if (z22) {
            return (listM779a.contains("libvidstab") && listM779a.contains("x264") && listM779a.contains("x265") && listM779a.contains("xvid")) ? "min-gpl" : "custom";
        }
        return listM779a.size() == 0 ? "min" : "custom";
    }
}
