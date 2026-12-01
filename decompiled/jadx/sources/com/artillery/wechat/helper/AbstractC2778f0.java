package com.artillery.wechat.helper;

import com.artillery.wechat.model.CheckOnlineLoginInfo;
import com.artillery.wechat.model.CheckOnlineResult;
import com.artillery.wechat.model.UserWxInfo;
import com.artillery.wechat.model.WxLoginRecord;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import p687vo.C19614g0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.artillery.wechat.helper.f0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2778f0 {
    /* JADX INFO: renamed from: a */
    public static final C2776e0 m12236a(CheckOnlineResult checkOnlineResult, String str) {
        String wxid;
        checkOnlineResult.getClass();
        str.getClass();
        Boolean boolOnlineState = checkOnlineResult.onlineState();
        Boolean bool = Boolean.TRUE;
        if (!C15526s.m79938b(boolOnlineState, bool)) {
            return new C2776e0(boolOnlineState, null, 2, null);
        }
        CheckOnlineLoginInfo loginInfo = checkOnlineResult.getLoginInfo();
        if (loginInfo == null) {
            return new C2776e0(bool, null, 2, null);
        }
        String appId = loginInfo.getAppId();
        if (appId == null) {
            appId = "";
        }
        String string = C19614g0.m93920m1(appId).toString();
        if (string.length() <= 0 || C15526s.m79938b(string, C19614g0.m93920m1(str).toString())) {
            return (string.length() == 0 || (wxid = loginInfo.getWxid()) == null || C19614g0.m93923o0(wxid)) ? new C2776e0(bool, null, 2, null) : new C2776e0(bool, CheckOnlineLoginInfo.copy$default(loginInfo, string, C19614g0.m93920m1(loginInfo.getWxid()).toString(), null, null, 12, null));
        }
        return new C2776e0(null, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX INFO: renamed from: a */
    public static final UserWxInfo m12238a(String str, String str2, UserWxInfo userWxInfo) {
        String str3;
        Object next;
        str.getClass();
        str2.getClass();
        userWxInfo.getClass();
        Iterator it = AbstractC2799q.m12388f().iterator();
        while (true) {
            str3 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            WxLoginRecord wxLoginRecord = (WxLoginRecord) next;
            if (C15526s.m79938b(wxLoginRecord.appId, str) && C15526s.m79938b(wxLoginRecord.wxid, str2)) {
                break;
            }
        }
        WxLoginRecord wxLoginRecord2 = (WxLoginRecord) next;
        String headImgUrl = userWxInfo.getHeadImgUrl();
        if (headImgUrl != null) {
            if (C19614g0.m93923o0(headImgUrl)) {
                headImgUrl = null;
            }
            if (headImgUrl == null) {
                if (wxLoginRecord2 != null) {
                    headImgUrl = wxLoginRecord2.headUrl;
                } else {
                    headImgUrl = null;
                }
            }
        } else if (wxLoginRecord2 != null) {
            headImgUrl = wxLoginRecord2.headUrl;
        } else {
            headImgUrl = null;
        }
        String nickName = userWxInfo.getNickName();
        if (nickName != null) {
            if (C19614g0.m93923o0(nickName)) {
                nickName = null;
            }
            if (nickName != null) {
                str3 = nickName;
            } else if (wxLoginRecord2 != null) {
                str3 = wxLoginRecord2.nickName;
            }
        } else if (wxLoginRecord2 != null) {
            str3 = wxLoginRecord2.nickName;
        }
        UserWxInfo userWxInfo2 = new UserWxInfo(headImgUrl, str3);
        String nickName2 = userWxInfo2.getNickName();
        String str4 = nickName2 == null ? "" : nickName2;
        String headImgUrl2 = userWxInfo2.getHeadImgUrl();
        AbstractC2799q.m12374a(new WxLoginRecord(str2, str, str4, headImgUrl2 == null ? "" : headImgUrl2, true));
        return userWxInfo2;
    }

    /* JADX INFO: renamed from: a */
    public static final UserWxInfo m12237a(String str, CheckOnlineLoginInfo checkOnlineLoginInfo) {
        String wxid;
        str.getClass();
        if (checkOnlineLoginInfo == null || !C15526s.m79938b(checkOnlineLoginInfo.getAppId(), str) || (wxid = checkOnlineLoginInfo.getWxid()) == null || C19614g0.m93923o0(wxid) || !C15526s.m79938b(AbstractC2799q.m12384d(), str)) {
            return null;
        }
        String wxid2 = checkOnlineLoginInfo.getWxid();
        List<String> listM97728o = C20803r.m97728o(AbstractC2799q.m12396j(), AbstractC2799q.m12398k(str));
        if (!(listM97728o instanceof Collection) || !listM97728o.isEmpty()) {
            for (String str2 : listM97728o) {
                if (!C19614g0.m93923o0(str2) && !C15526s.m79938b(str2, wxid2)) {
                    return null;
                }
            }
        }
        AbstractC2799q.m12377b().m76686i("wx_id", wxid2);
        AbstractC2799q.m12375a(str, wxid2);
        return m12238a(str, wxid2, checkOnlineLoginInfo.toUserWxInfo$WeChat_release());
    }
}
