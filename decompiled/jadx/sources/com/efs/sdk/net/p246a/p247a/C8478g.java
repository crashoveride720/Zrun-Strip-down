package com.efs.sdk.net.p246a.p247a;

import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.NetManager;
import com.efs.sdk.net.p246a.C8471a;
import com.efs.sdk.net.p246a.C8482c;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.efs.sdk.net.a.a.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C8478g implements InterfaceC8477f {

    /* JADX INFO: renamed from: a */
    private static AtomicInteger f41275a = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    private static C8478g f41276c;

    /* JADX INFO: renamed from: b */
    private C8473b f41277b = new C8473b();

    private C8478g() {
    }

    /* JADX INFO: renamed from: c */
    public static C8478g m44778c() {
        if (f41276c == null) {
            f41276c = new C8478g();
        }
        return f41276c;
    }

    @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f
    /* JADX INFO: renamed from: a */
    public final void mo44775a(InterfaceC8477f.b bVar) {
        String str;
        Log.m44021d("NetTrace-Interceptor", "request will be sent");
        C8473b c8473b = this.f41277b;
        try {
            String strMo44745a = bVar.mo44745a();
            c8473b.f41266a.put(bVar.mo44745a(), Long.valueOf(System.currentTimeMillis()));
            Log.m44029i("NetTrace-Interceptor", "save request");
            C8482c c8482cM44762a = C8471a.m44760a().m44762a(strMo44745a);
            String strMo44747b = bVar.mo44747b();
            if (!TextUtils.isEmpty(strMo44747b)) {
                c8482cM44762a.f41289d = strMo44747b;
            }
            c8482cM44762a.f41290e = bVar.mo44749c();
            HashMap map = new HashMap();
            int iMo44751e = bVar.mo44751e();
            for (int i10 = 0; i10 < iMo44751e; i10++) {
                map.put(bVar.mo44746a(i10), bVar.mo44748b(i10));
            }
            if (NetManager.getNetConfigManager().getNetRequestHeaderCollectState()) {
                c8482cM44762a.f41291f = map;
            }
            c8482cM44762a.f41292g = C8473b.m44766a(bVar);
            if (NetManager.getNetConfigManager().getNetRequestBodyCollectState()) {
                String str2 = c8482cM44762a.f41290e;
                if ((str2 == null || !str2.equalsIgnoreCase("get")) && (str = c8482cM44762a.f41290e) != null && str.equalsIgnoreCase("post") && c8482cM44762a.f41292g < 10240) {
                    if (map.containsKey("Content-Type") || map.containsKey("content-type")) {
                        String str3 = (String) map.get("Content-Type");
                        if (TextUtils.isEmpty(str3)) {
                            str3 = (String) map.get("content-type");
                        }
                        if (str3 != null) {
                            if (str3.contains("application/json") || str3.contains("application/x-www-form-urlencoded")) {
                                c8482cM44762a.f41293h = new String(bVar.mo44750d());
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f
    /* JADX INFO: renamed from: b */
    public final String mo44777b() {
        Log.m44021d("NetTrace-Interceptor", "next request id");
        return String.valueOf(f41275a.getAndIncrement());
    }

    @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f
    /* JADX INFO: renamed from: a */
    public final void mo44776a(InterfaceC8477f.d dVar) {
        Log.m44021d("NetTrace-Interceptor", "response headers received");
        C8473b c8473b = this.f41277b;
        Log.m44029i("NetTrace-Interceptor", "save response");
        String strMo44752a = dVar.mo44752a();
        if (c8473b.f41266a != null) {
            C8482c c8482cM44762a = C8471a.m44760a().m44762a(strMo44752a);
            c8482cM44762a.f41294i = dVar.mo44753b();
            try {
                if (NetManager.getNetConfigManager().getNetResponseHeaderCollectState()) {
                    HashMap map = new HashMap();
                    int iMo44751e = dVar.mo44751e();
                    for (int i10 = 0; i10 < iMo44751e; i10++) {
                        map.put(dVar.mo44746a(i10), dVar.mo44748b(i10));
                    }
                    c8482cM44762a.f41297l = map;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f
    /* JADX INFO: renamed from: a */
    public final InputStream mo44773a(String str, String str2, String str3, InputStream inputStream) {
        Log.m44021d("NetTrace-Interceptor", "interpret response stream");
        return C8473b.m44768a(str, str2, str3, inputStream);
    }

    @Override // com.efs.sdk.net.p246a.p247a.InterfaceC8477f
    /* JADX INFO: renamed from: a */
    public final void mo44774a() {
        Log.m44021d("NetTrace-Interceptor", "data sent");
    }
}
