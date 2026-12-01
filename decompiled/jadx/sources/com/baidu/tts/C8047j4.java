package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.client.SpeechSynthesizer;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.tts.j4 */
/* JADX INFO: loaded from: classes3.dex */
public class C8047j4 {

    /* JADX INFO: renamed from: h */
    public static final String f38922h = "j4";

    /* JADX INFO: renamed from: a */
    public C8138y3 f38923a;

    /* JADX INFO: renamed from: b */
    public WeakReference<C8047j4> f38924b;

    /* JADX INFO: renamed from: c */
    public C8060l4 f38925c;

    /* JADX INFO: renamed from: f */
    public String f38928f;

    /* JADX INFO: renamed from: d */
    public int f38926d = 0;

    /* JADX INFO: renamed from: e */
    public String f38927e = null;

    /* JADX INFO: renamed from: g */
    public volatile boolean f38929g = true;

    public C8047j4(C8008e0 c8008e0, C8138y3 c8138y3, String str) {
        this.f38923a = null;
        this.f38924b = null;
        this.f38925c = null;
        this.f38928f = null;
        this.f38923a = c8138y3;
        this.f38924b = new WeakReference<>(this);
        this.f38925c = new C8060l4();
        this.f38925c.m42991a(c8008e0.m42892d(), "1".equals(c8008e0.m42892d()) || SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(c8008e0.m42892d()));
        this.f38925c.m42990a(c8008e0.m42890b(), c8008e0.m42891c());
        String strM42893e = c8008e0.m42893e();
        this.f38925c.f38999a = (strM42893e == null || strM42893e.isEmpty()) ? EnumC8143z2.f39495b.m43066a() : strM42893e;
        this.f38928f = str;
    }

    /* JADX INFO: renamed from: a */
    public TtsError m42966a(byte[] bArr) {
        C8084p4 c8084p4M43008a = C8084p4.m43008a();
        WeakReference<C8047j4> weakReference = this.f38924b;
        C8047j4 c8047j4M43012b = c8084p4M43008a.m43012b(c8084p4M43008a.f39089a);
        synchronized (c8084p4M43008a) {
            try {
                if (c8047j4M43012b != weakReference.get()) {
                    return null;
                }
                c8084p4M43008a.f39089a.m42970a(bArr);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
