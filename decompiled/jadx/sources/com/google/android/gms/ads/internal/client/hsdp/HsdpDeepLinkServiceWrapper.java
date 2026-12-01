package com.google.android.gms.ads.internal.client.hsdp;

import ae.C0195o;
import ae.C0196p;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.cl0;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import com.google.android.play.core.hsdp.service.InterfaceC10547a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p372hg.AbstractC14318b;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p703wd.C19702a;
import p703wd.C19703b;

/* JADX INFO: loaded from: classes3.dex */
public class HsdpDeepLinkServiceWrapper extends InterfaceC8603a.a {

    /* JADX INFO: renamed from: a */
    public cl0 f42166a;

    /* JADX INFO: renamed from: b */
    public cl0 f42167b;

    /* JADX INFO: renamed from: c */
    public InterfaceC10547a f42168c;

    /* JADX INFO: renamed from: a6 */
    public final void m45559a6(Context context, Throwable th2, String str) {
        if (context == null) {
            C0195o.m905d("Context is null, unable to report exception for method: ".concat(str), th2);
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43688Te)).booleanValue()) {
            if (this.f42167b == null) {
                this.f42167b = al0.m46325e(context);
            }
            this.f42167b.mo46331b(th2, "HsdpDeepLinkServiceWrapperUnsampled.".concat(str));
        } else {
            if (this.f42166a == null) {
                this.f42166a = al0.m46323c(context);
            }
            this.f42166a.mo46331b(th2, "HsdpDeepLinkServiceWrapper.".concat(str));
        }
    }

    /* JADX INFO: renamed from: b6 */
    public final InterfaceC10547a m45560b6(Context context) {
        if (this.f42168c == null) {
            this.f42168c = HsdpDeepLinkServiceFactory.create(context);
        }
        return this.f42168c;
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8603a
    public void endSession(InterfaceC19071a interfaceC19071a, String str) {
        Throwable th2;
        Context context;
        try {
            context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
            if (context != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    m45560b6(context).mo61586c(str);
                } catch (Throwable th3) {
                    th2 = th3;
                    m45559a6(context, th2, "endSession");
                }
            }
        } catch (Throwable th4) {
            th2 = th4;
            context = null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8603a
    public void open(InterfaceC19071a interfaceC19071a, String str, String str2, Bundle bundle, boolean z10, InterfaceC8605c interfaceC8605c) {
        Throwable th2;
        Context context;
        try {
            context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
            if (context != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    InterfaceC10547a interfaceC10547aM45560b6 = m45560b6(context);
                    Map<String, String> mapM913b = C0196p.m913b(bundle);
                    if (str2 == null) {
                        str2 = "";
                    }
                    interfaceC10547aM45560b6.mo61584a(str, str2, new C19703b(this, interfaceC8605c), mapM913b, z10);
                } catch (Throwable th3) {
                    th2 = th3;
                    m45559a6(context, th2, NavigationLuaField.NAVI_LUA_NPC_OPEN);
                }
            }
        } catch (Throwable th4) {
            th2 = th4;
            context = null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8603a
    public void prewarm(InterfaceC19071a interfaceC19071a, List<Bundle> list, InterfaceC8604b interfaceC8604b) {
        Throwable th2;
        Context context;
        try {
            context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
            if (context == null) {
                return;
            }
            try {
                InterfaceC10547a interfaceC10547aM45560b6 = m45560b6(context);
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (Bundle bundle : list) {
                        String string = bundle.getString("targetPackage");
                        if (!TextUtils.isEmpty(string)) {
                            IBinder binder = bundle.getBinder("window_token");
                            String string2 = bundle.getString("referrer");
                            AbstractC14318b.a aVarMo75088b = AbstractC14318b.m75082a().mo75090d(string).mo75088b(C0196p.m913b(bundle.getBundle("extra_query_params")));
                            if (string2 != null) {
                                aVarMo75088b.mo75089c(string2);
                            }
                            if (binder != null) {
                                aVarMo75088b.mo75091e(binder);
                            }
                            arrayList.add(aVarMo75088b.mo75087a());
                        }
                    }
                }
                interfaceC10547aM45560b6.mo61585b(arrayList, new C19702a(this, interfaceC8604b));
            } catch (Throwable th3) {
                th2 = th3;
                m45559a6(context, th2, "prewarm");
            }
        } catch (Throwable th4) {
            th2 = th4;
            context = null;
        }
    }
}
