package p528op;

import p687vo.C19614g0;
import p687vo.C19620j0;

/* JADX INFO: renamed from: op.m0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17029m0 extends C17025k0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17029m0(String str) {
        super(str);
        str.getClass();
    }

    @Override // p528op.AbstractC17004a
    /* JADX INFO: renamed from: F */
    public byte mo84475F() {
        String strMo84472C = mo84472C();
        int iMo84479J = mo84479J();
        if (iMo84479J >= strMo84472C.length() || iMo84479J == -1) {
            return (byte) 10;
        }
        this.f87574a = iMo84479J;
        return C17006b.m84510a(strMo84472C.charAt(iMo84479J));
    }

    @Override // p528op.C17025k0, p528op.AbstractC17004a
    /* JADX INFO: renamed from: J */
    public int mo84479J() {
        int i10;
        int iM93917l0 = this.f87574a;
        if (iM93917l0 == -1) {
            return iM93917l0;
        }
        String strMo84472C = mo84472C();
        while (iM93917l0 < strMo84472C.length()) {
            char cCharAt = strMo84472C.charAt(iM93917l0);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i10 = iM93917l0 + 1) >= strMo84472C.length()) {
                    break;
                }
                char cCharAt2 = strMo84472C.charAt(i10);
                if (cCharAt2 == '*') {
                    int iM93919m0 = C19614g0.m93919m0(strMo84472C, "*/", iM93917l0 + 2, false, 4, null);
                    if (iM93919m0 == -1) {
                        this.f87574a = strMo84472C.length();
                        AbstractC17004a.m84469z(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                        C19620j0.m93943a();
                        return 0;
                    }
                    iM93917l0 = iM93919m0 + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iM93917l0 = C19614g0.m93917l0(strMo84472C, '\n', iM93917l0 + 2, false, 4, null);
                    iM93917l0 = iM93917l0 == -1 ? strMo84472C.length() : iM93917l0 + 1;
                }
            }
        }
        this.f87574a = iM93917l0;
        return iM93917l0;
    }

    @Override // p528op.C17025k0, p528op.AbstractC17004a
    /* JADX INFO: renamed from: f */
    public boolean mo84490f() {
        int iMo84479J = mo84479J();
        if (iMo84479J >= mo84472C().length() || iMo84479J == -1) {
            return false;
        }
        return m84473D(mo84472C().charAt(iMo84479J));
    }

    @Override // p528op.C17025k0, p528op.AbstractC17004a
    /* JADX INFO: renamed from: k */
    public byte mo84495k() {
        String strMo84472C = mo84472C();
        int iMo84479J = mo84479J();
        if (iMo84479J >= strMo84472C.length() || iMo84479J == -1) {
            return (byte) 10;
        }
        this.f87574a = iMo84479J + 1;
        return C17006b.m84510a(strMo84472C.charAt(iMo84479J));
    }

    @Override // p528op.C17025k0, p528op.AbstractC17004a
    /* JADX INFO: renamed from: m */
    public void mo84497m(char c10) {
        String strMo84472C = mo84472C();
        int iMo84479J = mo84479J();
        if (iMo84479J >= strMo84472C.length() || iMo84479J == -1) {
            this.f87574a = -1;
            m84484P(c10);
        }
        char cCharAt = strMo84472C.charAt(iMo84479J);
        this.f87574a = iMo84479J + 1;
        if (cCharAt == c10) {
            return;
        }
        m84484P(c10);
    }
}
