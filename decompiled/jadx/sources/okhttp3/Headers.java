package okhttp3;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.jvm.internal.C15493b;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p354go.C14074c;
import p490n6.C16412h0;
import p527oo.InterfaceC16999a;
import p614rp.C18230i0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20232n;
import p739xn.C20238t;
import p765yn.C20803r;
import p765yn.C20808w;
import ro.C18203d;

/* JADX INFO: loaded from: classes5.dex */
public final class Headers implements Iterable<C20232n<? extends String, ? extends String>>, InterfaceC16999a {
    public static final Companion Companion = new Companion(null);
    private final String[] namesAndValues;

    private Headers(String[] strArr) {
        this.namesAndValues = strArr;
    }

    /* JADX INFO: renamed from: of */
    public static final Headers m84283of(Map<String, String> map) {
        return Companion.m84285of(map);
    }

    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m99721deprecated_size() {
        return size();
    }

    public final long byteCount() {
        String[] strArr = this.namesAndValues;
        long length = strArr.length * 2;
        int length2 = strArr.length;
        for (int i10 = 0; i10 < length2; i10++) {
            length += (long) this.namesAndValues[i10].length();
        }
        return length;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Headers) && Arrays.equals(this.namesAndValues, ((Headers) obj).namesAndValues);
    }

    public final String get(String str) {
        str.getClass();
        return Companion.get(this.namesAndValues, str);
    }

    public final Date getDate(String str) {
        str.getClass();
        String str2 = get(str);
        if (str2 != null) {
            return DatesKt.toHttpDateOrNull(str2);
        }
        return null;
    }

    @IgnoreJRERequirement
    public final Instant getInstant(String str) {
        str.getClass();
        Date date = getDate(str);
        if (date != null) {
            return date.toInstant();
        }
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(this.namesAndValues);
    }

    @Override // java.lang.Iterable
    public Iterator<C20232n<? extends String, ? extends String>> iterator() {
        int size = size();
        C20232n[] c20232nArr = new C20232n[size];
        for (int i10 = 0; i10 < size; i10++) {
            c20232nArr[i10] = C20238t.m95628a(name(i10), value(i10));
        }
        return C15493b.m79878a(c20232nArr);
    }

    public final String name(int i10) {
        return this.namesAndValues[i10 * 2];
    }

    public final Set<String> names() {
        TreeSet treeSet = new TreeSet(C19606c0.m93817J(C15518n0.f83341a));
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            treeSet.add(name(i10));
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    public final Builder newBuilder() {
        Builder builder = new Builder();
        C20808w.m97741B(builder.getNamesAndValues$okhttp(), this.namesAndValues);
        return builder;
    }

    public final int size() {
        return this.namesAndValues.length / 2;
    }

    public final Map<String, List<String>> toMultimap() {
        TreeMap treeMap = new TreeMap(C19606c0.m93817J(C15518n0.f83341a));
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strName = name(i10);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strName.toLowerCase(locale);
            lowerCase.getClass();
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(value(i10));
        }
        return treeMap;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strName = name(i10);
            String strValue = value(i10);
            sb2.append(strName);
            sb2.append(": ");
            if (Util.isSensitiveHeader(strName)) {
                strValue = "██";
            }
            sb2.append(strValue);
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public final String value(int i10) {
        return this.namesAndValues[(i10 * 2) + 1];
    }

    public final List<String> values(String str) {
        str.getClass();
        int size = size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (C19606c0.m93815H(str, name(i10), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(value(i10));
            }
        }
        if (arrayList == null) {
            return C20803r.m97725l();
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkName(String str) {
            if (str.length() <= 0) {
                C16412h0.m82600a("name is empty");
                return;
            }
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if ('!' > cCharAt || cCharAt >= 127) {
                    C18203d.m88505a(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i10), str));
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkValue(String str, String str2) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(Util.format("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i10), str2));
                    sb2.append(Util.isSensitiveHeader(str2) ? "" : ": ".concat(str));
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String get(String[] strArr, String str) {
            int length = strArr.length - 2;
            int iM74042b = C14074c.m74042b(length, 0, -2);
            if (iM74042b > length) {
                return null;
            }
            while (!C19606c0.m93815H(str, strArr[length], true)) {
                if (length == iM74042b) {
                    return null;
                }
                length -= 2;
            }
            return strArr[length + 1];
        }

        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m99723deprecated_of(String... strArr) {
            strArr.getClass();
            return m84286of((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        /* JADX INFO: renamed from: of */
        public final Headers m84286of(String... strArr) {
            strArr.getClass();
            if (strArr.length % 2 != 0) {
                C16412h0.m82600a("Expected alternating header names and values");
                return null;
            }
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                String str = strArr2[i11];
                if (str == null) {
                    C16412h0.m82600a("Headers cannot be null");
                    return null;
                }
                strArr2[i11] = C19614g0.m93920m1(str).toString();
            }
            int iM74042b = C14074c.m74042b(0, strArr2.length - 1, 2);
            if (iM74042b >= 0) {
                while (true) {
                    String str2 = strArr2[i10];
                    String str3 = strArr2[i10 + 1];
                    checkName(str2);
                    checkValue(str3, str2);
                    if (i10 == iM74042b) {
                        break;
                    }
                    i10 += 2;
                }
            }
            return new Headers(strArr2, null);
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m99722deprecated_of(Map<String, String> map) {
            map.getClass();
            return m84285of(map);
        }

        /* JADX INFO: renamed from: of */
        public final Headers m84285of(Map<String, String> map) {
            map.getClass();
            String[] strArr = new String[map.size() * 2];
            int i10 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String string = C19614g0.m93920m1(key).toString();
                String string2 = C19614g0.m93920m1(value).toString();
                checkName(string);
                checkValue(string2, string);
                strArr[i10] = string;
                strArr[i10 + 1] = string2;
                i10 += 2;
            }
            return new Headers(strArr, null);
        }
    }

    public /* synthetic */ Headers(String[] strArr, C15509j c15509j) {
        this(strArr);
    }

    /* JADX INFO: renamed from: of */
    public static final Headers m84284of(String... strArr) {
        return Companion.m84286of(strArr);
    }

    public static final class Builder {
        private final List<String> namesAndValues = new ArrayList(20);

        public final Builder add(String str) {
            str.getClass();
            int iM93917l0 = C19614g0.m93917l0(str, ':', 0, false, 6, null);
            if (iM93917l0 != -1) {
                add(C19614g0.m93920m1(str.substring(0, iM93917l0)).toString(), str.substring(iM93917l0 + 1));
                return this;
            }
            C18230i0.m88597a("Unexpected header: ", str);
            return null;
        }

        public final Builder addAll(Headers headers) {
            headers.getClass();
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                addLenient$okhttp(headers.name(i10), headers.value(i10));
            }
            return this;
        }

        public final Builder addLenient$okhttp(String str) {
            str.getClass();
            int iM93917l0 = C19614g0.m93917l0(str, ':', 1, false, 4, null);
            if (iM93917l0 != -1) {
                addLenient$okhttp(str.substring(0, iM93917l0), str.substring(iM93917l0 + 1));
                return this;
            }
            if (str.charAt(0) == ':') {
                addLenient$okhttp("", str.substring(1));
                return this;
            }
            addLenient$okhttp("", str);
            return this;
        }

        public final Builder addUnsafeNonAscii(String str, String str2) {
            str.getClass();
            str2.getClass();
            Headers.Companion.checkName(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        public final Headers build() {
            return new Headers((String[]) this.namesAndValues.toArray(new String[0]), null);
        }

        public final String get(String str) {
            str.getClass();
            int size = this.namesAndValues.size() - 2;
            int iM74042b = C14074c.m74042b(size, 0, -2);
            if (iM74042b > size) {
                return null;
            }
            while (!C19606c0.m93815H(str, this.namesAndValues.get(size), true)) {
                if (size == iM74042b) {
                    return null;
                }
                size -= 2;
            }
            return this.namesAndValues.get(size + 1);
        }

        public final List<String> getNamesAndValues$okhttp() {
            return this.namesAndValues;
        }

        public final Builder removeAll(String str) {
            str.getClass();
            int i10 = 0;
            while (i10 < this.namesAndValues.size()) {
                if (C19606c0.m93815H(str, this.namesAndValues.get(i10), true)) {
                    this.namesAndValues.remove(i10);
                    this.namesAndValues.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
            return this;
        }

        public final Builder set(String str, String str2) {
            str.getClass();
            str2.getClass();
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            removeAll(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        @IgnoreJRERequirement
        public final Builder set(String str, Instant instant) {
            str.getClass();
            instant.getClass();
            return set(str, new Date(instant.toEpochMilli()));
        }

        public final Builder set(String str, Date date) {
            str.getClass();
            date.getClass();
            set(str, DatesKt.toHttpDateString(date));
            return this;
        }

        public final Builder add(String str, String str2) {
            str.getClass();
            str2.getClass();
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            addLenient$okhttp(str, str2);
            return this;
        }

        public final Builder add(String str, Date date) {
            str.getClass();
            date.getClass();
            add(str, DatesKt.toHttpDateString(date));
            return this;
        }

        @IgnoreJRERequirement
        public final Builder add(String str, Instant instant) {
            str.getClass();
            instant.getClass();
            add(str, new Date(instant.toEpochMilli()));
            return this;
        }

        public final Builder addLenient$okhttp(String str, String str2) {
            str.getClass();
            str2.getClass();
            this.namesAndValues.add(str);
            this.namesAndValues.add(C19614g0.m93920m1(str2).toString());
            return this;
        }
    }
}
