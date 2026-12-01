package com.baidu.navisdk.module.routepreference;

import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5262a {

    /* JADX INFO: renamed from: a */
    private final String f25715a;

    /* JADX INFO: renamed from: b */
    protected int f25716b = -1;

    /* JADX INFO: renamed from: c */
    protected int f25717c = 0;

    public AbstractC5262a(String str) {
        this.f25715a = str;
    }

    /* JADX INFO: renamed from: i */
    private void m25041i() {
        boolean z10;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f25715a, "fixPreferValue(), mSinglePreferValue = " + this.f25717c);
        }
        if (this.f25717c == 0) {
            int iMo23479a = mo23479a();
            this.f25717c = iMo23479a;
            if (iMo23479a == 0 && C4665a.m20958c().m20959a() != null) {
                this.f25717c = mo23481b();
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(this.f25715a, "getSinglePreferValueNotFix(), mSinglePreferValue = " + this.f25717c);
                }
            }
        }
        if (this.f25717c != 0) {
            if (TextUtils.isEmpty(mo23485d())) {
                mo25044a(false);
                z10 = false;
            } else {
                z10 = true;
                mo25044a(true);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(this.f25715a, "fixPreferValue. " + mo23485d());
                }
            }
            if (mo23487g() || !(C4820j.m21710e() || TextUtils.isEmpty(mo23485d()))) {
                m25043a(32, z10);
            } else if ((this.f25717c & 32) != 0) {
                m25043a(32, false);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo23479a();

    /* JADX INFO: renamed from: a */
    public abstract int mo23480a(String str);

    /* JADX INFO: renamed from: a */
    public void m25043a(int i10, boolean z10) {
        int iMo23479a = mo23479a();
        int iM25068a = C5267e.m25068a(iMo23479a, i10, z10);
        mo23486d(iM25068a);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f25715a, "updatePreferValue(), changePrefer = " + i10 + " isPreferOpen = " + z10 + " lastPreferValue = " + iMo23479a + " updatedPreferValue = " + iM25068a);
        }
        int i11 = this.f25717c;
        int iM25068a2 = C5267e.m25068a(i11, i10, z10);
        m25049f(iM25068a2);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f25715a, "updatePreferValue lastPreferValue = " + i11 + ", updatedPreferValue = " + iM25068a2 + ", changePrefer = " + i10 + ", isPreferOpen = " + z10);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo23481b();

    /* JADX INFO: renamed from: b */
    public abstract C5263b mo23482b(int i10);

    /* JADX INFO: renamed from: c */
    public abstract int mo23484c();

    /* JADX INFO: renamed from: c */
    public boolean m25045c(int i10) {
        int i11 = this.f25716b;
        return (i11 == -1 || i11 == i10) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo23485d();

    /* JADX INFO: renamed from: d */
    public abstract void mo23486d(int i10);

    /* JADX INFO: renamed from: e */
    public int m25046e() {
        m25041i();
        return this.f25717c;
    }

    /* JADX INFO: renamed from: f */
    public int m25048f() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f25715a, "getSinglePreferValueNotFix(), mSinglePreferValue = " + this.f25717c);
        }
        if (this.f25717c == 0) {
            int iMo23479a = mo23479a();
            this.f25717c = iMo23479a;
            if (iMo23479a == 0 && C4665a.m20958c().m20959a() != null) {
                this.f25717c = mo23481b();
            }
        }
        return this.f25717c;
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo23487g();

    /* JADX INFO: renamed from: h */
    public void m25050h() {
        this.f25716b = -1;
    }

    /* JADX INFO: renamed from: e */
    public void m25047e(int i10) {
        this.f25716b = i10;
    }

    /* JADX INFO: renamed from: f */
    public void m25049f(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f25715a, "setSinglePreferValue prefer: " + i10 + ", mSinglePreferValue: " + this.f25717c);
        }
        if (i10 > 0) {
            this.f25717c = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo25044a(boolean z10) {
    }

    /* JADX INFO: renamed from: a */
    public int m25042a(int i10) {
        String strMo23485d = mo23485d();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f25715a, "getFixedPreferValue(), viasPrefer prefer = " + i10 + ", outSettingPlateNum = , isCarLimitOpen = " + mo23487g());
        }
        if (i10 != 0) {
            return (mo23487g() || !(C4820j.m21710e() || TextUtils.isEmpty(strMo23485d))) ? i10 | 32 : i10;
        }
        return i10;
    }
}
