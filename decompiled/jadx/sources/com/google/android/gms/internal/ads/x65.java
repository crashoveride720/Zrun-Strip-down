package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class x65 extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: a */
    public final boolean f59603a;

    /* JADX INFO: renamed from: b */
    public w65 f59604b;

    /* JADX INFO: renamed from: c */
    public int f59605c = 0;

    /* JADX INFO: renamed from: d */
    public int f59606d = 0;

    /* JADX INFO: renamed from: e */
    public final w65 f59607e;

    /* JADX INFO: renamed from: f */
    public s65 f59608f;

    /* JADX INFO: renamed from: g */
    public u65 f59609g;

    public x65(Comparator comparator, boolean z10) {
        this.f59603a = z10;
        this.f59607e = new w65(z10);
    }

    /* JADX INFO: renamed from: a */
    public final w65 m57736a(Object obj, boolean z10) {
        int iCompareTo;
        w65 w65Var;
        w65 w65Var2 = this.f59604b;
        if (w65Var2 != null) {
            Comparable comparable = (Comparable) obj;
            while (true) {
                iCompareTo = comparable.compareTo(w65Var2.f58945f);
                if (iCompareTo == 0) {
                    return w65Var2;
                }
                w65 w65Var3 = iCompareTo < 0 ? w65Var2.f58941b : w65Var2.f58942c;
                if (w65Var3 == null) {
                    break;
                }
                w65Var2 = w65Var3;
            }
        } else {
            iCompareTo = 0;
        }
        w65 w65Var4 = w65Var2;
        if (!z10) {
            return null;
        }
        w65 w65Var5 = this.f59607e;
        if (w65Var4 != null) {
            w65 w65Var6 = new w65(this.f59603a, w65Var4, obj, w65Var5, w65Var5.f58944e);
            if (iCompareTo < 0) {
                w65Var4.f58941b = w65Var6;
            } else {
                w65Var4.f58942c = w65Var6;
            }
            m57742i(w65Var4, true);
            w65Var = w65Var6;
        } else {
            if (!(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            w65Var = new w65(this.f59603a, null, obj, w65Var5, w65Var5.f58944e);
            this.f59604b = w65Var;
        }
        this.f59605c++;
        this.f59606d++;
        return w65Var;
    }

    /* JADX INFO: renamed from: b */
    public final w65 m57737b(Object obj) {
        if (obj != null) {
            try {
                return m57736a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final w65 m57738c(Map.Entry entry) {
        w65 w65VarM57737b = m57737b(entry.getKey());
        if (w65VarM57737b == null || !Objects.equals(w65VarM57737b.f58947h, entry.getValue())) {
            return null;
        }
        return w65VarM57737b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f59604b = null;
        this.f59605c = 0;
        this.f59606d++;
        w65 w65Var = this.f59607e;
        w65Var.f58944e = w65Var;
        w65Var.f58943d = w65Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return m57737b(obj) != null;
    }

    /* JADX INFO: renamed from: d */
    public final void m57739d(w65 w65Var, boolean z10) {
        w65 w65Var2;
        w65 w65Var3;
        int i10;
        if (z10) {
            w65 w65Var4 = w65Var.f58944e;
            w65Var4.f58943d = w65Var.f58943d;
            w65Var.f58943d.f58944e = w65Var4;
        }
        w65 w65Var5 = w65Var.f58941b;
        w65 w65Var6 = w65Var.f58942c;
        w65 w65Var7 = w65Var.f58940a;
        int i11 = 0;
        if (w65Var5 == null || w65Var6 == null) {
            if (w65Var5 != null) {
                m57741f(w65Var, w65Var5);
                w65Var.f58941b = null;
            } else if (w65Var6 != null) {
                m57741f(w65Var, w65Var6);
                w65Var.f58942c = null;
            } else {
                m57741f(w65Var, null);
            }
            m57742i(w65Var7, false);
            this.f59605c--;
            this.f59606d++;
            return;
        }
        if (w65Var5.f58948i > w65Var6.f58948i) {
            do {
                w65Var3 = w65Var5;
                w65Var5 = w65Var5.f58942c;
            } while (w65Var5 != null);
        } else {
            do {
                w65Var2 = w65Var6;
                w65Var6 = w65Var6.f58941b;
            } while (w65Var6 != null);
            w65Var3 = w65Var2;
        }
        m57739d(w65Var3, false);
        w65 w65Var8 = w65Var.f58941b;
        if (w65Var8 != null) {
            i10 = w65Var8.f58948i;
            w65Var3.f58941b = w65Var8;
            w65Var8.f58940a = w65Var3;
            w65Var.f58941b = null;
        } else {
            i10 = 0;
        }
        w65 w65Var9 = w65Var.f58942c;
        if (w65Var9 != null) {
            i11 = w65Var9.f58948i;
            w65Var3.f58942c = w65Var9;
            w65Var9.f58940a = w65Var3;
            w65Var.f58942c = null;
        }
        w65Var3.f58948i = Math.max(i10, i11) + 1;
        m57741f(w65Var, w65Var3);
    }

    /* JADX INFO: renamed from: e */
    public final w65 m57740e(Object obj) {
        w65 w65VarM57737b = m57737b(obj);
        if (w65VarM57737b != null) {
            m57739d(w65VarM57737b, true);
        }
        return w65VarM57737b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        s65 s65Var = this.f59608f;
        if (s65Var != null) {
            return s65Var;
        }
        s65 s65Var2 = new s65(this);
        this.f59608f = s65Var2;
        return s65Var2;
    }

    /* JADX INFO: renamed from: f */
    public final void m57741f(w65 w65Var, w65 w65Var2) {
        w65 w65Var3 = w65Var.f58940a;
        w65Var.f58940a = null;
        if (w65Var2 != null) {
            w65Var2.f58940a = w65Var3;
        }
        if (w65Var3 == null) {
            this.f59604b = w65Var2;
        } else if (w65Var3.f58941b == w65Var) {
            w65Var3.f58941b = w65Var2;
        } else {
            w65Var3.f58942c = w65Var2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        w65 w65VarM57737b = m57737b(obj);
        if (w65VarM57737b != null) {
            return w65VarM57737b.f58947h;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0080 A[SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public final void m57742i(w65 w65Var, boolean z10) {
        while (w65Var != null) {
            w65 w65Var2 = w65Var.f58941b;
            w65 w65Var3 = w65Var.f58942c;
            boolean z11 = false;
            int i10 = w65Var2 != null ? w65Var2.f58948i : 0;
            int i11 = w65Var3 != null ? w65Var3.f58948i : 0;
            int i12 = i10 - i11;
            boolean z12 = true;
            if (i12 == -2) {
                w65 w65Var4 = w65Var3.f58941b;
                w65 w65Var5 = w65Var3.f58942c;
                int i13 = (w65Var4 != null ? w65Var4.f58948i : 0) - (w65Var5 != null ? w65Var5.f58948i : 0);
                if (i13 != -1) {
                    if (i13 == 0) {
                        if (!z10) {
                        }
                        if (z12) {
                            return;
                        }
                    } else {
                        z12 = z10;
                    }
                    m57744k(w65Var3);
                    m57743j(w65Var);
                    if (z12) {
                        return;
                    }
                } else {
                    z11 = z10;
                }
                m57743j(w65Var);
                z12 = z11;
                if (z12) {
                    return;
                }
            } else if (i12 == 2) {
                w65 w65Var6 = w65Var2.f58941b;
                w65 w65Var7 = w65Var2.f58942c;
                int i14 = (w65Var6 != null ? w65Var6.f58948i : 0) - (w65Var7 != null ? w65Var7.f58948i : 0);
                if (i14 != 1) {
                    if (i14 == 0) {
                        if (!z10) {
                        }
                        if (z12) {
                            return;
                        }
                    } else {
                        z12 = z10;
                    }
                    m57743j(w65Var2);
                    m57744k(w65Var);
                    if (z12) {
                        return;
                    }
                } else {
                    z11 = z10;
                }
                m57744k(w65Var);
                z12 = z11;
                if (z12) {
                    return;
                }
            } else if (i12 == 0) {
                w65Var.f58948i = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                w65Var.f58948i = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            w65Var = w65Var.f58940a;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m57743j(w65 w65Var) {
        w65 w65Var2 = w65Var.f58941b;
        w65 w65Var3 = w65Var.f58942c;
        w65 w65Var4 = w65Var3.f58941b;
        w65 w65Var5 = w65Var3.f58942c;
        w65Var.f58942c = w65Var4;
        if (w65Var4 != null) {
            w65Var4.f58940a = w65Var;
        }
        m57741f(w65Var, w65Var3);
        w65Var3.f58941b = w65Var;
        w65Var.f58940a = w65Var3;
        int iMax = Math.max(w65Var2 != null ? w65Var2.f58948i : 0, w65Var4 != null ? w65Var4.f58948i : 0) + 1;
        w65Var.f58948i = iMax;
        w65Var3.f58948i = Math.max(iMax, w65Var5 != null ? w65Var5.f58948i : 0) + 1;
    }

    /* JADX INFO: renamed from: k */
    public final void m57744k(w65 w65Var) {
        w65 w65Var2 = w65Var.f58941b;
        w65 w65Var3 = w65Var.f58942c;
        w65 w65Var4 = w65Var2.f58941b;
        w65 w65Var5 = w65Var2.f58942c;
        w65Var.f58941b = w65Var5;
        if (w65Var5 != null) {
            w65Var5.f58940a = w65Var;
        }
        m57741f(w65Var, w65Var2);
        w65Var2.f58942c = w65Var;
        w65Var.f58940a = w65Var2;
        int iMax = Math.max(w65Var3 != null ? w65Var3.f58948i : 0, w65Var5 != null ? w65Var5.f58948i : 0) + 1;
        w65Var.f58948i = iMax;
        w65Var2.f58948i = Math.max(iMax, w65Var4 != null ? w65Var4.f58948i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        u65 u65Var = this.f59609g;
        if (u65Var != null) {
            return u65Var;
        }
        u65 u65Var2 = new u65(this);
        this.f59609g = u65Var2;
        return u65Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            C3582i.m15514a("key == null");
            return null;
        }
        if (obj2 == null && !this.f59603a) {
            C3582i.m15514a("value == null");
            return null;
        }
        w65 w65VarM57736a = m57736a(obj, true);
        Object obj3 = w65VarM57736a.f58947h;
        w65VarM57736a.f58947h = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        w65 w65VarM57740e = m57740e(obj);
        if (w65VarM57740e != null) {
            return w65VarM57740e.f58947h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f59605c;
    }
}
