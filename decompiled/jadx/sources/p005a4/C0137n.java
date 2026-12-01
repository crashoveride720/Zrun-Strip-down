package p005a4;

import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kg.AbstractC15407z;
import ng.C16475f;
import p567q2.C17592y;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: a4.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0137n extends AbstractC0132i {

    /* JADX INFO: renamed from: b */
    public final String f549b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public final String f550c;

    /* JADX INFO: renamed from: d */
    public final AbstractC15407z<String> f551d;

    public C0137n(String str, String str2, List<String> list) {
        super(str);
        C18598a.m90012a(!list.isEmpty());
        this.f549b = str2;
        AbstractC15407z<String> abstractC15407zM79735w = AbstractC15407z.m79735w(list);
        this.f551d = abstractC15407zM79735w;
        this.f550c = abstractC15407zM79735w.get(0);
    }

    /* JADX INFO: renamed from: b */
    public static List<Integer> m693b(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p567q2.C17593z.a
    /* JADX INFO: renamed from: a */
    public void mo660a(C17592y.b bVar) {
        String str = this.f537a;
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b10 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b10 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b10 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b10 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b10 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b10 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b10 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b10 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b10 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b10 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b10 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b10 = 11;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b10 = 12;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b10 = 13;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b10 = 14;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b10 = 15;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b10 = 16;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b10 = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b10 = 18;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b10 = 19;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b10 = 20;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b10 = 21;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b10 = 22;
                }
                break;
        }
        try {
            switch (b10) {
                case 0:
                case 10:
                    bVar.m85952P(this.f551d.get(0));
                    break;
                case 1:
                case 11:
                    bVar.m85957U(this.f551d.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = this.f551d.get(0);
                    bVar.m85970h0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).m85969g0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    bVar.m85953Q(this.f551d.get(0));
                    break;
                case 4:
                case 19:
                    bVar.m85951O(this.f551d.get(0));
                    break;
                case 5:
                case 20:
                    bVar.m85958V(this.f551d.get(0));
                    break;
                case 6:
                case 21:
                    String[] strArrM90404a1 = C18643w0.m90404a1(this.f551d.get(0), WatchConstant.FAT_FS_ROOT);
                    bVar.m85981s0(Integer.valueOf(Integer.parseInt(strArrM90404a1[0]))).m85980r0(strArrM90404a1.length > 1 ? Integer.valueOf(Integer.parseInt(strArrM90404a1[1])) : null);
                    break;
                case 7:
                case 17:
                    bVar.m85978p0(this.f551d.get(0));
                    break;
                case 8:
                case 16:
                    bVar.m85982t0(this.f551d.get(0));
                    break;
                case 9:
                case 22:
                    bVar.m85971i0(Integer.valueOf(Integer.parseInt(this.f551d.get(0))));
                    break;
                case 12:
                    Integer numM82792o = C16475f.m82792o(this.f551d.get(0));
                    if (numM82792o != null) {
                        String strM692a = C0133j.m692a(numM82792o.intValue());
                        if (strM692a != null) {
                            bVar.m85965c0(strM692a);
                        }
                    } else {
                        bVar.m85965c0(this.f551d.get(0));
                    }
                    break;
                case 14:
                    List<Integer> listM693b = m693b(this.f551d.get(0));
                    int size = listM693b.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.m85969g0(listM693b.get(2));
                            }
                        }
                        bVar.m85970h0(listM693b.get(1));
                    }
                    bVar.m85971i0(listM693b.get(0));
                    break;
                case 15:
                    List<Integer> listM693b2 = m693b(this.f551d.get(0));
                    int size2 = listM693b2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.m85972j0(listM693b2.get(2));
                            }
                        }
                        bVar.m85973k0(listM693b2.get(1));
                    }
                    bVar.m85974l0(listM693b2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0137n.class == obj.getClass()) {
            C0137n c0137n = (C0137n) obj;
            if (Objects.equals(this.f537a, c0137n.f537a) && Objects.equals(this.f549b, c0137n.f549b) && this.f551d.equals(c0137n.f551d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f537a.hashCode()) * 31;
        String str = this.f549b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f551d.hashCode();
    }

    @Override // p005a4.AbstractC0132i
    public String toString() {
        return this.f537a + ": description=" + this.f549b + ": values=" + this.f551d;
    }
}
