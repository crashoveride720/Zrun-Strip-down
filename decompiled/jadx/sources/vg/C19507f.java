package vg;

import android.content.Intent;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import p580qg.EnumC17666a;

/* JADX INFO: renamed from: vg.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C19507f {

    /* JADX INFO: renamed from: a */
    public static final Pattern f97953a = Pattern.compile(SystemInfoUtil.COMMA);

    /* JADX INFO: renamed from: b */
    public static final Set<EnumC17666a> f97954b;

    /* JADX INFO: renamed from: c */
    public static final Set<EnumC17666a> f97955c;

    /* JADX INFO: renamed from: d */
    public static final Set<EnumC17666a> f97956d;

    /* JADX INFO: renamed from: e */
    public static final Set<EnumC17666a> f97957e;

    /* JADX INFO: renamed from: f */
    public static final Set<EnumC17666a> f97958f;

    /* JADX INFO: renamed from: g */
    public static final Set<EnumC17666a> f97959g;

    /* JADX INFO: renamed from: h */
    public static final Set<EnumC17666a> f97960h;

    /* JADX INFO: renamed from: i */
    public static final Map<String, Set<EnumC17666a>> f97961i;

    static {
        EnumSet enumSetOf = EnumSet.of(EnumC17666a.QR_CODE);
        f97957e = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(EnumC17666a.DATA_MATRIX);
        f97958f = enumSetOf2;
        EnumSet enumSetOf3 = EnumSet.of(EnumC17666a.AZTEC);
        f97959g = enumSetOf3;
        EnumSet enumSetOf4 = EnumSet.of(EnumC17666a.PDF_417);
        f97960h = enumSetOf4;
        EnumSet enumSetOf5 = EnumSet.of(EnumC17666a.UPC_A, EnumC17666a.UPC_E, EnumC17666a.EAN_13, EnumC17666a.EAN_8, EnumC17666a.RSS_14, EnumC17666a.RSS_EXPANDED);
        f97954b = enumSetOf5;
        EnumSet enumSetOf6 = EnumSet.of(EnumC17666a.CODE_39, EnumC17666a.CODE_93, EnumC17666a.CODE_128, EnumC17666a.ITF, EnumC17666a.CODABAR);
        f97955c = enumSetOf6;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf5);
        f97956d = enumSetCopyOf;
        enumSetCopyOf.addAll(enumSetOf6);
        HashMap map = new HashMap();
        f97961i = map;
        map.put("ONE_D_MODE", enumSetCopyOf);
        map.put("PRODUCT_MODE", enumSetOf5);
        map.put("QR_CODE_MODE", enumSetOf);
        map.put("DATA_MATRIX_MODE", enumSetOf2);
        map.put("AZTEC_MODE", enumSetOf3);
        map.put("PDF417_MODE", enumSetOf4);
    }

    /* JADX INFO: renamed from: a */
    public static Set<EnumC17666a> m93694a(Intent intent) {
        String stringExtra = intent.getStringExtra("SCAN_FORMATS");
        return m93695b(stringExtra != null ? Arrays.asList(f97953a.split(stringExtra)) : null, intent.getStringExtra("SCAN_MODE"));
    }

    /* JADX INFO: renamed from: b */
    public static Set<EnumC17666a> m93695b(Iterable<String> iterable, String str) {
        if (iterable != null) {
            EnumSet enumSetNoneOf = EnumSet.noneOf(EnumC17666a.class);
            try {
                Iterator<String> it = iterable.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(EnumC17666a.valueOf(it.next()));
                }
                return enumSetNoneOf;
            } catch (IllegalArgumentException unused) {
            }
        }
        if (str != null) {
            return f97961i.get(str);
        }
        return null;
    }
}
