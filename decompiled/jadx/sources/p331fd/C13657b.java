package p331fd;

import android.text.TextUtils;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import java.util.regex.Pattern;
import kg.AbstractC15357e0;
import kg.C15361f1;
import kg.C15369i0;
import p416jg.C14880c;

/* JADX INFO: renamed from: fd.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13657b {

    /* JADX INFO: renamed from: d */
    public static final Pattern f76373d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e */
    public static final AbstractC15357e0<String> f76374e = AbstractC15357e0.m79442A("auto", "none");

    /* JADX INFO: renamed from: f */
    public static final AbstractC15357e0<String> f76375f = AbstractC15357e0.m79443C("dot", "sesame", "circle");

    /* JADX INFO: renamed from: g */
    public static final AbstractC15357e0<String> f76376g = AbstractC15357e0.m79442A("filled", NavigationLuaField.NAVI_LUA_NPC_OPEN);

    /* JADX INFO: renamed from: h */
    public static final AbstractC15357e0<String> f76377h = AbstractC15357e0.m79443C("after", "before", "outside");

    /* JADX INFO: renamed from: a */
    public final int f76378a;

    /* JADX INFO: renamed from: b */
    public final int f76379b;

    /* JADX INFO: renamed from: c */
    public final int f76380c;

    public C13657b(int i10, int i11, int i12) {
        this.f76378a = i10;
        this.f76379b = i11;
        this.f76380c = i12;
    }

    /* JADX INFO: renamed from: a */
    public static C13657b m72875a(String str) {
        if (str == null) {
            return null;
        }
        String strM77251e = C14880c.m77251e(str.trim());
        if (strM77251e.isEmpty()) {
            return null;
        }
        return m72876b(AbstractC15357e0.m79451v(TextUtils.split(strM77251e, f76373d)));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX INFO: renamed from: b */
    public static C13657b m72876b(AbstractC15357e0<String> abstractC15357e0) {
        int i10;
        C15361f1.e eVarM79467e;
        int i11;
        C15361f1.e eVarM79467e2;
        C15361f1.e eVarM79467e3;
        String str;
        int iHashCode;
        int i12;
        String str2;
        int iHashCode2;
        String str3;
        int iHashCode3;
        String str4 = (String) C15369i0.m79512e(C15361f1.m79467e(f76377h, abstractC15357e0), "outside");
        int iHashCode4 = str4.hashCode();
        int i13 = 1;
        if (iHashCode4 != -1392885889) {
            if (iHashCode4 != -1106037339) {
                if (iHashCode4 == 92734940 && str4.equals("after")) {
                    i10 = 2;
                }
            } else if (str4.equals("outside")) {
                i10 = -2;
            }
            eVarM79467e = C15361f1.m79467e(f76374e, abstractC15357e0);
            i11 = -1;
            if (!eVarM79467e.isEmpty()) {
                str3 = (String) eVarM79467e.iterator().next();
                iHashCode3 = str3.hashCode();
                if (iHashCode3 != 3005871) {
                    str3.equals("auto");
                } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                    i11 = 0;
                }
                return new C13657b(i11, 0, i10);
            }
            eVarM79467e2 = C15361f1.m79467e(f76376g, abstractC15357e0);
            eVarM79467e3 = C15361f1.m79467e(f76375f, abstractC15357e0);
            if (!eVarM79467e2.isEmpty() && eVarM79467e3.isEmpty()) {
                return new C13657b(-1, 0, i10);
            }
            str = (String) C15369i0.m79512e(eVarM79467e2, "filled");
            iHashCode = str.hashCode();
            if (iHashCode != -1274499742) {
                if (iHashCode == 3417674 && str.equals(NavigationLuaField.NAVI_LUA_NPC_OPEN)) {
                    i12 = 2;
                }
                str2 = (String) C15369i0.m79512e(eVarM79467e3, "circle");
                iHashCode2 = str2.hashCode();
                if (iHashCode2 != -1360216880) {
                    str2.equals("circle");
                } else if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str2.equals("dot")) {
                        i13 = 2;
                    }
                } else if (str2.equals("sesame")) {
                    i13 = 3;
                }
                return new C13657b(i13, i12, i10);
            }
            str.equals("filled");
            i12 = 1;
            str2 = (String) C15369i0.m79512e(eVarM79467e3, "circle");
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals("circle");
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i13 = 2;
                }
            } else if (str2.equals("sesame")) {
                i13 = 3;
            }
            return new C13657b(i13, i12, i10);
        }
        str4.equals("before");
        i10 = 1;
        eVarM79467e = C15361f1.m79467e(f76374e, abstractC15357e0);
        i11 = -1;
        if (!eVarM79467e.isEmpty()) {
            str3 = (String) eVarM79467e.iterator().next();
            iHashCode3 = str3.hashCode();
            if (iHashCode3 != 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192) {
                i11 = 0;
            }
            return new C13657b(i11, 0, i10);
        }
        eVarM79467e2 = C15361f1.m79467e(f76376g, abstractC15357e0);
        eVarM79467e3 = C15361f1.m79467e(f76375f, abstractC15357e0);
        if (!eVarM79467e2.isEmpty()) {
        }
        str = (String) C15369i0.m79512e(eVarM79467e2, "filled");
        iHashCode = str.hashCode();
        if (iHashCode != -1274499742) {
            if (iHashCode == 3417674) {
                i12 = 2;
            }
            str2 = (String) C15369i0.m79512e(eVarM79467e3, "circle");
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals("circle");
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i13 = 2;
                }
            } else if (str2.equals("sesame")) {
                i13 = 3;
            }
            return new C13657b(i13, i12, i10);
        }
        str.equals("filled");
        i12 = 1;
        str2 = (String) C15369i0.m79512e(eVarM79467e3, "circle");
        iHashCode2 = str2.hashCode();
        if (iHashCode2 != -1360216880) {
            str2.equals("circle");
        } else if (iHashCode2 != -905816648) {
            if (iHashCode2 == 99657) {
                i13 = 2;
            }
        } else if (str2.equals("sesame")) {
            i13 = 3;
        }
        return new C13657b(i13, i12, i10);
    }
}
