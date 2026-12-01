package com.baidu.navisdk.model.datastruct;

import android.text.TextUtils;
import com.baidu.navisdk.util.common.LogUtil;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.n */
/* JADX INFO: loaded from: classes2.dex */
public class C4908n {

    /* JADX INFO: renamed from: c */
    private static SimpleDateFormat f23405c;

    /* JADX INFO: renamed from: a */
    private long f23406a;

    /* JADX INFO: renamed from: b */
    private ArrayList<C4909o> f23407b;

    static {
        boolean z10 = LogUtil.LOGGABLE;
        f23405c = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    }

    /* JADX INFO: renamed from: e */
    private C4909o m22396e(String str) {
        ArrayList<C4909o> arrayList = this.f23407b;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (C4909o c4909o : this.f23407b) {
                if (c4909o != null && TextUtils.equals(c4909o.m22413c(), str)) {
                    return c4909o.m99650clone();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public int m22397a(String str) {
        ArrayList<C4909o> arrayList;
        if (!TextUtils.isEmpty(str) && (arrayList = this.f23407b) != null && !arrayList.isEmpty()) {
            for (int i10 = 0; i10 < this.f23407b.size(); i10++) {
                if (TextUtils.equals(str, this.f23407b.get(i10).m22413c())) {
                    return i10;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C4909o> m22402b() {
        if (this.f23407b == null) {
            return null;
        }
        return new ArrayList<>(this.f23407b);
    }

    /* JADX INFO: renamed from: c */
    public boolean m22406c() {
        ArrayList<C4909o> arrayList = this.f23407b;
        boolean z10 = true;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (C4909o c4909o : this.f23407b) {
                if (c4909o != null && !c4909o.m22416f()) {
                    z10 = false;
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C4908n m99649clone() {
        C4908n c4908n = new C4908n();
        c4908n.f23406a = this.f23406a;
        if (this.f23407b != null) {
            ArrayList<C4909o> arrayList = new ArrayList<>();
            Iterator<C4909o> it = this.f23407b.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m99650clone());
            }
            c4908n.f23407b = arrayList;
        }
        return c4908n;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<C4907m> m22407d(String str) {
        C4909o c4909oM22396e = m22396e(str);
        if (c4909oM22396e == null) {
            return null;
        }
        return c4909oM22396e.m22415e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4908n.class == obj.getClass()) {
            ArrayList<C4909o> arrayList = this.f23407b;
            ArrayList<C4909o> arrayList2 = ((C4908n) obj).f23407b;
            if (arrayList != null) {
                return arrayList.equals(arrayList2);
            }
            if (arrayList2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f23406a;
        int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
        ArrayList<C4909o> arrayList = this.f23407b;
        return i10 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "MeteorsAllRoute{meteorsSingleRouteList=" + this.f23407b + ", latestWeatherUpdateTime=" + this.f23406a + '}';
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C4907m> m22404b(String str) {
        C4909o c4909oM22396e = m22396e(str);
        if (c4909oM22396e == null) {
            return null;
        }
        return c4909oM22396e.m22408a();
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C4907m> m22403b(int i10) {
        C4909o c4909oM22395c = m22395c(i10);
        if (c4909oM22395c == null) {
            return null;
        }
        return c4909oM22395c.m22414d();
    }

    /* JADX INFO: renamed from: c */
    private C4909o m22395c(int i10) {
        ArrayList<C4909o> arrayList = this.f23407b;
        if (arrayList == null || arrayList.isEmpty() || i10 < 0 || i10 >= this.f23407b.size()) {
            return null;
        }
        return this.f23407b.get(i10);
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C4907m> m22405c(String str) {
        C4909o c4909oM22396e = m22396e(str);
        if (c4909oM22396e == null) {
            return null;
        }
        return c4909oM22396e.m22414d();
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C4907m> m22399a(int i10) {
        C4909o c4909oM22395c = m22395c(i10);
        if (c4909oM22395c == null) {
            return null;
        }
        return c4909oM22395c.m22408a();
    }

    /* JADX INFO: renamed from: a */
    public void m22401a(ArrayList<C4909o> arrayList) {
        this.f23407b = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m22400a(long j10) {
        this.f23406a = j10;
    }

    /* JADX INFO: renamed from: a */
    public String m22398a() {
        return f23405c.format(new Date(this.f23406a));
    }
}
