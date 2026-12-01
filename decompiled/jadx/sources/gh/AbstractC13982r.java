package gh;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import p580qg.AbstractC17682q;
import p580qg.C17668c;
import p580qg.C17669d;
import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17670e;
import p580qg.EnumC17684s;
import p580qg.InterfaceC17681p;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.r */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC13982r implements InterfaceC17681p {
    /* JADX INFO: renamed from: e */
    public static float m73836e(int[] iArr, int[] iArr2, float f10) {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f11 = i10;
        float f12 = f11 / i11;
        float f13 = f10 * f12;
        float f14 = LlmConfig.TEMPERATURE_MIN;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = iArr[i13];
            float f15 = iArr2[i13] * f12;
            float f16 = i14;
            float f17 = f16 > f15 ? f16 - f15 : f15 - f16;
            if (f17 > f13) {
                return Float.POSITIVE_INFINITY;
            }
            f14 += f17;
        }
        return f14 / f11;
    }

    /* JADX INFO: renamed from: f */
    public static void m73837f(C20164a c20164a, int i10, int[] iArr) throws C17678m {
        int length = iArr.length;
        int i11 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iM95405l = c20164a.m95405l();
        if (i10 >= iM95405l) {
            throw C17678m.m86252a();
        }
        boolean z10 = !c20164a.m95401h(i10);
        while (i10 < iM95405l) {
            if (c20164a.m95401h(i10) == z10) {
                i11++;
                if (i11 == length) {
                    break;
                }
                iArr[i11] = 1;
                z10 = !z10;
            } else {
                iArr[i11] = iArr[i11] + 1;
            }
            i10++;
        }
        if (i11 != length) {
            if (i11 != length - 1 || i10 != iM95405l) {
                throw C17678m.m86252a();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m73838g(C20164a c20164a, int i10, int[] iArr) throws C17678m {
        int length = iArr.length;
        boolean zM95401h = c20164a.m95401h(i10);
        while (i10 > 0 && length >= 0) {
            i10--;
            if (c20164a.m95401h(i10) != zM95401h) {
                length--;
                zM95401h = !zM95401h;
            }
        }
        if (length >= 0) {
            throw C17678m.m86252a();
        }
        m73837f(c20164a, i10 + 1, iArr);
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: a */
    public C17683r mo1149a(C17668c c17668c) throws C17678m, C17673h {
        return mo1150b(c17668c, null);
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: b */
    public C17683r mo1150b(C17668c c17668c, Map<EnumC17670e, ?> map) throws C17678m, C17673h {
        try {
            return m73839d(c17668c, map);
        } catch (C17678m e10) {
            if (map == null || !map.containsKey(EnumC17670e.TRY_HARDER) || !c17668c.m86233e()) {
                throw e10;
            }
            C17668c c17668cM86234f = c17668c.m86234f();
            C17683r c17683rM73839d = m73839d(c17668cM86234f, map);
            Map<EnumC17684s, Object> mapM86257d = c17683rM73839d.m86257d();
            int iIntValue = 270;
            if (mapM86257d != null) {
                EnumC17684s enumC17684s = EnumC17684s.ORIENTATION;
                if (mapM86257d.containsKey(enumC17684s)) {
                    iIntValue = (((Integer) mapM86257d.get(enumC17684s)).intValue() + 270) % 360;
                }
            }
            c17683rM73839d.m86261h(EnumC17684s.ORIENTATION, Integer.valueOf(iIntValue));
            C17685t[] c17685tArrM86258e = c17683rM73839d.m86258e();
            if (c17685tArrM86258e != null) {
                int iM86231c = c17668cM86234f.m86231c();
                for (int i10 = 0; i10 < c17685tArrM86258e.length; i10++) {
                    c17685tArrM86258e[i10] = new C17685t((iM86231c - c17685tArrM86258e[i10].m86266d()) - 1.0f, c17685tArrM86258e[i10].m86265c());
                }
            }
            return c17683rM73839d;
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract C17683r mo73792c(int i10, C20164a c20164a, Map<EnumC17670e, ?> map) throws C17678m, C17673h, C17669d;

    /* JADX INFO: renamed from: d */
    public final C17683r m73839d(C17668c c17668c, Map<EnumC17670e, ?> map) throws C17678m {
        Map<EnumC17670e, ?> map2;
        int i10;
        Map<EnumC17670e, ?> map3 = map;
        int iM86232d = c17668c.m86232d();
        int iM86231c = c17668c.m86231c();
        C20164a c20164a = new C20164a(iM86232d);
        int i11 = 1;
        boolean z10 = map3 != null && map3.containsKey(EnumC17670e.TRY_HARDER);
        int iMax = Math.max(1, iM86231c >> (z10 ? 8 : 5));
        int i12 = z10 ? iM86231c : 15;
        int i13 = iM86231c / 2;
        int i14 = 0;
        while (i14 < i12) {
            int i15 = i14 + 1;
            int i16 = i15 / 2;
            if ((i14 & 1) != 0) {
                i16 = -i16;
            }
            int i17 = (i16 * iMax) + i13;
            if (i17 < 0 || i17 >= iM86231c) {
                break;
            }
            try {
                c20164a = c17668c.m86230b(i17, c20164a);
                int i18 = 0;
                while (i18 < 2) {
                    if (i18 == i11) {
                        c20164a.m95408p();
                        if (map3 != null) {
                            EnumC17670e enumC17670e = EnumC17670e.NEED_RESULT_POINT_CALLBACK;
                            if (map3.containsKey(enumC17670e)) {
                                EnumMap enumMap = new EnumMap(EnumC17670e.class);
                                enumMap.putAll(map3);
                                enumMap.remove(enumC17670e);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        C17683r c17683rMo73792c = mo73792c(i17, c20164a, map3);
                        if (i18 == i11) {
                            try {
                                c17683rMo73792c.m86261h(EnumC17684s.ORIENTATION, 180);
                                C17685t[] c17685tArrM86258e = c17683rMo73792c.m86258e();
                                if (c17685tArrM86258e != null) {
                                    i10 = i11;
                                    float f10 = iM86232d;
                                    try {
                                        map2 = map3;
                                        try {
                                            try {
                                                c17685tArrM86258e[0] = new C17685t((f10 - c17685tArrM86258e[0].m86265c()) - 1.0f, c17685tArrM86258e[0].m86266d());
                                                c17685tArrM86258e[i10] = new C17685t((f10 - c17685tArrM86258e[i10].m86265c()) - 1.0f, c17685tArrM86258e[i10].m86266d());
                                            } catch (AbstractC17682q unused) {
                                                continue;
                                                i18++;
                                                map3 = map2;
                                                i11 = i10;
                                                iM86232d = iM86232d;
                                            }
                                        } catch (AbstractC17682q unused2) {
                                            i18++;
                                            map3 = map2;
                                            i11 = i10;
                                            iM86232d = iM86232d;
                                        }
                                    } catch (AbstractC17682q unused3) {
                                        map2 = map3;
                                    }
                                }
                            } catch (AbstractC17682q unused4) {
                                map2 = map3;
                                i10 = i11;
                            }
                        }
                        return c17683rMo73792c;
                    } catch (AbstractC17682q unused5) {
                        map2 = map3;
                        i10 = i11;
                    }
                }
            } catch (C17678m unused6) {
            }
            i14 = i15;
            i11 = i11;
            iM86232d = iM86232d;
        }
        throw C17678m.m86252a();
    }

    @Override // p580qg.InterfaceC17681p
    public void reset() {
    }
}
