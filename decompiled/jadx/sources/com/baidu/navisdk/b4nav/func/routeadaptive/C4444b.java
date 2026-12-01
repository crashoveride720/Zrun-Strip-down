package com.baidu.navisdk.b4nav.func.routeadaptive;

import android.graphics.Rect;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.routeadaptive.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4444b extends C4370a {
    /* JADX INFO: renamed from: a */
    public void m19697a(List<Rect> list, boolean z10) {
        if (list == null) {
            list = z10 ? m19699b() : m19700c();
        }
        m19487b("avoid_rects", list);
    }

    /* JADX INFO: renamed from: b */
    public List<Rect> m19699b() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: c */
    public List<Rect> m19700c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Rect(0, 0, 10, 10));
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public List<Rect> m19701d() {
        return (List) m19486a("avoid_rects", m19700c());
    }

    /* JADX INFO: renamed from: e */
    public boolean m19702e() {
        return ((Boolean) m19486a("is_really_start", Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public void m19696a(List<Rect> list) {
        m19697a(list, false);
    }

    /* JADX INFO: renamed from: a */
    public void m19698a(boolean z10) {
        m19487b("is_really_start", Boolean.valueOf(z10));
    }
}
