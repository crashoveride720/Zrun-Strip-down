package com.artillery.ctc;

import bo.InterfaceC2014e;
import ca.C2158a;
import ca.C2159b;
import co.C2524c;
import com.android.mltcode.paycertification.utils.Constant;
import com.artillery.ctc.base.ChatOverseasSearchKey;
import com.artillery.ctc.base.ChatPictureRequestBody;
import com.artillery.ctc.base.ChatRequestBody;
import com.artillery.ctc.base.Content;
import com.artillery.ctc.base.DirectChatBody;
import com.artillery.ctc.base.NetChatBody;
import com.artillery.ctc.base.NetChatBodyAddMessageResult;
import com.artillery.ctc.base.NetChatBodyCreatThreadResult;
import com.artillery.ctc.base.NetChatBodyResult;
import com.artillery.ctc.base.NetChatBodyTokenResult;
import com.artillery.ctc.base.NetChatSearchResultItem;
import com.artillery.ctc.base.NetChatUsageItem;
import com.artillery.ctc.base.NetSearchThreadMessageItem;
import com.artillery.ctc.base.OverseasConfigModel;
import com.artillery.ctc.interfaces.IResultCallback;
import com.artillery.ctc.uitls.StringUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.drake.net.exception.NetException;
import com.google.gson.Gson;
import com.umeng.analytics.pro.C11791bd;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import jo.C15099c;
import jo.C15113q;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.C15552r;
import ma.AbstractC15934a;
import ma.C15935b;
import ma.C15938e;
import ma.C15939f;
import ma.C15940g;
import ma.EnumC15937d;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONObject;
import p278d8.AbstractC13032i;
import p278d8.AbstractC13033j;
import p278d8.AbstractC13035l;
import p278d8.C13028e;
import p278d8.C13038o;
import p278d8.C13039p;
import p278d8.C13040q;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p411ja.C14805a;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.C20238t;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20793l0;
import p765yn.C20795m0;
import p765yn.C20802q;
import p765yn.C20804s;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20923y2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.ctc.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2714o {

    /* JADX INFO: renamed from: a */
    public static final b f12754a = new b(null);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20227i f12755b = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, a.f12756f);

    /* JADX INFO: renamed from: com.artillery.ctc.o$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final a f12756f = new a();

        public a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2714o invoke() {
            return new C2714o(null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$c */
    public static final class c extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12757h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12758i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f12759j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Object f12760k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC16567l f12761l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12759j = str;
            this.f12760k = obj;
            this.f12761l = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            c cVar = new c(this.f12759j, this.f12760k, this.f12761l, interfaceC2014e);
            cVar.f12758i = obj;
            return cVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12757h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f12758i;
            C20835e2.m97812f(interfaceC20877n0.mo5312Z());
            C15940g c15940g = new C15940g();
            String str = this.f12759j;
            Object obj2 = this.f12760k;
            InterfaceC16567l interfaceC16567l = this.f12761l;
            c15940g.m81405u(str);
            c15940g.mo81404t(EnumC15937d.GET);
            c15940g.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
            c15940g.m81406v(obj2);
            if (interfaceC16567l != null) {
                interfaceC16567l.invoke(c15940g);
            }
            C2159b.f9801a.m9171h();
            C15938e.m81425d(c15940g.m81395k(), C15512k0.m79901j(File.class));
            Response responseExecute = c15940g.m81394j().newCall(c15940g.mo81390f()).execute();
            try {
                Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(File.class)), responseExecute);
                if (objMo73705a != null) {
                    return (File) objMo73705a;
                }
                throw new NullPointerException("null cannot be cast to non-null type java.io.File");
            } catch (NetException e10) {
                throw e10;
            } catch (CancellationException e11) {
                throw e11;
            } catch (Throwable th2) {
                C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$d */
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12762h;

        /* JADX INFO: renamed from: i */
        public Object f12763i;

        /* JADX INFO: renamed from: j */
        public Object f12764j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f12765k;

        /* JADX INFO: renamed from: m */
        public int f12767m;

        public d(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12765k = obj;
            this.f12767m |= Integer.MIN_VALUE;
            return C2714o.this.m11601e(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$e */
    public static final class e extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ File f12768f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String f12769g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(File file, String str) {
            super(1);
            this.f12768f = file;
            this.f12769g = str;
        }

        /* JADX INFO: renamed from: b */
        public final void m11610b(C15940g c15940g) {
            c15940g.getClass();
            File file = this.f12768f;
            file.getClass();
            c15940g.m81398n(file);
            c15940g.m81399o(this.f12769g);
            c15940g.m81400p(true);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11610b((C15940g) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$f */
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12770h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12771i;

        /* JADX INFO: renamed from: k */
        public int f12773k;

        public f(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12771i = obj;
            this.f12773k |= Integer.MIN_VALUE;
            return C2714o.this.m11600b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$g */
    public static final class g extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12774h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ChatRequestBody f12775i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2714o f12776j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ OverseasConfigModel f12777k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC16567l f12778l;

        /* JADX INFO: renamed from: com.artillery.ctc.o$g$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC16567l f12779f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ ChatRequestBody f12780g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, ChatRequestBody chatRequestBody) {
                super(1);
                this.f12779f = interfaceC16567l;
                this.f12780g = chatRequestBody;
            }

            /* JADX INFO: renamed from: b */
            public final void m11612b(String str) {
                str.getClass();
                String string = C19606c0.m93828U(str, "data:", false, 2, null) ? C19614g0.m93920m1(C19606c0.m93824Q(str, "data:", "", false, 4, null)).toString() : C19614g0.m93920m1(str).toString();
                AbstractC2712m.m11518d("OverseasGPTB postChat->结果:" + string, null, 1, null);
                if (!C15526s.m79938b(string, "[DONE]") && string.length() > 0) {
                    try {
                        InterfaceC16567l interfaceC16567l = this.f12779f;
                        JSONObject jSONObject = new JSONObject(string);
                        ChatRequestBody.Oversea oversea = this.f12780g.oversea;
                        String str2 = oversea != null ? oversea.qid : null;
                        if (str2 == null) {
                            str2 = "";
                        }
                        jSONObject.put(MapBundleKey.MapObjKey.OBJ_QID, str2);
                        String string2 = jSONObject.toString();
                        string2.getClass();
                        interfaceC16567l.invoke(string2);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        this.f12779f.invoke(string);
                    }
                }
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11612b((String) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ChatRequestBody chatRequestBody, C2714o c2714o, OverseasConfigModel overseasConfigModel, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12775i = chatRequestBody;
            this.f12776j = c2714o;
            this.f12777k = overseasConfigModel;
            this.f12778l = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new g(this.f12775i, this.f12776j, this.f12777k, this.f12778l, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x002b  */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean z10;
            ResponseBody responseBodyBody;
            Boolean bool;
            C2524c.m10689f();
            Object obj2 = null;
            if (this.f12774h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            ChatRequestBody chatRequestBody = this.f12775i;
            ChatRequestBody.Data data = chatRequestBody.data;
            if (data != null ? data.stream : false) {
                z10 = true;
            } else {
                ChatRequestBody.Oversea oversea = chatRequestBody.oversea;
                if ((oversea == null || (bool = oversea.stream) == null) ? false : bool.booleanValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            ChatRequestBody chatRequestBody2 = this.f12775i;
            if (z10) {
                C15935b c15935bM9163f = C2158a.m9163f(C2591b.f12163a.m10961e("gpt"), null, new C13038o(this.f12777k, chatRequestBody2), 2, null);
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79896e(Response.class));
                Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
                try {
                    Response response = (Response) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(Response.class)), responseExecute);
                    if (response != null && (responseBodyBody = response.body()) != null) {
                        InterfaceC16567l interfaceC16567l = this.f12778l;
                        ChatRequestBody chatRequestBody3 = this.f12775i;
                        InputStream inputStreamByteStream = responseBodyBody.byteStream();
                        try {
                            C15113q.m78140c(new BufferedReader(new InputStreamReader(inputStreamByteStream)), new a(interfaceC16567l, chatRequestBody3));
                            C20221e0 c20221e0 = C20221e0.f100007a;
                            C15099c.m78093a(inputStreamByteStream, null);
                            obj2 = C20221e0.f100007a;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                C15099c.m78093a(inputStreamByteStream, th2);
                                throw th3;
                            }
                        }
                    }
                    if (obj2 == null) {
                        this.f12778l.invoke("");
                    }
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th4) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th4, 8);
                    return null;
                }
            } else {
                C15935b c15935bM9163f2 = C2158a.m9163f(C2591b.f12163a.m10961e("gpt"), null, new C13038o(this.f12777k, chatRequestBody2), 2, null);
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935bM9163f2.m81395k(), C15512k0.m79896e(String.class));
                Response responseExecute2 = c15935bM9163f2.m81394j().newCall(c15935bM9163f2.mo81390f()).execute();
                try {
                    String str = (String) C15939f.m81427a(responseExecute2.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute2);
                    String str2 = str == null ? "" : str;
                    String string = C19606c0.m93828U(str2, "data:", false, 2, null) ? C19614g0.m93920m1(C19606c0.m93824Q(str2, "data:", "", false, 4, null)).toString() : C19614g0.m93920m1(str2).toString();
                    InterfaceC16567l interfaceC16567l2 = this.f12778l;
                    JSONObject jSONObject = new JSONObject(string);
                    ChatRequestBody.Oversea oversea2 = this.f12775i.oversea;
                    obj2 = oversea2 != null ? oversea2.qid : null;
                    jSONObject.put(MapBundleKey.MapObjKey.OBJ_QID, obj2 != null ? obj2 : "");
                    String string2 = jSONObject.toString();
                    string2.getClass();
                    interfaceC16567l2.invoke(string2);
                } catch (NetException e12) {
                    throw e12;
                } catch (CancellationException e13) {
                    throw e13;
                } catch (Throwable th5) {
                    C13028e.m70183a(responseExecute2, "An unexpected error occurred in the converter", th5, 8);
                    return null;
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$h */
    public static final class h extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f12781f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ IResultCallback f12782g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ NetChatBody f12783h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z10, IResultCallback iResultCallback, NetChatBody netChatBody) {
            super(1);
            this.f12781f = z10;
            this.f12782g = iResultCallback;
            this.f12783h = netChatBody;
        }

        /* JADX INFO: renamed from: b */
        public final void m11613b(String str) {
            String strValueOf;
            str.getClass();
            if (!C19606c0.m93828U(str, "data:", false, 2, null)) {
                C19614g0.m93920m1(str).toString();
                return;
            }
            String string = C19614g0.m93920m1(C19606c0.m93824Q(str, "data:", "", false, 4, null)).toString();
            try {
                if (C15526s.m79938b(string, "[DONE]")) {
                    return;
                }
                NetChatSearchResultItem netChatSearchResultItem = (NetChatSearchResultItem) AbstractC13035l.m70199c(string, NetChatSearchResultItem.class);
                if (C15526s.m79938b(netChatSearchResultItem.getObject(), "thread.message.delta")) {
                    List<Content> content = netChatSearchResultItem.getDelta().getContent();
                    ArrayList arrayList = new ArrayList(C20804s.m97735v(content, 10));
                    for (Iterator it = content.iterator(); it.hasNext(); it = it) {
                        arrayList.add(C20793l0.m97639e(C20238t.m95628a("delta", C20795m0.m97645k(C20238t.m95628a("content", ((Content) it.next()).getText().getValue()), C20238t.m95628a("finish_reason", null)))));
                    }
                    Map mapM97645k = C20795m0.m97645k(C20238t.m95628a("choices", C20771a0.m97515D0(arrayList)), C20238t.m95628a("id", netChatSearchResultItem.getId()), C20238t.m95628a("created", 0), C20238t.m95628a("model", "gpt-4o-2024-08-06"), C20238t.m95628a("object", netChatSearchResultItem.getObject()));
                    if (this.f12781f) {
                        IResultCallback iResultCallback = this.f12782g;
                        JSONObject jSONObject = new JSONObject(mapM97645k);
                        String str2 = this.f12783h.requestId;
                        if (str2 == null) {
                            str2 = "";
                        }
                        jSONObject.put(MapBundleKey.MapObjKey.OBJ_QID, str2);
                        iResultCallback.onSuccess(jSONObject.toString());
                        return;
                    }
                    return;
                }
                if (C15526s.m79938b(netChatSearchResultItem.getObject(), "thread.message") && (C15526s.m79938b(netChatSearchResultItem.getStatus(), "completed") || C15526s.m79938b(netChatSearchResultItem.getStatus(), "incomplete"))) {
                    NetSearchThreadMessageItem netSearchThreadMessageItem = (NetSearchThreadMessageItem) AbstractC13035l.m70199c(string, NetSearchThreadMessageItem.class);
                    Map map = (Map) AbstractC13035l.m70199c(string, Map.class);
                    map.getClass();
                    Object obj = map.get("content");
                    obj.getClass();
                    ArrayList arrayList2 = (ArrayList) obj;
                    if (arrayList2.isEmpty() || this.f12781f) {
                        strValueOf = "";
                    } else {
                        Object obj2 = arrayList2.get(0);
                        obj2.getClass();
                        Object obj3 = ((Map) obj2).get(TextBundle.TEXT_ENTRY);
                        obj3.getClass();
                        strValueOf = String.valueOf(((Map) obj3).get("value"));
                    }
                    Map mapM97645k2 = C20795m0.m97645k(C20238t.m95628a("choices", C20802q.m97718e(C20795m0.m97645k(C20238t.m95628a("delta", C20793l0.m97639e(C20238t.m95628a("content", strValueOf))), C20238t.m95628a("finish_reason", "stop")))), C20238t.m95628a("id", netChatSearchResultItem.getId()), C20238t.m95628a("created", Integer.valueOf(netSearchThreadMessageItem.getCreated_at())), C20238t.m95628a("model", "gpt-4o-2024-08-06"), C20238t.m95628a("object", netSearchThreadMessageItem.getObject()), C20238t.m95628a("finish_reason", "stop"));
                    IResultCallback iResultCallback2 = this.f12782g;
                    JSONObject jSONObject2 = new JSONObject(mapM97645k2);
                    String str3 = this.f12783h.requestId;
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONObject2.put(MapBundleKey.MapObjKey.OBJ_QID, str3);
                    iResultCallback2.onSuccess(jSONObject2.toString());
                    return;
                }
                if (C15526s.m79938b(netChatSearchResultItem.getObject(), "thread.run")) {
                    if (C15526s.m79938b(netChatSearchResultItem.getStatus(), "completed") || C15526s.m79938b(netChatSearchResultItem.getStatus(), "incomplete")) {
                        try {
                            NetChatUsageItem usage = netChatSearchResultItem.getUsage();
                            if (usage != null) {
                                AbstractC2712m.m11518d("total_tokens:" + usage.getTotal_tokens() + ", prompt_tokens:" + usage.getPrompt_tokens() + ", completion_tokens:" + usage.getCompletion_tokens(), null, 1, null);
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f12782g.onSuccess(str);
            }
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11613b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$i */
    public static final class i extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ChatOverseasSearchKey f12784f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ NetChatBodyTokenResult f12785g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ NetChatBody f12786h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ChatOverseasSearchKey chatOverseasSearchKey, NetChatBodyTokenResult netChatBodyTokenResult, NetChatBody netChatBody) {
            super(1);
            this.f12784f = chatOverseasSearchKey;
            this.f12785g = netChatBodyTokenResult;
            this.f12786h = netChatBody;
        }

        /* JADX INFO: renamed from: b */
        public final void m11614b(C15935b c15935b) {
            c15935b.getClass();
            AbstractC15934a.m81385e(c15935b, "api-version", this.f12784f.getApiVersion(), false, 4, null);
            c15935b.m81387b("Authorization", this.f12785g.getToken_type() + ' ' + this.f12785g.getAccess_token());
            c15935b.m81407A(new Gson().toJson(C20795m0.m97645k(C20238t.m95628a("role", C11791bd.f66940m), C20238t.m95628a("content", this.f12786h.param.prompt))));
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11614b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$j */
    public static final class j extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ChatOverseasSearchKey f12787f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ NetChatBodyTokenResult f12788g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(ChatOverseasSearchKey chatOverseasSearchKey, NetChatBodyTokenResult netChatBodyTokenResult) {
            super(1);
            this.f12787f = chatOverseasSearchKey;
            this.f12788g = netChatBodyTokenResult;
        }

        /* JADX INFO: renamed from: b */
        public final void m11615b(C15935b c15935b) {
            c15935b.getClass();
            AbstractC15934a.m81385e(c15935b, "api-version", this.f12787f.getApiVersion(), false, 4, null);
            c15935b.m81387b("Authorization", this.f12788g.getToken_type() + ' ' + this.f12788g.getAccess_token());
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11615b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$k */
    public static final class k extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ChatOverseasSearchKey f12789f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(ChatOverseasSearchKey chatOverseasSearchKey) {
            super(1);
            this.f12789f = chatOverseasSearchKey;
        }

        /* JADX INFO: renamed from: b */
        public final void m11616b(C15935b c15935b) {
            c15935b.getClass();
            c15935b.m81412F("grant_type", "client_credentials");
            c15935b.m81412F("client_id", this.f12789f.getAppId());
            c15935b.m81412F("client_secret", this.f12789f.getPassword());
            c15935b.m81412F("resource", "https://ai.azure.com");
            c15935b.m81412F("subscriptionId", this.f12789f.getSubscriptionId());
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11616b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$l */
    public static final class l extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ OverseasConfigModel f12790f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ NetChatBody f12791g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(OverseasConfigModel overseasConfigModel, NetChatBody netChatBody) {
            super(1);
            this.f12790f = overseasConfigModel;
            this.f12791g = netChatBody;
        }

        /* JADX INFO: renamed from: b */
        public final void m11617b(C15935b c15935b) {
            c15935b.getClass();
            AbstractC15934a.m81385e(c15935b, "ak", this.f12790f.getAk(), false, 4, null);
            AbstractC15934a.m81385e(c15935b, "sn", this.f12790f.getSn(), false, 4, null);
            c15935b.m81407A(new Gson().toJson(this.f12791g));
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11617b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$m */
    public static final class m extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ IResultCallback f12792f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ NetChatBody f12793g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(IResultCallback iResultCallback, NetChatBody netChatBody) {
            super(1);
            this.f12792f = iResultCallback;
            this.f12793g = netChatBody;
        }

        /* JADX INFO: renamed from: b */
        public final void m11618b(String str) {
            str.getClass();
            String string = C19606c0.m93828U(str, "data:", false, 2, null) ? C19614g0.m93920m1(C19606c0.m93824Q(str, "data:", "", false, 4, null)).toString() : C19614g0.m93920m1(str).toString();
            if (!C15526s.m79938b(string, "[DONE]") && string.length() > 0) {
                try {
                    IResultCallback iResultCallback = this.f12792f;
                    JSONObject jSONObject = new JSONObject(string);
                    String str2 = this.f12793g.requestId;
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put(MapBundleKey.MapObjKey.OBJ_QID, str2);
                    iResultCallback.onSuccess(jSONObject.toString());
                } catch (Exception e10) {
                    e10.printStackTrace();
                    this.f12792f.onSuccess(string);
                }
            }
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11618b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$n */
    public static final class n extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ OverseasConfigModel f12794f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C15510j0 f12795g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(OverseasConfigModel overseasConfigModel, C15510j0 c15510j0) {
            super(1);
            this.f12794f = overseasConfigModel;
            this.f12795g = c15510j0;
        }

        /* JADX INFO: renamed from: b */
        public final void m11619b(C15935b c15935b) {
            c15935b.getClass();
            AbstractC15934a.m81385e(c15935b, "ak", this.f12794f.getAk(), false, 4, null);
            AbstractC15934a.m81385e(c15935b, "sn", this.f12794f.getSn(), false, 4, null);
            c15935b.m81407A(new Gson().toJson(this.f12795g.f83335a));
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11619b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$o */
    public static final class o extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12796h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12797i;

        /* JADX INFO: renamed from: k */
        public int f12799k;

        public o(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12797i = obj;
            this.f12799k |= Integer.MIN_VALUE;
            return C2714o.this.m11599a(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$p */
    public static final class p extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public Object f12800h;

        /* JADX INFO: renamed from: i */
        public Object f12801i;

        /* JADX INFO: renamed from: j */
        public Object f12802j;

        /* JADX INFO: renamed from: k */
        public Object f12803k;

        /* JADX INFO: renamed from: l */
        public int f12804l;

        /* JADX INFO: renamed from: m */
        public int f12805m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f12806n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ InterfaceC16571p f12807o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ InterfaceC16567l f12808p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ OverseasConfigModel f12809q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ ChatPictureRequestBody f12810r;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ C2714o f12811s;

        /* JADX INFO: renamed from: com.artillery.ctc.o$p$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ OverseasConfigModel f12812f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ ChatPictureRequestBody f12813g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OverseasConfigModel overseasConfigModel, ChatPictureRequestBody chatPictureRequestBody) {
                super(1);
                this.f12812f = overseasConfigModel;
                this.f12813g = chatPictureRequestBody;
            }

            /* JADX INFO: renamed from: b */
            public final void m11621b(C15935b c15935b) {
                c15935b.getClass();
                AbstractC15934a.m81385e(c15935b, "ak", this.f12812f.getAk(), false, 4, null);
                AbstractC15934a.m81385e(c15935b, "sn", this.f12812f.getSn(), false, 4, null);
                c15935b.m81407A(new Gson().toJson(this.f12813g.overseas));
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11621b((C15935b) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(InterfaceC16571p interfaceC16571p, InterfaceC16567l interfaceC16567l, OverseasConfigModel overseasConfigModel, ChatPictureRequestBody chatPictureRequestBody, C2714o c2714o, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12807o = interfaceC16571p;
            this.f12808p = interfaceC16567l;
            this.f12809q = overseasConfigModel;
            this.f12810r = chatPictureRequestBody;
            this.f12811s = c2714o;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((p) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            p pVar = new p(this.f12807o, this.f12808p, this.f12809q, this.f12810r, this.f12811s, interfaceC2014e);
            pVar.f12806n = obj;
            return pVar;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x012b  */
        /* JADX WARN: Code duplicated, block: B:38:0x0133  */
        /* JADX WARN: Code duplicated, block: B:41:0x0171 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x0172  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0172 -> B:43:0x0174). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 478
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artillery.ctc.C2714o.p.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$q */
    public static final class q extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12814h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12815i;

        /* JADX INFO: renamed from: k */
        public int f12817k;

        public q(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12815i = obj;
            this.f12817k |= Integer.MIN_VALUE;
            return C2714o.this.m11604j(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$r */
    public static final class r extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public Object f12818h;

        /* JADX INFO: renamed from: i */
        public Object f12819i;

        /* JADX INFO: renamed from: j */
        public Object f12820j;

        /* JADX INFO: renamed from: k */
        public Object f12821k;

        /* JADX INFO: renamed from: l */
        public int f12822l;

        /* JADX INFO: renamed from: m */
        public int f12823m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f12824n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ChatPictureRequestBody f12825o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ InterfaceC16571p f12826p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ InterfaceC16567l f12827q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ OverseasConfigModel f12828r;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ C2714o f12829s;

        /* JADX INFO: renamed from: com.artillery.ctc.o$r$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ OverseasConfigModel f12830f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ ChatPictureRequestBody.ChatOverseasPictureParams f12831g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OverseasConfigModel overseasConfigModel, ChatPictureRequestBody.ChatOverseasPictureParams chatOverseasPictureParams) {
                super(1);
                this.f12830f = overseasConfigModel;
                this.f12831g = chatOverseasPictureParams;
            }

            /* JADX INFO: renamed from: b */
            public final void m11623b(C15935b c15935b) {
                c15935b.getClass();
                AbstractC15934a.m81385e(c15935b, "ak", this.f12830f.getAk(), false, 4, null);
                AbstractC15934a.m81385e(c15935b, "sn", this.f12830f.getSn(), false, 4, null);
                c15935b.m81407A(new Gson().toJson(this.f12831g));
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11623b((C15935b) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(ChatPictureRequestBody chatPictureRequestBody, InterfaceC16571p interfaceC16571p, InterfaceC16567l interfaceC16567l, OverseasConfigModel overseasConfigModel, C2714o c2714o, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12825o = chatPictureRequestBody;
            this.f12826p = interfaceC16571p;
            this.f12827q = interfaceC16567l;
            this.f12828r = overseasConfigModel;
            this.f12829s = c2714o;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((r) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            r rVar = new r(this.f12825o, this.f12826p, this.f12827q, this.f12828r, this.f12829s, interfaceC2014e);
            rVar.f12824n = obj;
            return rVar;
        }

        /* JADX WARN: Code duplicated, block: B:71:0x01e4  */
        /* JADX WARN: Code duplicated, block: B:73:0x01ec  */
        /* JADX WARN: Code duplicated, block: B:76:0x022d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:77:0x022e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x022e -> B:78:0x0231). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r29) {
            /*
                Method dump skipped, instruction units count: 652
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artillery.ctc.C2714o.r.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C2714o() {
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m11596d(C2714o c2714o, InterfaceC20877n0 interfaceC20877n0, String str, String str2, String str3, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = m11597f(c2714o, "ai", null, 2, null);
        }
        return c2714o.m11601e(interfaceC20877n0, str, str2, str3, interfaceC2014e);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ String m11597f(C2714o c2714o, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "png";
        }
        return c2714o.m11602g(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m11599a(ChatPictureRequestBody chatPictureRequestBody, InterfaceC16571p interfaceC16571p, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) throws Throwable {
        o oVar;
        Exception exc;
        if (interfaceC2014e instanceof o) {
            oVar = (o) interfaceC2014e;
            int i10 = oVar.f12799k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f12799k = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(interfaceC2014e);
            }
        } else {
            oVar = new o(interfaceC2014e);
        }
        Object obj = oVar.f12797i;
        Object objM10689f = C2524c.m10689f();
        int i11 = oVar.f12799k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            OverseasConfigModel azureConfig = C2708i.f12386d.m11281a().m11276f().getAzureConfig();
            if (azureConfig.isEmpty()) {
                interfaceC16571p.invoke(C13431b.m71958e(Integer.MAX_VALUE), "");
                return C20221e0.f100007a;
            }
            try {
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                try {
                    p pVar = new p(interfaceC16571p, interfaceC16567l, azureConfig, chatPictureRequestBody, this, null);
                    oVar.f12796h = interfaceC16571p;
                    oVar.f12799k = 1;
                    if (C20842g.m97842g(abstractC20858j0M97804b, pVar, oVar) == objM10689f) {
                        return objM10689f;
                    }
                } catch (Exception e10) {
                    exc = e10;
                    interfaceC16571p = interfaceC16571p;
                    exc.printStackTrace();
                    Integer numM71958e = C13431b.m71958e(-110);
                    String string = StringUtils.getString(R$string.task_generation_failed_please_try_again_later);
                    string.getClass();
                    interfaceC16571p.invoke(numM71958e, string);
                }
            } catch (Exception e11) {
                e = e11;
                exc = e;
                exc.printStackTrace();
                Integer numM71958e2 = C13431b.m71958e(-110);
                String string2 = StringUtils.getString(R$string.task_generation_failed_please_try_again_later);
                string2.getClass();
                interfaceC16571p.invoke(numM71958e2, string2);
                return C20221e0.f100007a;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            interfaceC16571p = (InterfaceC16571p) oVar.f12796h;
            try {
                C20234p.m95621b(obj);
            } catch (Exception e12) {
                e = e12;
                exc = e;
                exc.printStackTrace();
                Integer numM71958e3 = C13431b.m71958e(-110);
                String string3 = StringUtils.getString(R$string.task_generation_failed_please_try_again_later);
                string3.getClass();
                interfaceC16571p.invoke(numM71958e3, string3);
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m11600b(ChatRequestBody chatRequestBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) throws Throwable {
        f fVar;
        Exception exc;
        if (interfaceC2014e instanceof f) {
            fVar = (f) interfaceC2014e;
            int i10 = fVar.f12773k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f12773k = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC2014e);
            }
        } else {
            fVar = new f(interfaceC2014e);
        }
        Object obj = fVar.f12771i;
        Object objM10689f = C2524c.m10689f();
        int i11 = fVar.f12773k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            AbstractC2712m.m11518d("OverseasGPT postChat->参数:" + AbstractC13035l.m70201e(chatRequestBody), null, 1, null);
            OverseasConfigModel azureConfig = C2708i.f12386d.m11281a().m11276f().getAzureConfig();
            if (azureConfig.isEmpty()) {
                interfaceC16567l.invoke("");
                return C20221e0.f100007a;
            }
            try {
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                try {
                    g gVar = new g(chatRequestBody, this, azureConfig, interfaceC16567l, null);
                    fVar.f12770h = interfaceC16567l;
                    fVar.f12773k = 1;
                    if (C20842g.m97842g(abstractC20858j0M97804b, gVar, fVar) == objM10689f) {
                        return objM10689f;
                    }
                } catch (Exception e10) {
                    exc = e10;
                    interfaceC16567l = interfaceC16567l;
                    exc.printStackTrace();
                    interfaceC16567l.invoke("");
                }
            } catch (Exception e11) {
                e = e11;
                exc = e;
                exc.printStackTrace();
                interfaceC16567l.invoke("");
                return C20221e0.f100007a;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            interfaceC16567l = (InterfaceC16567l) fVar.f12770h;
            try {
                C20234p.m95621b(obj);
            } catch (Exception e12) {
                e = e12;
                exc = e;
                exc.printStackTrace();
                interfaceC16567l.invoke("");
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: e */
    public final Object m11601e(InterfaceC20877n0 interfaceC20877n0, String str, String str2, String str3, InterfaceC2014e interfaceC2014e) throws Throwable {
        d dVar;
        File filesDir;
        Object obj;
        String str4;
        String str5 = str3;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f12767m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f12767m = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object obj2 = dVar.f12765k;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f12767m;
        if (i11 == 0) {
            C20234p.m95621b(obj2);
            filesDir = AbstractC13032i.m70189a().getFilesDir();
            C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new c(str2, null, new e(filesDir, str5), null), 2, null));
            dVar.f12762h = str;
            dVar.f12763i = str5;
            dVar.f12764j = filesDir;
            dVar.f12767m = 1;
            Object objMo76751o0 = c14805a.mo76751o0(dVar);
            if (objMo76751o0 == objM10689f) {
                return objM10689f;
            }
            obj = objMo76751o0;
            str4 = str;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            File file = (File) dVar.f12764j;
            String str6 = (String) dVar.f12763i;
            str4 = (String) dVar.f12762h;
            C20234p.m95621b(obj2);
            filesDir = file;
            str5 = str6;
            obj = obj2;
        }
        return new C20232n(str4, filesDir.getAbsolutePath() + File.separatorChar + str5);
    }

    /* JADX INFO: renamed from: g */
    public final String m11602g(String str, String str2) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        return str + '_' + C19606c0.m93824Q(string, "-", "", false, 4, null) + '.' + str2;
    }

    /* JADX INFO: renamed from: i */
    public final void m11603i(NetChatBody netChatBody, IResultCallback iResultCallback) {
        String thread_id;
        ResponseBody responseBodyBody;
        Integer numValueOf = Integer.valueOf(Constant.RESULT_CODE_90001);
        netChatBody.getClass();
        iResultCallback.getClass();
        C20221e0 c20221e0 = null;
        C15935b c15935bM9163f = C2158a.m9163f("/service/botwatch/api/thirdReq", null, new l(C2708i.f12386d.m11281a().m11276f().getAzureConfig(), netChatBody), 2, null);
        C2159b c2159b = C2159b.f9801a;
        c2159b.m9171h();
        C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79896e(String.class));
        Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
        try {
            NetChatBodyResult netChatBodyResult = (NetChatBodyResult) AbstractC13035l.m70199c((String) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute), NetChatBodyResult.class);
            String data = netChatBodyResult.getData();
            if (data == null || data.length() == 0) {
                iResultCallback.onFail(numValueOf, "data is NULL");
                return;
            }
            AbstractC2712m.m11518d("待解析数据:" + netChatBodyResult.getData(), null, 1, null);
            String strM70193a = AbstractC13033j.m70193a(netChatBodyResult.getData());
            AbstractC2712m.m11518d("解析数据:" + strM70193a, null, 1, null);
            ChatOverseasSearchKey chatOverseasSearchKey = (ChatOverseasSearchKey) AbstractC13035l.m70199c(strM70193a, ChatOverseasSearchKey.class);
            if (chatOverseasSearchKey == null) {
                iResultCallback.onFail(90002, "request error");
                return;
            }
            C2591b c2591b = C2591b.f12163a;
            C15935b c15935bM9163f2 = C2158a.m9163f(c2591b.m10959c(chatOverseasSearchKey.getTenantId()), null, new k(chatOverseasSearchKey), 2, null);
            c2159b.m9171h();
            C15938e.m81425d(c15935bM9163f2.m81395k(), C15512k0.m79896e(String.class));
            Response responseExecute2 = c15935bM9163f2.m81394j().newCall(c15935bM9163f2.mo81390f()).execute();
            try {
                NetChatBodyTokenResult netChatBodyTokenResult = (NetChatBodyTokenResult) AbstractC13035l.m70199c((String) C15939f.m81427a(responseExecute2.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute2), NetChatBodyTokenResult.class);
                String access_token = netChatBodyTokenResult.getAccess_token();
                if (access_token == null || access_token.length() == 0) {
                    iResultCallback.onFail(numValueOf, "data is NULL");
                    return;
                }
                C15935b c15935bM9163f3 = C2158a.m9163f(c2591b.m10957a(chatOverseasSearchKey.getResourceName()), null, new j(chatOverseasSearchKey, netChatBodyTokenResult), 2, null);
                c2159b.m9171h();
                C15938e.m81425d(c15935bM9163f3.m81395k(), C15512k0.m79896e(String.class));
                Response responseExecute3 = c15935bM9163f3.m81394j().newCall(c15935bM9163f3.mo81390f()).execute();
                try {
                    NetChatBodyCreatThreadResult netChatBodyCreatThreadResult = (NetChatBodyCreatThreadResult) AbstractC13035l.m70199c((String) C15939f.m81427a(responseExecute3.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute3), NetChatBodyCreatThreadResult.class);
                    String id2 = netChatBodyCreatThreadResult.getId();
                    if (id2 == null || id2.length() == 0) {
                        iResultCallback.onFail(numValueOf, "data is NULL");
                        return;
                    }
                    C15935b c15935bM9163f4 = C2158a.m9163f(c2591b.m10958b(netChatBodyCreatThreadResult.getId(), chatOverseasSearchKey.getResourceName()), null, new i(chatOverseasSearchKey, netChatBodyTokenResult, netChatBody), 2, null);
                    c2159b.m9171h();
                    C15938e.m81425d(c15935bM9163f4.m81395k(), C15512k0.m79896e(String.class));
                    Response responseExecute4 = c15935bM9163f4.m81394j().newCall(c15935bM9163f4.mo81390f()).execute();
                    try {
                        NetChatBodyAddMessageResult netChatBodyAddMessageResult = (NetChatBodyAddMessageResult) AbstractC13035l.m70199c((String) C15939f.m81427a(responseExecute4.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute4), NetChatBodyAddMessageResult.class);
                        String id3 = netChatBodyAddMessageResult.getId();
                        if (id3 == null || id3.length() == 0 || (thread_id = netChatBodyAddMessageResult.getThread_id()) == null || thread_id.length() == 0) {
                            iResultCallback.onFail(numValueOf, "data is NULL");
                            return;
                        }
                        Boolean bool = netChatBody.param.stream;
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                        C15935b c15935bM9163f5 = C2158a.m9163f(c2591b.m10960d(netChatBodyAddMessageResult.getThread_id(), chatOverseasSearchKey.getResourceName()), null, new C13040q(chatOverseasSearchKey.getApiVersion(), netChatBodyTokenResult.getToken_type(), netChatBodyTokenResult.getAccess_token(), chatOverseasSearchKey.getAgentId(), true), 2, null);
                        c2159b.m9171h();
                        C15938e.m81425d(c15935bM9163f5.m81395k(), C15512k0.m79896e(Response.class));
                        Response responseExecute5 = c15935bM9163f5.m81394j().newCall(c15935bM9163f5.mo81390f()).execute();
                        try {
                            Response response = (Response) C15939f.m81427a(responseExecute5.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(Response.class)), responseExecute5);
                            if (response != null && (responseBodyBody = response.body()) != null) {
                                InputStream inputStreamByteStream = responseBodyBody.byteStream();
                                try {
                                    C15113q.m78140c(new BufferedReader(new InputStreamReader(inputStreamByteStream)), new h(zBooleanValue, iResultCallback, netChatBody));
                                    C20221e0 c20221e1 = C20221e0.f100007a;
                                    C15099c.m78093a(inputStreamByteStream, null);
                                    c20221e0 = C20221e0.f100007a;
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        C15099c.m78093a(inputStreamByteStream, th2);
                                        throw th3;
                                    }
                                }
                            }
                            if (c20221e0 == null) {
                                iResultCallback.onFail(90002, "response body is NULL");
                            }
                        } catch (NetException e10) {
                            throw e10;
                        } catch (CancellationException e11) {
                            throw e11;
                        } catch (Throwable th4) {
                            C13028e.m70183a(responseExecute5, "An unexpected error occurred in the converter", th4, 8);
                        }
                    } catch (NetException e12) {
                        throw e12;
                    } catch (CancellationException e13) {
                        throw e13;
                    } catch (Throwable th5) {
                        C13028e.m70183a(responseExecute4, "An unexpected error occurred in the converter", th5, 8);
                    }
                } catch (NetException e14) {
                    throw e14;
                } catch (CancellationException e15) {
                    throw e15;
                } catch (Throwable th6) {
                    C13028e.m70183a(responseExecute3, "An unexpected error occurred in the converter", th6, 8);
                }
            } catch (NetException e16) {
                throw e16;
            } catch (CancellationException e17) {
                throw e17;
            } catch (Throwable th7) {
                C13028e.m70183a(responseExecute2, "An unexpected error occurred in the converter", th7, 8);
            }
        } catch (NetException e18) {
            throw e18;
        } catch (CancellationException e19) {
            throw e19;
        } catch (Throwable th8) {
            C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th8, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m11604j(ChatPictureRequestBody chatPictureRequestBody, InterfaceC16571p interfaceC16571p, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) throws Throwable {
        q qVar;
        Exception exc;
        if (interfaceC2014e instanceof q) {
            qVar = (q) interfaceC2014e;
            int i10 = qVar.f12817k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f12817k = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(interfaceC2014e);
            }
        } else {
            qVar = new q(interfaceC2014e);
        }
        Object obj = qVar.f12815i;
        Object objM10689f = C2524c.m10689f();
        int i11 = qVar.f12817k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            OverseasConfigModel azureConfig = C2708i.f12386d.m11281a().m11276f().getAzureConfig();
            if (azureConfig.isEmpty()) {
                interfaceC16571p.invoke(C13431b.m71958e(Integer.MAX_VALUE), "");
                return C20221e0.f100007a;
            }
            try {
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                try {
                    r rVar = new r(chatPictureRequestBody, interfaceC16571p, interfaceC16567l, azureConfig, this, null);
                    qVar.f12814h = interfaceC16571p;
                    qVar.f12817k = 1;
                    if (C20842g.m97842g(abstractC20858j0M97804b, rVar, qVar) == objM10689f) {
                        return objM10689f;
                    }
                } catch (Exception e10) {
                    exc = e10;
                    interfaceC16571p = interfaceC16571p;
                    exc.printStackTrace();
                    Integer numM71958e = C13431b.m71958e(-110);
                    String string = StringUtils.getString(R$string.task_generation_failed_please_try_again_later);
                    string.getClass();
                    interfaceC16571p.invoke(numM71958e, string);
                }
            } catch (Exception e11) {
                e = e11;
                exc = e;
                exc.printStackTrace();
                Integer numM71958e2 = C13431b.m71958e(-110);
                String string2 = StringUtils.getString(R$string.task_generation_failed_please_try_again_later);
                string2.getClass();
                interfaceC16571p.invoke(numM71958e2, string2);
                return C20221e0.f100007a;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            interfaceC16571p = (InterfaceC16571p) qVar.f12814h;
            try {
                C20234p.m95621b(obj);
            } catch (Exception e12) {
                e = e12;
                exc = e;
                exc.printStackTrace();
                Integer numM71958e3 = C13431b.m71958e(-110);
                String string3 = StringUtils.getString(R$string.task_generation_failed_please_try_again_later);
                string3.getClass();
                interfaceC16571p.invoke(numM71958e3, string3);
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final void m11605k(NetChatBody netChatBody, IResultCallback iResultCallback) {
        C15510j0 c15510j0;
        T tCopy$default;
        ResponseBody responseBodyBody;
        netChatBody.getClass();
        iResultCallback.getClass();
        C2708i.b bVar = C2708i.f12386d;
        OverseasConfigModel azureConfig = bVar.m11281a().m11276f().getAzureConfig();
        String aiSystemPrompt = bVar.m11281a().m11276f().getAiSystemPrompt();
        C15510j0 c15510j1 = new C15510j0();
        if (aiSystemPrompt != null) {
            c15510j0 = c15510j1;
            tCopy$default = NetChatBody.copy$default(netChatBody, null, 0, ChatRequestBody.Oversea.copy$default(netChatBody.param, null, null, null, null, null, null, null, null, null, aiSystemPrompt, 511, null), 3, null);
        } else {
            c15510j0 = c15510j1;
            tCopy$default = netChatBody;
        }
        c15510j0.f83335a = tCopy$default;
        C20221e0 c20221e0 = null;
        C15935b c15935bM9163f = C2158a.m9163f("/service/botwatch/api/thirdReq", null, new n(azureConfig, c15510j0), 2, null);
        C2159b c2159b = C2159b.f9801a;
        c2159b.m9171h();
        C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79896e(String.class));
        Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
        try {
            NetChatBodyResult netChatBodyResult = (NetChatBodyResult) AbstractC13035l.m70199c((String) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute), NetChatBodyResult.class);
            String data = netChatBodyResult.getData();
            if (data == null || data.length() == 0) {
                iResultCallback.onFail(Integer.valueOf(Constant.RESULT_CODE_90001), "data is NULL");
                return;
            }
            AbstractC2712m.m11518d("待解析数据:" + netChatBodyResult.getData(), null, 1, null);
            String strM70193a = AbstractC13033j.m70193a(netChatBodyResult.getData());
            AbstractC2712m.m11518d("解析数据:" + strM70193a, null, 1, null);
            DirectChatBody directChatBody = (DirectChatBody) AbstractC13035l.m70199c(strM70193a, DirectChatBody.class);
            Boolean bool = netChatBody.param.stream;
            String str = "";
            if (!(bool != null ? bool.booleanValue() : false)) {
                directChatBody.getClass();
                String url = directChatBody.getUrl();
                if (url == null) {
                    url = "";
                }
                C15935b c15935bM9163f2 = C2158a.m9163f(url, null, new C13039p(directChatBody), 2, null);
                c2159b.m9171h();
                C15938e.m81425d(c15935bM9163f2.m81395k(), C15512k0.m79896e(String.class));
                Response responseExecute2 = c15935bM9163f2.m81394j().newCall(c15935bM9163f2.mo81390f()).execute();
                try {
                    String str2 = (String) C15939f.m81427a(responseExecute2.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute2);
                    String str3 = str2 == null ? "" : str2;
                    try {
                        JSONObject jSONObject = new JSONObject(C19606c0.m93828U(str3, "data:", false, 2, null) ? C19614g0.m93920m1(C19606c0.m93824Q(str3, "data:", "", false, 4, null)).toString() : C19614g0.m93920m1(str3).toString());
                        String str4 = netChatBody.requestId;
                        if (str4 != null) {
                            str = str4;
                        }
                        jSONObject.put(MapBundleKey.MapObjKey.OBJ_QID, str);
                        iResultCallback.onSuccess(jSONObject.toString());
                        return;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        return;
                    }
                } catch (NetException e11) {
                    throw e11;
                } catch (CancellationException e12) {
                    throw e12;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute2, "An unexpected error occurred in the converter", th2, 8);
                    return;
                }
            }
            directChatBody.getClass();
            String url2 = directChatBody.getUrl();
            C15935b c15935bM9163f3 = C2158a.m9163f(url2 != null ? url2 : "", null, new C13039p(directChatBody), 2, null);
            c2159b.m9171h();
            C15938e.m81425d(c15935bM9163f3.m81395k(), C15512k0.m79896e(Response.class));
            Response responseExecute3 = c15935bM9163f3.m81394j().newCall(c15935bM9163f3.mo81390f()).execute();
            try {
                Response response = (Response) C15939f.m81427a(responseExecute3.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(Response.class)), responseExecute3);
                if (response != null && (responseBodyBody = response.body()) != null) {
                    InputStream inputStreamByteStream = responseBodyBody.byteStream();
                    try {
                        C15113q.m78140c(new BufferedReader(new InputStreamReader(inputStreamByteStream)), new m(iResultCallback, netChatBody));
                        C20221e0 c20221e1 = C20221e0.f100007a;
                        C15099c.m78093a(inputStreamByteStream, null);
                        c20221e0 = C20221e0.f100007a;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            C15099c.m78093a(inputStreamByteStream, th3);
                            throw th4;
                        }
                    }
                }
                if (c20221e0 == null) {
                    iResultCallback.onFail(90002, "response body is NULL");
                }
            } catch (NetException e13) {
                throw e13;
            } catch (CancellationException e14) {
                throw e14;
            } catch (Throwable th5) {
                C13028e.m70183a(responseExecute3, "An unexpected error occurred in the converter", th5, 8);
            }
        } catch (NetException e15) {
            throw e15;
        } catch (CancellationException e16) {
            throw e16;
        } catch (Throwable th6) {
            C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th6, 8);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.o$b */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final C2714o m11607a() {
            return m11608b();
        }

        /* JADX INFO: renamed from: b */
        public final C2714o m11608b() {
            return (C2714o) C2714o.f12755b.getValue();
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C2714o(C15509j c15509j) {
        this();
    }
}
