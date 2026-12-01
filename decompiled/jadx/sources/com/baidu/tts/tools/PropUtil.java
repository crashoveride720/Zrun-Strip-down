package com.baidu.tts.tools;

import com.baidu.tts.client.SpeechSynthesizer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes3.dex */
public final class PropUtil {
    /* JADX INFO: renamed from: a */
    public static String m43036a(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()));
                try {
                    String line = bufferedReader2.readLine();
                    try {
                        bufferedReader2.close();
                        return line;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                        return line;
                    }
                } catch (IOException e11) {
                    e = e11;
                    bufferedReader = bufferedReader2;
                    e.printStackTrace();
                    if (bufferedReader == null) {
                        return "";
                    }
                    try {
                        bufferedReader.close();
                        return "";
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        return "";
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e14) {
                e = e14;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static boolean needOfflineTag() {
        return SpeechSynthesizer.PARAM_OPEN_UPLOG.equalsIgnoreCase(m43036a("log.tag.TTSLOG_OFFLINE"));
    }

    public static boolean needSaveAudio() {
        return SpeechSynthesizer.PARAM_OPEN_UPLOG.equalsIgnoreCase(m43036a("log.tag.TTSLOG_SAVEAUDIO"));
    }

    public static boolean needSaveLog() {
        return SpeechSynthesizer.PARAM_OPEN_UPLOG.equalsIgnoreCase(m43036a("log.tag.TTSLOG_SAVELOG"));
    }
}
