package p567q2;

import java.util.Objects;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.v */
/* JADX INFO: loaded from: classes.dex */
public class C17589v {

    /* JADX INFO: renamed from: c */
    public static final String f89724c = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: d */
    public static final String f89725d = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: a */
    public final String f89726a;

    /* JADX INFO: renamed from: b */
    public final String f89727b;

    public C17589v(String str, String str2) {
        this.f89726a = C18643w0.m90377N0(str);
        this.f89727b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C17589v c17589v = (C17589v) obj;
            if (Objects.equals(this.f89726a, c17589v.f89726a) && Objects.equals(this.f89727b, c17589v.f89727b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f89727b.hashCode() * 31;
        String str = this.f89726a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
