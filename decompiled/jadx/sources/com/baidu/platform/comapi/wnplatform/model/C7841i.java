package com.baidu.platform.comapi.wnplatform.model;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.model.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7841i extends AbstractC7832a {

    /* JADX INFO: renamed from: a */
    List<C7840h> f38204a = new ArrayList();

    /* JADX INFO: renamed from: b */
    ArrayList<LatLng> f38205b = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public void m42231a(Bundle[] bundleArr) {
        List<C7840h> list = this.f38204a;
        if (bundleArr == null) {
            list.clear();
            this.f38205b.clear();
            return;
        }
        list.clear();
        this.f38205b.clear();
        for (Bundle bundle : bundleArr) {
            this.f38204a.add(new C7840h(bundle));
        }
        Iterator<C7840h> it = this.f38204a.iterator();
        while (it.hasNext()) {
            this.f38205b.addAll(it.next().m42229a());
        }
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<LatLng> m42230a() {
        return this.f38205b;
    }
}
