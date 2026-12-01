package com.baidu.navisdk.b4nav.framework.context;

import com.baidu.baidumaps.common.util.ScreenUtils;
import com.baidu.mapframework.widget.MToast;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.pageframe.logic.C5397a;
import com.baidu.navisdk.util.common.ScreenUtil;
import java.util.Arrays;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.navisdk.b4nav.framework.context.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4369a extends C5397a {

    /* JADX INFO: renamed from: h */
    private final int f21394h;

    /* JADX INFO: renamed from: i */
    private final int f21395i;

    /* JADX INFO: renamed from: j */
    private final int f21396j;

    @Override // com.baidu.navisdk.context.C4632d, com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: a */
    public void mo19471a(String... strArr) {
        strArr.getClass();
        if (!(strArr.length == 0)) {
            if (!C19614g0.m93895a0(strArr[0], this.f22127e + "::", false, 2, null)) {
                int length = strArr.length;
                int i10 = length + 1;
                String[] strArr2 = new String[i10];
                strArr2[0] = this.f22127e;
                System.arraycopy(strArr, 0, strArr2, 1, length);
                super.mo19471a((String[]) Arrays.copyOf(strArr2, i10));
                return;
            }
        }
        super.mo19471a((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // com.baidu.navisdk.context.C4632d, com.baidu.navisdk.context.AbstractC4628a
    /* JADX INFO: renamed from: b */
    public void mo19473b(String... strArr) {
        strArr.getClass();
        if (!(strArr.length == 0)) {
            if (!C19614g0.m93895a0(strArr[0], this.f22127e + "::", false, 2, null)) {
                int length = strArr.length;
                int i10 = length + 1;
                String[] strArr2 = new String[i10];
                strArr2[0] = this.f22127e;
                System.arraycopy(strArr, 0, strArr2, 1, length);
                super.mo19473b((String[]) Arrays.copyOf(strArr2, i10));
                return;
            }
        }
        super.mo19473b((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX INFO: renamed from: k */
    public final int m19474k() {
        return this.f21396j;
    }

    /* JADX INFO: renamed from: l */
    public final int m19475l() {
        return C4820j.m21710e() ? ScreenUtils.getPageHeight() : ScreenUtil.getInstance().getHeightPixels();
    }

    /* JADX INFO: renamed from: m */
    public final int m19476m() {
        return C4820j.m21710e() ? ScreenUtils.getScreenWidth() : ScreenUtil.getInstance().getWidthPixels();
    }

    /* JADX INFO: renamed from: n */
    public final int m19477n() {
        return this.f21395i;
    }

    /* JADX INFO: renamed from: o */
    public final int m19478o() {
        return this.f21394h;
    }

    /* JADX INFO: renamed from: p */
    public boolean m19479p() {
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        return abstractC4714bM21157g != null && abstractC4714bM21157g.mo21251y0();
    }

    @Override // com.baidu.navisdk.context.business.C4630a
    /* JADX INFO: renamed from: a */
    public void mo19470a(String str) {
    }

    @Override // com.baidu.navisdk.context.business.C4630a
    /* JADX INFO: renamed from: b */
    public void mo19472b(String str) {
        if (C4820j.m21710e()) {
            MToast.show(str);
        } else {
            super.mo19472b(str);
        }
    }
}
