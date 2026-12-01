package org.repackage.com.meizu.flyme.openidsdk;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
class SupportInfo {

    /* JADX INFO: renamed from: a */
    String f88621a;

    /* JADX INFO: renamed from: b */
    Boolean f88622b;

    /* JADX INFO: renamed from: a */
    public boolean m84840a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(this.f88621a, str);
    }

    /* JADX INFO: renamed from: b */
    public boolean m84842b() {
        Boolean bool = this.f88622b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m84841b(String str) {
        this.f88621a = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m84839a() {
        return this.f88622b != null;
    }

    /* JADX INFO: renamed from: a */
    public void m84838a(boolean z10) {
        this.f88622b = Boolean.valueOf(z10);
    }
}
