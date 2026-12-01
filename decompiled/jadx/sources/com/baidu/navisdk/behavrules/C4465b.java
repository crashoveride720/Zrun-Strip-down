package com.baidu.navisdk.behavrules;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.scene.C4500b;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4465b {

    /* JADX INFO: renamed from: a */
    private C4486e f21555a = new C4486e();

    /* JADX INFO: renamed from: a */
    public C4500b m19767a(String str, C4462a c4462a, boolean z10) {
        C4500b c4500bM19811a = this.f21555a.m19811a(str, c4462a);
        if (c4500bM19811a == null) {
            return null;
        }
        C4500b c4500bM19770a = C4466c.m19769c().m19770a(c4500bM19811a.f21627a);
        if (m19768a(c4500bM19811a, c4500bM19770a)) {
            if (z10) {
                return c4500bM19770a;
            }
        } else if (c4500bM19770a != null) {
            c4500bM19770a.mo19788a();
        }
        return c4500bM19811a;
    }

    /* JADX INFO: renamed from: a */
    public C4500b m19766a(String str, C4462a c4462a) {
        return m19767a(str, c4462a, true);
    }

    /* JADX INFO: renamed from: a */
    public boolean m19768a(C4500b c4500b, C4500b c4500b2) {
        return (c4500b2 == null || c4500b == null || !TextUtils.equals(c4500b2.f21628b, c4500b.f21628b)) ? false : true;
    }
}
