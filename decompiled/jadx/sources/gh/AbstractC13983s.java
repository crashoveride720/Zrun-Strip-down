package gh;

import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;
import p490n6.C16412h0;
import p580qg.EnumC17666a;
import p580qg.EnumC17672g;
import p580qg.InterfaceC17687v;
import p732xg.C20165b;
import ph.C17462b;
import retrofit2.C18113c0;

/* JADX INFO: renamed from: gh.s */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC13983s implements InterfaceC17687v {

    /* JADX INFO: renamed from: a */
    public static final Pattern f77438a = Pattern.compile("[0-9]+");

    /* JADX INFO: renamed from: b */
    public static int m73840b(boolean[] zArr, int i10, int[] iArr, boolean z10) {
        int i11 = 0;
        for (int i12 : iArr) {
            int i13 = 0;
            while (i13 < i12) {
                zArr[i10] = z10;
                i13++;
                i10++;
            }
            i11 += i12;
            z10 = !z10;
        }
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public static void m73841c(String str) {
        if (f77438a.matcher(str).matches()) {
            return;
        }
        C16412h0.m82600a("Input should only contain digits 0-9");
    }

    /* JADX INFO: renamed from: g */
    public static C20165b m73842g(boolean[] zArr, int i10, int i11, int i12) {
        int length = zArr.length;
        int i13 = i12 + length;
        int iMax = Math.max(i10, i13);
        int iMax2 = Math.max(1, i11);
        int i14 = iMax / i13;
        int i15 = (iMax - (length * i14)) / 2;
        C20165b c20165b = new C20165b(iMax, iMax2);
        int i16 = 0;
        while (i16 < length) {
            if (zArr[i16]) {
                c20165b.m95426o(i15, 0, i14, iMax2);
            }
            i16++;
            i15 += i14;
        }
        return c20165b;
    }

    @Override // p580qg.InterfaceC17687v
    /* JADX INFO: renamed from: a */
    public C20165b mo1153a(String str, EnumC17666a enumC17666a, int i10, int i11, Map<EnumC17672g, ?> map) {
        if (str.isEmpty()) {
            C16412h0.m82600a("Found empty contents");
            return null;
        }
        if (i10 < 0 || i11 < 0) {
            C17462b.m85408a("Negative size is not allowed. Input: ", i10, i11);
            return null;
        }
        Collection<EnumC17666a> collectionMo73805f = mo73805f();
        if (collectionMo73805f != null && !collectionMo73805f.contains(enumC17666a)) {
            C18113c0.m88308a("Can only encode ", collectionMo73805f, ", but got ", enumC17666a);
            return null;
        }
        int iMo73843e = mo73843e();
        if (map != null) {
            EnumC17672g enumC17672g = EnumC17672g.MARGIN;
            if (map.containsKey(enumC17672g)) {
                iMo73843e = Integer.parseInt(map.get(enumC17672g).toString());
            }
        }
        return m73842g(mo73804d(str), i10, i11, iMo73843e);
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean[] mo73804d(String str);

    /* JADX INFO: renamed from: e */
    public int mo73843e() {
        return 10;
    }

    /* JADX INFO: renamed from: f */
    public abstract Collection<EnumC17666a> mo73805f();
}
