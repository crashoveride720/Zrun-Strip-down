package com.baidu.navisdk.framework.func;

import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.apicenter.InterfaceC4325c;
import com.baidu.navisdk.context.business.C4630a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Func<C extends C4630a> extends BaseFunc implements InterfaceC4325c {

    /* JADX INFO: renamed from: g */
    protected final String f22318g;

    /* JADX INFO: renamed from: h */
    protected final String f22319h;

    /* JADX INFO: renamed from: i */
    protected final C f22320i;

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.func.Func$a */
    public static class C4671a {

        /* JADX INFO: renamed from: a */
        public static boolean f22321a = true;
    }

    public Func(C c10) {
        super(c10.m20783g(), c10.mo20775b());
        this.f22320i = c10;
        String strMo19430m = mo19430m();
        this.f22319h = strMo19430m;
        this.f22318g = c10.m20784h() + "::" + strMo19430m;
        c10.m20779a(strMo19430m, this);
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: a */
    public final void mo21126a(String... strArr) {
        if (!EnumC7268i.COMMON.m38120d() || strArr.length <= 0) {
            return;
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = this.f22318g;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        this.f22320i.mo19471a(strArr2);
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: b */
    public final void mo21127b(String... strArr) {
        if (!EnumC7268i.COMMON.m38120d() || strArr.length <= 0) {
            return;
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = this.f22318g;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        this.f22320i.mo19473b(strArr2);
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    public void create() {
        this.f22320i.m20779a(this.f22319h, this);
        super.create();
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    public void destroy() {
        super.destroy();
        this.f22320i.m20780c(this.f22319h);
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: j */
    public final String mo21128j() {
        return this.f22318g;
    }

    /* JADX INFO: renamed from: l */
    public C m21129l() {
        return this.f22320i;
    }

    /* JADX INFO: renamed from: m */
    public abstract String mo19430m();

    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        return null;
    }
}
