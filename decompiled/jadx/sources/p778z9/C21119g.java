package p778z9;

import androidx.recyclerview.widget.C1163h;
import java.util.List;

/* JADX INFO: renamed from: z9.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C21119g extends C1163h.b {

    /* JADX INFO: renamed from: c */
    public final List<Object> f102625c;

    /* JADX INFO: renamed from: d */
    public final List<Object> f102626d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21114b f102627e;

    public C21119g(List<? extends Object> list, List<? extends Object> list2, InterfaceC21114b interfaceC21114b) {
        interfaceC21114b.getClass();
        this.f102625c = list;
        this.f102626d = list2;
        this.f102627e = interfaceC21114b;
    }

    @Override // androidx.recyclerview.widget.C1163h.b
    public boolean areContentsTheSame(int i10, int i11) {
        List<Object> list = this.f102626d;
        if (list != null && this.f102625c != null) {
            Object obj = list.get(i10);
            Object obj2 = this.f102625c.get(i11);
            if (obj != null && obj2 != null) {
                return this.f102627e.mo1331c(obj, obj2);
            }
            if (obj == null && obj2 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.C1163h.b
    public boolean areItemsTheSame(int i10, int i11) {
        List<Object> list = this.f102626d;
        if (list != null && this.f102625c != null) {
            Object obj = list.get(i10);
            Object obj2 = this.f102625c.get(i11);
            if (obj != null && obj2 != null) {
                return this.f102627e.mo1330b(obj, obj2);
            }
            if (obj == null && obj2 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.C1163h.b
    public Object getChangePayload(int i10, int i11) {
        List<Object> list = this.f102626d;
        if (list != null && this.f102625c != null) {
            Object obj = list.get(i10);
            Object obj2 = this.f102625c.get(i11);
            if (obj != null && obj2 != null) {
                return this.f102627e.mo1329a(obj, obj2);
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.C1163h.b
    public int getNewListSize() {
        List<Object> list = this.f102625c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.C1163h.b
    public int getOldListSize() {
        List<Object> list = this.f102626d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
