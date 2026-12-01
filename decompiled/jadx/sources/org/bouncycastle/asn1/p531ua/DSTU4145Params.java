package org.bouncycastle.asn1.p531ua;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class DSTU4145Params extends ASN1Object {
    private static final byte[] DEFAULT_DKE = {CommandCode.COMMAND_TEST_GET_MEMORY, CommandCode.COMMAND_REQ_ALARM_RING, CommandCode.COMMAND_RET_AI_DIAL_VTXT, CommandCode.COMMAND_SEND_STOCK_CONTENT, -15, 60, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_CON_MUSIC, -128, CommandCode.COMMAND_REQ_UPDATE_CON, -106, 123, CommandCode.COMMAND_RET_SLEEP_DATA, BTConstants.NOTIFY_TYPE_OTHER, 94, CommandCode.COMMAND_TEST_GET_FLASH_RECORD3, -10, 88, CommandCode.COMMAND_RET_AI_DIAL_VTXT, -92, CommandCode.COMMAND_REQ_UPDATE, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_RET_BF_DATA, -39, 107, -16, CommandCode.COMMAND_RET_PRESSURE_DATA, -54, 78, BTConstants.NOTIFY_TYPE_XMLY, -8, CommandCode.COMMAND_RET_AI_DIAL_STYLE, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 13, CommandCode.COMMAND_REQ_BADGE_INFO, 21, CommandCode.COMMAND_TEST_SYNCH_GSENSOR_STATE, 58, CommandCode.COMMAND_RET_FIRMWA_DATA, -105, 95, 11, CommandCode.COMMAND_RET_UPDATE, -34, CommandCode.COMMAND_TEST_GSENSOR, 100, CommandCode.COMMAND_RET_BF_DATA, CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, 100, CommandCode.COMMAND_RET_AI_DIAL_INFO, 44, BTConstants.NOTIFY_TYPE_XMLY, -97, -48, 18, 62, 109, CommandCode.COMMAND_TEST_REQUEST, -6, CommandCode.COMMAND_RET_UPDATE_RESULT, 121, 4};
    private byte[] dke;
    private DSTU4145ECBinary ecbinary;
    private ASN1ObjectIdentifier namedCurve;

    public DSTU4145Params(ASN1ObjectIdentifier aSN1ObjectIdentifier, byte[] bArr) {
        this.dke = DEFAULT_DKE;
        this.namedCurve = aSN1ObjectIdentifier;
        this.dke = Arrays.clone(bArr);
    }

    public static byte[] getDefaultDKE() {
        return Arrays.clone(DEFAULT_DKE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r4.length == org.bouncycastle.asn1.p531ua.DSTU4145Params.DEFAULT_DKE.length) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DSTU4145Params getInstance(Object obj) {
        if (obj instanceof DSTU4145Params) {
            return (DSTU4145Params) obj;
        }
        if (obj != null) {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(obj);
            DSTU4145Params dSTU4145Params = aSN1Sequence.getObjectAt(0) instanceof ASN1ObjectIdentifier ? new DSTU4145Params(ASN1ObjectIdentifier.getInstance(aSN1Sequence.getObjectAt(0))) : new DSTU4145Params(DSTU4145ECBinary.getInstance(aSN1Sequence.getObjectAt(0)));
            if (aSN1Sequence.size() == 2) {
                byte[] octets = ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(1)).getOctets();
                dSTU4145Params.dke = octets;
            }
            return dSTU4145Params;
        }
        C16412h0.m82600a("object parse error");
        return null;
    }

    public byte[] getDKE() {
        return Arrays.clone(this.dke);
    }

    public DSTU4145ECBinary getECBinary() {
        return this.ecbinary;
    }

    public ASN1ObjectIdentifier getNamedCurve() {
        return this.namedCurve;
    }

    public boolean isNamedCurve() {
        return this.namedCurve != null;
    }

    @Override // org.bouncycastle.asn1.ASN1Object, org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(2);
        ASN1Encodable aSN1Encodable = this.namedCurve;
        if (aSN1Encodable == null) {
            aSN1Encodable = this.ecbinary;
        }
        aSN1EncodableVector.add(aSN1Encodable);
        if (!Arrays.areEqual(this.dke, DEFAULT_DKE)) {
            aSN1EncodableVector.add(new DEROctetString(this.dke));
        }
        return new DERSequence(aSN1EncodableVector);
    }

    public DSTU4145Params(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        this.dke = DEFAULT_DKE;
        this.namedCurve = aSN1ObjectIdentifier;
    }

    public DSTU4145Params(DSTU4145ECBinary dSTU4145ECBinary) {
        this.dke = DEFAULT_DKE;
        this.ecbinary = dSTU4145ECBinary;
    }
}
