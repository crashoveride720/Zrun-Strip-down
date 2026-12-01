package com.umeng.commonsdk.statistics.proto;

import com.baidu.p055ar.C2923a0;
import com.umeng.analytics.pro.AbstractC11850dg;
import com.umeng.analytics.pro.AbstractC11860dq;
import com.umeng.analytics.pro.AbstractC11861dr;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11815c0;
import com.umeng.analytics.pro.C11820ce;
import com.umeng.analytics.pro.C11829cn;
import com.umeng.analytics.pro.C11835ct;
import com.umeng.analytics.pro.C11836cu;
import com.umeng.analytics.pro.C11840cy;
import com.umeng.analytics.pro.C11843d0;
import com.umeng.analytics.pro.C11844da;
import com.umeng.analytics.pro.C11845db;
import com.umeng.analytics.pro.C11853dj;
import com.umeng.analytics.pro.C11855dl;
import com.umeng.analytics.pro.C11856dm;
import com.umeng.analytics.pro.C11862ds;
import com.umeng.analytics.pro.InterfaceC11823ch;
import com.umeng.analytics.pro.InterfaceC11830co;
import com.umeng.analytics.pro.InterfaceC11858do;
import com.umeng.analytics.pro.InterfaceC11859dp;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class Response implements InterfaceC11823ch<Response, EnumC11987e>, Serializable, Cloneable {
    private static final int __RESP_CODE_ISSET_ID = 0;
    public static final Map<EnumC11987e, C11835ct> metaDataMap;
    private static final Map<Class<? extends InterfaceC11858do>, InterfaceC11859dp> schemes;
    private static final long serialVersionUID = -4549277923241195391L;
    private byte __isset_bitfield;
    public C11991d imprint;
    public String msg;
    private EnumC11987e[] optionals;
    public int resp_code;
    private static final C11855dl STRUCT_DESC = new C11855dl("Response");
    private static final C11845db RESP_CODE_FIELD_DESC = new C11845db("resp_code", (byte) 8, 1);
    private static final C11845db MSG_FIELD_DESC = new C11845db("msg", (byte) 11, 2);
    private static final C11845db IMPRINT_FIELD_DESC = new C11845db(C11807bt.f67013X, (byte) 12, 3);

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.Response$a */
    public static class C11983a extends AbstractC11860dq<Response> {
        private C11983a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, Response response) throws C11829cn {
            abstractC11850dg.mo64969j();
            while (true) {
                C11845db c11845dbMo64971l = abstractC11850dg.mo64971l();
                byte b10 = c11845dbMo64971l.f67320b;
                if (b10 == 0) {
                    break;
                }
                short s10 = c11845dbMo64971l.f67321c;
                if (s10 != 1) {
                    if (s10 != 2) {
                        if (s10 != 3) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else if (b10 == 12) {
                            C11991d c11991d = new C11991d();
                            response.imprint = c11991d;
                            c11991d.read(abstractC11850dg);
                            response.setImprintIsSet(true);
                        } else {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        }
                    } else if (b10 == 11) {
                        response.msg = abstractC11850dg.mo64985z();
                        response.setMsgIsSet(true);
                    } else {
                        C11853dj.m65023a(abstractC11850dg, b10);
                    }
                } else if (b10 == 8) {
                    response.resp_code = abstractC11850dg.mo64982w();
                    response.setResp_codeIsSet(true);
                } else {
                    C11853dj.m65023a(abstractC11850dg, b10);
                }
                abstractC11850dg.mo64972m();
            }
            abstractC11850dg.mo64970k();
            if (response.isSetResp_code()) {
                response.validate();
            } else {
                C11815c0.m64821a("Required field 'resp_code' was not found in serialized data! Struct: ", this);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, Response response) throws C11829cn {
            response.validate();
            abstractC11850dg.mo64953a(Response.STRUCT_DESC);
            abstractC11850dg.mo64948a(Response.RESP_CODE_FIELD_DESC);
            abstractC11850dg.mo64946a(response.resp_code);
            abstractC11850dg.mo64960c();
            if (response.msg != null && response.isSetMsg()) {
                abstractC11850dg.mo64948a(Response.MSG_FIELD_DESC);
                abstractC11850dg.mo64954a(response.msg);
                abstractC11850dg.mo64960c();
            }
            if (response.imprint != null && response.isSetImprint()) {
                abstractC11850dg.mo64948a(Response.IMPRINT_FIELD_DESC);
                response.imprint.write(abstractC11850dg);
                abstractC11850dg.mo64960c();
            }
            abstractC11850dg.mo64962d();
            abstractC11850dg.mo64959b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.Response$b */
    public static class C11984b implements InterfaceC11859dp {
        private C11984b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11859dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C11983a mo64783b() {
            return new C11983a();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.Response$c */
    public static class C11985c extends AbstractC11861dr<Response> {
        private C11985c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, Response response) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            c11856dm.mo64946a(response.resp_code);
            BitSet bitSet = new BitSet();
            if (response.isSetMsg()) {
                bitSet.set(0);
            }
            if (response.isSetImprint()) {
                bitSet.set(1);
            }
            c11856dm.m65027a(bitSet, 2);
            if (response.isSetMsg()) {
                c11856dm.mo64954a(response.msg);
            }
            if (response.isSetImprint()) {
                response.imprint.write(c11856dm);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, Response response) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            response.resp_code = c11856dm.mo64982w();
            response.setResp_codeIsSet(true);
            BitSet bitSetM65028b = c11856dm.m65028b(2);
            if (bitSetM65028b.get(0)) {
                response.msg = c11856dm.mo64985z();
                response.setMsgIsSet(true);
            }
            if (bitSetM65028b.get(1)) {
                C11991d c11991d = new C11991d();
                response.imprint = c11991d;
                c11991d.read(c11856dm);
                response.setImprintIsSet(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.Response$d */
    public static class C11986d implements InterfaceC11859dp {
        private C11986d() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11859dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C11985c mo64783b() {
            return new C11985c();
        }
    }

    static {
        HashMap map = new HashMap();
        schemes = map;
        map.put(AbstractC11860dq.class, new C11984b());
        map.put(AbstractC11861dr.class, new C11986d());
        EnumMap enumMap = new EnumMap(EnumC11987e.class);
        enumMap.put(EnumC11987e.RESP_CODE, new C11835ct("resp_code", (byte) 1, new C11836cu((byte) 8)));
        enumMap.put(EnumC11987e.MSG, new C11835ct("msg", (byte) 2, new C11836cu((byte) 11)));
        enumMap.put(EnumC11987e.IMPRINT, new C11835ct(C11807bt.f67013X, (byte) 2, new C11840cy((byte) 12, C11991d.class)));
        Map<EnumC11987e, C11835ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        metaDataMap = mapUnmodifiableMap;
        C11835ct.m64935a(Response.class, mapUnmodifiableMap);
    }

    public Response(Response response) {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC11987e[]{EnumC11987e.MSG, EnumC11987e.IMPRINT};
        this.__isset_bitfield = response.__isset_bitfield;
        this.resp_code = response.resp_code;
        if (response.isSetMsg()) {
            this.msg = response.msg;
        }
        if (response.isSetImprint()) {
            this.imprint = new C11991d(response.imprint);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.__isset_bitfield = (byte) 0;
            read(new C11844da(new C11862ds(objectInputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C11844da(new C11862ds(objectOutputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void clear() {
        setResp_codeIsSet(false);
        this.resp_code = 0;
        this.msg = null;
        this.imprint = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public Response deepCopy() {
        return new Response(this);
    }

    public C11991d getImprint() {
        return this.imprint;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResp_code() {
        return this.resp_code;
    }

    public boolean isSetImprint() {
        return this.imprint != null;
    }

    public boolean isSetMsg() {
        return this.msg != null;
    }

    public boolean isSetResp_code() {
        return C11820ce.m64849a(this.__isset_bitfield, 0);
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void read(AbstractC11850dg abstractC11850dg) throws C11829cn {
        schemes.get(abstractC11850dg.mo65019D()).mo64783b().mo64781b(abstractC11850dg, this);
    }

    public Response setImprint(C11991d c11991d) {
        this.imprint = c11991d;
        return this;
    }

    public void setImprintIsSet(boolean z10) {
        if (z10) {
            return;
        }
        this.imprint = null;
    }

    public Response setMsg(String str) {
        this.msg = str;
        return this;
    }

    public void setMsgIsSet(boolean z10) {
        if (z10) {
            return;
        }
        this.msg = null;
    }

    public Response setResp_code(int i10) {
        this.resp_code = i10;
        setResp_codeIsSet(true);
        return this;
    }

    public void setResp_codeIsSet(boolean z10) {
        this.__isset_bitfield = C11820ce.m64841a(this.__isset_bitfield, 0, z10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Response(resp_code:");
        sb2.append(this.resp_code);
        if (isSetMsg()) {
            sb2.append(", ");
            sb2.append("msg:");
            String str = this.msg;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
        }
        if (isSetImprint()) {
            sb2.append(", ");
            sb2.append("imprint:");
            C11991d c11991d = this.imprint;
            if (c11991d == null) {
                sb2.append("null");
            } else {
                sb2.append(c11991d);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void unsetImprint() {
        this.imprint = null;
    }

    public void unsetMsg() {
        this.msg = null;
    }

    public void unsetResp_code() {
        this.__isset_bitfield = C11820ce.m64853b(this.__isset_bitfield, 0);
    }

    public void validate() throws C11829cn {
        C11991d c11991d = this.imprint;
        if (c11991d != null) {
            c11991d.m65865l();
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void write(AbstractC11850dg abstractC11850dg) throws C11829cn {
        schemes.get(abstractC11850dg.mo65019D()).mo64783b().mo64779a(abstractC11850dg, this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public EnumC11987e fieldForId(int i10) {
        return EnumC11987e.m65727a(i10);
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.Response$e */
    public enum EnumC11987e implements InterfaceC11830co {
        RESP_CODE(1, "resp_code"),
        MSG(2, "msg"),
        IMPRINT(3, C11807bt.f67013X);


        /* JADX INFO: renamed from: d */
        private static final Map<String, EnumC11987e> f68341d = new HashMap();

        /* JADX INFO: renamed from: e */
        private final short f68343e;

        /* JADX INFO: renamed from: f */
        private final String f68344f;

        static {
            for (EnumC11987e enumC11987e : EnumSet.allOf(EnumC11987e.class)) {
                f68341d.put(enumC11987e.mo64791b(), enumC11987e);
            }
        }

        EnumC11987e(short s10, String str) {
            this.f68343e = s10;
            this.f68344f = str;
        }

        /* JADX INFO: renamed from: a */
        public static EnumC11987e m65727a(int i10) {
            if (i10 == 1) {
                return RESP_CODE;
            }
            if (i10 == 2) {
                return MSG;
            }
            if (i10 != 3) {
                return null;
            }
            return IMPRINT;
        }

        /* JADX INFO: renamed from: b */
        public static EnumC11987e m65729b(int i10) {
            EnumC11987e enumC11987eM65727a = m65727a(i10);
            if (enumC11987eM65727a != null) {
                return enumC11987eM65727a;
            }
            C11843d0.m64994a("Field ", i10, " doesn't exist!");
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: b */
        public String mo64791b() {
            return this.f68344f;
        }

        /* JADX INFO: renamed from: a */
        public static EnumC11987e m65728a(String str) {
            return f68341d.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: a */
        public short mo64790a() {
            return this.f68343e;
        }
    }

    public Response(int i10) {
        this();
        this.resp_code = i10;
        setResp_codeIsSet(true);
    }

    public Response() {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC11987e[]{EnumC11987e.MSG, EnumC11987e.IMPRINT};
    }
}
