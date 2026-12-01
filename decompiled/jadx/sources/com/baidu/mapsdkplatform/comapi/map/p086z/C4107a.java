package com.baidu.mapsdkplatform.comapi.map.p086z;

import com.baidu.platform.comapi.map.AbstractC7661f;
import com.baidu.platform.comapi.map.InnerOverlay;
import com.baidu.platform.comapi.util.JsonBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.z.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4107a extends InnerOverlay {

    /* JADX INFO: renamed from: d */
    private boolean f20539d;

    /* JADX INFO: renamed from: e */
    private int f20540e;

    /* JADX INFO: renamed from: f */
    private int f20541f;

    /* JADX INFO: renamed from: g */
    private int f20542g;

    /* JADX INFO: renamed from: h */
    private boolean f20543h;

    /* JADX INFO: renamed from: i */
    private boolean f20544i;

    /* JADX INFO: renamed from: j */
    private boolean f20545j;

    /* JADX INFO: renamed from: k */
    public final List<AbstractC7661f> f20546k;

    /* JADX INFO: renamed from: l */
    private boolean f20547l;

    public C4107a() {
        super(36);
        this.f20539d = false;
        this.f20540e = 0;
        this.f20541f = 0;
        this.f20542g = 0;
        this.f20543h = true;
        this.f20544i = false;
        this.f20545j = false;
        this.f20546k = new ArrayList();
        this.f20547l = true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m17797a(AbstractC7661f abstractC7661f) {
        synchronized (this.f20546k) {
            try {
                if (this.f20546k.contains(abstractC7661f)) {
                    return false;
                }
                boolean zAdd = this.f20546k.add(abstractC7661f);
                this.f20547l = zAdd;
                return zAdd;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m17798b(boolean z10) {
        this.f20543h = z10;
    }

    /* JADX INFO: renamed from: c */
    public boolean m17801c() {
        return this.f20545j;
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void clear() {
        this.f20544i = false;
        this.f20545j = false;
        synchronized (this.f20546k) {
            this.f20546k.clear();
        }
        super.clear();
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public String getData() {
        if (this.f20547l) {
            synchronized (this.f20546k) {
                try {
                    if (this.f20546k.size() == 0) {
                        return "";
                    }
                    JsonBuilder jsonBuilder = new JsonBuilder();
                    jsonBuilder.object();
                    if (this.f20545j) {
                        jsonBuilder.key("statuschange").value(1);
                        jsonBuilder.key("onpause").value(this.f20544i ? 1 : 0);
                        jsonBuilder.endObject();
                        setData(jsonBuilder.getJson());
                        this.f20547l = false;
                        return super.getData();
                    }
                    jsonBuilder.key("dataset").arrayValue();
                    Iterator<AbstractC7661f> it = this.f20546k.iterator();
                    while (it.hasNext()) {
                        jsonBuilder.objectValue(it.next().mo40894a());
                    }
                    jsonBuilder.endArrayValue();
                    jsonBuilder.key("startValue").value(0);
                    jsonBuilder.key("endValue").value(1);
                    if (this.f20539d) {
                        jsonBuilder.key("isNeedRouteAnimate").value(1);
                        jsonBuilder.key("durationTime").value(this.f20540e);
                        jsonBuilder.key("delayTime").value(this.f20541f);
                        jsonBuilder.key("easingCurve").value(this.f20542g);
                        this.f20539d = false;
                    } else {
                        jsonBuilder.key("isNeedRouteAnimate").value(0);
                        jsonBuilder.key("durationTime").value(0);
                        jsonBuilder.key("delayTime").value(0);
                        jsonBuilder.key("easingCurve").value(0);
                    }
                    if (this.f20543h) {
                        jsonBuilder.key("isRotateWhenTrack").value(1);
                    } else {
                        jsonBuilder.key("isRotateWhenTrack").value(0);
                    }
                    jsonBuilder.endObject();
                    setData(jsonBuilder.getJson());
                    this.f20547l = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return super.getData();
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void setData(String str) {
        super.setData(str);
        this.f20547l = true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m17799b() {
        return this.f20544i;
    }

    /* JADX INFO: renamed from: c */
    public void m17800c(boolean z10) {
        this.f20545j = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m17794a() {
        this.f20547l = true;
        UpdateOverlay();
    }

    /* JADX INFO: renamed from: a */
    public void m17796a(boolean z10, int i10, int i11, int i12) {
        this.f20539d = z10;
        this.f20540e = i10;
        this.f20541f = i11;
        this.f20542g = i12;
    }

    /* JADX INFO: renamed from: a */
    public void m17795a(boolean z10) {
        this.f20544i = z10;
    }
}
