package com.baidu.navisdk.widget.naviimageloader;

import android.graphics.BitmapFactory;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.center.AbstractC7327a;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7331e;

/* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7448f {
    /* JADX INFO: renamed from: a */
    public void m39213a(String str, AbstractC7450h abstractC7450h) {
        C7331e c7331e = new C7331e();
        c7331e.f35023a = false;
        C7328b.m38537a().mo18692a(str, null, new a(this, abstractC7450h), c7331e);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.f$a */
    public class a extends AbstractC7327a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC7450h f35677a;

        public a(C7448f c7448f, AbstractC7450h abstractC7450h) {
            this.f35677a = abstractC7450h;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19082a(int i10, byte[] bArr) {
            LogUtil.m37974e("BaseHttpClient", "onSuccess().statusCode=" + i10);
            if (this.f35677a == null || bArr == null) {
                return;
            }
            this.f35677a.m39214a((Object) BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19083a(int i10, byte[] bArr, Throwable th2) {
            LogUtil.m37974e("BaseHttpClient", "onFailure().statusCode=" + i10);
            AbstractC7450h abstractC7450h = this.f35677a;
            if (abstractC7450h != null) {
                abstractC7450h.mo38859a(th2);
            }
        }
    }
}
