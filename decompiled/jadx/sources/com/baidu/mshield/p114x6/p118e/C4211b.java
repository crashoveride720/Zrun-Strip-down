package com.baidu.mshield.p114x6.p118e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p114x6.EngineImpl;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p119f.C4223f;

/* JADX INFO: renamed from: com.baidu.mshield.x6.e.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4211b {

    /* JADX INFO: renamed from: a */
    public Context f20878a;

    /* JADX INFO: renamed from: b */
    public C4204b f20879b;

    public C4211b(Context context) {
        this.f20878a = context;
        this.f20879b = new C4204b(this.f20878a);
    }

    /* JADX INFO: renamed from: a */
    public void m18580a() {
        try {
            String strM18514r = this.f20879b.m18514r();
            String propertyByType = EngineImpl.getInstance(this.f20878a).getPropertyByType("arid");
            TextUtils.isEmpty("");
            if (TextUtils.isEmpty(propertyByType)) {
                propertyByType = "";
            }
            if (TextUtils.isEmpty(strM18514r)) {
                String strM18016a = C4146e.m18016a("" + propertyByType);
                if (!TextUtils.isEmpty(strM18016a)) {
                    this.f20879b.m18469c(strM18016a);
                }
            } else {
                String strM18016a2 = C4146e.m18016a("" + propertyByType);
                if (!TextUtils.equals(strM18514r, strM18016a2)) {
                    this.f20879b.m18469c(strM18016a2);
                    C4217h.m18597a(this.f20878a).m18601a(3, true);
                }
            }
            this.f20879b.m18470c(true);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }
}
