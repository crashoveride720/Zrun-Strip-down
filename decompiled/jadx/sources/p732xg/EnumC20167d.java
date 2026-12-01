package p732xg;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.i18n.LocalizedMessage;
import p580qg.C17673h;

/* JADX INFO: renamed from: xg.d */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC20167d {
    Cp437(new int[]{0, 2}, new String[0]),
    ISO8859_1(new int[]{1, 3}, LocalizedMessage.DEFAULT_ENCODING),
    ISO8859_2(4, "ISO-8859-2"),
    ISO8859_3(5, "ISO-8859-3"),
    ISO8859_4(6, "ISO-8859-4"),
    ISO8859_5(7, "ISO-8859-5"),
    ISO8859_6(8, "ISO-8859-6"),
    ISO8859_7(9, "ISO-8859-7"),
    ISO8859_8(10, "ISO-8859-8"),
    ISO8859_9(11, "ISO-8859-9"),
    ISO8859_10(12, "ISO-8859-10"),
    ISO8859_11(13, "ISO-8859-11"),
    ISO8859_13(15, "ISO-8859-13"),
    ISO8859_14(16, "ISO-8859-14"),
    ISO8859_15(17, "ISO-8859-15"),
    ISO8859_16(18, "ISO-8859-16"),
    SJIS(20, "Shift_JIS"),
    Cp1250(21, "windows-1250"),
    Cp1251(22, "windows-1251"),
    Cp1252(23, "windows-1252"),
    Cp1256(24, "windows-1256"),
    UnicodeBigUnmarked(25, "UTF-16BE", "UnicodeBig"),
    UTF8(26, "UTF-8"),
    ASCII(new int[]{27, 170}, "US-ASCII"),
    Big5(28),
    GB18030(29, "GB2312", "EUC_CN", "GBK"),
    EUC_KR(30, "EUC-KR");


    /* JADX INFO: renamed from: D */
    public static final Map<Integer, EnumC20167d> f99812D = new HashMap();

    /* JADX INFO: renamed from: E */
    public static final Map<String, EnumC20167d> f99813E = new HashMap();

    /* JADX INFO: renamed from: a */
    public final int[] f99839a;

    /* JADX INFO: renamed from: b */
    public final String[] f99840b;

    static {
        for (EnumC20167d enumC20167d : values()) {
            for (int i10 : enumC20167d.f99839a) {
                f99812D.put(Integer.valueOf(i10), enumC20167d);
            }
            f99813E.put(enumC20167d.name(), enumC20167d);
            for (String str : enumC20167d.f99840b) {
                f99813E.put(str, enumC20167d);
            }
        }
    }

    EnumC20167d(int i10, String... strArr) {
        this.f99839a = new int[]{i10};
        this.f99840b = strArr;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC20167d m95433a(String str) {
        return f99813E.get(str);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC20167d m95434b(int i10) throws C17673h {
        if (i10 < 0 || i10 >= 900) {
            throw C17673h.m86239a();
        }
        return f99812D.get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: c */
    public int m95435c() {
        return this.f99839a[0];
    }

    EnumC20167d(int i10) {
        this(new int[]{i10}, new String[0]);
    }

    EnumC20167d(int[] iArr, String... strArr) {
        this.f99839a = iArr;
        this.f99840b = strArr;
    }
}
