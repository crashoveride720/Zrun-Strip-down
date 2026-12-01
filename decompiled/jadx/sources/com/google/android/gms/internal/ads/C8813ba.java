package com.google.android.gms.internal.ads;

import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ba */
/* JADX INFO: loaded from: classes4.dex */
public final class C8813ba extends C9594w9 {

    /* JADX INFO: renamed from: b */
    public final String f44369b;

    /* JADX INFO: renamed from: c */
    public final m94 f44370c;

    public C8813ba(String str, String str2, List list) {
        super(str);
        g64.m49630a(!list.isEmpty());
        this.f44369b = str2;
        m94 m94VarM52742y = m94.m52742y(list);
        this.f44370c = m94VarM52742y;
    }

    /* JADX INFO: renamed from: b */
    public static List m46890b(String str) {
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

    /* JADX WARN: Code duplicated, block: B:96:0x01ca A[Catch: NumberFormatException | StringIndexOutOfBoundsException -> 0x024a, TryCatch #0 {NumberFormatException | StringIndexOutOfBoundsException -> 0x024a, blocks: (B:81:0x016f, B:94:0x01c1, B:96:0x01ca, B:97:0x01d4, B:18:0x0051, B:20:0x005a, B:21:0x0064, B:113:0x0223), top: B:124:0x000e }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.InterfaceC9486td
    /* JADX INFO: renamed from: a */
    public final void mo46891a(C9409rb c9409rb) {
        Integer numValueOf;
        String str = this.f58970a;
        try {
            switch (str.hashCode()) {
                case 82815:
                    if (!str.equals("TAL")) {
                    }
                    c9409rb.m55032B((CharSequence) this.f44370c.get(0));
                    break;
                case 82878:
                    if (!str.equals("TCM")) {
                    }
                    c9409rb.m55045O((CharSequence) this.f44370c.get(0));
                    break;
                case 82897:
                    if (!str.equals("TDA")) {
                    }
                    String str2 = (String) this.f44370c.get(0);
                    int i10 = Integer.parseInt(str2.substring(2, 4));
                    int i11 = Integer.parseInt(str2.substring(0, 2));
                    c9409rb.m55039I(Integer.valueOf(i10));
                    c9409rb.m55040J(Integer.valueOf(i11));
                    break;
                case 83253:
                    if (!str.equals("TP1")) {
                    }
                    c9409rb.m55031A((CharSequence) this.f44370c.get(0));
                    break;
                case 83254:
                    if (!str.equals("TP2")) {
                    }
                    c9409rb.m55033C((CharSequence) this.f44370c.get(0));
                    break;
                case 83255:
                    if (!str.equals("TP3")) {
                    }
                    c9409rb.m55046P((CharSequence) this.f44370c.get(0));
                    break;
                case 83341:
                    if (!str.equals("TRK")) {
                    }
                    String str3 = (String) this.f44370c.get(0);
                    String str4 = m93.f52494a;
                    String[] strArrSplit = str3.split(WatchConstant.FAT_FS_ROOT, -1);
                    int i12 = Integer.parseInt(strArrSplit[0]);
                    numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    c9409rb.m55036F(Integer.valueOf(i12));
                    c9409rb.m55037G(numValueOf);
                    break;
                case 83378:
                    if (!str.equals("TT2")) {
                    }
                    c9409rb.m55081z((CharSequence) this.f44370c.get(0));
                    break;
                case 83536:
                    if (!str.equals("TXT")) {
                    }
                    c9409rb.m55044N((CharSequence) this.f44370c.get(0));
                    break;
                case 83552:
                    if (!str.equals("TYE")) {
                    }
                    c9409rb.m55038H(Integer.valueOf(Integer.parseInt((String) this.f44370c.get(0))));
                    break;
                case 2567331:
                    if (!str.equals("TALB")) {
                    }
                    c9409rb.m55032B((CharSequence) this.f44370c.get(0));
                    break;
                case 2569357:
                    if (!str.equals("TCOM")) {
                    }
                    c9409rb.m55045O((CharSequence) this.f44370c.get(0));
                    break;
                case 2569358:
                    if (str.equals("TCON")) {
                        m94 m94Var = this.f44370c;
                        Integer numM49201g = fd4.m49201g((String) m94Var.get(0), 10);
                        if (numM49201g != null) {
                            String strM57771a = C9631x9.m57771a(numM49201g.intValue());
                            if (strM57771a != null) {
                                c9409rb.m55050T(strM57771a);
                            }
                        } else {
                            c9409rb.m55050T((CharSequence) m94Var.get(0));
                        }
                    }
                    break;
                case 2569891:
                    if (!str.equals("TDAT")) {
                    }
                    String str5 = (String) this.f44370c.get(0);
                    int i13 = Integer.parseInt(str5.substring(2, 4));
                    int i14 = Integer.parseInt(str5.substring(0, 2));
                    c9409rb.m55039I(Integer.valueOf(i13));
                    c9409rb.m55040J(Integer.valueOf(i14));
                    break;
                case 2570401:
                    if (str.equals("TDRC")) {
                        List listM46890b = m46890b((String) this.f44370c.get(0));
                        int size = listM46890b.size();
                        if (size != 1) {
                            if (size != 2) {
                                if (size == 3) {
                                    c9409rb.m55040J((Integer) listM46890b.get(2));
                                }
                            }
                            c9409rb.m55039I((Integer) listM46890b.get(1));
                        }
                        c9409rb.m55038H((Integer) listM46890b.get(0));
                    }
                    break;
                case 2570410:
                    if (str.equals("TDRL")) {
                        List listM46890b2 = m46890b((String) this.f44370c.get(0));
                        int size2 = listM46890b2.size();
                        if (size2 != 1) {
                            if (size2 != 2) {
                                if (size2 == 3) {
                                    c9409rb.m55043M((Integer) listM46890b2.get(2));
                                }
                            }
                            c9409rb.m55042L((Integer) listM46890b2.get(1));
                        }
                        c9409rb.m55041K((Integer) listM46890b2.get(0));
                    }
                    break;
                case 2571565:
                    if (!str.equals("TEXT")) {
                    }
                    c9409rb.m55044N((CharSequence) this.f44370c.get(0));
                    break;
                case 2575251:
                    if (!str.equals("TIT2")) {
                    }
                    c9409rb.m55081z((CharSequence) this.f44370c.get(0));
                    break;
                case 2581512:
                    if (!str.equals("TPE1")) {
                    }
                    c9409rb.m55031A((CharSequence) this.f44370c.get(0));
                    break;
                case 2581513:
                    if (!str.equals("TPE2")) {
                    }
                    c9409rb.m55033C((CharSequence) this.f44370c.get(0));
                    break;
                case 2581514:
                    if (!str.equals("TPE3")) {
                    }
                    c9409rb.m55046P((CharSequence) this.f44370c.get(0));
                    break;
                case 2581856:
                    if (str.equals("TPOS")) {
                        String str6 = (String) this.f44370c.get(0);
                        String str7 = m93.f52494a;
                        String[] strArrSplit2 = str6.split(WatchConstant.FAT_FS_ROOT, -1);
                        int i15 = Integer.parseInt(strArrSplit2[0]);
                        numValueOf = strArrSplit2.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit2[1])) : null;
                        c9409rb.m55048R(Integer.valueOf(i15));
                        c9409rb.m55049S(numValueOf);
                    }
                    break;
                case 2583398:
                    if (!str.equals("TRCK")) {
                    }
                    String str8 = (String) this.f44370c.get(0);
                    String str9 = m93.f52494a;
                    String[] strArrSplit3 = str8.split(WatchConstant.FAT_FS_ROOT, -1);
                    int i16 = Integer.parseInt(strArrSplit3[0]);
                    if (strArrSplit3.length > 1) {
                    }
                    c9409rb.m55036F(Integer.valueOf(i16));
                    c9409rb.m55037G(numValueOf);
                    break;
                case 2584864:
                    if (str.equals("TSST")) {
                        c9409rb.m55047Q((CharSequence) this.f44370c.get(0));
                    }
                    break;
                case 2590194:
                    if (!str.equals("TYER")) {
                    }
                    c9409rb.m55038H(Integer.valueOf(Integer.parseInt((String) this.f44370c.get(0))));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8813ba.class == obj.getClass()) {
            C8813ba c8813ba = (C8813ba) obj;
            if (Objects.equals(this.f58970a, c8813ba.f58970a) && Objects.equals(this.f44369b, c8813ba.f44369b) && this.f44370c.equals(c8813ba.f44370c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f58970a.hashCode() + 527;
        String str = this.f44369b;
        return (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31) + this.f44370c.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.C9594w9
    public final String toString() {
        String strValueOf = String.valueOf(this.f44370c);
        String str = this.f58970a;
        int length = String.valueOf(str).length();
        String str2 = this.f44369b;
        StringBuilder sb2 = new StringBuilder(length + 14 + String.valueOf(str2).length() + 9 + strValueOf.length());
        sb2.append(str);
        sb2.append(": description=");
        sb2.append(str2);
        sb2.append(": values=");
        sb2.append(strValueOf);
        return sb2.toString();
    }
}
