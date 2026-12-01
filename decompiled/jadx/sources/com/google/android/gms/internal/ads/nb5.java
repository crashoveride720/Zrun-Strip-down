package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class nb5 extends AbstractMap {

    /* JADX INFO: renamed from: d */
    public volatile mb5 f53249d;

    /* JADX INFO: renamed from: c */
    public boolean f53248c = false;

    /* JADX INFO: renamed from: a */
    public Object[] f53246a = null;

    /* JADX INFO: renamed from: b */
    public int f53247b = 0;

    /* JADX INFO: renamed from: e */
    public volatile boolean f53250e = true;

    /* JADX INFO: renamed from: a */
    public final void m53372a() {
        if (this.f53248c) {
            return;
        }
        m53375d();
        if (this.f53246a != null) {
            for (int i10 = 0; i10 < this.f53247b; i10++) {
                kb5 kb5Var = (kb5) this.f53246a[i10];
                if (kb5Var.m51767a().mo49664j()) {
                    kb5Var.setValue(Collections.unmodifiableList((List) kb5Var.getValue()));
                }
            }
        }
        this.f53248c = true;
    }

    /* JADX INFO: renamed from: b */
    public final Map.Entry m53373b(int i10) {
        m53375d();
        if (i10 < this.f53247b) {
            return (kb5) this.f53246a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    /* JADX INFO: renamed from: c */
    public final Object m53374c(x85 x85Var, Object obj) {
        m53376e();
        Objects.requireNonNull(x85Var);
        boolean z10 = this.f53250e;
        int i10 = this.f53247b;
        if (i10 > 0) {
            int iCompareTo = x85Var.compareTo(((kb5) this.f53246a[i10 - 1]).m51767a());
            if (iCompareTo < 0) {
                z10 = false;
            } else if (iCompareTo == 0) {
                ((kb5) this.f53246a[this.f53247b - 1]).setValue(obj);
                return null;
            }
        }
        m53379j(this.f53247b + 1);
        Object[] objArr = this.f53246a;
        int i11 = this.f53247b;
        this.f53247b = i11 + 1;
        objArr[i11] = new kb5(this, x85Var, obj);
        this.f53250e = z10;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m53376e();
        if (this.f53247b != 0) {
            this.f53246a = null;
            this.f53247b = 0;
            this.f53250e = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        m53375d();
        return m53381l((x85) obj) >= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        m53375d();
        if (this.f53249d == null) {
            this.f53249d = new mb5(this, null);
        }
        return this.f53249d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nb5)) {
            return super.equals(obj);
        }
        nb5 nb5Var = (nb5) obj;
        m53375d();
        int i10 = this.f53247b;
        nb5Var.m53375d();
        if (i10 != nb5Var.f53247b) {
            return false;
        }
        Object[] objArr = this.f53246a;
        Object[] objArr2 = nb5Var.f53246a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object[] m53377f() {
        return this.f53246a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        m53375d();
        int iM53381l = m53381l((x85) obj);
        if (iM53381l >= 0) {
            return ((kb5) this.f53246a[iM53381l]).getValue();
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        m53375d();
        int i10 = this.f53247b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f53246a[i11].hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int m53378i() {
        return this.f53247b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.f53247b == 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m53379j(int i10) {
        int length;
        Object[] objArr = this.f53246a;
        if (objArr == null || (length = objArr.length) == 0) {
            this.f53246a = new Object[Math.max(16, i10)];
            return;
        }
        if (i10 > length) {
            if (!this.f53250e) {
                m53375d();
                if (i10 <= this.f53246a.length) {
                    return;
                }
            }
            Object[] objArr2 = this.f53246a;
            int length2 = objArr2.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if ((-2147483639) + i10 > 0) {
                i10 = 2147483639;
            }
            this.f53246a = Arrays.copyOf(objArr2, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:8:0x000a, B:10:0x000e, B:14:0x0012, B:16:0x0017, B:18:0x0019, B:19:0x0020, B:21:0x0024, B:23:0x002c, B:25:0x0040, B:27:0x004b, B:26:0x0045, B:29:0x0050, B:30:0x0059, B:31:0x005b), top: B:36:0x000a }] */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void m53375d() {
        int i10;
        if (this.f53248c || this.f53250e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f53250e) {
                    return;
                }
                int i11 = this.f53247b;
                if (i11 <= 1) {
                    return;
                }
                int i12 = 0;
                Arrays.sort(this.f53246a, 0, i11);
                int i13 = 0;
                while (true) {
                    i10 = this.f53247b;
                    if (i12 >= i10) {
                        break;
                    }
                    Object[] objArr = this.f53246a;
                    kb5 kb5Var = (kb5) objArr[i12];
                    if (i13 > 0) {
                        int i14 = i13 - 1;
                        if (((kb5) objArr[i14]).m51767a().equals(kb5Var.m51767a())) {
                            this.f53246a[i14] = kb5Var;
                        } else {
                            this.f53246a[i13] = kb5Var;
                            i13++;
                        }
                    } else {
                        this.f53246a[i13] = kb5Var;
                        i13++;
                    }
                    i12++;
                }
                if (i13 < i10) {
                    this.f53247b = i13;
                    Object[] objArr2 = this.f53246a;
                    Arrays.fill(objArr2, i13, objArr2.length, (Object) null);
                }
                this.f53250e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final int m53381l(x85 x85Var) {
        int i10 = this.f53247b - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            int iCompareTo = ((kb5) this.f53246a[i12]).m51767a().compareTo(x85Var);
            if (iCompareTo < 0) {
                i11 = i12 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return i12;
                }
                i10 = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void m53376e() {
        if (this.f53248c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        m53374c((x85) obj, obj2);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m53376e();
        boolean z10 = map instanceof nb5;
        int i10 = this.f53247b;
        if (!z10) {
            m53379j(i10 + map.size());
            for (Map.Entry entry : map.entrySet()) {
                m53374c((x85) entry.getKey(), entry.getValue());
            }
            return;
        }
        nb5 nb5Var = (nb5) map;
        m53379j(i10 + nb5Var.f53247b);
        int i11 = this.f53247b;
        int i12 = nb5Var.f53247b + i11;
        for (int i13 = i11; i13 < i12; i13++) {
            kb5 kb5Var = (kb5) nb5Var.f53246a[i13 - i11];
            m53374c(kb5Var.m51767a(), kb5Var.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m53376e();
        m53375d();
        int iM53381l = m53381l((x85) obj);
        if (iM53381l < 0) {
            return null;
        }
        Object value = ((kb5) this.f53246a[iM53381l]).getValue();
        Object[] objArr = this.f53246a;
        System.arraycopy(objArr, iM53381l + 1, objArr, iM53381l, (this.f53247b - iM53381l) - 1);
        Object[] objArr2 = this.f53246a;
        int i10 = this.f53247b - 1;
        this.f53247b = i10;
        objArr2[i10] = null;
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        m53375d();
        return this.f53247b;
    }
}
