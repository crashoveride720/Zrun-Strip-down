package com.baidu.navisdk.model.datastruct;

import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4874b0 {

    /* JADX INFO: renamed from: a */
    private double f23055a;

    /* JADX INFO: renamed from: b */
    private double f23056b;

    /* JADX INFO: renamed from: c */
    private ArrayList<a> f23057c;

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.b0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private boolean f23058a;

        /* JADX INFO: renamed from: b */
        private int f23059b;

        /* JADX INFO: renamed from: c */
        private int f23060c;

        /* JADX INFO: renamed from: d */
        private int f23061d;

        /* JADX INFO: renamed from: e */
        private long f23062e;

        /* JADX INFO: renamed from: f */
        private boolean f23063f;

        /* JADX INFO: renamed from: g */
        private String f23064g;

        public a(boolean z10, int i10, int i11, int i12, long j10, boolean z11, String str) {
            str.getClass();
            this.f23058a = z10;
            this.f23059b = i10;
            this.f23060c = i11;
            this.f23061d = i12;
            this.f23062e = j10;
            this.f23063f = z11;
            this.f23064g = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f23058a == aVar.f23058a && this.f23059b == aVar.f23059b && this.f23060c == aVar.f23060c && this.f23061d == aVar.f23061d && this.f23062e == aVar.f23062e && this.f23063f == aVar.f23063f && C15526s.m79938b(this.f23064g, aVar.f23064g);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v11, types: [int] */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v15 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        public int hashCode() {
            boolean z10 = this.f23058a;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            int iHashCode = ((((((((r10 * 31) + Integer.hashCode(this.f23059b)) * 31) + Integer.hashCode(this.f23060c)) * 31) + Integer.hashCode(this.f23061d)) * 31) + Long.hashCode(this.f23062e)) * 31;
            boolean z11 = this.f23063f;
            return ((iHashCode + (z11 ? 1 : z11)) * 31) + this.f23064g.hashCode();
        }

        public String toString() {
            return "LightData(mainFlow=" + this.f23058a + ", direction=" + this.f23059b + ", color=" + this.f23060c + ", countdownTime=" + this.f23061d + ", blinkPeriod=" + this.f23062e + ", blinkShowCountDown=" + this.f23063f + ", blinkText=" + this.f23064g + ')';
        }
    }

    public C4874b0(double d10, double d11, ArrayList<a> arrayList) {
        arrayList.getClass();
        this.f23055a = d10;
        this.f23056b = d11;
        this.f23057c = arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4874b0)) {
            return false;
        }
        C4874b0 c4874b0 = (C4874b0) obj;
        return C15526s.m79938b(Double.valueOf(this.f23055a), Double.valueOf(c4874b0.f23055a)) && C15526s.m79938b(Double.valueOf(this.f23056b), Double.valueOf(c4874b0.f23056b)) && C15526s.m79938b(this.f23057c, c4874b0.f23057c);
    }

    public int hashCode() {
        return (((Double.hashCode(this.f23055a) * 31) + Double.hashCode(this.f23056b)) * 31) + this.f23057c.hashCode();
    }

    public String toString() {
        return "TrafficLight(x=" + this.f23055a + ", y=" + this.f23056b + ", detailList=" + this.f23057c + ')';
    }
}
