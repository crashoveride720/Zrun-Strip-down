package p647u2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ng.C16475f;
import p416jg.C14885h;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: u2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C18944b implements C17593z.a {

    /* JADX INFO: renamed from: a */
    public final String f96207a;

    /* JADX INFO: renamed from: b */
    public final byte[] f96208b;

    /* JADX INFO: renamed from: c */
    public final int f96209c;

    /* JADX INFO: renamed from: d */
    public final int f96210d;

    public C18944b(String str, byte[] bArr, int i10, int i11) {
        m92050d(str, bArr, i11);
        this.f96207a = str;
        this.f96208b = bArr;
        this.f96209c = i10;
        this.f96210d = i11;
    }

    /* JADX INFO: renamed from: c */
    public static String m92049c(List<Integer> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("track types = ");
        C14885h.m77260f(',').m77263b(sb2, list);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static void m92050d(String str, byte[] bArr, int i10) {
        byte b10;
        str.getClass();
        boolean z10 = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i10 == 23 && bArr.length == 4) {
                    z10 = true;
                }
                C18598a.m90012a(z10);
                break;
            case "auxiliary.tracks.interleaved":
                if (i10 == 75 && bArr.length == 1 && ((b10 = bArr[0]) == 0 || b10 == 1)) {
                    z10 = true;
                }
                C18598a.m90012a(z10);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i10 == 78 && bArr.length == 8) {
                    z10 = true;
                }
                C18598a.m90012a(z10);
                break;
            case "auxiliary.tracks.map":
                C18598a.m90012a(i10 == 0);
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public List<Integer> m92051b() {
        C18598a.m90019h(this.f96207a.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte b10 = this.f96208b[1];
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < b10; i10++) {
            arrayList.add(Integer.valueOf(this.f96208b[i10 + 2]));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C18944b.class == obj.getClass()) {
            C18944b c18944b = (C18944b) obj;
            if (this.f96207a.equals(c18944b.f96207a) && Arrays.equals(this.f96208b, c18944b.f96208b) && this.f96209c == c18944b.f96209c && this.f96210d == c18944b.f96210d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f96207a.hashCode()) * 31) + Arrays.hashCode(this.f96208b)) * 31) + this.f96209c) * 31) + this.f96210d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    public String toString() {
        String strM92049c;
        int i10 = this.f96210d;
        if (i10 != 0) {
            if (i10 == 1) {
                strM92049c = C18643w0.m90360F(this.f96208b);
            } else if (i10 == 23) {
                strM92049c = String.valueOf(Float.intBitsToFloat(C16475f.m82785h(this.f96208b)));
            } else if (i10 == 67) {
                strM92049c = String.valueOf(C16475f.m82785h(this.f96208b));
            } else if (i10 == 75) {
                strM92049c = String.valueOf(Byte.toUnsignedInt(this.f96208b[0]));
            } else if (i10 != 78) {
                strM92049c = C18643w0.m90416e1(this.f96208b);
            } else {
                strM92049c = String.valueOf(new C18615i0(this.f96208b).m90103S());
            }
        } else if (this.f96207a.equals("auxiliary.tracks.map")) {
            strM92049c = m92049c(m92051b());
        } else {
            strM92049c = C18643w0.m90416e1(this.f96208b);
        }
        return "mdta: key=" + this.f96207a + ", value=" + strM92049c;
    }
}
