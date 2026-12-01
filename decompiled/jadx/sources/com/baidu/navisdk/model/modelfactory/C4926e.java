package com.baidu.navisdk.model.modelfactory;

import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.C4919y;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.model.modelfactory.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4926e extends AbstractC4922a {

    /* JADX INFO: renamed from: a */
    private C4918x f23621a;

    /* JADX INFO: renamed from: b */
    private List<C4919y> f23622b;

    /* JADX INFO: renamed from: c */
    private ArrayList<Object> f23623c;

    /* JADX INFO: renamed from: d */
    private GeoPoint f23624d;

    public C4926e() {
        new ArrayList();
        new ArrayList();
        this.f23621a = new C4918x();
        this.f23622b = new ArrayList();
        this.f23623c = new ArrayList<>(0);
    }

    /* JADX INFO: renamed from: a */
    public void m22470a(C4919y c4919y) {
        if (c4919y == null) {
            return;
        }
        C4919y c4919yM22437h = c4919y.m22437h();
        List<C4919y> list = this.f23622b;
        if (c4919yM22437h == null) {
            list.clear();
        } else if (list.size() > 0) {
            List<C4919y> list2 = this.f23622b;
            if (!c4919yM22437h.equals(list2.get(list2.size() - 1))) {
                this.f23622b.clear();
            }
        }
        this.f23622b.add(c4919y);
    }

    /* JADX INFO: renamed from: b */
    public C4918x m22471b() {
        return this.f23621a;
    }

    /* JADX INFO: renamed from: c */
    public GeoPoint m22472c() {
        return this.f23624d;
    }

    /* JADX INFO: renamed from: d */
    public List<C4919y> m22473d() {
        return this.f23622b;
    }

    /* JADX INFO: renamed from: a */
    public void m22469a(C4918x c4918x) {
        if (c4918x == null) {
            return;
        }
        C4918x c4918x2 = new C4918x();
        this.f23621a = c4918x2;
        c4918x2.m22422a(c4918x);
    }

    /* JADX INFO: renamed from: a */
    public void m22468a() {
        ArrayList<Object> arrayList = this.f23623c;
        if (arrayList != null) {
            try {
                arrayList.clear();
            } catch (Exception unused) {
            }
        }
    }
}
