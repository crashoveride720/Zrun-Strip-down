package p528op;

import java.util.Arrays;
import to.C18912h;

/* JADX INFO: renamed from: op.b0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17007b0 implements InterfaceC17032o {

    /* JADX INFO: renamed from: a */
    public char[] f87578a = C17012e.f87592c.m84544d();

    /* JADX INFO: renamed from: b */
    public int f87579b;

    @Override // p528op.InterfaceC17032o
    /* JADX INFO: renamed from: a */
    public void mo84513a(char c10) {
        m84516d(1);
        char[] cArr = this.f87578a;
        int i10 = this.f87579b;
        this.f87579b = i10 + 1;
        cArr[i10] = c10;
    }

    @Override // p528op.InterfaceC17032o
    /* JADX INFO: renamed from: b */
    public void mo84514b(String str) {
        str.getClass();
        m84516d(str.length() + 2);
        char[] cArr = this.f87578a;
        int i10 = this.f87579b;
        int i11 = i10 + 1;
        cArr[i10] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        for (int i13 = i11; i13 < i12; i13++) {
            char c10 = cArr[i13];
            if (c10 < C17031n0.m84604a().length && C17031n0.m84604a()[c10] != 0) {
                m84515c(i13 - i11, i13, str);
                return;
            }
        }
        cArr[i12] = '\"';
        this.f87579b = i12 + 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m84515c(int i10, int i11, String str) {
        byte b10;
        int length = str.length();
        while (i10 < length) {
            int iM84517e = m84517e(i11, 2);
            char cCharAt = str.charAt(i10);
            if (cCharAt >= C17031n0.m84604a().length || (b10 = C17031n0.m84604a()[cCharAt]) == 0) {
                int i12 = iM84517e + 1;
                this.f87578a[iM84517e] = cCharAt;
                i11 = i12;
            } else if (b10 == 1) {
                String str2 = C17031n0.m84605b()[cCharAt];
                str2.getClass();
                int iM84517e2 = m84517e(iM84517e, str2.length());
                str2.getChars(0, str2.length(), this.f87578a, iM84517e2);
                i11 = iM84517e2 + str2.length();
                this.f87579b = i11;
            } else {
                char[] cArr = this.f87578a;
                cArr[iM84517e] = '\\';
                cArr[iM84517e + 1] = (char) b10;
                i11 = iM84517e + 2;
                this.f87579b = i11;
            }
            i10++;
        }
        int iM84517e3 = m84517e(i11, 1);
        this.f87578a[iM84517e3] = '\"';
        this.f87579b = iM84517e3 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m84516d(int i10) {
        m84517e(this.f87579b, i10);
    }

    /* JADX INFO: renamed from: e */
    public final int m84517e(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f87578a;
        if (cArr.length <= i12) {
            this.f87578a = Arrays.copyOf(cArr, C18912h.m91892d(i12, i10 * 2));
        }
        return i10;
    }

    /* JADX INFO: renamed from: f */
    public void m84518f() {
        C17012e.f87592c.m84543c(this.f87578a);
    }

    public String toString() {
        return new String(this.f87578a, 0, this.f87579b);
    }

    @Override // p528op.InterfaceC17032o
    public void write(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        m84516d(length);
        str.getChars(0, str.length(), this.f87578a, this.f87579b);
        this.f87579b += length;
    }

    @Override // p528op.InterfaceC17032o
    public void writeLong(long j10) {
        write(String.valueOf(j10));
    }
}
