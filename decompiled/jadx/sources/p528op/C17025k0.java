package p528op;

import kotlin.jvm.internal.C15526s;
import p687vo.C19614g0;
import p687vo.C19620j0;

/* JADX INFO: renamed from: op.k0 */
/* JADX INFO: loaded from: classes5.dex */
public class C17025k0 extends AbstractC17004a {

    /* JADX INFO: renamed from: e */
    public final String f87647e;

    public C17025k0(String str) {
        str.getClass();
        this.f87647e = str;
    }

    @Override // p528op.AbstractC17004a
    /* JADX INFO: renamed from: E */
    public String mo84474E(String str, boolean z10) {
        str.getClass();
        int i10 = this.f87574a;
        try {
            if (mo84495k() == 6 && C15526s.m79938b(m84476G(z10), str)) {
                m84505v();
                if (mo84495k() == 5) {
                    return m84476G(z10);
                }
            }
            return null;
        } finally {
            this.f87574a = i10;
            m84505v();
        }
    }

    @Override // p528op.AbstractC17004a
    /* JADX INFO: renamed from: H */
    public int mo84477H(int i10) {
        if (i10 < mo84472C().length()) {
            return i10;
        }
        return -1;
    }

    @Override // p528op.AbstractC17004a
    /* JADX INFO: renamed from: J */
    public int mo84479J() {
        char cCharAt;
        int i10 = this.f87574a;
        if (i10 == -1) {
            return i10;
        }
        String strMo84472C = mo84472C();
        while (i10 < strMo84472C.length() && ((cCharAt = strMo84472C.charAt(i10)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i10++;
        }
        this.f87574a = i10;
        return i10;
    }

    @Override // p528op.AbstractC17004a
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public String mo84472C() {
        return this.f87647e;
    }

    @Override // p528op.AbstractC17004a
    /* JADX INFO: renamed from: f */
    public boolean mo84490f() {
        int i10 = this.f87574a;
        if (i10 == -1) {
            return false;
        }
        String strMo84472C = mo84472C();
        while (i10 < strMo84472C.length()) {
            char cCharAt = strMo84472C.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f87574a = i10;
                return m84473D(cCharAt);
            }
            i10++;
        }
        this.f87574a = i10;
        return false;
    }

    @Override // p528op.AbstractC17004a
    /* JADX INFO: renamed from: j */
    public String mo84494j() {
        mo84497m('\"');
        int i10 = this.f87574a;
        int iM93917l0 = C19614g0.m93917l0(mo84472C(), '\"', i10, false, 4, null);
        if (iM93917l0 != -1) {
            for (int i11 = i10; i11 < iM93917l0; i11++) {
                if (mo84472C().charAt(i11) == '\\') {
                    return m84501r(mo84472C(), this.f87574a, i11);
                }
            }
            this.f87574a = iM93917l0 + 1;
            return mo84472C().substring(i10, iM93917l0);
        }
        m84502s();
        String strM84512c = C17006b.m84512c((byte) 1);
        int i12 = this.f87574a;
        AbstractC17004a.m84469z(this, "Expected " + strM84512c + ", but had '" + ((i12 == mo84472C().length() || i12 < 0) ? "EOF" : String.valueOf(mo84472C().charAt(i12))) + "' instead", i12, null, 4, null);
        C19620j0.m93943a();
        return null;
    }

    @Override // p528op.AbstractC17004a
    /* JADX INFO: renamed from: k */
    public byte mo84495k() {
        String strMo84472C = mo84472C();
        int i10 = this.f87574a;
        while (i10 != -1 && i10 < strMo84472C.length()) {
            int i11 = i10 + 1;
            char cCharAt = strMo84472C.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f87574a = i11;
                return C17006b.m84510a(cCharAt);
            }
            i10 = i11;
        }
        this.f87574a = strMo84472C.length();
        return (byte) 10;
    }

    @Override // p528op.AbstractC17004a
    /* JADX INFO: renamed from: m */
    public void mo84497m(char c10) {
        if (this.f87574a == -1) {
            m84484P(c10);
        }
        String strMo84472C = mo84472C();
        int i10 = this.f87574a;
        while (i10 < strMo84472C.length()) {
            int i11 = i10 + 1;
            char cCharAt = strMo84472C.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f87574a = i11;
                if (cCharAt == c10) {
                    return;
                } else {
                    m84484P(c10);
                }
            }
            i10 = i11;
        }
        this.f87574a = -1;
        m84484P(c10);
    }
}
