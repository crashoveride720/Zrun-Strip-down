package com.baidu.tts;

import com.baidu.tts.client.SpeechSynthesizer;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: renamed from: com.baidu.tts.l4 */
/* JADX INFO: loaded from: classes3.dex */
public class C8060l4 {

    /* JADX INFO: renamed from: a */
    public String f38999a = null;

    /* JADX INFO: renamed from: b */
    public boolean f39000b = false;

    /* JADX INFO: renamed from: c */
    public String f39001c = null;

    /* JADX INFO: renamed from: d */
    public String f39002d = null;

    /* JADX INFO: renamed from: a */
    public String m42989a() {
        URL url;
        boolean z10 = this.f39000b;
        String str = this.f38999a;
        if (!z10) {
            return str;
        }
        try {
            url = str == null ? new URL("wss://tts.baidu.com/ws/sdktts".replace("ws", SpeechSynthesizer.REQUEST_PROTOCOL_HTTP)) : new URL(this.f38999a.replace("ws", SpeechSynthesizer.REQUEST_PROTOCOL_HTTP));
        } catch (MalformedURLException e10) {
            e10.printStackTrace();
            url = null;
        }
        if (url != null) {
            this.f39002d = url.getHost();
        }
        return this.f38999a;
    }

    /* JADX INFO: renamed from: a */
    public void m42991a(String str, boolean z10) {
        this.f39001c = str;
        this.f39000b = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m42990a(String str, int i10) {
    }
}
