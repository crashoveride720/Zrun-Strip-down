package com.artillery.wechat.model;

import androidx.annotation.Keep;
import com.artillery.wechat.exts.SerializationExtsKt;
import jp.C15114a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16287i;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import np.AbstractC16581b;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16590f0;
import np.C16608s;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class CheckQRResult {
    public static final Companion Companion = new Companion(null);
    private final Integer Code;
    private final AbstractC16597j Data;
    private final String Message;
    private final Boolean Success;

    public /* synthetic */ CheckQRResult(int i10, Integer num, Boolean bool, String str, AbstractC16597j abstractC16597j, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.Code = null;
        } else {
            this.Code = num;
        }
        if ((i10 & 2) == 0) {
            this.Success = null;
        } else {
            this.Success = bool;
        }
        if ((i10 & 4) == 0) {
            this.Message = null;
        } else {
            this.Message = str;
        }
        if ((i10 & 8) == 0) {
            this.Data = null;
        } else {
            this.Data = abstractC16597j;
        }
    }

    public static /* synthetic */ CheckQRResult copy$default(CheckQRResult checkQRResult, Integer num, Boolean bool, String str, AbstractC16597j abstractC16597j, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = checkQRResult.Code;
        }
        if ((i10 & 2) != 0) {
            bool = checkQRResult.Success;
        }
        if ((i10 & 4) != 0) {
            str = checkQRResult.Message;
        }
        if ((i10 & 8) != 0) {
            abstractC16597j = checkQRResult.Data;
        }
        return checkQRResult.copy(num, bool, str, abstractC16597j);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(CheckQRResult checkQRResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || checkQRResult.Code != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, checkQRResult.Code);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || checkQRResult.Success != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16287i.f85485a, checkQRResult.Success);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || checkQRResult.Message != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, checkQRResult.Message);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && checkQRResult.Data == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 3, C16608s.f86354a, checkQRResult.Data);
    }

    public final int codeByBaseResp() {
        Integer ret;
        AbstractC16597j abstractC16597j = this.Data;
        if ((abstractC16597j instanceof AbstractC16596i0) || !(abstractC16597j instanceof C16590f0)) {
            return 0;
        }
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        String string = ((C16590f0) abstractC16597j).toString();
        defaultJson.m83166d();
        CheckQRData checkQRData = (CheckQRData) defaultJson.m83163a(C15114a.m78173t(CheckQRData.Companion.serializer()), string);
        BaseResponse baseResponse = checkQRData != null ? checkQRData.getBaseResponse() : null;
        if (baseResponse == null || (ret = baseResponse.getRet()) == null) {
            return 0;
        }
        return ret.intValue();
    }

    public final Integer component1() {
        return this.Code;
    }

    public final Boolean component2() {
        return this.Success;
    }

    public final String component3() {
        return this.Message;
    }

    public final AbstractC16597j component4() {
        return this.Data;
    }

    public final CheckQRData convertCheckQRDataByDataField() {
        AbstractC16597j abstractC16597j = this.Data;
        if ((abstractC16597j instanceof AbstractC16596i0) || !(abstractC16597j instanceof C16590f0)) {
            return null;
        }
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        String string = ((C16590f0) abstractC16597j).toString();
        defaultJson.m83166d();
        return (CheckQRData) defaultJson.m83163a(C15114a.m78173t(CheckQRData.Companion.serializer()), string);
    }

    public final CheckQRResult copy(Integer num, Boolean bool, String str, AbstractC16597j abstractC16597j) {
        return new CheckQRResult(num, bool, str, abstractC16597j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckQRResult)) {
            return false;
        }
        CheckQRResult checkQRResult = (CheckQRResult) obj;
        return C15526s.m79938b(this.Code, checkQRResult.Code) && C15526s.m79938b(this.Success, checkQRResult.Success) && C15526s.m79938b(this.Message, checkQRResult.Message) && C15526s.m79938b(this.Data, checkQRResult.Data);
    }

    public final Integer getCode() {
        return this.Code;
    }

    public final AbstractC16597j getData() {
        return this.Data;
    }

    public final String getMessage() {
        return this.Message;
    }

    public final Boolean getSuccess() {
        return this.Success;
    }

    public int hashCode() {
        Integer num = this.Code;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.Success;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.Message;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        AbstractC16597j abstractC16597j = this.Data;
        return iHashCode3 + (abstractC16597j != null ? abstractC16597j.hashCode() : 0);
    }

    public final boolean isLoginning() {
        Integer status;
        AbstractC16597j abstractC16597j = this.Data;
        if ((abstractC16597j instanceof AbstractC16596i0) || !(abstractC16597j instanceof C16590f0)) {
            return false;
        }
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        String string = ((C16590f0) abstractC16597j).toString();
        defaultJson.m83166d();
        CheckQRData checkQRData = (CheckQRData) defaultJson.m83163a(C15114a.m78173t(CheckQRData.Companion.serializer()), string);
        return (checkQRData == null || (status = checkQRData.getStatus()) == null || status.intValue() != 1) ? false : true;
    }

    public final boolean isSucceedByAcctSectResp() {
        AbstractC16597j abstractC16597j = this.Data;
        if ((abstractC16597j instanceof AbstractC16596i0) || !(abstractC16597j instanceof C16590f0)) {
            return false;
        }
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        String string = ((C16590f0) abstractC16597j).toString();
        defaultJson.m83166d();
        CheckQRData checkQRData = (CheckQRData) defaultJson.m83163a(C15114a.m78173t(CheckQRData.Companion.serializer()), string);
        return (checkQRData != null ? checkQRData.getAcctSectResp() : null) != null;
    }

    public final boolean isSucceedByCode() {
        Integer num = this.Code;
        return num != null && num.intValue() == 0;
    }

    public final String queryWxID() {
        AcctSectResp acctSectResp;
        AbstractC16597j abstractC16597j = this.Data;
        if ((abstractC16597j instanceof AbstractC16596i0) || !(abstractC16597j instanceof C16590f0)) {
            return "";
        }
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        String string = ((C16590f0) abstractC16597j).toString();
        defaultJson.m83166d();
        CheckQRData checkQRData = (CheckQRData) defaultJson.m83163a(C15114a.m78173t(CheckQRData.Companion.serializer()), string);
        String userName = (checkQRData == null || (acctSectResp = checkQRData.getAcctSectResp()) == null) ? null : acctSectResp.getUserName();
        return userName == null ? "" : userName;
    }

    public String toString() {
        return "CheckQRResult(Code=" + this.Code + ", Success=" + this.Success + ", Message=" + this.Message + ", Data=" + this.Data + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<CheckQRResult> serializer() {
            return CheckQRResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public CheckQRResult() {
        this((Integer) null, (Boolean) null, (String) null, (AbstractC16597j) null, 15, (C15509j) null);
    }

    public CheckQRResult(Integer num, Boolean bool, String str, AbstractC16597j abstractC16597j) {
        this.Code = num;
        this.Success = bool;
        this.Message = str;
        this.Data = abstractC16597j;
    }

    public /* synthetic */ CheckQRResult(Integer num, Boolean bool, String str, AbstractC16597j abstractC16597j, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : abstractC16597j);
    }
}
