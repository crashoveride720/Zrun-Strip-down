package com.artillery.wechat.model;

import jp.C15114a;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class LoginUserInfo$$serializer implements InterfaceC16308m0<LoginUserInfo> {
    public static final LoginUserInfo$$serializer INSTANCE;
    private static final InterfaceC15559f descriptor;

    static {
        LoginUserInfo$$serializer loginUserInfo$$serializer = new LoginUserInfo$$serializer();
        INSTANCE = loginUserInfo$$serializer;
        C16285h2 c16285h2 = new C16285h2("com.artillery.wechat.model.LoginUserInfo", loginUserInfo$$serializer, 4);
        c16285h2.m82291n("userName", true);
        c16285h2.m82295t(new C2861xc86d14f5(new String[]{"wxid", "Wxid", "wxId", "userName", "UserName"}));
        c16285h2.m82291n("nickName", true);
        c16285h2.m82295t(new C2861xc86d14f5(new String[]{"nickName", "nickname", "NickName", "remark", "Remark"}));
        c16285h2.m82291n("headImgUrl", true);
        c16285h2.m82295t(new C2861xc86d14f5(new String[]{"headImgUrl", "headUrl", "HeadUrl", "bigHeadImgUrl", "smallHeadImgUrl", "avatarUrl", "AvatarUrl"}));
        c16285h2.m82291n("alias", true);
        descriptor = c16285h2;
    }

    private LoginUserInfo$$serializer() {
    }

    @Override // mp.InterfaceC16308m0
    public final InterfaceC14675b<?>[] childSerializers() {
        C16360x2 c16360x2 = C16360x2.f85588a;
        return new InterfaceC14675b[]{C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2), C15114a.m78173t(c16360x2)};
    }

    @Override // p399ip.InterfaceC14674a
    public final LoginUserInfo deserialize(InterfaceC15834e interfaceC15834e) {
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        interfaceC15834e.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
        String str5 = null;
        if (interfaceC15832cMo80893c.mo80902o()) {
            C16360x2 c16360x2 = C16360x2.f85588a;
            String str6 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, c16360x2, null);
            String str7 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, c16360x2, null);
            String str8 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, c16360x2, null);
            str4 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, c16360x2, null);
            i10 = 15;
            str3 = str8;
            str2 = str7;
            str = str6;
        } else {
            boolean z10 = true;
            int i11 = 0;
            String str9 = null;
            String str10 = null;
            String str11 = null;
            while (z10) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                if (iMo80945g == -1) {
                    z10 = false;
                } else if (iMo80945g == 0) {
                    str5 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 0, C16360x2.f85588a, str5);
                    i11 |= 1;
                } else if (iMo80945g == 1) {
                    str9 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 1, C16360x2.f85588a, str9);
                    i11 |= 2;
                } else if (iMo80945g == 2) {
                    str10 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 2, C16360x2.f85588a, str10);
                    i11 |= 4;
                } else {
                    if (iMo80945g != 3) {
                        C14528d0.m75867a(iMo80945g);
                        return null;
                    }
                    str11 = (String) interfaceC15832cMo80893c.mo80889I(interfaceC15559f, 3, C16360x2.f85588a, str11);
                    i11 |= 8;
                }
            }
            i10 = i11;
            str = str5;
            str2 = str9;
            str3 = str10;
            str4 = str11;
        }
        interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
        return new LoginUserInfo(i10, str, str2, str3, str4, (C16340s2) null);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return descriptor;
    }

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, LoginUserInfo loginUserInfo) {
        interfaceC15835f.getClass();
        loginUserInfo.getClass();
        InterfaceC15559f interfaceC15559f = descriptor;
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
        LoginUserInfo.write$Self$WeChat_release(loginUserInfo, interfaceC15833dMo80921c, interfaceC15559f);
        interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
    }

    @Override // mp.InterfaceC16308m0
    public /* bridge */ /* synthetic */ InterfaceC14675b[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
