package com.baidu.p055ar;

import com.umeng.ccg.C11902a;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.dx */
/* JADX INFO: loaded from: classes.dex */
public class C3087dx {

    /* JADX INFO: renamed from: pU */
    private InterfaceC3078dt f14734pU = new C3086dw();

    /* JADX INFO: renamed from: pV */
    private boolean f14735pV;

    /* JADX INFO: renamed from: pn */
    private InterfaceC3085dv f14736pn;

    public C3087dx(InterfaceC3085dv interfaceC3085dv) {
        this.f14736pn = interfaceC3085dv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ao */
    public void m13599ao(String str) {
        String str2;
        try {
            C3075dq c3075dqM13522ai = C3075dq.m13522ai(str);
            if (c3075dqM13522ai == null) {
                return;
            }
            String action = c3075dqM13522ai.getAction();
            switch (action.hashCode()) {
                case -1072073501:
                    if (!action.equals("AUDIO_QUERY_INTERRUPT")) {
                        return;
                    } else {
                        str2 = "record stop";
                    }
                    break;
                case -619950265:
                    if (action.equals("THREEJS") && !this.f14735pV) {
                        C3076dr.b bVarM13529g = c3075dqM13522ai.isSuccess() ? C3076dr.b.m13529g(new JSONObject(c3075dqM13522ai.getBody())) : null;
                        InterfaceC3085dv interfaceC3085dv = this.f14736pn;
                        if (interfaceC3085dv != null) {
                            interfaceC3085dv.mo13501a(bVarM13529g);
                            return;
                        }
                        return;
                    }
                    return;
                case 291286536:
                    if (action.equals("DOWN_CLIENT")) {
                        boolean zIsSuccess = c3075dqM13522ai.isSuccess();
                        InterfaceC3085dv interfaceC3085dv2 = this.f14736pn;
                        if (zIsSuccess) {
                            if (interfaceC3085dv2 != null) {
                                interfaceC3085dv2.mo13499a(c3075dqM13522ai);
                                return;
                            }
                            return;
                        } else {
                            if (interfaceC3085dv2 != null) {
                                interfaceC3085dv2.mo13499a((C3075dq) null);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                case 1669334218:
                    if (!action.equals("CONNECT")) {
                        return;
                    } else {
                        str2 = "socket is connected";
                    }
                    break;
                case 2079549205:
                    if (action.equals("DOWN_SUBTITLE")) {
                        C3076dr.a aVarM13526f = c3075dqM13522ai.isSuccess() ? C3076dr.a.m13526f(new JSONObject(c3075dqM13522ai.getBody())) : null;
                        InterfaceC3085dv interfaceC3085dv3 = this.f14736pn;
                        if (interfaceC3085dv3 != null) {
                            interfaceC3085dv3.mo13500a(aVarM13526f);
                            return;
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
            C3264kf.m14459c("DIGITAL_STATE", str2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m13600h(String str, String str2) {
        C3074dp.a aVar = new C3074dp.a();
        aVar.setAppId(str);
        aVar.m13512ad(str2);
        C3074dp.b bVar = new C3074dp.b();
        bVar.m13516af("CONNECT");
        bVar.m13517ag("arkit");
        bVar.m13515ae("conn" + System.currentTimeMillis());
        bVar.m13518ah(aVar.m13514cZ().toString());
        InterfaceC3078dt interfaceC3078dt = this.f14734pU;
        if (interfaceC3078dt != null) {
            interfaceC3078dt.mo13554an(bVar.m13519cZ().toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m13601c(String str, final String str2, final String str3) {
        this.f14734pU.mo13553am(str);
        this.f14734pU.mo13555b(new InterfaceC3079du() { // from class: com.baidu.ar.dx.1
            @Override // com.baidu.p055ar.InterfaceC3079du
            /* JADX INFO: renamed from: a */
            public void mo13558a(int i10, String str4, boolean z10) {
            }

            @Override // com.baidu.p055ar.InterfaceC3079du
            /* JADX INFO: renamed from: al */
            public void mo13559al(String str4) {
                C3087dx.this.m13599ao(str4);
            }

            @Override // com.baidu.p055ar.InterfaceC3079du
            public void onError(int i10, String str4) {
                C3264kf.m14461cj(str4);
                if (C3087dx.this.f14736pn != null) {
                    C3087dx.this.f14736pn.mo13503b(i10, str4);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3079du
            public void onOpen() {
                C3087dx.this.m13600h(str2, str3);
                if (C3087dx.this.f14736pn != null) {
                    C3087dx.this.f14736pn.mo13504u(true);
                }
            }
        });
        this.f14734pU.mo13556di();
    }

    /* JADX INFO: renamed from: dn */
    public void m13602dn() {
        String str = "msg" + System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("requestId", str);
        map.put(C11902a.f67838w, "AUDIO_QUERY_INTERRUPT");
        String string = new JSONObject(map).toString();
        InterfaceC3078dt interfaceC3078dt = this.f14734pU;
        if (interfaceC3078dt != null) {
            interfaceC3078dt.mo13554an(string);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m13604i(String str, String str2) {
        this.f14735pV = false;
        String strM13620ap = C3092ea.m13617ds().m13620ap(str);
        C3074dp.b bVar = new C3074dp.b();
        bVar.m13515ae("msg" + System.currentTimeMillis());
        bVar.m13516af(str2);
        bVar.m13517ag("arkit");
        bVar.m13518ah(strM13620ap);
        String string = bVar.m13519cZ().toString();
        this.f14734pU.mo13554an(string);
        InterfaceC3085dv interfaceC3085dv = this.f14736pn;
        if (interfaceC3085dv != null) {
            interfaceC3085dv.mo13502ab(string);
        }
    }

    public void pause() {
        InterfaceC3078dt interfaceC3078dt = this.f14734pU;
        if (interfaceC3078dt != null) {
            interfaceC3078dt.onPause();
        }
    }

    public void release() {
        InterfaceC3078dt interfaceC3078dt = this.f14734pU;
        if (interfaceC3078dt != null) {
            interfaceC3078dt.release();
        }
    }

    public void resume() {
        InterfaceC3078dt interfaceC3078dt = this.f14734pU;
        if (interfaceC3078dt != null) {
            interfaceC3078dt.onResume();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m13603h(byte[] bArr) {
        InterfaceC3078dt interfaceC3078dt = this.f14734pU;
        if (interfaceC3078dt != null) {
            if (bArr != null) {
                this.f14735pV = true;
                interfaceC3078dt.mo13557g(bArr);
            } else {
                m13602dn();
                this.f14735pV = false;
            }
        }
    }
}
