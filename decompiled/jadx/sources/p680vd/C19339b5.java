package p680vd;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.gms.ads.R$styleable;
import p490n6.C16412h0;
import p515od.C16756i;

/* JADX INFO: renamed from: vd.b5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19339b5 {

    /* JADX INFO: renamed from: a */
    public final C16756i[] f97753a;

    /* JADX INFO: renamed from: b */
    public final String f97754b;

    public C19339b5(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.AdsAttrs);
        String string = typedArrayObtainAttributes.getString(R$styleable.AdsAttrs_adSize);
        String string2 = typedArrayObtainAttributes.getString(R$styleable.AdsAttrs_adSizes);
        boolean zIsEmpty = TextUtils.isEmpty(string);
        boolean zIsEmpty2 = TextUtils.isEmpty(string2);
        if (!zIsEmpty && zIsEmpty2) {
            this.f97753a = m93473c(string);
        } else {
            if (!zIsEmpty || zIsEmpty2) {
                if (zIsEmpty) {
                    typedArrayObtainAttributes.recycle();
                    C16412h0.m82600a("Required XML attribute \"adSize\" was missing.");
                    throw null;
                }
                typedArrayObtainAttributes.recycle();
                C16412h0.m82600a("Either XML attribute \"adSize\" or XML attribute \"supportedAdSizes\" should be specified, but not both.");
                throw null;
            }
            this.f97753a = m93473c(string2);
        }
        String string3 = typedArrayObtainAttributes.getString(R$styleable.AdsAttrs_adUnitId);
        this.f97754b = string3;
        typedArrayObtainAttributes.recycle();
        if (TextUtils.isEmpty(string3)) {
            C16412h0.m82600a("Required XML attribute \"adUnitId\" was missing.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C16756i[] m93473c(String str) {
        String[] strArrSplit = str.split("\\s*,\\s*");
        int length = strArrSplit.length;
        C16756i[] c16756iArr = new C16756i[length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String strTrim = strArrSplit[i10].trim();
            if (strTrim.matches("^(\\d+|FULL_WIDTH)\\s*[xX]\\s*(\\d+|AUTO_HEIGHT)$")) {
                String[] strArrSplit2 = strTrim.split("[xX]");
                strArrSplit2[0] = strArrSplit2[0].trim();
                strArrSplit2[1] = strArrSplit2[1].trim();
                try {
                    String str2 = strArrSplit2[0];
                    int i11 = "FULL_WIDTH".equals(str2) ? -1 : Integer.parseInt(str2);
                    String str3 = strArrSplit2[1];
                    c16756iArr[i10] = new C16756i(i11, "AUTO_HEIGHT".equals(str3) ? -2 : Integer.parseInt(str3));
                } catch (NumberFormatException unused) {
                    C16412h0.m82600a("Could not parse XML attribute \"adSize\": ".concat(strTrim));
                    return null;
                }
            } else if ("BANNER".equals(strTrim)) {
                c16756iArr[i10] = C16756i.f87008j;
            } else if ("LARGE_BANNER".equals(strTrim)) {
                c16756iArr[i10] = C16756i.f87010l;
            } else if ("FULL_BANNER".equals(strTrim)) {
                c16756iArr[i10] = C16756i.f87009k;
            } else if ("LEADERBOARD".equals(strTrim)) {
                c16756iArr[i10] = C16756i.f87011m;
            } else if ("MEDIUM_RECTANGLE".equals(strTrim)) {
                c16756iArr[i10] = C16756i.f87012n;
            } else if ("SMART_BANNER".equals(strTrim)) {
                c16756iArr[i10] = C16756i.f87014p;
            } else if ("WIDE_SKYSCRAPER".equals(strTrim)) {
                c16756iArr[i10] = C16756i.f87013o;
            } else if ("FLUID".equals(strTrim)) {
                c16756iArr[i10] = C16756i.f87015q;
            } else {
                if (!"ICON".equals(strTrim)) {
                    C16412h0.m82600a("Could not parse XML attribute \"adSize\": ".concat(strTrim));
                    return null;
                }
                c16756iArr[i10] = C16756i.f87017s;
            }
        }
        if (length != 0) {
            return c16756iArr;
        }
        C16412h0.m82600a("Could not parse XML attribute \"adSize\": ".concat(str));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final C16756i[] m93474a(boolean z10) {
        if (z10 || this.f97753a.length == 1) {
            return this.f97753a;
        }
        C16412h0.m82600a("The adSizes XML attribute is only allowed on PublisherAdViews.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m93475b() {
        return this.f97754b;
    }
}
