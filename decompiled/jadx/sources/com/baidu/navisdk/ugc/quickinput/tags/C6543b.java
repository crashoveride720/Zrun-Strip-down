package com.baidu.navisdk.ugc.quickinput.tags;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.quickinput.tags.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6543b {

    /* JADX INFO: renamed from: a */
    public String f30760a;

    /* JADX INFO: renamed from: b */
    public int f30761b;

    public C6543b() {
        this.f30760a = null;
        this.f30761b = -1;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32610a() {
        return !TextUtils.isEmpty(this.f30760a) && this.f30761b > 0;
    }

    public C6543b(String str, int i10) {
        this.f30760a = str;
        this.f30761b = i10;
    }
}
