package p472m3;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p005a4.C0128e;
import p005a4.C0134k;
import p567q2.C17593z;
import p631t2.C18643w0;

/* JADX INFO: renamed from: m3.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15862b0 {

    /* JADX INFO: renamed from: c */
    public static final Pattern f84155c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a */
    public int f84156a = -1;

    /* JADX INFO: renamed from: b */
    public int f84157b = -1;

    /* JADX INFO: renamed from: a */
    public boolean m81116a() {
        return (this.f84156a == -1 || this.f84157b == -1) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m81117b(String str) {
        Matcher matcher = f84155c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i10 = Integer.parseInt((String) C18643w0.m90423h(matcher.group(1)), 16);
            int i11 = Integer.parseInt((String) C18643w0.m90423h(matcher.group(2)), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.f84156a = i10;
            this.f84157b = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m81118c(C17593z c17593z) {
        for (int i10 = 0; i10 < c17593z.m85987e(); i10++) {
            C17593z.a aVarM85986d = c17593z.m85986d(i10);
            if (aVarM85986d instanceof C0128e) {
                C0128e c0128e = (C0128e) aVarM85986d;
                if ("iTunSMPB".equals(c0128e.f526c) && m81117b(c0128e.f527d)) {
                    return true;
                }
            } else if (aVarM85986d instanceof C0134k) {
                C0134k c0134k = (C0134k) aVarM85986d;
                if ("com.apple.iTunes".equals(c0134k.f539b) && "iTunSMPB".equals(c0134k.f540c) && m81117b(c0134k.f541d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
