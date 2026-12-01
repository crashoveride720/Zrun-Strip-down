package p360h4;

import com.baidu.mapapi.UIMsg;
import java.io.IOException;
import java.util.Arrays;
import p472m3.C15895s;
import p472m3.InterfaceC15891q;
import p631t2.C18598a;
import p631t2.C18615i0;

/* JADX INFO: renamed from: h4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C14148e {

    /* JADX INFO: renamed from: a */
    public final C14149f f78146a = new C14149f();

    /* JADX INFO: renamed from: b */
    public final C18615i0 f78147b = new C18615i0(new byte[UIMsg.m_AppUI.V_WM_WIFISTATECHANGE], 0);

    /* JADX INFO: renamed from: c */
    public int f78148c = -1;

    /* JADX INFO: renamed from: d */
    public int f78149d;

    /* JADX INFO: renamed from: e */
    public boolean f78150e;

    /* JADX INFO: renamed from: a */
    public final int m74514a(int i10) {
        int i11;
        int i12 = 0;
        this.f78149d = 0;
        do {
            int i13 = this.f78149d;
            int i14 = i10 + i13;
            C14149f c14149f = this.f78146a;
            if (i14 >= c14149f.f78157g) {
                break;
            }
            int[] iArr = c14149f.f78160j;
            this.f78149d = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    /* JADX INFO: renamed from: b */
    public C14149f m74515b() {
        return this.f78146a;
    }

    /* JADX INFO: renamed from: c */
    public C18615i0 m74516c() {
        return this.f78147b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m74517d(InterfaceC15891q interfaceC15891q) throws IOException {
        int i10;
        C18598a.m90018g(interfaceC15891q != null);
        if (this.f78150e) {
            this.f78150e = false;
            this.f78147b.m90107W(0);
        }
        while (!this.f78150e) {
            if (this.f78148c < 0) {
                if (!this.f78146a.m74522c(interfaceC15891q) || !this.f78146a.m74520a(interfaceC15891q, true)) {
                    return false;
                }
                C14149f c14149f = this.f78146a;
                int iM74514a = c14149f.f78158h;
                if ((c14149f.f78152b & 1) == 1 && this.f78147b.m90121j() == 0) {
                    iM74514a += m74514a(0);
                    i10 = this.f78149d;
                } else {
                    i10 = 0;
                }
                if (!C15895s.m81299f(interfaceC15891q, iM74514a)) {
                    return false;
                }
                this.f78148c = i10;
            }
            int iM74514a2 = m74514a(this.f78148c);
            int i11 = this.f78148c + this.f78149d;
            if (iM74514a2 > 0) {
                C18615i0 c18615i0 = this.f78147b;
                c18615i0.m90116d(c18615i0.m90121j() + iM74514a2);
                if (!C15895s.m81298e(interfaceC15891q, this.f78147b.m90119f(), this.f78147b.m90121j(), iM74514a2)) {
                    return false;
                }
                C18615i0 c18615i1 = this.f78147b;
                c18615i1.m90110Z(c18615i1.m90121j() + iM74514a2);
                this.f78150e = this.f78146a.f78160j[i11 + (-1)] != 255;
            }
            if (i11 == this.f78146a.f78157g) {
                i11 = -1;
            }
            this.f78148c = i11;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m74518e() {
        this.f78146a.m74521b();
        this.f78147b.m90107W(0);
        this.f78148c = -1;
        this.f78150e = false;
    }

    /* JADX INFO: renamed from: f */
    public void m74519f() {
        if (this.f78147b.m90119f().length == 65025) {
            return;
        }
        C18615i0 c18615i0 = this.f78147b;
        c18615i0.m90109Y(Arrays.copyOf(c18615i0.m90119f(), Math.max(UIMsg.m_AppUI.V_WM_WIFISTATECHANGE, this.f78147b.m90121j())), this.f78147b.m90121j());
    }
}
