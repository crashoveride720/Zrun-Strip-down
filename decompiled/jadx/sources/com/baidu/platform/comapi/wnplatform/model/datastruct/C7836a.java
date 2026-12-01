package com.baidu.platform.comapi.wnplatform.model.datastruct;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.model.datastruct.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7836a implements Cloneable {

    /* JADX INFO: renamed from: a */
    public double f38185a;

    /* JADX INFO: renamed from: b */
    public double f38186b;

    /* JADX INFO: renamed from: c */
    public double f38187c;

    /* JADX INFO: renamed from: d */
    public double f38188d;

    /* JADX INFO: renamed from: e */
    public double f38189e;

    /* JADX INFO: renamed from: f */
    public double f38190f;

    /* JADX INFO: renamed from: g */
    public double f38191g;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C7836a clone() {
        C7836a c7836a = new C7836a();
        synchronized (this) {
            c7836a.f38185a = this.f38185a;
            c7836a.f38186b = this.f38186b;
            c7836a.f38187c = this.f38187c;
            c7836a.f38188d = this.f38188d;
            c7836a.f38189e = this.f38189e;
            c7836a.f38190f = this.f38190f;
            c7836a.f38191g = this.f38191g;
        }
        return c7836a;
    }

    public String toString() {
        return String.format("SensorData {accx:%1$f accy:%2$f accz:%3$f heading:%4$f pitch:%5$f roll:%6$f}", Double.valueOf(this.f38185a), Double.valueOf(this.f38186b), Double.valueOf(this.f38187c), Double.valueOf(this.f38188d), Double.valueOf(this.f38189e), Double.valueOf(this.f38190f));
    }
}
