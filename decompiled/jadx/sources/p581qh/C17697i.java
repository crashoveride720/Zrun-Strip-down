package p581qh;

import p580qg.C17685t;

/* JADX INFO: renamed from: qh.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C17697i {

    /* JADX INFO: renamed from: a */
    public final boolean f90400a;

    public C17697i(boolean z10) {
        this.f90400a = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m86300a(C17685t[] c17685tArr) {
        if (!this.f90400a || c17685tArr == null || c17685tArr.length < 3) {
            return;
        }
        C17685t c17685t = c17685tArr[0];
        c17685tArr[0] = c17685tArr[2];
        c17685tArr[2] = c17685t;
    }
}
