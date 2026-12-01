package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p630t1.C18595i;

/* JADX INFO: renamed from: androidx.camera.extensions.internal.sessionprocessor.c */
/* JADX INFO: loaded from: classes.dex */
public class C0681c {

    /* JADX INFO: renamed from: a */
    public final Object f2925a = new Object();

    /* JADX INFO: renamed from: b */
    public final LongSparseArray<List<TotalCaptureResult>> f2926b = new LongSparseArray<>();

    /* JADX INFO: renamed from: c */
    public Map<TotalCaptureResult, Integer> f2927c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final LongSparseArray<List<InterfaceC0682d>> f2928d = new LongSparseArray<>();

    /* JADX INFO: renamed from: e */
    public a f2929e;

    /* JADX INFO: renamed from: androidx.camera.extensions.internal.sessionprocessor.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo3162a(InterfaceC0682d interfaceC0682d, TotalCaptureResult totalCaptureResult, int i10);
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m3150a(LongSparseArray<List<T>> longSparseArray, long j10, T t10) {
        List<T> arrayList = longSparseArray.get(j10);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            longSparseArray.put(j10, arrayList);
        }
        arrayList.add(t10);
    }

    /* JADX INFO: renamed from: b */
    public void m3151b(TotalCaptureResult totalCaptureResult) {
        m3152c(totalCaptureResult, 0);
    }

    /* JADX INFO: renamed from: c */
    public void m3152c(TotalCaptureResult totalCaptureResult, int i10) {
        synchronized (this.f2925a) {
            try {
                long jM3155f = m3155f(totalCaptureResult);
                if (jM3155f == -1) {
                    return;
                }
                m3150a(this.f2926b, jM3155f, totalCaptureResult);
                this.f2927c.put(totalCaptureResult, Integer.valueOf(i10));
                m3157h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m3153d() {
        synchronized (this.f2925a) {
            try {
                this.f2926b.clear();
                int i10 = 0;
                while (true) {
                    int size = this.f2928d.size();
                    LongSparseArray<List<InterfaceC0682d>> longSparseArray = this.f2928d;
                    if (i10 < size) {
                        Iterator<InterfaceC0682d> it = this.f2928d.get(longSparseArray.keyAt(i10)).iterator();
                        while (it.hasNext()) {
                            it.next().m3164b();
                        }
                        i10++;
                    } else {
                        longSparseArray.clear();
                        this.f2927c.clear();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m3154e() {
        synchronized (this.f2925a) {
            this.f2929e = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final long m3155f(TotalCaptureResult totalCaptureResult) {
        Long l10 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 != null) {
            return l10.longValue();
        }
        return -1L;
    }

    /* JADX INFO: renamed from: g */
    public void m3156g(InterfaceC0682d interfaceC0682d) {
        synchronized (this.f2925a) {
            m3150a(this.f2928d, interfaceC0682d.get().getTimestamp(), interfaceC0682d);
        }
        m3157h();
    }

    /* JADX INFO: renamed from: h */
    public final void m3157h() {
        TotalCaptureResult totalCaptureResult;
        InterfaceC0682d interfaceC0682d;
        synchronized (this.f2925a) {
            try {
                int size = this.f2926b.size() - 1;
                while (true) {
                    if (size < 0) {
                        totalCaptureResult = null;
                        interfaceC0682d = null;
                        break;
                    }
                    List<TotalCaptureResult> listValueAt = this.f2926b.valueAt(size);
                    if (!listValueAt.isEmpty()) {
                        totalCaptureResult = listValueAt.get(0);
                        long jM3155f = m3155f(totalCaptureResult);
                        C18595i.m90009i(jM3155f == this.f2926b.keyAt(size));
                        List<InterfaceC0682d> list = this.f2928d.get(jM3155f);
                        if (list != null && !list.isEmpty()) {
                            interfaceC0682d = list.get(0);
                            m3159j(this.f2928d, jM3155f, interfaceC0682d);
                            listValueAt.remove(totalCaptureResult);
                            if (!listValueAt.isEmpty()) {
                                break;
                            }
                            this.f2926b.removeAt(size);
                            break;
                        }
                    }
                    size--;
                }
                m3160k();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (interfaceC0682d == null || totalCaptureResult == null) {
            return;
        }
        m3158i(interfaceC0682d, totalCaptureResult);
    }

    /* JADX INFO: renamed from: i */
    public final void m3158i(InterfaceC0682d interfaceC0682d, TotalCaptureResult totalCaptureResult) {
        a aVar;
        Integer num;
        synchronized (this.f2925a) {
            try {
                aVar = this.f2929e;
                if (aVar != null) {
                    num = this.f2927c.get(totalCaptureResult);
                } else {
                    interfaceC0682d.m3164b();
                    aVar = null;
                    num = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.mo3162a(interfaceC0682d, totalCaptureResult, num.intValue());
        }
    }

    /* JADX INFO: renamed from: j */
    public final <T> void m3159j(LongSparseArray<List<T>> longSparseArray, long j10, T t10) {
        List<T> list = longSparseArray.get(j10);
        if (list != null) {
            list.remove(t10);
            if (list.isEmpty()) {
                longSparseArray.remove(j10);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3160k() {
        synchronized (this.f2925a) {
            try {
                if (this.f2928d.size() != 0 && this.f2926b.size() != 0) {
                    long jKeyAt = this.f2928d.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f2926b.keyAt(0);
                    C18595i.m90001a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f2928d.size() - 1; size >= 0; size--) {
                            if (this.f2928d.keyAt(size) < jKeyAt2) {
                                Iterator<InterfaceC0682d> it = this.f2928d.valueAt(size).iterator();
                                while (it.hasNext()) {
                                    it.next().m3164b();
                                }
                                this.f2928d.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f2926b.size() - 1; size2 >= 0; size2--) {
                            if (this.f2926b.keyAt(size2) < jKeyAt) {
                                this.f2926b.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m3161l(a aVar) {
        synchronized (this.f2925a) {
            this.f2929e = aVar;
        }
    }
}
