package com.baidu.navisdk.uiframe.framework;

import android.app.Activity;
import com.baidu.navisdk.context.AbstractC4628a;
import com.baidu.navisdk.context.business.C4630a;
import com.baidu.navisdk.framework.data.C4668a;

/* JADX INFO: renamed from: com.baidu.navisdk.uiframe.framework.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7246a extends C4630a {

    /* JADX INFO: renamed from: f */
    private final C4668a f34661f;

    public C7246a(Activity activity, String str, C4668a c4668a) {
        super(activity, str);
        this.f34661f = c4668a;
        new AbstractC4628a.a(activity.getApplicationContext());
    }

    @Override // com.baidu.navisdk.context.business.C4630a, com.baidu.navisdk.context.C4632d
    /* JADX INFO: renamed from: d */
    public void mo19461d() {
        super.mo19461d();
        this.f34661f.m21119a();
    }
}
