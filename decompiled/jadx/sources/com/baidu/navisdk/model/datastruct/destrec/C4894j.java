package com.baidu.navisdk.model.datastruct.destrec;

import android.text.TextUtils;
import com.baidu.entity.pb.TabPoiInfo;
import com.baidu.navisdk.model.datastruct.C4873b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.j */
/* JADX INFO: loaded from: classes2.dex */
public class C4894j {

    /* JADX INFO: renamed from: a */
    private String f23305a;

    /* JADX INFO: renamed from: b */
    private final List<C4891g> f23306b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final List<C4893i> f23307c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final List<C4873b> f23308d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final Map<String, List<C4893i>> f23309e = new HashMap();

    /* JADX INFO: renamed from: f */
    private final List<C4893i> f23310f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private final Map<String, List<C4893i>> f23311g = new HashMap();

    /* JADX INFO: renamed from: h */
    private final List<C4873b> f23312h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private final List<C4893i> f23313i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private final List<C4873b> f23314j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private int f23315k = 1;

    /* JADX INFO: renamed from: l */
    private boolean f23316l;

    /* JADX INFO: renamed from: a */
    public static C4894j m22330a(TabPoiInfo tabPoiInfo, int i10, String[] strArr) {
        if (tabPoiInfo == null || tabPoiInfo.getRecMultiPoisCount() <= 0) {
            return null;
        }
        C4894j c4894j = new C4894j();
        c4894j.f23305a = tabPoiInfo.getTabName().toStringUtf8();
        c4894j.f23315k = tabPoiInfo.getTabSceneType();
        for (int i11 = 0; i11 < tabPoiInfo.getRecMultiPoisCount(); i11++) {
            C4891g c4891gM22292a = C4891g.m22292a(tabPoiInfo.getRecMultiPois(i11), i10, i11, strArr);
            if (c4891gM22292a != null) {
                c4894j.f23306b.add(c4891gM22292a);
                c4894j.f23310f.addAll(c4891gM22292a.m22295b());
                c4894j.f23312h.addAll(c4891gM22292a.m22293a());
                if (strArr != null) {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str)) {
                            List<C4893i> arrayList = c4894j.f23311g.get(str);
                            if (arrayList == null) {
                                arrayList = new ArrayList<>();
                                c4894j.f23311g.put(str, arrayList);
                            }
                            if (c4894j.f23315k == 2 || !c4891gM22292a.m22294a(str)) {
                                arrayList.addAll(c4891gM22292a.m22295b());
                            } else {
                                arrayList.addAll(0, c4891gM22292a.m22295b());
                            }
                        }
                    }
                }
            }
        }
        for (int i12 = 0; i12 < tabPoiInfo.getSurroundingRecPoiInfoCount(); i12++) {
            C4893i c4893iM22309a = C4893i.m22309a(tabPoiInfo.getSurroundingRecPoiInfo(i12), i10, tabPoiInfo.getRecMultiPoisCount() + 1, i12, strArr);
            if (i12 == 0) {
                c4893iM22309a.m22315a(1);
            } else {
                c4893iM22309a.m22315a(2);
            }
            c4894j.f23313i.add(c4893iM22309a);
            if (c4893iM22309a.m22324j() != null) {
                c4894j.f23314j.add(c4893iM22309a.m22324j());
            }
        }
        c4894j.f23308d.addAll(c4894j.f23312h);
        c4894j.f23308d.addAll(c4894j.f23314j);
        c4894j.f23307c.addAll(c4894j.f23310f);
        c4894j.f23307c.addAll(c4894j.f23313i);
        if (strArr != null) {
            for (String str2 : strArr) {
                if (!TextUtils.isEmpty(str2)) {
                    List<C4893i> list = c4894j.f23311g.get(str2);
                    ArrayList arrayList2 = new ArrayList();
                    if (list != null) {
                        arrayList2.addAll(list);
                    }
                    arrayList2.addAll(c4894j.f23313i);
                    c4894j.f23309e.put(str2, arrayList2);
                }
            }
        }
        if (c4894j.f23306b.isEmpty()) {
            return null;
        }
        return c4894j;
    }

    /* JADX INFO: renamed from: b */
    public List<C4893i> m22333b() {
        return this.f23310f;
    }

    public String toString() {
        return "DestRecTabData{title='" + this.f23305a + "', multiPoiDataList=" + this.f23306b + ", allPoiDataList=" + this.f23307c + ", allMapGData=" + this.f23308d + ", selected=" + this.f23316l + '}';
    }

    /* JADX INFO: renamed from: a */
    public List<C4873b> m22331a() {
        return this.f23312h;
    }

    /* JADX INFO: renamed from: a */
    public void m22332a(boolean z10) {
        this.f23316l = z10;
    }
}
