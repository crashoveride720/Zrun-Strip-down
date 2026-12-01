package androidx.room;

import java.util.Iterator;
import java.util.Set;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p765yn.C20797n0;
import p765yn.C20799o0;

/* JADX INFO: renamed from: androidx.room.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1222t {

    /* JADX INFO: renamed from: a */
    public final C1214p.b f5691a;

    /* JADX INFO: renamed from: b */
    public final int[] f5692b;

    /* JADX INFO: renamed from: c */
    public final String[] f5693c;

    /* JADX INFO: renamed from: d */
    public final Set<String> f5694d;

    public C1222t(C1214p.b bVar, int[] iArr, String[] strArr) {
        bVar.getClass();
        iArr.getClass();
        strArr.getClass();
        this.f5691a = bVar;
        this.f5692b = iArr;
        this.f5693c = strArr;
        if (iArr.length == strArr.length) {
            this.f5694d = !(strArr.length == 0) ? C20797n0.m97707c(strArr[0]) : C20799o0.m97709d();
        } else {
            C18248r0.m88772a("Check failed.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C1214p.b m6607a() {
        return this.f5691a;
    }

    /* JADX INFO: renamed from: b */
    public final int[] m6608b() {
        return this.f5692b;
    }

    /* JADX INFO: renamed from: c */
    public final void m6609c(Set<Integer> set) {
        Set<String> setM97709d;
        set.getClass();
        int[] iArr = this.f5692b;
        int length = iArr.length;
        if (length != 0) {
            int i10 = 0;
            if (length != 1) {
                Set setM97706b = C20797n0.m97706b();
                int[] iArr2 = this.f5692b;
                int length2 = iArr2.length;
                int i11 = 0;
                while (i10 < length2) {
                    int i12 = i11 + 1;
                    if (set.contains(Integer.valueOf(iArr2[i10]))) {
                        setM97706b.add(this.f5693c[i11]);
                    }
                    i10++;
                    i11 = i12;
                }
                setM97709d = C20797n0.m97705a(setM97706b);
            } else {
                setM97709d = set.contains(Integer.valueOf(iArr[0])) ? this.f5694d : C20799o0.m97709d();
            }
        } else {
            setM97709d = C20799o0.m97709d();
        }
        if (setM97709d.isEmpty()) {
            return;
        }
        this.f5691a.mo6574c(setM97709d);
    }

    /* JADX INFO: renamed from: d */
    public final void m6610d(Set<String> set) {
        Set<String> setM97709d;
        set.getClass();
        int length = this.f5693c.length;
        if (length == 0) {
            setM97709d = C20799o0.m97709d();
        } else if (length == 1) {
            if (set != null && set.isEmpty()) {
                setM97709d = C20799o0.m97709d();
                break;
            }
            Iterator<T> it = set.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (C19606c0.m93815H((String) it.next(), this.f5693c[0], true)) {
                        setM97709d = this.f5694d;
                        break;
                    }
                } else {
                    setM97709d = C20799o0.m97709d();
                    break;
                }
            }
        } else {
            Set setM97706b = C20797n0.m97706b();
            for (String str : set) {
                for (String str2 : this.f5693c) {
                    if (C19606c0.m93815H(str2, str, true)) {
                        setM97706b.add(str2);
                        break;
                    }
                }
            }
            setM97709d = C20797n0.m97705a(setM97706b);
        }
        if (setM97709d.isEmpty()) {
            return;
        }
        this.f5691a.mo6574c(setM97709d);
    }
}
