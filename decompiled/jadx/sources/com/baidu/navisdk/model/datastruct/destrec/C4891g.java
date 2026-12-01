package com.baidu.navisdk.model.datastruct.destrec;

import com.baidu.entity.pb.RecMultiPoiInfo;
import com.baidu.navisdk.model.datastruct.C4873b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4891g {

    /* JADX INFO: renamed from: a */
    private final List<C4893i> f23251a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final List<C4873b> f23252b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final Map<String, Integer> f23253c = new HashMap();

    /* JADX INFO: renamed from: d */
    private int f23254d;

    /* JADX INFO: renamed from: a */
    public static C4891g m22292a(RecMultiPoiInfo recMultiPoiInfo, int i10, int i11, String[] strArr) {
        if (recMultiPoiInfo == null) {
            return null;
        }
        C4891g c4891g = new C4891g();
        int recPoisCount = recMultiPoiInfo.getRecPoisCount();
        if (recPoisCount <= 0) {
            return null;
        }
        for (int i12 = 0; i12 < recPoisCount; i12++) {
            C4893i c4893iM22309a = C4893i.m22309a(recMultiPoiInfo.getRecPois(i12), i10, i11, i12, strArr);
            if (c4893iM22309a != null) {
                if (recPoisCount == 1) {
                    c4893iM22309a.m22315a(0);
                } else if (i12 == 0) {
                    c4893iM22309a.m22315a(1);
                } else if (i12 == recPoisCount - 1) {
                    c4893iM22309a.m22315a(3);
                } else {
                    c4893iM22309a.m22315a(2);
                }
                if (strArr != null) {
                    for (String str : strArr) {
                        if (c4893iM22309a.m22313a(str) == 1) {
                            c4891g.f23253c.put(str, 1);
                        }
                    }
                }
                c4891g.f23251a.add(c4893iM22309a);
                if (c4893iM22309a.m22324j() != null) {
                    c4891g.f23252b.add(c4893iM22309a.m22324j());
                }
                c4891g.f23254d += c4893iM22309a.m22321g();
            }
        }
        if (c4891g.f23251a.isEmpty()) {
            return null;
        }
        c4891g.f23254d += c4891g.f23251a.size() - 1;
        for (Map.Entry<String, Integer> entry : c4891g.f23253c.entrySet()) {
            int iIntValue = entry.getValue() == null ? 0 : entry.getValue().intValue();
            String key = entry.getKey();
            if (iIntValue == 1) {
                for (C4893i c4893i : c4891g.f23251a) {
                    if (c4893i.m22313a(key) != 1) {
                        c4893i.f23270B.put(key, 2);
                    }
                }
            }
        }
        return c4891g;
    }

    /* JADX INFO: renamed from: b */
    public List<C4893i> m22295b() {
        return this.f23251a;
    }

    public String toString() {
        return "DestRecMultiPoiData{poiDataList=" + this.f23251a + ", mapGDataList=" + this.f23252b + ", height=" + this.f23254d + '}';
    }

    /* JADX INFO: renamed from: a */
    public boolean m22294a(String str) {
        Integer num = this.f23253c.get(str);
        return num != null && num.intValue() == 1;
    }

    /* JADX INFO: renamed from: a */
    public List<C4873b> m22293a() {
        return this.f23252b;
    }
}
