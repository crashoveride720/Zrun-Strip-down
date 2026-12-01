package com.artillery.wechat.model;

import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import np.AbstractC16597j;
import np.C16608s;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class LoginCheckData$$serializer implements InterfaceC16308m0<LoginCheckData> {
    public static final LoginCheckData$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        LoginCheckData$$serializer loginCheckData$$serializer = new LoginCheckData$$serializer();
        INSTANCE = loginCheckData$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.LoginCheckData", loginCheckData$$serializer, 9);
        c16285h2.m82291n("status", true);
        c16285h2.m82291n("expiredTime", true);
        c16285h2.m82295t(new C2861xc86d14f5(new String[]{"expiredTime", "ExpiredTime"}));
        c16285h2.m82291n("loginInfo", true);
        c16285h2.m82291n("userInfo", true);
        c16285h2.m82291n("acctSectResp", true);
        c16285h2.m82291n("headImgUrl", true);
        c16285h2.m82291n("url", true);
        c16285h2.m82291n("baseResponse", true);
        c16285h2.m82291n("detail", true);
        descriptor = c16285h2;
    }

    private LoginCheckData$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        InterfaceC14675b<?> interfaceC14675bM78173t = C15114a.m78173t(C16354w0.f85579a);
        InterfaceC14675b<?> interfaceC14675bM78173t2 = C15114a.m78173t(C16608s.f86354a);
        LoginUserInfo$$serializer loginUserInfo$$serializer = LoginUserInfo$$serializer.INSTANCE;
        InterfaceC14675b<?> interfaceC14675bM78173t3 = C15114a.m78173t(loginUserInfo$$serializer);
        InterfaceC14675b<?> interfaceC14675bM78173t4 = C15114a.m78173t(loginUserInfo$$serializer);
        InterfaceC14675b<?> interfaceC14675bM78173t5 = C15114a.m78173t(AcctSectResp$$serializer.INSTANCE);
        C16360x2 c16360x2 = C16360x2.f85588a;
        return new InterfaceC14675b[]{interfaceC14675bM78173t, interfaceC14675bM78173t2, interfaceC14675bM78173t3, interfaceC14675bM78173t4, interfaceC14675bM78173t5, C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2), C15114a.m78173t(BaseResponse$$serializer.INSTANCE), C15114a.m78173t(c16360x2)};
    }

    @Override // p399ip.InterfaceC14674a
    public final LoginCheckData deserialize(InterfaceC15834e interfaceC15834e) {
        int i10;
        BaseResponse baseResponse;
        String str;
        String str2;
        String str3;
        AcctSectResp acctSectResp;
        Integer num;
        AbstractC16597j abstractC16597j;
        LoginUserInfo loginUserInfo;
        LoginUserInfo loginUserInfo2;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        int i11 = 7;
        char c10 = 5;
        Integer num2 = null;
        if (interfaceC15832cMo80893c.mo80902o()) {
            Integer num3 = (Integer) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16354w0.f85579a, null);
            AbstractC16597j abstractC16597j2 = (AbstractC16597j) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16608s.f86354a, null);
            LoginUserInfo$$serializer loginUserInfo$$serializer = LoginUserInfo$$serializer.INSTANCE;
            LoginUserInfo loginUserInfo3 = (LoginUserInfo) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, loginUserInfo$$serializer, null);
            LoginUserInfo loginUserInfo4 = (LoginUserInfo) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, loginUserInfo$$serializer, null);
            AcctSectResp acctSectResp2 = (AcctSectResp) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 4, AcctSectResp$$serializer.INSTANCE, null);
            C16360x2 c16360x2 = C16360x2.f85588a;
            String str4 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 5, c16360x2, null);
            String str5 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 6, c16360x2, null);
            num = num3;
            baseResponse = (BaseResponse) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 7, BaseResponse$$serializer.INSTANCE, null);
            str2 = str5;
            str3 = str4;
            loginUserInfo2 = loginUserInfo4;
            str = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 8, c16360x2, null);
            acctSectResp = acctSectResp2;
            loginUserInfo = loginUserInfo3;
            abstractC16597j = abstractC16597j2;
            i10 = 511;
        } else {
            boolean z10 = true;
            int i12 = 0;
            BaseResponse baseResponse2 = null;
            String str6 = null;
            String str7 = null;
            String str8 = null;
            AcctSectResp acctSectResp3 = null;
            AbstractC16597j abstractC16597j3 = null;
            LoginUserInfo loginUserInfo5 = null;
            LoginUserInfo loginUserInfo6 = null;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                switch (iMo80945g) {
                    case -1:
                        z10 = false;
                        i11 = 7;
                        break;
                    case 0:
                        num2 = (Integer) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16354w0.f85579a, num2);
                        i12 |= 1;
                        i11 = 7;
                        c10 = 5;
                        break;
                    case 1:
                        abstractC16597j3 = (AbstractC16597j) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16608s.f86354a, abstractC16597j3);
                        i12 |= 2;
                        i11 = 7;
                        c10 = 5;
                        break;
                    case 2:
                        loginUserInfo5 = (LoginUserInfo) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, LoginUserInfo$$serializer.INSTANCE, loginUserInfo5);
                        i12 |= 4;
                        i11 = 7;
                        c10 = 5;
                        break;
                    case 3:
                        loginUserInfo6 = (LoginUserInfo) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, LoginUserInfo$$serializer.INSTANCE, loginUserInfo6);
                        i12 |= 8;
                        i11 = 7;
                        c10 = 5;
                        break;
                    case 4:
                        acctSectResp3 = (AcctSectResp) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 4, AcctSectResp$$serializer.INSTANCE, acctSectResp3);
                        i12 |= 16;
                        i11 = 7;
                        c10 = 5;
                        break;
                    case 5:
                        str8 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 5, C16360x2.f85588a, str8);
                        i12 |= 32;
                        c10 = 5;
                        i11 = 7;
                        break;
                    case 6:
                        str7 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 6, C16360x2.f85588a, str7);
                        i12 |= 64;
                        c10 = 5;
                        break;
                    case 7:
                        baseResponse2 = (BaseResponse) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, i11, BaseResponse$$serializer.INSTANCE, baseResponse2);
                        i12 |= 128;
                        c10 = 5;
                        break;
                    case 8:
                        str6 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 8, C16360x2.f85588a, str6);
                        i12 |= 256;
                        c10 = 5;
                        break;
                    default:
                        C14528d0.m75867a(iMo80945g);
                        return null;
                }
            }
            i10 = i12;
            baseResponse = baseResponse2;
            str = str6;
            str2 = str7;
            str3 = str8;
            acctSectResp = acctSectResp3;
            num = num2;
            abstractC16597j = abstractC16597j3;
            loginUserInfo = loginUserInfo5;
            loginUserInfo2 = loginUserInfo6;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new LoginCheckData(i10, num, abstractC16597j, loginUserInfo, loginUserInfo2, acctSectResp, str3, str2, baseResponse, str, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, LoginCheckData loginCheckData) {
        interfaceC15835f.getClass();
        loginCheckData.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        LoginCheckData.write$Self$WeChat_release(loginCheckData, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
