package com.baidu.navcore.http.handler;

import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.baidu.navcore.http.handler.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4249d extends AbstractC4246a {
    /* JADX INFO: renamed from: a */
    public static String m18741a(byte[] bArr, String str) {
        String str2;
        if (bArr == null) {
            str2 = null;
        } else {
            try {
                str2 = new String(bArr, str);
            } catch (UnsupportedEncodingException unused) {
                return null;
            }
        }
        return (str2 == null || !str2.startsWith("\ufeff")) ? str2 : str2.substring(1);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo18695a(int i10, String str);

    /* JADX INFO: renamed from: a */
    public abstract void mo18696a(int i10, String str, Throwable th2);

    @Override // com.baidu.navcore.http.handler.AbstractC4246a
    /* JADX INFO: renamed from: a */
    public void mo18699a(int i10, byte[] bArr) {
        mo18695a(i10, m18741a(bArr, "UTF-8"));
    }

    @Override // com.baidu.navcore.http.handler.AbstractC4246a
    /* JADX INFO: renamed from: a */
    public void mo18700a(int i10, byte[] bArr, Throwable th2) {
        mo18696a(i10, m18741a(bArr, "UTF-8"), th2);
    }
}
