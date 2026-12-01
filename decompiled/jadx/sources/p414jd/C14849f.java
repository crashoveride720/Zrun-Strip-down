package p414jd;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.p251ui.R$string;
import java.util.Locale;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15714w;
import p640tb.C18822o1;

/* JADX INFO: renamed from: jd.f */
/* JADX INFO: loaded from: classes3.dex */
public class C14849f implements InterfaceC14858j0 {

    /* JADX INFO: renamed from: a */
    public final Resources f80948a;

    public C14849f(Resources resources) {
        this.f80948a = (Resources) C15678a.m80393e(resources);
    }

    /* JADX INFO: renamed from: i */
    public static int m77150i(C18822o1 c18822o1) {
        int iM80736i = C15714w.m80736i(c18822o1.f95614l);
        if (iM80736i != -1) {
            return iM80736i;
        }
        if (C15714w.m80738k(c18822o1.f95611i) != null) {
            return 2;
        }
        if (C15714w.m80729b(c18822o1.f95611i) != null) {
            return 1;
        }
        if (c18822o1.f95619q == -1 && c18822o1.f95620r == -1) {
            return (c18822o1.f95627y == -1 && c18822o1.f95628z == -1) ? -1 : 1;
        }
        return 2;
    }

    @Override // p414jd.InterfaceC14858j0
    /* JADX INFO: renamed from: a */
    public String mo77151a(C18822o1 c18822o1) {
        String strM77159j;
        int iM77150i = m77150i(c18822o1);
        if (iM77150i == 2) {
            strM77159j = m77159j(m77158h(c18822o1), m77157g(c18822o1), m77153c(c18822o1));
        } else {
            strM77159j = iM77150i == 1 ? m77159j(m77155e(c18822o1), m77152b(c18822o1), m77153c(c18822o1)) : m77155e(c18822o1);
        }
        return strM77159j.length() == 0 ? this.f80948a.getString(R$string.exo_track_unknown) : strM77159j;
    }

    /* JADX INFO: renamed from: b */
    public final String m77152b(C18822o1 c18822o1) {
        int i10 = c18822o1.f95627y;
        if (i10 == -1 || i10 < 1) {
            return "";
        }
        if (i10 == 1) {
            return this.f80948a.getString(R$string.exo_track_mono);
        }
        if (i10 == 2) {
            return this.f80948a.getString(R$string.exo_track_stereo);
        }
        if (i10 == 6 || i10 == 7) {
            return this.f80948a.getString(R$string.exo_track_surround_5_point_1);
        }
        Resources resources = this.f80948a;
        return i10 != 8 ? resources.getString(R$string.exo_track_surround) : resources.getString(R$string.exo_track_surround_7_point_1);
    }

    /* JADX INFO: renamed from: c */
    public final String m77153c(C18822o1 c18822o1) {
        int i10 = c18822o1.f95610h;
        return i10 == -1 ? "" : this.f80948a.getString(R$string.exo_track_bitrate, Float.valueOf(i10 / 1000000.0f));
    }

    /* JADX INFO: renamed from: d */
    public final String m77154d(C18822o1 c18822o1) {
        return TextUtils.isEmpty(c18822o1.f95604b) ? "" : c18822o1.f95604b;
    }

    /* JADX INFO: renamed from: e */
    public final String m77155e(C18822o1 c18822o1) {
        String strM77159j = m77159j(m77156f(c18822o1), m77158h(c18822o1));
        return TextUtils.isEmpty(strM77159j) ? m77154d(c18822o1) : strM77159j;
    }

    /* JADX INFO: renamed from: f */
    public final String m77156f(C18822o1 c18822o1) {
        String str = c18822o1.f95605c;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = C15703m0.f83822a >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
        Locale localeM80597L = C15703m0.m80597L();
        String displayName = localeForLanguageTag.getDisplayName(localeM80597L);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            String strValueOf = String.valueOf(displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeM80597L));
            String strSubstring = displayName.substring(iOffsetByCodePoints);
            return strSubstring.length() != 0 ? strValueOf.concat(strSubstring) : new String(strValueOf);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m77157g(C18822o1 c18822o1) {
        int i10 = c18822o1.f95619q;
        int i11 = c18822o1.f95620r;
        return (i10 == -1 || i11 == -1) ? "" : this.f80948a.getString(R$string.exo_track_resolution, Integer.valueOf(i10), Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: h */
    public final String m77158h(C18822o1 c18822o1) {
        String string = (c18822o1.f95607e & 2) != 0 ? this.f80948a.getString(R$string.exo_track_role_alternate) : "";
        if ((c18822o1.f95607e & 4) != 0) {
            string = m77159j(string, this.f80948a.getString(R$string.exo_track_role_supplementary));
        }
        if ((c18822o1.f95607e & 8) != 0) {
            string = m77159j(string, this.f80948a.getString(R$string.exo_track_role_commentary));
        }
        return (c18822o1.f95607e & 1088) != 0 ? m77159j(string, this.f80948a.getString(R$string.exo_track_role_closed_captions)) : string;
    }

    /* JADX INFO: renamed from: j */
    public final String m77159j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f80948a.getString(R$string.exo_item_list, string, str);
            }
        }
        return string;
    }
}
