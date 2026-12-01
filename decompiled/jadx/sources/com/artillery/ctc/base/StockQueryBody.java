package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class StockQueryBody {
    public final String code;
    public final String name;
    public final int page;
    public final int pageSize;

    public /* synthetic */ StockQueryBody(int i10, int i11, String str, String str2, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 20 : i10, (i12 & 2) != 0 ? 1 : i11, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ StockQueryBody copy$default(StockQueryBody stockQueryBody, int i10, int i11, String str, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = stockQueryBody.pageSize;
        }
        if ((i12 & 2) != 0) {
            i11 = stockQueryBody.page;
        }
        if ((i12 & 4) != 0) {
            str = stockQueryBody.code;
        }
        if ((i12 & 8) != 0) {
            str2 = stockQueryBody.name;
        }
        return stockQueryBody.copy(i10, i11, str, str2);
    }

    public final int component1() {
        return this.pageSize;
    }

    public final int component2() {
        return this.page;
    }

    public final String component3() {
        return this.code;
    }

    public final String component4() {
        return this.name;
    }

    public final StockQueryBody copy(int i10, int i11, String str, String str2) {
        return new StockQueryBody(i10, i11, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StockQueryBody)) {
            return false;
        }
        StockQueryBody stockQueryBody = (StockQueryBody) obj;
        return this.pageSize == stockQueryBody.pageSize && this.page == stockQueryBody.page && C15526s.m79938b(this.code, stockQueryBody.code) && C15526s.m79938b(this.name, stockQueryBody.name);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.pageSize) * 31) + Integer.hashCode(this.page)) * 31;
        String str = this.code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "StockQueryBody(pageSize=" + this.pageSize + ", page=" + this.page + ", code=" + this.code + ", name=" + this.name + ')';
    }

    public StockQueryBody(int i10) {
        this(i10, 0, null, null, 14, null);
    }

    public StockQueryBody(int i10, int i11) {
        this(i10, i11, null, null, 12, null);
    }

    public StockQueryBody(int i10, int i11, String str) {
        this(i10, i11, str, null, 8, null);
    }

    public StockQueryBody(int i10, int i11, String str, String str2) {
        this.pageSize = i10;
        this.page = i11;
        this.code = str;
        this.name = str2;
    }

    public StockQueryBody() {
        this(0, 0, null, null, 15, null);
    }
}
