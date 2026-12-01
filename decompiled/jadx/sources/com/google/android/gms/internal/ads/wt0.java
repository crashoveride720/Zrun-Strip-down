package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class wt0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f59313a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f59314b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f59315c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f59316d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ xt0 f59317e;

    public wt0(xt0 xt0Var, String str, String str2, String str3, String str4) {
        this.f59313a = str;
        this.f59314b = str2;
        this.f59315c = str3;
        this.f59316d = str4;
        Objects.requireNonNull(xt0Var);
        this.f59317e = xt0Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        HashMap map = new HashMap();
        map.put("event", "precacheCanceled");
        map.put("src", this.f59313a);
        String str2 = this.f59314b;
        if (!TextUtils.isEmpty(str2)) {
            map.put("cachedSrc", str2);
        }
        String str3 = this.f59315c;
        int iHashCode = str3.hashCode();
        String str4 = UMModuleRegister.INNER;
        switch (iHashCode) {
            case -1947652542:
                str = "interrupted";
                str3.equals(str);
                break;
            case -1396664534:
                if (str3.equals("badUrl")) {
                    str4 = "network";
                }
                break;
            case -1347010958:
                str = "inProgress";
                str3.equals(str);
                break;
            case -918817863:
                if (str3.equals("downloadTimeout")) {
                    str4 = "network";
                }
                break;
            case -659376217:
                str = "contentLengthMissing";
                str3.equals(str);
                break;
            case -642208130:
                str = "playerFailed";
                str3.equals(str);
                break;
            case -354048396:
                if (str3.equals("sizeExceeded")) {
                    str4 = C11807bt.f67094by;
                }
                break;
            case -32082395:
                if (str3.equals("externalAbort")) {
                    str4 = C11807bt.f67094by;
                }
                break;
            case 3387234:
                str = "noop";
                str3.equals(str);
                break;
            case 96784904:
                str = C11869f.f67394U;
                str3.equals(str);
                break;
            case 580119100:
                if (str3.equals("expireFailed")) {
                    str4 = "io";
                }
                break;
            case 725497484:
                if (str3.equals("noCacheDir")) {
                    str4 = "io";
                }
                break;
        }
        map.put("type", str4);
        map.put("reason", str3);
        String str5 = this.f59316d;
        if (!TextUtils.isEmpty(str5)) {
            map.put("message", str5);
        }
        this.f59317e.m57972u("onPrecacheEvent", map);
    }
}
