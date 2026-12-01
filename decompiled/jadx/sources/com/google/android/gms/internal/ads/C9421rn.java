package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import p614rp.C18227h;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.rn */
/* JADX INFO: loaded from: classes4.dex */
public final class C9421rn {

    /* JADX INFO: renamed from: a */
    public Object f55704a;

    /* JADX INFO: renamed from: b */
    public long f55705b;

    /* JADX INFO: renamed from: c */
    public double f55706c;

    /* JADX INFO: renamed from: d */
    public C9532um f55707d;

    /* JADX INFO: renamed from: e */
    public List f55708e;

    /* JADX INFO: renamed from: f */
    public InterfaceC9122jn f55709f;

    /* JADX INFO: renamed from: g */
    public int f55710g = 1;

    /* JADX INFO: renamed from: a */
    public static C9421rn m55153a(Object obj) {
        C9421rn c9421rn = new C9421rn();
        int[] iArr = {572660336, 1963204074, 810270723, 1168973800, 12304897, -1027511958, 1433925857, 2084420925, 1937477084};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        c9421rn.m55170r();
        c9421rn.f55710g = (i17 % 1937477084) ^ i18;
        c9421rn.f55704a = obj;
        return c9421rn;
    }

    /* JADX INFO: renamed from: b */
    public static C9421rn m55154b(long j10) {
        C9421rn c9421rn = new C9421rn();
        int[] iArr = {269455306, 1628467785, 508432336, 1769894153, 149815616, -1737813993, 468055906, 524872353, 327254586};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        c9421rn.m55170r();
        c9421rn.f55710g = (i17 % 327254586) ^ i18;
        c9421rn.f55705b = j10;
        return c9421rn;
    }

    /* JADX INFO: renamed from: c */
    public static C9421rn m55155c(double d10) {
        C9421rn c9421rn = new C9421rn();
        int[] iArr = {76065818, 1629326670, 912768099, 1092092300, 784816880, -1349977414, 434065736, 1884661237, 1605908235};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        c9421rn.m55170r();
        c9421rn.f55710g = (i17 % 1605908235) ^ i18;
        c9421rn.f55706c = d10;
        return c9421rn;
    }

    /* JADX INFO: renamed from: d */
    public static C9421rn m55156d(C9532um c9532um) {
        C9421rn c9421rn = new C9421rn();
        int[] iArr = {1143408282, 544368152, 1884037077, 79323401, 1472762119, -801477845, 201305624, 1470503465, 1402586708};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        c9421rn.m55170r();
        c9421rn.f55710g = (i17 % 1402586708) ^ i18;
        c9421rn.f55707d = c9532um;
        return c9421rn;
    }

    /* JADX INFO: renamed from: e */
    public static C9421rn m55157e(List list) {
        C9421rn c9421rn = new C9421rn();
        int[] iArr = {231602422, 370241669, 619070592, 319896591, 694865338, 1425770340, 39950860, 555996658, 324763920};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        c9421rn.m55170r();
        c9421rn.f55710g = (i17 % 324763920) ^ i18;
        c9421rn.f55708e = list;
        return c9421rn;
    }

    /* JADX INFO: renamed from: f */
    public static C9421rn m55158f(InterfaceC9122jn interfaceC9122jn) {
        C9421rn c9421rn = new C9421rn();
        int[] iArr = {1315209188, 67133601, 1612794668, 612376713, 2023183116, -774012042, 5007439, 661761152, 474613996};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        c9421rn.m55170r();
        c9421rn.f55710g = (i17 % 474613996) ^ i18;
        c9421rn.f55709f = interfaceC9122jn;
        return c9421rn;
    }

