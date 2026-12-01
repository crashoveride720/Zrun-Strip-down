package com.google.android.gms.internal.consent_sdk;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.vh */
/* JADX INFO: loaded from: classes4.dex */
public class C10175vh extends AbstractMap {

    /* JADX INFO: renamed from: a */
    public Object[] f62154a;

    /* JADX INFO: renamed from: b */
    public int f62155b;

    /* JADX INFO: renamed from: c */
    public Map f62156c;

    /* JADX INFO: renamed from: d */
    public boolean f62157d;

    /* JADX INFO: renamed from: e */
    public volatile C10135th f62158e;

    /* JADX INFO: renamed from: f */
    public Map f62159f;

    public /* synthetic */ C10175vh(C10155uh c10155uh) {
        Map map = Collections.EMPTY_MAP;
        this.f62156c = map;
        this.f62159f = map;
    }

    /* JADX INFO: renamed from: a */
    public void mo59299a() {
        if (this.f62157d) {
            return;
        }
        this.f62156c = this.f62156c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f62156c);
        this.f62159f = this.f62159f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f62159f);
        this.f62157d = true;
    }

    /* JADX INFO: renamed from: c */
    public final int m59415c() {
        return this.f62155b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m59423r();
        if (this.f62155b != 0) {
            this.f62154a = null;
            this.f62155b = 0;
        }
        if (this.f62156c.isEmpty()) {
            return;
        }
        this.f62156c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m59420o(comparable) >= 0 || this.f62156c.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Iterable m59416d() {
        return this.f62156c.isEmpty() ? Collections.EMPTY_SET : this.f62156c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f62158e == null) {
            this.f62158e = new C10135th(this, null);
        }
        return this.f62158e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10175vh)) {
            return super.equals(obj);
        }
        C10175vh c10175vh = (C10175vh) obj;
        int size = size();
        if (size != c10175vh.size()) {
            return false;
        }
        int i10 = this.f62155b;
        if (i10 != c10175vh.f62155b) {
            return entrySet().equals(c10175vh.entrySet());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!m59418i(i11).equals(c10175vh.m59418i(i11))) {
                return false;
            }
        }
        if (i10 != size) {
            return this.f62156c.equals(c10175vh.f62156c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m59423r();
        int iM59420o = m59420o(comparable);
        if (iM59420o >= 0) {
            return ((C10095rh) this.f62154a[iM59420o]).setValue(obj);
        }
        m59423r();
        if (this.f62154a == null) {
            this.f62154a = new Object[16];
        }
        int i10 = -(iM59420o + 1);
        if (i10 >= 16) {
            return m59422q().put(comparable, obj);
        }
        if (this.f62155b == 16) {
            C10095rh c10095rh = (C10095rh) this.f62154a[15];
            this.f62155b = 15;
            m59422q().put(c10095rh.m59340a(), c10095rh.getValue());
        }
        Object[] objArr = this.f62154a;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f62154a[i10] = new C10095rh(this, comparable, obj);
        this.f62155b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM59420o = m59420o(comparable);
        return iM59420o >= 0 ? ((C10095rh) this.f62154a[iM59420o]).getValue() : this.f62156c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f62155b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f62154a[i11].hashCode();
        }
        return this.f62156c.size() > 0 ? iHashCode + this.f62156c.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final Map.Entry m59418i(int i10) {
        if (i10 < this.f62155b) {
            return (C10095rh) this.f62154a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m59419l() {
        return this.f62157d;
    }

    /* JADX INFO: renamed from: o */
    public final int m59420o(Comparable comparable) {
        int i10 = this.f62155b;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int iCompareTo = comparable.compareTo(((C10095rh) this.f62154a[i11]).m59340a());
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int iCompareTo2 = comparable.compareTo(((C10095rh) this.f62154a[i13]).m59340a());
            if (iCompareTo2 < 0) {
                i11 = i13 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i13;
                }
                i12 = i13 + 1;
            }
        }
        return -(i12 + 1);
    }

    /* JADX INFO: renamed from: p */
    public final Object m59421p(int i10) {
        m59423r();
        Object value = ((C10095rh) this.f62154a[i10]).getValue();
        Object[] objArr = this.f62154a;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f62155b - i10) - 1);
        this.f62155b--;
        if (!this.f62156c.isEmpty()) {
            Iterator it = m59422q().entrySet().iterator();
            Object[] objArr2 = this.f62154a;
            int i11 = this.f62155b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i11] = new C10095rh(this, (Comparable) entry.getKey(), entry.getValue());
            this.f62155b++;
            it.remove();
        }
        return value;
    }

    /* JADX INFO: renamed from: q */
    public final SortedMap m59422q() {
        m59423r();
        if (this.f62156c.isEmpty() && !(this.f62156c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f62156c = treeMap;
            this.f62159f = treeMap.descendingMap();
        }
        return (SortedMap) this.f62156c;
    }

    /* JADX INFO: renamed from: r */
    public final void m59423r() {
        if (this.f62157d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m59423r();
        Comparable comparable = (Comparable) obj;
        int iM59420o = m59420o(comparable);
        if (iM59420o >= 0) {
            return m59421p(iM59420o);
        }
        if (this.f62156c.isEmpty()) {
            return null;
        }
        return this.f62156c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f62155b + this.f62156c.size();
    }
}
