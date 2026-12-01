package com.artillery.ctc.base;

import androidx.annotation.Keep;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Text {

    /* JADX INFO: renamed from: bg */
    private final int f12185bg;
    private final boolean deleted;

    /* JADX INFO: renamed from: ed */
    private final int f12186ed;

    /* JADX INFO: renamed from: ls */
    private final boolean f12187ls;
    private final String pgs;

    /* JADX INFO: renamed from: rg */
    private final List<Integer> f12188rg;

    /* JADX INFO: renamed from: sn */
    private final Integer f12189sn;
    private final String text;
    private final JsonObject vad;

    public /* synthetic */ Text(Integer num, int i10, int i11, String str, String str2, List list, boolean z10, boolean z11, JsonObject jsonObject, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 0 : num, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? null : str, (i12 & 16) != 0 ? null : str2, (i12 & 32) != 0 ? C20803r.m97725l() : list, (i12 & 64) != 0 ? false : z10, (i12 & 128) != 0 ? false : z11, (i12 & 256) != 0 ? null : jsonObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Text copy$default(Text text, Integer num, int i10, int i11, String str, String str2, List list, boolean z10, boolean z11, JsonObject jsonObject, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            num = text.f12189sn;
        }
        if ((i12 & 2) != 0) {
            i10 = text.f12185bg;
        }
        if ((i12 & 4) != 0) {
            i11 = text.f12186ed;
        }
        if ((i12 & 8) != 0) {
            str = text.text;
        }
        if ((i12 & 16) != 0) {
            str2 = text.pgs;
        }
        if ((i12 & 32) != 0) {
            list = text.f12188rg;
        }
        if ((i12 & 64) != 0) {
            z10 = text.deleted;
        }
        if ((i12 & 128) != 0) {
            z11 = text.f12187ls;
        }
        if ((i12 & 256) != 0) {
            jsonObject = text.vad;
        }
        boolean z12 = z11;
        JsonObject jsonObject2 = jsonObject;
        List list2 = list;
        boolean z13 = z10;
        String str3 = str2;
        int i13 = i11;
        return text.copy(num, i10, i13, str, str3, list2, z13, z12, jsonObject2);
    }

    public final Integer component1() {
        return this.f12189sn;
    }

    public final int component2() {
        return this.f12185bg;
    }

    public final int component3() {
        return this.f12186ed;
    }

    public final String component4() {
        return this.text;
    }

    public final String component5() {
        return this.pgs;
    }

    public final List<Integer> component6() {
        return this.f12188rg;
    }

    public final boolean component7() {
        return this.deleted;
    }

    public final boolean component8() {
        return this.f12187ls;
    }

    public final JsonObject component9() {
        return this.vad;
    }

    public final Text copy(Integer num, int i10, int i11, String str, String str2, List<Integer> list, boolean z10, boolean z11, JsonObject jsonObject) {
        return new Text(num, i10, i11, str, str2, list, z10, z11, jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Text)) {
            return false;
        }
        Text text = (Text) obj;
        return C15526s.m79938b(this.f12189sn, text.f12189sn) && this.f12185bg == text.f12185bg && this.f12186ed == text.f12186ed && C15526s.m79938b(this.text, text.text) && C15526s.m79938b(this.pgs, text.pgs) && C15526s.m79938b(this.f12188rg, text.f12188rg) && this.deleted == text.deleted && this.f12187ls == text.f12187ls && C15526s.m79938b(this.vad, text.vad);
    }

    public final int getBg() {
        return this.f12185bg;
    }

    public final boolean getDeleted() {
        return this.deleted;
    }

    public final int getEd() {
        return this.f12186ed;
    }

    public final boolean getLs() {
        return this.f12187ls;
    }

    public final String getPgs() {
        return this.pgs;
    }

    public final List<Integer> getRg() {
        return this.f12188rg;
    }

    public final Integer getSn() {
        return this.f12189sn;
    }

    public final String getText() {
        return this.text;
    }

    public final JsonObject getVad() {
        return this.vad;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        Integer num = this.f12189sn;
        int iHashCode = (((((num == null ? 0 : num.hashCode()) * 31) + Integer.hashCode(this.f12185bg)) * 31) + Integer.hashCode(this.f12186ed)) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pgs;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Integer> list = this.f12188rg;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        boolean z10 = this.deleted;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = (iHashCode4 + r10) * 31;
        boolean z11 = this.f12187ls;
        int i11 = (i10 + (z11 ? 1 : z11)) * 31;
        JsonObject jsonObject = this.vad;
        return i11 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        return "Text(sn=" + this.f12189sn + ", bg=" + this.f12185bg + ", ed=" + this.f12186ed + ", text=" + this.text + ", pgs=" + this.pgs + ", rg=" + this.f12188rg + ", deleted=" + this.deleted + ", ls=" + this.f12187ls + ", vad=" + this.vad + ')';
    }

    public Text(Integer num, int i10, int i11, String str, String str2, List<Integer> list, boolean z10, boolean z11, JsonObject jsonObject) {
        this.f12189sn = num;
        this.f12185bg = i10;
        this.f12186ed = i11;
        this.text = str;
        this.pgs = str2;
        this.f12188rg = list;
        this.deleted = z10;
        this.f12187ls = z11;
        this.vad = jsonObject;
    }

    public Text() {
        this(null, 0, 0, null, null, null, false, false, null, 511, null);
    }
}
