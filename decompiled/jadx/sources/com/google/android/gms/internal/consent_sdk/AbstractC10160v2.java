package com.google.android.gms.internal.consent_sdk;

import com.artillery.ctc.uitls.MemoryConstants;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.v2 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10160v2 extends AbstractC10080r2 implements Set {

    /* JADX INFO: renamed from: b */
    public transient AbstractC10140u2 f62148b;

    /* JADX INFO: renamed from: j */
    public static int m59385j(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax < 751619276) {
            int iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
            return iHighestOneBit;
        }
        if (iMax < 1073741824) {
            return MemoryConstants.f12967GB;
        }
        C16412h0.m82600a("collection too large");
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC10160v2 m59386q() {
        return C10220y2.f62188i;
    }

    /* JADX INFO: renamed from: r */
    public static AbstractC10160v2 m59387r(Object obj, Object obj2, Object obj3, Object obj4) {
        return m59389u(4, "IABTCF_TCString", "IABGPP_HDR_GppString", "IABGPP_GppSID", "IABUSPrivacy_String");
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC10160v2 m59388s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m59389u(5, "UMP_CoMoAdStoragePurposeConsentStatus", "UMP_CoMoAdUserDataPurposeConsentStatus", "UMP_CoMoAdPersonalizationPurposeConsentStatus", "UMP_CoMoAnalyticsStoragePurposeConsentStatus", "IABTCF_gdprApplies");
    }

    /* JADX INFO: renamed from: u */
    public static AbstractC10160v2 m59389u(int i10, Object... objArr) {
        if (i10 == 0) {
            return C10220y2.f62188i;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C9736a3(obj);
        }
        int iM59385j = m59385j(i10);
        Object[] objArr2 = new Object[iM59385j];
        int i11 = iM59385j - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            if (obj2 == null) {
                throw new NullPointerException("at index " + i14);
            }
            int iHashCode = obj2.hashCode();
            int iM59287a = C10060q2.m59287a(iHashCode);
            while (true) {
                int i15 = iM59287a & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM59287a++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C9736a3(obj4);
        }
        if (m59385j(i13) < iM59385j / 2) {
            return m59389u(i13, objArr);
        }
        if (i13 < 3) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C10220y2(objArr, i12, objArr2, i11, i13);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC10160v2) && mo59392t() && ((AbstractC10160v2) obj).mo59392t() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public abstract int hashCode();

    /* JADX INFO: renamed from: m */
    public final AbstractC10140u2 m59390m() {
        AbstractC10140u2 abstractC10140u2 = this.f62148b;
        if (abstractC10140u2 != null) {
            return abstractC10140u2;
        }
        AbstractC10140u2 abstractC10140u2Mo59391o = mo59391o();
        this.f62148b = abstractC10140u2Mo59391o;
        return abstractC10140u2Mo59391o;
    }

    /* JADX INFO: renamed from: o */
    public AbstractC10140u2 mo59391o() {
        Object[] array = toArray();
        AbstractC9778c3 abstractC9778c3 = AbstractC10140u2.f62132b;
        return AbstractC10140u2.m59369m(array, array.length);
    }

    /* JADX INFO: renamed from: t */
    public boolean mo59392t() {
        return false;
    }
}
