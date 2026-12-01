package com.google.android.gms.common;

import android.content.Context;
import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.common.z */
/* JADX INFO: loaded from: classes3.dex */
public final class C8751z {

    /* JADX INFO: renamed from: a */
    public static final AbstractBinderC8749x f42398a = new BinderC8728p(AbstractBinderC8747v.m45861n1("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));

    /* JADX INFO: renamed from: b */
    public static final AbstractBinderC8749x f42399b = new BinderC8729q(AbstractBinderC8747v.m45861n1("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));

    /* JADX INFO: renamed from: c */
    public static final AbstractBinderC8749x f42400c = new BinderC8730r(AbstractBinderC8747v.m45861n1("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* JADX INFO: renamed from: d */
    public static final AbstractBinderC8749x f42401d = new BinderC8731s(AbstractBinderC8747v.m45861n1("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* JADX INFO: renamed from: e */
    public static final AbstractBinderC8749x f42402e = new BinderC8745t(AbstractBinderC8747v.m45861n1("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* JADX INFO: renamed from: f */
    public static final AbstractBinderC8749x f42403f = new BinderC8746u(AbstractBinderC8747v.m45861n1("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* JADX INFO: renamed from: g */
    public static final Object f42404g = new Object();

    /* JADX INFO: renamed from: h */
    public static Context f42405h;

    /* JADX INFO: renamed from: a */
    public static synchronized void m45863a(Context context) {
        if (f42405h != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f42405h = context.getApplicationContext();
        }
    }
}
