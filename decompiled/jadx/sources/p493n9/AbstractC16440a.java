package p493n9;

import java.io.Serializable;

/* JADX INFO: renamed from: n9.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC16440a implements Serializable {

    /* JADX INFO: renamed from: a */
    public int f85844a;

    /* JADX INFO: renamed from: b */
    public String f85845b;

    public AbstractC16440a(int i10, String str) {
        this.f85844a = i10;
        this.f85845b = str;
    }

    public String toString() {
        return "BleException { code=" + this.f85844a + ", description='" + this.f85845b + "'}";
    }
}
