package com.artillery.ctc.base;

import androidx.annotation.Keep;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20771a0;
import p765yn.C20804s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class IflytekResult {

    /* JADX INFO: renamed from: bg */
    private final int f12169bg;

    /* JADX INFO: renamed from: ed */
    private final int f12170ed;

    /* JADX INFO: renamed from: ls */
    private final boolean f12171ls;
    private final String pgs;

    /* JADX INFO: renamed from: rg */
    private final List<Integer> f12172rg;

    /* JADX INFO: renamed from: sn */
    private final Integer f12173sn;
    private final JsonObject vad;

    /* JADX INFO: renamed from: ws */
    private final List<C2701Ws> f12174ws;

    public /* synthetic */ IflytekResult(int i10, int i11, String str, List list, Integer num, List list2, boolean z10, JsonObject jsonObject, int i12, C15509j c15509j) {
        this(i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : list, (i12 & 16) != 0 ? 0 : num, list2, (i12 & 64) != 0 ? false : z10, (i12 & 128) != 0 ? null : jsonObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IflytekResult copy$default(IflytekResult iflytekResult, int i10, int i11, String str, List list, Integer num, List list2, boolean z10, JsonObject jsonObject, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = iflytekResult.f12169bg;
        }
        if ((i12 & 2) != 0) {
            i11 = iflytekResult.f12170ed;
        }
        if ((i12 & 4) != 0) {
            str = iflytekResult.pgs;
        }
        if ((i12 & 8) != 0) {
            list = iflytekResult.f12172rg;
        }
        if ((i12 & 16) != 0) {
            num = iflytekResult.f12173sn;
        }
        if ((i12 & 32) != 0) {
            list2 = iflytekResult.f12174ws;
        }
        if ((i12 & 64) != 0) {
            z10 = iflytekResult.f12171ls;
        }
        if ((i12 & 128) != 0) {
            jsonObject = iflytekResult.vad;
        }
        boolean z11 = z10;
        JsonObject jsonObject2 = jsonObject;
        Integer num2 = num;
        List list3 = list2;
        return iflytekResult.copy(i10, i11, str, list, num2, list3, z11, jsonObject2);
    }

    public final int component1() {
        return this.f12169bg;
    }

    public final int component2() {
        return this.f12170ed;
    }

    public final String component3() {
        return this.pgs;
    }

    public final List<Integer> component4() {
        return this.f12172rg;
    }

    public final Integer component5() {
        return this.f12173sn;
    }

    public final List<C2701Ws> component6() {
        return this.f12174ws;
    }

    public final boolean component7() {
        return this.f12171ls;
    }

    public final JsonObject component8() {
        return this.vad;
    }

    public final IflytekResult copy(int i10, int i11, String str, List<Integer> list, Integer num, List<C2701Ws> list2, boolean z10, JsonObject jsonObject) {
        list2.getClass();
        return new IflytekResult(i10, i11, str, list, num, list2, z10, jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IflytekResult)) {
            return false;
        }
        IflytekResult iflytekResult = (IflytekResult) obj;
        return this.f12169bg == iflytekResult.f12169bg && this.f12170ed == iflytekResult.f12170ed && C15526s.m79938b(this.pgs, iflytekResult.pgs) && C15526s.m79938b(this.f12172rg, iflytekResult.f12172rg) && C15526s.m79938b(this.f12173sn, iflytekResult.f12173sn) && C15526s.m79938b(this.f12174ws, iflytekResult.f12174ws) && this.f12171ls == iflytekResult.f12171ls && C15526s.m79938b(this.vad, iflytekResult.vad);
    }

    public final int getBg() {
        return this.f12169bg;
    }

    public final int getEd() {
        return this.f12170ed;
    }

    public final boolean getLs() {
        return this.f12171ls;
    }

    public final String getPgs() {
        return this.pgs;
    }

    public final List<Integer> getRg() {
        return this.f12172rg;
    }

    public final Integer getSn() {
        return this.f12173sn;
    }

    public final Text getText() {
        Integer num = this.f12173sn;
        List<C2701Ws> list = this.f12174ws;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2701Ws) it.next()).getCw().get(0).getW());
        }
        String strM97542h0 = C20771a0.m97542h0(arrayList, "", null, null, 0, null, null, 62, null);
        List<Integer> list2 = this.f12172rg;
        return new Text(num, this.f12169bg, this.f12170ed, strM97542h0, this.pgs, list2, false, this.f12171ls, this.vad, 64, null);
    }

    public final JsonObject getVad() {
        return this.vad;
    }

    public final List<C2701Ws> getWs() {
        return this.f12174ws;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v20 */
    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f12169bg) * 31) + Integer.hashCode(this.f12170ed)) * 31;
        String str = this.pgs;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<Integer> list = this.f12172rg;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.f12173sn;
        int iHashCode4 = (((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + this.f12174ws.hashCode()) * 31;
        boolean z10 = this.f12171ls;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = (iHashCode4 + r10) * 31;
        JsonObject jsonObject = this.vad;
        return i10 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        return "IflytekResult(bg=" + this.f12169bg + ", ed=" + this.f12170ed + ", pgs=" + this.pgs + ", rg=" + this.f12172rg + ", sn=" + this.f12173sn + ", ws=" + this.f12174ws + ", ls=" + this.f12171ls + ", vad=" + this.vad + ')';
    }

    public IflytekResult(int i10, int i11, String str, List<Integer> list, Integer num, List<C2701Ws> list2, boolean z10, JsonObject jsonObject) {
        list2.getClass();
        this.f12169bg = i10;
        this.f12170ed = i11;
        this.pgs = str;
        this.f12172rg = list;
        this.f12173sn = num;
        this.f12174ws = list2;
        this.f12171ls = z10;
        this.vad = jsonObject;
    }
}
