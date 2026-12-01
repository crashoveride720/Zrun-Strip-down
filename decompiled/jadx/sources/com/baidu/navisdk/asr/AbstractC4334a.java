package com.baidu.navisdk.asr;

import android.text.TextUtils;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.model.asr.C4866b;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4334a {
    /* JADX INFO: renamed from: a */
    public abstract C4675a mo19188a(C4866b c4866b);

    /* JADX INFO: renamed from: a */
    public void m19189a(String str) {
        if (TextUtils.isEmpty(str)) {
            C18246q0.m88765a();
        } else {
            C4338e.m19198E().m19231a(str, this);
        }
    }
}
