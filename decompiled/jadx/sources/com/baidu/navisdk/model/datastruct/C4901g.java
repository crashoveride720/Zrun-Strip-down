package com.baidu.navisdk.model.datastruct;

import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4901g {

    /* JADX INFO: renamed from: a */
    private int f23329a;

    /* JADX INFO: renamed from: b */
    private double f23330b;

    /* JADX INFO: renamed from: c */
    private double f23331c;

    /* JADX INFO: renamed from: d */
    private ArrayList<a> f23332d;

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.g$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private int f23333a;

        /* JADX INFO: renamed from: b */
        private int f23334b;

        public a(int i10, int i11) {
            this.f23333a = i10;
            this.f23334b = i11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f23333a == aVar.f23333a && this.f23334b == aVar.f23334b;
        }

        public int hashCode() {
            return (Integer.hashCode(this.f23333a) * 31) + Integer.hashCode(this.f23334b);
        }

        public String toString() {
            return "CameraDetail(type=" + this.f23333a + ", speedLimit=" + this.f23334b + ')';
        }
    }

    public C4901g(int i10, double d10, double d11, ArrayList<a> arrayList) {
        arrayList.getClass();
        this.f23329a = i10;
        this.f23330b = d10;
        this.f23331c = d11;
        this.f23332d = arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4901g)) {
            return false;
        }
        C4901g c4901g = (C4901g) obj;
        return this.f23329a == c4901g.f23329a && C15526s.m79938b(Double.valueOf(this.f23330b), Double.valueOf(c4901g.f23330b)) && C15526s.m79938b(Double.valueOf(this.f23331c), Double.valueOf(c4901g.f23331c)) && C15526s.m79938b(this.f23332d, c4901g.f23332d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f23329a) * 31) + Double.hashCode(this.f23330b)) * 31) + Double.hashCode(this.f23331c)) * 31) + this.f23332d.hashCode();
    }

    public String toString() {
        return "CameraInfo(distance=" + this.f23329a + ", x=" + this.f23330b + ", y=" + this.f23331c + ", detailList=" + this.f23332d + ')';
    }
}
