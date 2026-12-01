package com.baidu.navisdk.model.datastruct;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.z */
/* JADX INFO: loaded from: classes2.dex */
public class C4920z implements Cloneable {

    /* JADX INFO: renamed from: a */
    public double f23526a;

    /* JADX INFO: renamed from: b */
    public double f23527b;

    /* JADX INFO: renamed from: c */
    public double f23528c;

    /* JADX INFO: renamed from: d */
    public double f23529d;

    /* JADX INFO: renamed from: e */
    public double f23530e;

    /* JADX INFO: renamed from: f */
    public double f23531f;

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C4920z m99651clone() {
        C4920z c4920z = new C4920z();
        synchronized (this) {
            c4920z.f23526a = this.f23526a;
            c4920z.f23527b = this.f23527b;
            c4920z.f23528c = this.f23528c;
            c4920z.f23529d = this.f23529d;
            c4920z.f23530e = this.f23530e;
            c4920z.f23531f = this.f23531f;
        }
        return c4920z;
    }

    public String toString() {
        return String.format("SensorData {accx:%1$f accy:%2$f accz:%3$f heading:%4$f pitch:%5$f roll:%6$f}", Double.valueOf(this.f23526a), Double.valueOf(this.f23527b), Double.valueOf(this.f23528c), Double.valueOf(this.f23529d), Double.valueOf(this.f23530e), Double.valueOf(this.f23531f));
    }
}
