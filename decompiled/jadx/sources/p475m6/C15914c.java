package p475m6;

import com.android.mltcode.paycertification.utils.RandomUtil;
import java.util.concurrent.ThreadLocalRandom;
import p452l6.C15636a;

/* JADX INFO: renamed from: m6.c */
/* JADX INFO: loaded from: classes.dex */
public class C15914c {

    /* JADX INFO: renamed from: a */
    public static final String f84401a = RandomUtil.BASE_CHAR.toUpperCase() + RandomUtil.BASE_CHAR_NUMBER;

    /* JADX INFO: renamed from: a */
    public static ThreadLocalRandom m81355a() {
        return ThreadLocalRandom.current();
    }

    /* JADX INFO: renamed from: b */
    public static int m81356b(int i10) {
        return m81355a().nextInt(i10);
    }

    /* JADX INFO: renamed from: c */
    public static String m81357c(String str, int i10) {
        if (C15636a.m80248a(str)) {
            return "";
        }
        if (i10 < 1) {
            i10 = 1;
        }
        StringBuilder sb2 = new StringBuilder(i10);
        int length = str.length();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(str.charAt(m81356b(length)));
        }
        return sb2.toString();
    }
}
