package com.baidu.lbsapi.auth;

import android.text.TextUtils;
import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.j */
/* JADX INFO: loaded from: classes2.dex */
class C3621j extends Authenticator {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C3620i f16540a;

    public C3621j(C3620i c3620i) {
        this.f16540a = c3620i;
    }

    @Override // java.net.Authenticator
    public PasswordAuthentication getPasswordAuthentication() {
        if (!TextUtils.isEmpty(this.f16540a.f16538g) && !TextUtils.isEmpty(this.f16540a.f16539h)) {
            return new PasswordAuthentication(this.f16540a.f16538g, this.f16540a.f16539h.toCharArray());
        }
        C3613b.m15622a("Proxy Username or Password is null");
        return null;
    }
}
