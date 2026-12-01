package p528op;

import java.util.Arrays;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15566m;
import kp.InterfaceC15559f;
import p765yn.C20792l;

/* JADX INFO: renamed from: op.x */
/* JADX INFO: loaded from: classes5.dex */
public final class C17044x {

    /* JADX INFO: renamed from: a */
    public Object[] f87667a = new Object[8];

    /* JADX INFO: renamed from: b */
    public int[] f87668b;

    /* JADX INFO: renamed from: c */
    public int f87669c;

    /* JADX INFO: renamed from: op.x$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f87670a = new a();
    }

    public C17044x() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.f87668b = iArr;
        this.f87669c = -1;
    }

    /* JADX INFO: renamed from: a */
    public final String m84644a() {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = this.f87669c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f87667a[i11];
            if (obj instanceof InterfaceC15559f) {
                InterfaceC15559f interfaceC15559f = (InterfaceC15559f) obj;
                boolean zM79938b = C15526s.m79938b(interfaceC15559f.mo79985d(), AbstractC15566m.b.f83419a);
                int[] iArr = this.f87668b;
                if (!zM79938b) {
                    int i12 = iArr[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(interfaceC15559f.mo79987f(i12));
                    }
                } else if (iArr[i11] != -1) {
                    sb2.append("[");
                    sb2.append(this.f87668b[i11]);
                    sb2.append("]");
                }
            } else if (obj != a.f87670a) {
                sb2.append("['");
                sb2.append(obj);
                sb2.append("']");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public final void m84645b() {
        int i10 = this.f87669c;
        int[] iArr = this.f87668b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            this.f87669c = i10 - 1;
        }
        int i11 = this.f87669c;
        if (i11 != -1) {
            this.f87669c = i11 - 1;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m84646c(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        int i10 = this.f87669c + 1;
        this.f87669c = i10;
        if (i10 == this.f87667a.length) {
            m84648e();
        }
        this.f87667a[i10] = interfaceC15559f;
    }

    /* JADX INFO: renamed from: d */
    public final void m84647d() {
        int[] iArr = this.f87668b;
        int i10 = this.f87669c;
        if (iArr[i10] == -2) {
            this.f87667a[i10] = a.f87670a;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m84648e() {
        int i10 = this.f87669c * 2;
        this.f87667a = Arrays.copyOf(this.f87667a, i10);
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = -1;
        }
        C20792l.m97622i(this.f87668b, iArr, 0, 0, 0, 14, null);
        this.f87668b = iArr;
    }

    /* JADX INFO: renamed from: f */
    public final void m84649f(Object obj) {
        int[] iArr = this.f87668b;
        int i10 = this.f87669c;
        if (iArr[i10] != -2) {
            int i11 = i10 + 1;
            this.f87669c = i11;
            if (i11 == this.f87667a.length) {
                m84648e();
            }
        }
        Object[] objArr = this.f87667a;
        int i12 = this.f87669c;
        objArr[i12] = obj;
        this.f87668b[i12] = -2;
    }

    /* JADX INFO: renamed from: g */
    public final void m84650g(int i10) {
        this.f87668b[this.f87669c] = i10;
    }

    public String toString() {
        return m84644a();
    }
}
