package com.efs.sdk.base.core.util.p245a;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.InterfaceC8320c;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.Map;

/* JADX INFO: renamed from: com.efs.sdk.base.core.util.a.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8313b implements InterfaceC8320c<HttpResponse> {

    /* JADX INFO: renamed from: a */
    String f40236a;

    /* JADX INFO: renamed from: b */
    Map<String, String> f40237b;

    /* JADX INFO: renamed from: c */
    public byte[] f40238c;

    /* JADX INFO: renamed from: d */
    public File f40239d;

    /* JADX INFO: renamed from: e */
    public String f40240e;

    /* JADX INFO: renamed from: f */
    public Map<String, String> f40241f;

    /* JADX INFO: renamed from: g */
    public boolean f40242g = false;

    @Override // com.efs.sdk.base.core.util.concurrent.InterfaceC8320c
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ HttpResponse mo44058a() {
        String str = this.f40240e;
        str.getClass();
        if (str.equals("get")) {
            return HttpEnv.getInstance().getHttpUtil().get(this.f40236a, this.f40237b);
        }
        if (str.equals("post")) {
            byte[] bArr = this.f40238c;
            if (bArr == null || bArr.length <= 0) {
                return HttpEnv.getInstance().getHttpUtil().post(this.f40236a, this.f40237b, this.f40239d);
            }
            return this.f40242g ? HttpEnv.getInstance().getHttpUtil().postAsFile(this.f40236a, this.f40237b, this.f40238c) : HttpEnv.getInstance().getHttpUtil().post(this.f40236a, this.f40237b, this.f40238c);
        }
        Log.m44025e("efs.util.http", "request not support method '" + this.f40240e + "'");
        return null;
    }
}