    /* JADX INFO: renamed from: g */
    public static C9421rn m55159g(Object obj) {
        if (obj instanceof Long) {
            return m55154b(((Long) obj).longValue());
        }
        if (obj instanceof Boolean) {
            return m55154b(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Integer) {
            return m55154b(((Integer) obj).intValue());
        }
        if (obj instanceof Double) {
            return m55155c(((Double) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return m55155c(((Float) obj).floatValue());
        }
        if (obj instanceof Short) {
            return m55154b(((Short) obj).shortValue());
        }
        if (obj instanceof Byte) {
            return m55154b(((Byte) obj).byteValue());
        }
        if (obj instanceof C9532um) {
            return m55156d((C9532um) obj);
        }
        if (obj instanceof String) {
            return m55156d(C9532um.m56628f((String) obj));
        }
        if (!(obj instanceof ArrayList)) {
            return m55153a(obj);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) obj;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(m55159g(arrayList2.get(i10)));
        }
        return m55157e(arrayList);
    }

    /* JADX INFO: renamed from: j */
    public static C9421rn m55160j(C9421rn c9421rn) {
        int[] iArr = {1154349542, 1365661854, 772762753, -35647458, -1399059520, 905919471, 65677639, 1759726503, 552812661};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        int i19 = i17 % 552812661;
        try {
            int i20 = c9421rn.f55710g;
            int i21 = (i19 ^ i18) + i20;
            if (i20 == 0) {
                throw null;
            }
            switch (i21) {
                case 0:
                    return new C9421rn();
                case 1:
                    return m55153a(c9421rn.m55164l());
                case 2:
                    return m55154b(c9421rn.m55165m());
                case 3:
                    return m55156d(c9421rn.m55166n());
                case 4:
                    ArrayList arrayList = new ArrayList();
                    Iterator it = c9421rn.m55167o().iterator();
                    while (it.hasNext()) {
                        arrayList.add(m55160j((C9421rn) it.next()));
                    }
                    return m55157e(arrayList);
                case 5:
                    return m55158f(c9421rn.m55168p());
                case 6:
                    return m55155c(c9421rn.m55169q());
                default:
                    C18227h.m88594a(C9457sm.m55742a("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
                    return null;
            }
        } catch (C9309on e10) {
            throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public final Object m55161h() throws C9309on {
        int[] iArr = {172154289, 1050326876, 843682288, -858640882, -228026365, 881347074, 13857144, 514820752, 473891334};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        int i19 = this.f55710g;
        int i20 = ((i17 % 473891334) ^ i18) + i19;
        if (i19 == 0) {
            throw null;
        }
        switch (i20) {
            case 0:
            case 5:
                throw new C9309on();
            case 1:
                return m55164l();
            case 2:
                return Long.valueOf(m55165m());
            case 3:
                return m55166n().m56631a();
            case 4:
                ArrayList arrayList = new ArrayList();
                Iterator it = m55167o().iterator();
                while (it.hasNext()) {
                    arrayList.add(((C9421rn) it.next()).m55161h());
                }
                return arrayList;
            case 6:
                return Double.valueOf(m55169q());
            default:
                C18227h.m88594a(C9457sm.m55742a("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x0251, code lost:
    
        if (r19.equals(java.lang.Object.class) != false) goto L150;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m55162i(Class cls) throws C9309on {
        int i10 = ((((~849876229) & 176298782) | 901785696) + ((849876229 & 1241658174) | 1140858976)) - 1963068318;
        int i11 = 1297046355 % 1049561859;
        int i12 = ((((~1123716509) & 1768229282) | 106234960) + ((1123716509 & 1830821282) | 337466384)) - (-2089431944);
        int i13 = 878786386 % 19063328;
        int i14 = this.f55710g;
        int i15 = ((((((~104451352) & 1645008493) | 1535758986) + ((104451352 & (-1340865435)) | (-650413174))) - (-2144387213)) ^ (1862140492 % 1134040403)) + i14;
        if (i14 == 0) {
            throw null;
        }
        int i16 = i12 ^ i13;
        int i17 = i10 ^ i11;
        Class cls2 = Double.TYPE;
        Class cls3 = Short.TYPE;
        Class cls4 = Byte.TYPE;
        Class cls5 = Long.TYPE;
        Class cls6 = Integer.TYPE;
        Class cls7 = Float.TYPE;
        switch (i15) {
            case 0:
                break;
            case 1:
                return m55164l();
            case 2:
                long jM55165m = m55165m();
                if (!cls.equals(Byte.class) && !cls.equals(cls4)) {
                    if (cls.equals(Short.class) || cls.equals(cls3)) {
                        return Short.valueOf((short) ((((int) jM55165m) << i17) >> i17));
                    }
                    if (cls.equals(Integer.class) || cls.equals(cls6)) {
                        return Integer.valueOf(Math.toIntExact(jM55165m));
                    }
                    if (!cls.equals(Long.class) && !cls.equals(cls5)) {
                        if (cls.equals(Float.class) || cls.equals(cls7)) {
                            return Float.valueOf(jM55165m);
                        }
                        if (cls.equals(Double.class) || cls.equals(cls2)) {
                            return Double.valueOf(jM55165m);
                        }
                        if (cls.equals(Boolean.class) || cls.equals(Boolean.TYPE)) {
                            return Boolean.valueOf(jM55165m != 0);
                        }
                        if (!cls.equals(Character.class) && !cls.equals(Character.TYPE)) {
                        }
                        break;
                    }
                    return Long.valueOf(jM55165m);
                }
                return Byte.valueOf((byte) ((((int) jM55165m) << i16) >> i16));
            case 3:
                C9532um c9532umM55166n = m55166n();
                if (cls.equals(C9532um.class)) {
                    return c9532umM55166n;
                }
                if (cls.equals(Object.class) || cls.equals(String.class)) {
                    return c9532umM55166n.m56633c();
                }
                if (cls.equals(byte[].class)) {
                    return c9532umM55166n.m56631a();
                }
                break;
            case 4:
                if (cls.equals(ArrayList.class) || cls.equals(Object.class) || cls.equals(AbstractList.class) || cls.equals(AbstractCollection.class) || cls.equals(Serializable.class) || cls.equals(Cloneable.class) || cls.equals(Iterable.class) || cls.equals(Collection.class) || cls.equals(List.class) || cls.equals(RandomAccess.class)) {
                    return m55161h();
                }
                if (cls.isArray()) {
                    List listM55167o = m55167o();
                    Class<?> componentType = cls.getComponentType();
                    Object objNewInstance = Array.newInstance(componentType, listM55167o.size());
                    for (int i18 = 0; i18 < listM55167o.size(); i18++) {
                        Array.set(objNewInstance, i18, ((C9421rn) listM55167o.get(i18)).m55162i(componentType));
                    }
                    return objNewInstance;
                }
                break;
            case 5:
                return m55168p();
            case 6:
                double dM55169q = m55169q();
                if (cls.equals(Float.class) || cls.equals(cls7)) {
                    return Float.valueOf((float) dM55169q);
                }
                if (cls.equals(Integer.class) || cls.equals(cls6)) {
                    return Integer.valueOf((int) dM55169q);
                }
                if (cls.equals(Long.class) || cls.equals(cls5)) {
                    return Long.valueOf((long) dM55169q);
                }
                if (cls.equals(Byte.class) || cls.equals(cls4)) {
                    return Byte.valueOf((byte) ((((int) dM55169q) << i16) >> i16));
                }
                if (cls.equals(Short.class) || cls.equals(cls3)) {
                    return Short.valueOf((short) ((((int) dM55169q) << i17) >> i17));
                }
                if (cls.equals(Double.class) || cls.equals(cls2) || cls.equals(Object.class)) {
                    return Double.valueOf(dM55169q);
                }
                break;
            default:
                C18227h.m88594a(C9457sm.m55742a("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
                return null;
        }
        throw new C9309on();
    }

    /* JADX INFO: renamed from: k */
    public final void m55163k(OutputStream outputStream) throws C9309on, IOException {
        long[] jArr = {1269833163, 1628598594, 308676977, 1629286434, 15633520, 3337700125L, 1402923307, 613197917, 297598514};
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = jArr[4];
        long j15 = jArr[5];
        long j16 = jArr[6];
        long j17 = jArr[7];
        long j18 = j16 + (((((~j10) & j11) | j12) + ((j10 & j13) | j14)) - j15);
        long j19 = j17 % 297598514;
        int i10 = ((((~136416008) & 1315652152) | 568681609) + ((136416008 & 1310591536) | 838183178)) - (-1654427070);
        int i11 = 1414460396 % 78756298;
        int i12 = ((((~1202640845) & 472047875) | 1135942642) + ((1202640845 & 1006822481) | 585369424)) - 1952913860;
        int i13 = 1225708428 % 987359759;
        int i14 = this.f55710g;
        int i15 = ((((((~1959970879) & 1489831444) | 1998984087) + ((1959970879 & (-1446423480)) | (-182037905))) - (-2117037800)) ^ (1544048623 % 665228399)) + i14;
        if (i14 == 0) {
            throw null;
        }
        switch (i15) {
            case 0:
            case 1:
            case 5:
                throw new C9309on();
            case 2:
                C9383qm.m54744b(m55165m(), new C9384qn(outputStream, 1), true);
                return;
            case 3:
                byte[] bArr = m55166n().f58012a;
                C9383qm.m54744b(((long) bArr.length) * (j18 ^ j19), new C9384qn(outputStream, 0), true);
                outputStream.write(bArr);
                return;
            case 4:
                List listM55167o = m55167o();
                C9383qm.m54744b(listM55167o.size(), new C9384qn(outputStream, i12 ^ i13), true);
                Iterator it = listM55167o.iterator();
                while (it.hasNext()) {
                    ((C9421rn) it.next()).m55163k(outputStream);
                }
                return;
            case 6:
                double dM55169q = m55169q();
                C9384qn c9384qn = new C9384qn(outputStream, i10 ^ i11);
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(dM55169q);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate((((((~1470558289) & 1721781326) | 2037102441) + ((1470558289 & 109139991) | 560281113)) - (-1975232131)) ^ (1043353969 % 656635246));
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                byteBufferAllocate.putLong(jDoubleToRawLongBits);
                for (byte b10 : byteBufferAllocate.array()) {
                    c9384qn.m54753a(b10);
                }
                int length = byteBufferAllocate.array().length;
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: l */
    public final Object m55164l() throws C9309on {
        int[] iArr = {427355115, 404248040, 1318670750, 874677346, 1819730563, -970011213, 126401947, 1858504292, 235745791};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        m55171s((iArr[7] % 235745791) ^ (i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15)));
        return this.f55704a;
    }

    /* JADX INFO: renamed from: m */
    public final long m55165m() throws C9309on {
        int[] iArr = {1646478179, 763209928, 1529626135, 609321208, 1403807536, -1382063087, 25624641, 1388803074, 733327814};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        m55171s((iArr[7] % 733327814) ^ (i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15)));
        return this.f55705b;
    }

    /* JADX INFO: renamed from: n */
    public final C9532um m55166n() throws C9309on {
        int[] iArr = {2059344234, 1917530355, 739411611, 1399403104, 95815174, 2094390031, 51245830, 1312994984, 1140384172};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        m55171s((iArr[7] % 1140384172) ^ (i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15)));
        return this.f55707d;
    }

    /* JADX INFO: renamed from: o */
    public final List m55167o() throws C9309on {
        int[] iArr = {1435218189, 1093276829, 949583962, 1092752517, 575966040, -2054938211, 262178224, 1891252715, 1250801052};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        m55171s((iArr[7] % 1250801052) ^ (i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15)));
        return this.f55708e;
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC9122jn m55168p() throws C9309on {
        int[] iArr = {672139932, 1821026951, 1629321417, 214090246, 828986457, -1439766056, 580508860, 1579068977, 395191309};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        m55171s((iArr[7] % 395191309) ^ (i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15)));
        return this.f55709f;
    }

    /* JADX INFO: renamed from: q */
    public final double m55169q() throws C9309on {
        int[] iArr = {1714636915, 1758565445, 174653454, 1653642817, 38095532, -1976041400, 596516649, 1804289383, 846930886};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        m55171s((iArr[7] % 846930886) ^ (i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15)));
        return this.f55706c;
    }

    /* JADX INFO: renamed from: r */
    public final void m55170r() {
        this.f55710g = 1;
        this.f55705b = 0L;
        this.f55704a = null;
        this.f55707d = null;
        this.f55708e = null;
        this.f55709f = null;
    }

    /* JADX INFO: renamed from: s */
    public final void m55171s(int i10) throws C9309on {
        if (i10 != this.f55710g) {
            throw new C9309on();
        }
    }
}
