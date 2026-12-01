package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class SearchDevStatusResponse extends SearchDevResponse {

    /* JADX INFO: renamed from: op */
    private int f65116op;
    private int player;
    private int timeout;
    private int way;

    public SearchDevStatusResponse(byte[] bArr) {
        super((bArr == null || bArr.length == 0) ? -1 : CHexConver.byteToInt(bArr[0]));
        if (bArr == null) {
            return;
        }
        setRawData(bArr);
        if (bArr.length > 1) {
            this.f65116op = CHexConver.byteToInt(bArr[1]);
        }
        if (bArr.length > 3) {
            this.timeout = CHexConver.bytesToInt(bArr[2], bArr[3]);
        }
        if (bArr.length > 4) {
            this.way = CHexConver.byteToInt(bArr[4]);
        }
        if (bArr.length > 5) {
            this.player = CHexConver.byteToInt(bArr[5]);
        }
    }

    public int getOp() {
        return this.f65116op;
    }

    public int getPlayer() {
        return this.player;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public int getWay() {
        return this.way;
    }

    public SearchDevStatusResponse setOp(int i10) {
        this.f65116op = i10;
        return this;
    }

    public SearchDevStatusResponse setPlayer(int i10) {
        this.player = i10;
        return this;
    }

    public SearchDevStatusResponse setTimeout(int i10) {
        this.timeout = i10;
        return this;
    }

    public SearchDevStatusResponse setWay(int i10) {
        this.way = i10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.response.SearchDevResponse, com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "SearchDevStatusResponse{type=" + getResult() + ", op=" + this.f65116op + ", timeout=" + this.timeout + ", way=" + this.way + ", player=" + this.player + "} ";
    }

    public SearchDevStatusResponse(int i10) {
        super(i10);
    }
}
