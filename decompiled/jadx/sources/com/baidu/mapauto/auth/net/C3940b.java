package com.baidu.mapauto.auth.net;

import com.baidu.mapauto.auth.C3930a;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.net.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3940b {

    /* JADX INFO: renamed from: a */
    public Integer f19945a;

    /* JADX INFO: renamed from: b */
    public String f19946b;

    /* JADX INFO: renamed from: c */
    public String f19947c;

    /* JADX INFO: renamed from: d */
    public Exception f19948d = null;

    public final String toString() {
        StringBuilder sbM17285a = C3930a.m17285a("NetBodyStringResponse{httpCode=");
        sbM17285a.append(this.f19945a);
        sbM17285a.append(", httpMessage='");
        sbM17285a.append(this.f19946b);
        sbM17285a.append('\'');
        sbM17285a.append(", body='");
        sbM17285a.append(this.f19947c);
        sbM17285a.append('\'');
        sbM17285a.append(", httpException=");
        sbM17285a.append(this.f19948d);
        sbM17285a.append('}');
        return sbM17285a.toString();
    }
}
