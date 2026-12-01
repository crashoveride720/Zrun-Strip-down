package com.baidu.navisdk.util.p167db.table;

import android.content.ContentValues;
import android.database.Cursor;
import com.baidu.navisdk.util.p167db.C7304b;
import com.baidu.navisdk.util.p167db.object.InterfaceC7307a;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.util.db.table.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7310a<T extends InterfaceC7307a> {

    /* JADX INFO: renamed from: c */
    private final String f34877c;

    /* JADX INFO: renamed from: d */
    private final String f34878d;

    /* JADX INFO: renamed from: b */
    private final String f34876b = mo38395e();

    /* JADX INFO: renamed from: a */
    private final Object f34875a = mo38394d();

    public AbstractC7310a() {
        String strMo38393c = mo38393c();
        this.f34877c = strMo38393c;
        this.f34878d = strMo38393c + "=?";
    }

    /* JADX INFO: renamed from: a */
    public abstract ContentValues mo38381a(T t10);

    /* JADX INFO: renamed from: a */
    public abstract T mo38382a(Cursor cursor);

    /* JADX INFO: renamed from: a */
    public ArrayList<T> m38383a(String str, String[] strArr, String str2, String str3) {
        synchronized (this.f34875a) {
            try {
                if (!C7304b.m38357c()) {
                    return null;
                }
                ArrayList<T> arrayListM38390b = m38390b(C7304b.m38356b().query(this.f34876b, null, str, strArr, null, null, str2 + " " + str3));
                C7304b.m38354a();
                return arrayListM38390b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<T> m38390b(Cursor cursor) {
        ArrayList arrayList;
        Exception e10;
        ArrayList arrayList2 = null;
        if (cursor != null) {
            try {
                if (cursor.moveToFirst()) {
                    arrayList = new ArrayList(cursor.getCount());
                    while (!cursor.isAfterLast()) {
                        try {
                            arrayList.add(mo38382a(cursor));
                            cursor.moveToNext();
                        } catch (Exception e11) {
                            e10 = e11;
                            e10.printStackTrace();
                        }
                    }
                    arrayList2 = arrayList;
                }
            } catch (Exception e12) {
                arrayList = null;
                e10 = e12;
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        return arrayList2 == null ? new ArrayList<>(0) : arrayList2;
    }

    /* JADX INFO: renamed from: c */
    public T m38392c(Cursor cursor) {
        T t10 = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                t10 = (T) mo38382a(cursor);
            }
            cursor.close();
        }
        return t10;
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo38393c();

    /* JADX INFO: renamed from: d */
    public abstract Object mo38394d();

    /* JADX INFO: renamed from: e */
    public abstract String mo38395e();

    /* JADX INFO: renamed from: a */
    public void m38385a(T t10, String str, String[] strArr) {
        synchronized (this.f34875a) {
            if (t10 != null) {
                try {
                    if (C7304b.m38357c()) {
                        C7304b.m38356b().update(this.f34876b, mo38381a(t10), str, strArr);
                        C7304b.m38354a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public T m38389b(String str, String[] strArr) {
        synchronized (this.f34875a) {
            try {
                if (!C7304b.m38357c()) {
                    return null;
                }
                T t10 = (T) m38392c(C7304b.m38356b().query(this.f34876b, null, str, strArr, null, null, null));
                C7304b.m38354a();
                return t10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38386a(String str) {
        synchronized (this.f34875a) {
            try {
                if (C7304b.m38357c()) {
                    C7304b.m38356b().delete(this.f34876b, this.f34878d, new String[]{str});
                    C7304b.m38354a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m38388b(T t10) {
        synchronized (this.f34875a) {
            if (t10 != null) {
                try {
                    if (C7304b.m38357c()) {
                        t10.mo38367a(String.valueOf(C7304b.m38356b().replace(this.f34876b, null, mo38381a(t10))));
                        C7304b.m38354a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public void m38387a(String str, String[] strArr) {
        synchronized (this.f34875a) {
            try {
                if (C7304b.m38357c()) {
                    C7304b.m38356b().delete(this.f34876b, str, strArr);
                    C7304b.m38354a();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38384a() {
        C7304b.m38357c();
    }

    /* JADX INFO: renamed from: b */
    public void m38391b() {
        C7304b.m38354a();
    }
}
