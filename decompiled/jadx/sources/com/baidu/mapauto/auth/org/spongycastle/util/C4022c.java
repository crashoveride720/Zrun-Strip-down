package com.baidu.mapauto.auth.org.spongycastle.util;

import com.baidu.tts.client.SpeechSynthesizer;
import java.security.AccessControlException;
import java.security.AccessController;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.util.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4022c {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f20065a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static boolean m17370a() {
        try {
            String str = (String) AccessController.doPrivileged(new C4021b());
            if (str == null) {
                return false;
            }
            int i10 = C4023d.f20066a;
            char[] charArray = str.toCharArray();
            boolean z10 = false;
            for (int i11 = 0; i11 != charArray.length; i11++) {
                char c10 = charArray[i11];
                if ('A' <= c10 && 'Z' >= c10) {
                    charArray[i11] = (char) (c10 + ' ');
                    z10 = true;
                }
            }
            if (z10) {
                str = new String(charArray);
            }
            return SpeechSynthesizer.PARAM_OPEN_UPLOG.equals(str);
        } catch (AccessControlException unused) {
            return false;
        }
    }
}
