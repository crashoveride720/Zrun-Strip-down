package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.baidumap.MapDuMixParams;
import com.baidu.p055ar.baidumap.bean.CommandDate;
import com.baidu.p055ar.baidumap.bean.CommandType;
import com.baidu.p055ar.baidumap.bean.NavigationRes;
import com.baidu.p055ar.baidumap.bean.VpasArrow;
import com.baidu.p055ar.baidumap.bean.VpasDestination;
import com.baidu.p055ar.baidumap.bean.VpasResource;
import com.baidu.p055ar.content.ContentCloud;
import com.baidu.p055ar.content.IARCaseInfo;
import com.baidu.p055ar.content.IRequestCallback;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;
import com.baidu.p055ar.ihttp.IProgressCallback;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.bz */
/* JADX INFO: loaded from: classes.dex */
public class C3005bz {

    /* JADX INFO: renamed from: lF */
    private DuMixController f14367lF;

    /* JADX INFO: renamed from: p */
    private MapDuMixParams f14368p;

    /* JADX INFO: renamed from: com.baidu.ar.bz$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* JADX INFO: renamed from: lI */
        static final /* synthetic */ int[] f14374lI;

        static {
            int[] iArr = new int[CommandType.values().length];
            f14374lI = iArr;
            try {
                iArr[CommandType.VPAS_DRAW_ARROW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14374lI[CommandType.VPAS_REMOVE_ARROW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14374lI[CommandType.VPAS_DESTINATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C3005bz(DuMixController duMixController, MapDuMixParams mapDuMixParams) {
        this.f14367lF = duMixController;
        this.f14368p = mapDuMixParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13228a(List<NavigationRes> list, Context context) {
        if (list == null || list.size() <= 0) {
            return;
        }
        ContentCloud contentCloud = new ContentCloud(context);
        Iterator<NavigationRes> it = list.iterator();
        while (it.hasNext()) {
            contentCloud.downloadCase(it.next().getArkey(), new IRequestCallback<IARCaseInfo>() { // from class: com.baidu.ar.bz.2
                @Override // com.baidu.p055ar.content.IRequestCallback
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onResponse(IARCaseInfo iARCaseInfo) {
                }

                @Override // com.baidu.p055ar.content.IRequestCallback
                public void onFail(int i10, String str) {
                }
            }, new IProgressCallback() { // from class: com.baidu.ar.bz.3
                @Override // com.baidu.p055ar.ihttp.IProgressCallback
                public void onProgress(int i10, int i11) {
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public void m13233b(VpasArrow vpasArrow) {
    }

    public void doCommand(CommandType commandType, CommandDate commandDate) {
        int i10 = AnonymousClass5.f14374lI[commandType.ordinal()];
        if (i10 == 1) {
            m13230a((VpasArrow) commandDate);
        } else if (i10 == 2) {
            m13233b((VpasArrow) commandDate);
        } else {
            if (i10 != 3) {
                return;
            }
            m13231a((VpasDestination) commandDate);
        }
    }

    public void release() {
        this.f14367lF = null;
    }

    /* JADX INFO: renamed from: a */
    public void m13230a(VpasArrow vpasArrow) {
    }

    /* JADX INFO: renamed from: a */
    public void m13231a(VpasDestination vpasDestination) {
    }

    /* JADX INFO: renamed from: a */
    public void m13232a(String str, final InterfaceC3008ca interfaceC3008ca) {
        if (HttpFactory.newRequest() != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("session_id", str);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            C3354ni.m14788a(C3281kw.m14535hA(), jSONObject, new InterfaceC3120fa() { // from class: com.baidu.ar.bz.4
                @Override // com.baidu.p055ar.InterfaceC3120fa
                /* JADX INFO: renamed from: a */
                public void mo13235a(IHttpResponse iHttpResponse) {
                    VpasResource vpasResourceM13324R;
                    InterfaceC3008ca interfaceC3008ca2;
                    try {
                        try {
                            vpasResourceM13324R = C3024cc.m13324R(iHttpResponse.getContent());
                        } catch (Exception unused) {
                            C3264kf.m14458b("MapBusiness", "getVpasRes onResponse() parse() error!!!");
                            vpasResourceM13324R = null;
                        }
                        if (vpasResourceM13324R == null || (interfaceC3008ca2 = interfaceC3008ca) == null) {
                            return;
                        }
                        interfaceC3008ca2.mo13104a(true, "success", vpasResourceM13324R);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        C3264kf.m14458b("MapBusiness", "getVpasRes request() fail!!!");
                        InterfaceC3008ca interfaceC3008ca3 = interfaceC3008ca;
                        if (interfaceC3008ca3 != null) {
                            interfaceC3008ca3.mo13104a(false, e11.getMessage(), null);
                        }
                    }
                }

                @Override // com.baidu.p055ar.InterfaceC3120fa
                /* JADX INFO: renamed from: a */
                public void mo13234a(HttpException httpException) {
                    httpException.printStackTrace();
                    C3264kf.m14458b("MapBusiness", "getVpasRes request() fail!!!");
                    InterfaceC3008ca interfaceC3008ca2 = interfaceC3008ca;
                    if (interfaceC3008ca2 != null) {
                        interfaceC3008ca2.mo13104a(false, httpException.getMessage(), null);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13229a(final Context context, String str, InterfaceC3008ca interfaceC3008ca) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("building_id", str);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        iHttpRequestNewRequest.setMethod("POST").setUrl(C3281kw.m14552hz()).setBody(jSONObject);
        iHttpRequestNewRequest.enqueue(new InterfaceC3120fa() { // from class: com.baidu.ar.bz.1
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                List<NavigationRes> listM13322P;
                if (!iHttpResponse.isSuccess()) {
                    C3264kf.m14458b("MapBusiness", "getNavigationRes onResponse() fail!!!");
                    return;
                }
                try {
                    listM13322P = C3024cc.m13322P(iHttpResponse.getContent());
                } catch (Exception unused) {
                    C3264kf.m14458b("MapBusiness", "getNavigationRes onResponse() parse() error!!!");
                    listM13322P = null;
                }
                C3005bz.this.m13228a(listM13322P, context);
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                C3264kf.m14458b("MapBusiness", "getNavigationRes request() fail!!!");
            }
        });
    }
}
