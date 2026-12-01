package com.baidu.p055ar;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.ay */
/* JADX INFO: loaded from: classes.dex */
public class C2965ay {

    /* JADX INFO: renamed from: iM */
    private static volatile C2965ay f14168iM;

    /* JADX INFO: renamed from: iN */
    private List<C2964ax> f14169iN = new ArrayList();

    private C2965ay() {
    }

    /* JADX INFO: renamed from: bl */
    public static C2965ay m13068bl() {
        if (f14168iM == null) {
            synchronized (C2965ay.class) {
                try {
                    if (f14168iM == null) {
                        f14168iM = new C2965ay();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14168iM;
    }

    /* JADX INFO: renamed from: b */
    public C2964ax m13069b(int i10, int i11, int i12) {
        List<C2964ax> list = this.f14169iN;
        if (list != null) {
            for (C2964ax c2964ax : list) {
                if (c2964ax != null && c2964ax.mTextureId == i10) {
                    c2964ax.m13067h(i11, i12);
                    return c2964ax;
                }
            }
        }
        C2964ax c2964ax2 = new C2964ax();
        c2964ax2.m13065a(i10, i11, i12);
        List<C2964ax> list2 = this.f14169iN;
        if (list2 != null) {
            list2.add(c2964ax2);
        }
        return c2964ax2;
    }

    /* JADX INFO: renamed from: m */
    public C2964ax m13070m(int i10) {
        List<C2964ax> list = this.f14169iN;
        if (list == null) {
            return null;
        }
        for (C2964ax c2964ax : list) {
            if (c2964ax != null && c2964ax.mTextureId == i10) {
                return c2964ax;
            }
        }
        return null;
    }

    public void release() {
        List<C2964ax> list = this.f14169iN;
        if (list != null) {
            for (C2964ax c2964ax : list) {
                if (c2964ax != null) {
                    c2964ax.release();
                }
            }
            this.f14169iN.clear();
        }
        if (f14168iM != null) {
            f14168iM = null;
        }
    }
}
