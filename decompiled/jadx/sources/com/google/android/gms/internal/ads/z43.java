package com.google.android.gms.internal.ads;

import ae.AbstractC0203w;
import ae.C0202v;
import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.gms.ads.internal.client.zzt;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class z43 {

    /* JADX INFO: renamed from: A */
    public final zzceo f60703A;

    /* JADX INFO: renamed from: A0 */
    public final List f60704A0;

    /* JADX INFO: renamed from: B */
    public final String f60705B;

    /* JADX INFO: renamed from: B0 */
    public final boolean f60706B0;

    /* JADX INFO: renamed from: C */
    public final JSONObject f60707C;

    /* JADX INFO: renamed from: C0 */
    public final List f60708C0;

    /* JADX INFO: renamed from: D */
    public final JSONObject f60709D;

    /* JADX INFO: renamed from: D0 */
    public final boolean f60710D0;

    /* JADX INFO: renamed from: E */
    public final String f60711E;

    /* JADX INFO: renamed from: E0 */
    public final int f60712E0;

    /* JADX INFO: renamed from: F */
    public final String f60713F;

    /* JADX INFO: renamed from: F0 */
    public final String f60714F0;

    /* JADX INFO: renamed from: G */
    public final String f60715G;

    /* JADX INFO: renamed from: G0 */
    public final String f60716G0;

    /* JADX INFO: renamed from: H */
    public final String f60717H;

    /* JADX INFO: renamed from: H0 */
    public final Bundle f60718H0;

    /* JADX INFO: renamed from: I */
    public final String f60719I;

    /* JADX INFO: renamed from: I0 */
    public final boolean f60720I0;

    /* JADX INFO: renamed from: J */
    public final boolean f60721J;

    /* JADX INFO: renamed from: J0 */
    public final String f60722J0;

    /* JADX INFO: renamed from: K */
    public final boolean f60723K;

    /* JADX INFO: renamed from: K0 */
    public final JSONArray f60724K0;

    /* JADX INFO: renamed from: L */
    public final boolean f60725L;

    /* JADX INFO: renamed from: L0 */
    public final int f60726L0;

    /* JADX INFO: renamed from: M */
    public final boolean f60727M;

    /* JADX INFO: renamed from: N */
    public final boolean f60728N;

    /* JADX INFO: renamed from: O */
    public final boolean f60729O;

    /* JADX INFO: renamed from: P */
    public final boolean f60730P;

    /* JADX INFO: renamed from: Q */
    public final int f60731Q;

    /* JADX INFO: renamed from: R */
    public final int f60732R;

    /* JADX INFO: renamed from: S */
    public final boolean f60733S;

    /* JADX INFO: renamed from: T */
    public final boolean f60734T;

    /* JADX INFO: renamed from: U */
    public final String f60735U;

    /* JADX INFO: renamed from: V */
    public final w53 f60736V;

    /* JADX INFO: renamed from: W */
    public final boolean f60737W;

    /* JADX INFO: renamed from: X */
    public final boolean f60738X;

    /* JADX INFO: renamed from: Y */
    public final int f60739Y;

    /* JADX INFO: renamed from: Z */
    public final String f60740Z;

    /* JADX INFO: renamed from: a */
    public final List f60741a;

    /* JADX INFO: renamed from: a0 */
    public final int f60742a0;

    /* JADX INFO: renamed from: b */
    public final int f60743b;

    /* JADX INFO: renamed from: b0 */
    public final String f60744b0;

    /* JADX INFO: renamed from: c */
    public final List f60745c;

    /* JADX INFO: renamed from: c0 */
    public final boolean f60746c0;

    /* JADX INFO: renamed from: d */
    public final List f60747d;

    /* JADX INFO: renamed from: d0 */
    public final jk0 f60748d0;

    /* JADX INFO: renamed from: e */
    public final int f60749e;

    /* JADX INFO: renamed from: e0 */
    public final zzt f60750e0;

    /* JADX INFO: renamed from: f */
    public final List f60751f;

    /* JADX INFO: renamed from: f0 */
    public final String f60752f0;

    /* JADX INFO: renamed from: g */
    public final List f60753g;

    /* JADX INFO: renamed from: g0 */
    public final boolean f60754g0;

    /* JADX INFO: renamed from: h */
    public final List f60755h;

    /* JADX INFO: renamed from: h0 */
    public final JSONObject f60756h0;

    /* JADX INFO: renamed from: i */
    public final List f60757i;

    /* JADX INFO: renamed from: i0 */
    public final boolean f60758i0;

    /* JADX INFO: renamed from: j */
    public final String f60759j;

    /* JADX INFO: renamed from: j0 */
    public final JSONObject f60760j0;

    /* JADX INFO: renamed from: k */
    public final String f60761k;

    /* JADX INFO: renamed from: k0 */
    public final boolean f60762k0;

    /* JADX INFO: renamed from: l */
    public final zzcdf f60763l;

    /* JADX INFO: renamed from: l0 */
    public final String f60764l0;

    /* JADX INFO: renamed from: m */
    public final List f60765m;

    /* JADX INFO: renamed from: m0 */
    public final boolean f60766m0;

    /* JADX INFO: renamed from: n */
    public final List f60767n;

    /* JADX INFO: renamed from: n0 */
    public final String f60768n0;

    /* JADX INFO: renamed from: o */
    public final List f60769o;

    /* JADX INFO: renamed from: o0 */
    public final String f60770o0;

    /* JADX INFO: renamed from: p */
    public final List f60771p;

    /* JADX INFO: renamed from: p0 */
    public final String f60772p0;

    /* JADX INFO: renamed from: q */
    public final int f60773q;

    /* JADX INFO: renamed from: q0 */
    public final boolean f60774q0;

    /* JADX INFO: renamed from: r */
    public final List f60775r;

    /* JADX INFO: renamed from: r0 */
    public final boolean f60776r0;

    /* JADX INFO: renamed from: s */
    public final e53 f60777s;

    /* JADX INFO: renamed from: s0 */
    public final int f60778s0;

    /* JADX INFO: renamed from: t */
    public final List f60779t;

    /* JADX INFO: renamed from: t0 */
    public final String f60780t0;

    /* JADX INFO: renamed from: u */
    public final List f60781u;

    /* JADX INFO: renamed from: u0 */
    public final List f60782u0;

    /* JADX INFO: renamed from: v */
    public final JSONObject f60783v;

    /* JADX INFO: renamed from: v0 */
    public final boolean f60784v0;

    /* JADX INFO: renamed from: w */
    public final String f60785w;

    /* JADX INFO: renamed from: w0 */
    public final Map f60786w0;

    /* JADX INFO: renamed from: x */
    public final String f60787x;

    /* JADX INFO: renamed from: x0 */
    public final C0202v f60788x0;

    /* JADX INFO: renamed from: y */
    public final String f60789y;

    /* JADX INFO: renamed from: y0 */
    public final AbstractC0203w f60790y0;

    /* JADX INFO: renamed from: z */
    public final String f60791z;

    /* JADX INFO: renamed from: z0 */
    public final double f60792z0;

    /* JADX WARN: Code duplicated, block: B:321:0x099c A[PHI: r93 r95
      0x099c: PHI (r93v97 java.util.List) = 
      (r93v4 java.util.List)
      (r93v5 java.util.List)
      (r93v6 java.util.List)
      (r93v7 java.util.List)
      (r93v8 java.util.List)
      (r93v9 java.util.List)
      (r93v10 java.util.List)
      (r93v11 java.util.List)
      (r93v12 java.util.List)
      (r93v13 java.util.List)
      (r93v14 java.util.List)
      (r93v15 java.util.List)
      (r93v16 java.util.List)
      (r93v17 java.util.List)
      (r93v18 java.util.List)
      (r93v19 java.util.List)
      (r93v20 java.util.List)
      (r93v21 java.util.List)
      (r93v22 java.util.List)
      (r93v23 java.util.List)
      (r93v24 java.util.List)
      (r93v25 java.util.List)
      (r93v26 java.util.List)
      (r93v27 java.util.List)
      (r93v28 java.util.List)
      (r93v29 java.util.List)
      (r93v30 java.util.List)
      (r93v31 java.util.List)
      (r93v32 java.util.List)
      (r93v33 java.util.List)
      (r93v34 java.util.List)
      (r93v35 java.util.List)
      (r93v36 java.util.List)
      (r93v37 java.util.List)
      (r93v38 java.util.List)
      (r93v39 java.util.List)
      (r93v40 java.util.List)
      (r93v41 java.util.List)
      (r93v42 java.util.List)
      (r93v43 java.util.List)
      (r93v44 java.util.List)
      (r93v45 java.util.List)
      (r93v46 java.util.List)
      (r93v47 java.util.List)
      (r93v48 java.util.List)
      (r93v49 java.util.List)
      (r93v50 java.util.List)
      (r93v51 java.util.List)
      (r93v52 java.util.List)
      (r93v53 java.util.List)
      (r93v54 java.util.List)
      (r93v55 java.util.List)
      (r93v56 java.util.List)
      (r93v57 java.util.List)
      (r93v58 java.util.List)
      (r93v59 java.util.List)
      (r93v60 java.util.List)
      (r93v61 java.util.List)
      (r93v62 java.util.List)
      (r93v63 java.util.List)
      (r93v64 java.util.List)
      (r93v65 java.util.List)
      (r93v66 java.util.List)
      (r93v67 java.util.List)
      (r93v68 java.util.List)
      (r93v69 java.util.List)
      (r93v70 java.util.List)
      (r93v71 java.util.List)
      (r93v72 java.util.List)
      (r93v73 java.util.List)
      (r93v74 java.util.List)
      (r93v75 java.util.List)
      (r93v76 java.util.List)
      (r93v77 java.util.List)
      (r93v78 java.util.List)
      (r93v79 java.util.List)
      (r93v80 java.util.List)
      (r93v81 java.util.List)
      (r93v82 java.util.List)
      (r93v83 java.util.List)
      (r93v84 java.util.List)
      (r93v85 java.util.List)
      (r93v86 java.util.List)
      (r93v87 java.util.List)
      (r93v88 java.util.List)
      (r93v89 java.util.List)
      (r93v90 java.util.List)
      (r93v91 java.util.List)
      (r93v92 java.util.List)
      (r93v93 java.util.List)
      (r93v94 java.util.List)
      (r93v95 java.util.List)
      (r93v98 java.util.List)
     binds: [B:319:0x0994, B:316:0x097e, B:313:0x0968, B:307:0x093b, B:304:0x0927, B:301:0x0911, B:298:0x08fb, B:292:0x08ce, B:289:0x08b4, B:286:0x08a0, B:283:0x088c, B:277:0x0865, B:274:0x084f, B:271:0x0835, B:268:0x0821, B:259:0x07e4, B:256:0x07ce, B:253:0x07b4, B:250:0x079e, B:247:0x0788, B:244:0x0772, B:241:0x075c, B:238:0x0746, B:235:0x0730, B:232:0x071a, B:229:0x0704, B:226:0x06ea, B:223:0x06d4, B:220:0x06bf, B:217:0x06a6, B:214:0x0690, B:211:0x067c, B:208:0x0668, B:205:0x0654, B:202:0x063c, B:199:0x0628, B:196:0x0614, B:193:0x0600, B:187:0x05d7, B:184:0x05c1, B:181:0x05a7, B:178:0x0593, B:175:0x057d, B:172:0x0567, B:169:0x0551, B:166:0x053b, B:163:0x0528, B:160:0x0512, B:157:0x04fe, B:154:0x04e8, B:151:0x04d2, B:148:0x04bc, B:146:0x04ac, B:141:0x048b, B:138:0x0475, B:135:0x0461, B:132:0x044b, B:129:0x0437, B:126:0x0423, B:123:0x040d, B:120:0x03f7, B:117:0x03e1, B:114:0x03cb, B:111:0x03b7, B:102:0x0383, B:99:0x036d, B:96:0x0354, B:90:0x032b, B:87:0x0317, B:84:0x02fe, B:81:0x02ea, B:78:0x02d7, B:75:0x02c1, B:69:0x029a, B:66:0x0284, B:63:0x026e, B:60:0x025a, B:54:0x0231, B:51:0x021b, B:48:0x0207, B:45:0x01f3, B:42:0x01df, B:39:0x01cb, B:36:0x01b5, B:33:0x01a2, B:30:0x018d, B:27:0x0178, B:24:0x0165, B:21:0x0150, B:18:0x013b, B:13:0x0122, B:11:0x0110, B:328:0x099c] A[DONT_GENERATE, DONT_INLINE]
      0x099c: PHI (r95v95 java.util.List) = 
      (r95v1 java.util.List)
      (r95v2 java.util.List)
      (r95v3 java.util.List)
      (r95v4 java.util.List)
      (r95v5 java.util.List)
      (r95v6 java.util.List)
      (r95v7 java.util.List)
      (r95v8 java.util.List)
      (r95v9 java.util.List)
      (r95v10 java.util.List)
      (r95v11 java.util.List)
      (r95v12 java.util.List)
      (r95v13 java.util.List)
      (r95v14 java.util.List)
      (r95v15 java.util.List)
      (r95v16 java.util.List)
      (r95v17 java.util.List)
      (r95v18 java.util.List)
      (r95v19 java.util.List)
      (r95v20 java.util.List)
      (r95v21 java.util.List)
      (r95v22 java.util.List)
      (r95v23 java.util.List)
      (r95v24 java.util.List)
      (r95v25 java.util.List)
      (r95v26 java.util.List)
      (r95v27 java.util.List)
      (r95v28 java.util.List)
      (r95v29 java.util.List)
      (r95v30 java.util.List)
      (r95v31 java.util.List)
      (r95v32 java.util.List)
      (r95v33 java.util.List)
      (r95v34 java.util.List)
      (r95v35 java.util.List)
      (r95v36 java.util.List)
      (r95v37 java.util.List)
      (r95v38 java.util.List)
      (r95v39 java.util.List)
      (r95v40 java.util.List)
      (r95v41 java.util.List)
      (r95v42 java.util.List)
      (r95v43 java.util.List)
      (r95v44 java.util.List)
      (r95v45 java.util.List)
      (r95v46 java.util.List)
      (r95v47 java.util.List)
      (r95v48 java.util.List)
      (r95v49 java.util.List)
      (r95v50 java.util.List)
      (r95v51 java.util.List)
      (r95v52 java.util.List)
      (r95v53 java.util.List)
      (r95v54 java.util.List)
      (r95v55 java.util.List)
      (r95v56 java.util.List)
      (r95v57 java.util.List)
      (r95v58 java.util.List)
      (r95v59 java.util.List)
      (r95v60 java.util.List)
      (r95v61 java.util.List)
      (r95v62 java.util.List)
      (r95v63 java.util.List)
      (r95v64 java.util.List)
      (r95v65 java.util.List)
      (r95v66 java.util.List)
      (r95v67 java.util.List)
      (r95v68 java.util.List)
      (r95v69 java.util.List)
      (r95v70 java.util.List)
      (r95v71 java.util.List)
      (r95v72 java.util.List)
      (r95v73 java.util.List)
      (r95v74 java.util.List)
      (r95v75 java.util.List)
      (r95v76 java.util.List)
      (r95v77 java.util.List)
      (r95v78 java.util.List)
      (r95v79 java.util.List)
      (r95v80 java.util.List)
      (r95v81 java.util.List)
      (r95v82 java.util.List)
      (r95v83 java.util.List)
      (r95v84 java.util.List)
      (r95v85 java.util.List)
      (r95v86 java.util.List)
      (r95v87 java.util.List)
      (r95v88 java.util.List)
      (r95v89 java.util.List)
      (r95v90 java.util.List)
      (r95v91 java.util.List)
      (r95v92 java.util.List)
      (r95v96 java.util.List)
     binds: [B:319:0x0994, B:316:0x097e, B:313:0x0968, B:307:0x093b, B:304:0x0927, B:301:0x0911, B:298:0x08fb, B:292:0x08ce, B:289:0x08b4, B:286:0x08a0, B:283:0x088c, B:277:0x0865, B:274:0x084f, B:271:0x0835, B:268:0x0821, B:259:0x07e4, B:256:0x07ce, B:253:0x07b4, B:250:0x079e, B:247:0x0788, B:244:0x0772, B:241:0x075c, B:238:0x0746, B:235:0x0730, B:232:0x071a, B:229:0x0704, B:226:0x06ea, B:223:0x06d4, B:220:0x06bf, B:217:0x06a6, B:214:0x0690, B:211:0x067c, B:208:0x0668, B:205:0x0654, B:202:0x063c, B:199:0x0628, B:196:0x0614, B:193:0x0600, B:187:0x05d7, B:184:0x05c1, B:181:0x05a7, B:178:0x0593, B:175:0x057d, B:172:0x0567, B:169:0x0551, B:166:0x053b, B:163:0x0528, B:160:0x0512, B:157:0x04fe, B:154:0x04e8, B:151:0x04d2, B:148:0x04bc, B:146:0x04ac, B:141:0x048b, B:138:0x0475, B:135:0x0461, B:132:0x044b, B:129:0x0437, B:126:0x0423, B:123:0x040d, B:120:0x03f7, B:117:0x03e1, B:114:0x03cb, B:111:0x03b7, B:102:0x0383, B:99:0x036d, B:96:0x0354, B:90:0x032b, B:87:0x0317, B:84:0x02fe, B:81:0x02ea, B:78:0x02d7, B:75:0x02c1, B:69:0x029a, B:66:0x0284, B:63:0x026e, B:60:0x025a, B:54:0x0231, B:51:0x021b, B:48:0x0207, B:45:0x01f3, B:42:0x01df, B:39:0x01cb, B:36:0x01b5, B:33:0x01a2, B:30:0x018d, B:27:0x0178, B:24:0x0165, B:21:0x0150, B:18:0x013b, B:13:0x0122, B:11:0x0110, B:328:0x099c] A[DONT_GENERATE, DONT_INLINE]] */
    public z43(JsonReader jsonReader) throws IllegalStateException, JSONException, IOException, NumberFormatException {
        List list;
        List list2;
        List listM98952b = Collections.EMPTY_LIST;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        m94.m52735r();
        m94 m94VarM52735r = m94.m52735r();
        HashMap map = new HashMap();
        m94 m94VarM52735r2 = m94.m52735r();
        m94 m94VarM52735r3 = m94.m52735r();
        Bundle bundle = new Bundle();
        jsonReader.beginObject();
        List listM46026a = listM98952b;
        List listM98952b2 = listM46026a;
        JSONObject jSONObjectM98954d = jSONObject2;
        JSONObject jSONObjectM98954d2 = jSONObject3;
        JSONObject jSONObjectM98954d3 = jSONObject4;
        JSONObject jSONObjectM98954d4 = jSONObject5;
        JSONObject jSONObjectM98954d5 = jSONObject6;
        List listM98952b3 = m94VarM52735r;
        Map mapM98953c = map;
        List listM98952b4 = m94VarM52735r2;
        m94 m94VarM54100a = m94VarM52735r3;
        Bundle bundle2 = bundle;
        zzceo zzceoVarZza = null;
        jk0 jk0VarM51386a = null;
        zzt zztVarZza = null;
        String strNextString = null;
        C0202v c0202vM923b = null;
        AbstractC0203w abstractC0203wM925d = null;
        JSONArray jSONArrayM98955e = null;
        String strNextString2 = "";
        String strNextString3 = strNextString2;
        String strNextString4 = strNextString3;
        String strNextString5 = strNextString4;
        String strNextString6 = strNextString5;
        String string = strNextString6;
        String strNextString7 = string;
        String strNextString8 = strNextString7;
        String strNextString9 = strNextString8;
        String strNextString10 = strNextString9;
        String strNextString11 = strNextString10;
        String strNextString12 = strNextString11;
        String strNextString13 = strNextString12;
        String strNextString14 = strNextString13;
        String strNextString15 = strNextString14;
        String strNextString16 = strNextString15;
        String strNextString17 = strNextString16;
        String strNextString18 = strNextString17;
        String strNextString19 = strNextString18;
        String strNextString20 = strNextString19;
        String strNextString21 = strNextString20;
        String strNextString22 = strNextString21;
        String strNextString23 = strNextString22;
        boolean zNextBoolean = true;
        int iM58514e = -1;
        int iNextInt = -1;
        int iNextInt2 = -1;
        int iM58513d = 0;
        boolean zNextBoolean2 = false;
        boolean zNextBoolean3 = false;
        boolean zNextBoolean4 = false;
        boolean zNextBoolean5 = false;
        boolean zNextBoolean6 = false;
        boolean zNextBoolean7 = false;
        boolean zNextBoolean8 = false;
        int iNextInt3 = 0;
        boolean zNextBoolean9 = false;
        boolean zNextBoolean10 = false;
        boolean zNextBoolean11 = false;
        int iNextInt4 = 0;
        boolean zNextBoolean12 = false;
        boolean zNextBoolean13 = false;
        boolean zNextBoolean14 = false;
        boolean zNextBoolean15 = false;
        boolean zNextBoolean16 = false;
        boolean zNextBoolean17 = false;
        boolean zNextBoolean18 = false;
        boolean zNextBoolean19 = false;
        int iNextInt5 = 0;
        boolean zNextBoolean20 = false;
        boolean zNextBoolean21 = false;
        boolean zNextBoolean22 = false;
        int iNextInt6 = 0;
        int iM58210a = 2;
        double dNextDouble = 0.0d;
        List listM98952b5 = listM98952b2;
        List listM98952b6 = listM98952b5;
        List listM98952b7 = listM98952b6;
        List listM98952b8 = listM98952b7;
        List listM98952b9 = listM98952b8;
        List listM98952b10 = listM98952b9;
        List listM98952b11 = listM98952b10;
        List listM98952b12 = listM98952b11;
        List listM46026a2 = listM98952b12;
        List listM98952b13 = listM46026a2;
        JSONObject jSONObjectM98954d6 = jSONObject;
        zzcdf zzcdfVarZza = null;
        e53 e53Var = null;
        int iM58512c = 0;
        List listM98952b14 = listM98952b13;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            String str = strNextName == null ? strNextString23 : strNextName;
            switch (str.hashCode()) {
                case -2138196627:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad_source_instance_name")) {
                        strNextString15 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1980587809:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("debug_signals")) {
                        jSONObjectM98954d = C21195q0.m98954d(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1965512151:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("omid_settings")) {
                        jSONObjectM98954d3 = C21195q0.m98954d(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1964744830:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("offline_ad_config") && ((Boolean) b40.f43893fa.m55433g()).booleanValue()) {
                        abstractC0203wM925d = AbstractC0203w.m925d(C21195q0.m98954d(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1871425831:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("recursive_server_response_data")) {
                        strNextString18 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1843156475:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("is_consent")) {
                        zNextBoolean19 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1840512279:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("presentation_urls")) {
                        listM98952b4 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1828733410:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("network_ping_config") && ((Boolean) b40.f43857da.m55433g()).booleanValue()) {
                        c0202vM923b = C0202v.m923b(C21195q0.m98954d(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1812055556:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("play_prewarm_options")) {
                        jk0VarM51386a = jk0.m51386a(C21195q0.m98954d(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1785028569:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("parallel_key")) {
                        strNextString20 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1776946669:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad_source_name")) {
                        strNextString13 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1732897806:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("post_click_lifecycle_interaction_macroed_params") && ((Boolean) b40.f43586Ne.m55433g()).booleanValue()) {
                        strNextString22 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1662989631:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("is_interscroller")) {
                        zNextBoolean13 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1620552059:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("preload_sort_type")) {
                        iM58210a = ye3.m58210a(jsonReader.nextInt());
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1620470467:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("backend_query_id")) {
                        strNextString10 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1550155393:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (!str.equals("nofill_urls")) {
                        listM98952b12 = list2;
                        listM98952b11 = list;
                    } else {
                        listM98952b11 = C21195q0.m98952b(jsonReader);
                        listM98952b12 = list2;
                    }
                    break;
                case -1456307492:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("post_click_lifecycle_interaction_label") && ((Boolean) b40.f43586Ne.m55433g()).booleanValue()) {
                        strNextString21 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1440104884:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("is_custom_close_blocked")) {
                        zNextBoolean7 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1439500848:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("orientation")) {
                        iM58514e = m58514e(jsonReader.nextString());
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1428969291:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("enable_omid")) {
                        zNextBoolean9 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1406227629:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("buffer_click_url_as_ready_to_ping")) {
                        zNextBoolean17 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1403779768:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("showable_impression_type")) {
                        iNextInt4 = jsonReader.nextInt();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1375413093:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad_cover")) {
                        jSONObjectM98954d4 = C21195q0.m98954d(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1360811658:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad_sizes")) {
                        listM46026a2 = a53.m46026a(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1306015996:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("adapters")) {
                        listM98952b13 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1303332046:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("test_mode_enabled")) {
                        zNextBoolean6 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1289032093:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("extras")) {
                        jSONObjectM98954d2 = C21195q0.m98954d(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1240082064:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad_event_value")) {
                        zztVarZza = zzt.zza(C21195q0.m98954d(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1234181075:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("allow_pub_rendered_attribution")) {
                        zNextBoolean2 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1168140544:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("presentation_error_urls")) {
                        listM98952b12 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                        listM98952b12 = list2;
                    }
                    listM98952b11 = list;
                    break;
                case -1152230954:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad_type")) {
                        iM58512c = m58512c(jsonReader.nextString());
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1146534047:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("is_scroll_aware")) {
                        zNextBoolean11 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1115838944:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("fill_urls")) {
                        listM98952b10 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1081936678:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("allocation_id")) {
                        strNextString4 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1078050970:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("video_complete_urls")) {
                        listM98952b9 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -1051269058:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("active_view")) {
                        string = C21195q0.m98954d(jsonReader).toString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -982608540:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("valid_from_timestamp")) {
                        strNextString2 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -972056451:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad_source_instance_id")) {
                        strNextString16 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -776859333:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("click_urls")) {
                        listM98952b14 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -652881372:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("on_device_storage_configs") && ((Boolean) b40.f43750X8.m55433g()).booleanValue()) {
                        m94VarM54100a = p32.m54100a(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -570101180:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("late_load_urls")) {
                        listM98952b3 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -544216775:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("safe_browsing")) {
                        zzceoVarZza = zzceo.zza(C21195q0.m98954d(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -437057161:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("imp_urls")) {
                        listM98952b5 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -404433734:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("rtb_native_required_assets")) {
                        jSONObjectM98954d5 = C21195q0.m98954d(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -404326515:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("render_timeout_ms")) {
                        iNextInt3 = jsonReader.nextInt();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -397704715:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad_close_time_ms")) {
                        iNextInt = jsonReader.nextInt();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -388807511:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("content_url")) {
                        strNextString = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -369773488:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("is_close_button_enabled")) {
                        jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -213449460:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("force_disable_hardware_acceleration")) {
                        zNextBoolean16 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -213424028:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("watermark")) {
                        strNextString9 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -180214626:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("native_required_asset_viewability")) {
                        zNextBoolean15 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -154616268:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("is_offline_ad")) {
                        zNextBoolean14 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case -29338502:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("allow_custom_click_gesture")) {
                        zNextBoolean4 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 3107:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad")) {
                        e53Var = new e53(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 3355:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("id")) {
                        strNextString5 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 3076010:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("data")) {
                        jSONObjectM98954d6 = C21195q0.m98954d(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 37109963:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("request_id")) {
                        strNextString17 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 63195984:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("render_test_label")) {
                        zNextBoolean5 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 107433883:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("qdata")) {
                        strNextString6 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 230323073:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad_load_urls")) {
                        listM98952b6 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 281223176:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("is_secondary_analytics_logging_enabled")) {
                        zNextBoolean = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 418392395:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("is_closable_area_disabled")) {
                        zNextBoolean8 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 542250332:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("consent_form_action_identifier")) {
                        iNextInt5 = jsonReader.nextInt();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 549176928:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("presentation_error_timeout_ms")) {
                        iNextInt6 = jsonReader.nextInt();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 597473788:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("debug_dialog_string")) {
                        strNextString7 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 639133141:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("response_info_extras_override") && ((Boolean) b40.f43766Y7.m55433g()).booleanValue()) {
                        try {
                            Bundle bundleM98962l = C21195q0.m98962l(C21195q0.m98954d(jsonReader));
                            if (bundleM98962l != null) {
                                bundle2 = bundleM98962l;
                            }
                        } catch (IllegalStateException unused) {
                            jsonReader.skipValue();
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 754887508:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("container_sizes")) {
                        listM46026a = a53.m46026a(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 791122864:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("impression_type")) {
                        iM58513d = m58513d(jsonReader.nextInt());
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 805095541:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("analytics_event_name_to_parameters_map") && ((Boolean) b40.f43708V0.m55433g()).booleanValue()) {
                        mapM98953c = C21195q0.m98953c(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1010584092:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("transaction_id")) {
                        strNextString3 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1100650276:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("rewards")) {
                        zzcdfVarZza = zzcdf.zza(C21195q0.m98955e(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1141602460:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("adapter_response_info_key")) {
                        strNextString19 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1186014765:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("cache_hit_urls")) {
                        C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1303622534:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("preload_sort_value")) {
                        dNextDouble = jsonReader.nextDouble();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1320579560:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("base_creative_conversion_url") && ((Boolean) b40.f43586Ne.m55433g()).booleanValue()) {
                        strNextString23 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1321720943:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("allow_pub_owned_ad_view")) {
                        zNextBoolean3 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1422388341:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("is_collapsible")) {
                        zNextBoolean18 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1437255331:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad_source_id")) {
                        strNextString14 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1556932485:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("post_click_lifecycle_monitoring_duration_ms") && ((Boolean) b40.f43552Le.m55433g()).booleanValue()) {
                        iNextInt2 = jsonReader.nextInt();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1565514205:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("adapter_only_third_party_impression")) {
                        zNextBoolean22 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1637553475:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("bid_response")) {
                        strNextString8 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1638957285:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("video_start_urls")) {
                        listM98952b7 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1686319423:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("ad_network_class_name")) {
                        strNextString12 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1688341040:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("video_reward_urls")) {
                        listM98952b8 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1799285870:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("use_third_party_container_height")) {
                        zNextBoolean12 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1839650832:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("renderers")) {
                        listM98952b = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 1875425491:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("is_analytics_logging_enabled")) {
                        zNextBoolean10 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 2004337096:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("recursive_signal_collection")) {
                        jSONArrayM98955e = C21195q0.m98955e(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 2068142375:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("rule_line_external_id")) {
                        strNextString11 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 2072888499:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("manual_tracking_urls")) {
                        listM98952b2 = C21195q0.m98952b(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 2075506442:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    if (str.equals("render_serially")) {
                        zNextBoolean20 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                case 2117205836:
                    list2 = listM98952b12;
                    list = listM98952b11;
                    if (str.equals("flow_control")) {
                        zNextBoolean21 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
                default:
                    list = listM98952b11;
                    list2 = listM98952b12;
                    jsonReader.skipValue();
                    listM98952b12 = list2;
                    listM98952b11 = list;
                    break;
            }
        }
        jsonReader.endObject();
        this.f60741a = listM98952b;
        this.f60743b = iM58512c;
        this.f60745c = listM98952b14;
        this.f60747d = listM98952b5;
        this.f60751f = listM98952b6;
        this.f60749e = iM58513d;
        this.f60753g = listM98952b7;
        this.f60755h = listM98952b8;
        this.f60757i = listM98952b9;
        this.f60759j = strNextString3;
        this.f60761k = strNextString2;
        this.f60763l = zzcdfVarZza;
        this.f60765m = listM98952b10;
        this.f60767n = listM98952b11;
        this.f60769o = listM98952b12;
        this.f60771p = listM98952b2;
        this.f60773q = iNextInt6;
        this.f60775r = listM46026a;
        this.f60777s = e53Var;
        this.f60779t = listM98952b13;
        this.f60781u = listM46026a2;
        this.f60785w = strNextString4;
        this.f60783v = jSONObjectM98954d6;
        this.f60787x = strNextString5;
        this.f60789y = strNextString6;
        this.f60791z = string;
        this.f60703A = zzceoVarZza;
        this.f60705B = strNextString7;
        this.f60707C = jSONObjectM98954d;
        this.f60709D = jSONObjectM98954d2;
        this.f60721J = zNextBoolean2;
        this.f60723K = zNextBoolean3;
        this.f60725L = zNextBoolean4;
        this.f60727M = zNextBoolean5;
        this.f60728N = zNextBoolean6;
        this.f60729O = zNextBoolean7;
        this.f60730P = zNextBoolean8;
        this.f60731Q = iM58514e;
        this.f60732R = iNextInt3;
        this.f60734T = zNextBoolean9;
        this.f60735U = strNextString8;
        this.f60736V = new w53(jSONObjectM98954d3);
        this.f60737W = zNextBoolean10;
        this.f60738X = zNextBoolean11;
        this.f60739Y = iNextInt4;
        this.f60740Z = strNextString9;
        this.f60742a0 = iNextInt;
        this.f60744b0 = strNextString10;
        this.f60746c0 = zNextBoolean12;
        this.f60748d0 = jk0VarM51386a;
        this.f60750e0 = zztVarZza;
        this.f60752f0 = strNextString11;
        this.f60754g0 = zNextBoolean13;
        this.f60756h0 = jSONObjectM98954d4;
        this.f60711E = strNextString12;
        this.f60713F = strNextString13;
        this.f60715G = strNextString14;
        this.f60717H = strNextString15;
        this.f60719I = strNextString16;
        this.f60758i0 = zNextBoolean14;
        this.f60760j0 = jSONObjectM98954d5;
        this.f60762k0 = zNextBoolean15;
        this.f60764l0 = strNextString;
        this.f60766m0 = zNextBoolean16;
        this.f60733S = zNextBoolean17;
        this.f60768n0 = strNextString17;
        this.f60770o0 = strNextString18;
        this.f60772p0 = strNextString19;
        this.f60774q0 = zNextBoolean18;
        this.f60776r0 = zNextBoolean19;
        this.f60778s0 = iNextInt5;
        this.f60782u0 = listM98952b3;
        this.f60780t0 = strNextString20;
        this.f60784v0 = zNextBoolean20;
        this.f60786w0 = mapM98953c;
        this.f60788x0 = c0202vM923b;
        this.f60790y0 = abstractC0203wM925d;
        this.f60792z0 = dNextDouble;
        this.f60726L0 = iM58210a;
        this.f60704A0 = listM98952b4;
        this.f60706B0 = zNextBoolean21;
        this.f60708C0 = m94VarM54100a;
        this.f60710D0 = zNextBoolean22;
        this.f60712E0 = iNextInt2;
        this.f60714F0 = strNextString21;
        this.f60716G0 = strNextString22;
        this.f60722J0 = strNextString23;
        this.f60718H0 = bundle2;
        this.f60720I0 = zNextBoolean;
        this.f60724K0 = jSONArrayM98955e;
    }

    /* JADX INFO: renamed from: a */
    public static String m58511a(int i10) {
        switch (i10) {
            case 1:
                return "BANNER";
            case 2:
                return "INTERSTITIAL";
            case 3:
                return "NATIVE_EXPRESS";
            case 4:
                return "NATIVE";
            case 5:
                return "REWARDED";
            case 6:
                return "APP_OPEN_AD";
            case 7:
                return "REWARDED_INTERSTITIAL";
            default:
                return "UNKNOWN";
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m58512c(String str) {
        if ("banner".equals(str)) {
            return 1;
        }
        if ("interstitial".equals(str)) {
            return 2;
        }
        if ("native_express".equals(str)) {
            return 3;
        }
        if ("native".equals(str)) {
            return 4;
        }
        if ("rewarded".equals(str)) {
            return 5;
        }
        if ("app_open_ad".equals(str)) {
            return 6;
        }
        return "rewarded_interstitial".equals(str) ? 7 : 0;
    }

    /* JADX INFO: renamed from: d */
    public static int m58513d(int i10) {
        if (i10 == 0 || i10 == 1 || i10 == 3 || i10 == 4) {
            return i10;
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m58514e(String str) {
        if ("landscape".equalsIgnoreCase(str)) {
            return 6;
        }
        return "portrait".equalsIgnoreCase(str) ? 7 : -1;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m58515b() {
        return this.f60758i0 || this.f60790y0 != null;
    }
}
