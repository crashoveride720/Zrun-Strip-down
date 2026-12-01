package com.artillery.wechat.helper;

import ao.C1301a;
import com.artillery.wechat.exts.SerializationExtsKt;
import com.artillery.wechat.model.DataStr;
import com.artillery.wechat.model.MessageSyncData;
import com.artillery.wechat.model.MessageSyncResult;
import com.artillery.wechat.model.MsgData;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16590f0;
import np.C16601l;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19626o;
import p687vo.InterfaceC19621k;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.artillery.wechat.helper.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2777f {

    /* JADX INFO: renamed from: com.artillery.wechat.helper.f$a */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Long l10 = 0L;
            Long createTime = ((MsgData) obj).getCreateTime();
            if (createTime == null) {
                createTime = l10;
            }
            Long createTime2 = ((MsgData) obj2).getCreateTime();
            return C1301a.m6936a(createTime, createTime2 != null ? createTime2 : 0L);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.f$b */
    public static final class b implements Comparator {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Comparator f13367a;

        public b(Comparator comparator) {
            this.f13367a = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Long l10 = 0L;
            int iCompare = this.f13367a.compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            Long msgSeq = ((MsgData) obj).getMsgSeq();
            if (msgSeq == null) {
                msgSeq = l10;
            }
            Long msgSeq2 = ((MsgData) obj2).getMsgSeq();
            return C1301a.m6936a(msgSeq, msgSeq2 != null ? msgSeq2 : 0L);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C2779g m12231a(MsgData msgData) {
        Object next;
        List<String> listMo93945b;
        String str;
        Integer msgType = msgData.getMsgType();
        if (msgType == null || msgType.intValue() != 10000) {
            Integer msgType2 = msgData.getMsgType();
            if (msgType2 == null || msgType2.intValue() != 60000) {
                return null;
            }
            DataStr content = msgData.getContent();
            String string = content != null ? content.getString() : null;
            C16590f0 c16590f0M12235a = m12235a(string != null ? string : "");
            String strM12233a = m12233a(msgData.getEventType());
            if (strM12233a.length() == 0) {
                strM12233a = m12232a(c16590f0M12235a, "EventType", "eventType");
            }
            if (!C15526s.m79938b(strM12233a, "ModContacts")) {
                return null;
            }
            String strM12233a2 = m12233a(msgData.getUserName());
            if (strM12233a2.length() == 0) {
                strM12233a2 = m12232a(c16590f0M12235a, "UserName", "userName");
            }
            String str2 = strM12233a2;
            if (str2.length() == 0) {
                return null;
            }
            String strM12233a3 = m12233a(msgData.getNickName());
            if (strM12233a3.length() == 0) {
                strM12233a3 = m12232a(c16590f0M12235a, "NickName", "nickName");
            }
            return new C2779g(str2, strM12233a3.length() > 0 ? strM12233a3 : null, msgData.getCreateTime(), msgData.getMsgSeq(), false, 16, null);
        }
        DataStr fromUserName = msgData.getFromUserName();
        String string2 = fromUserName != null ? fromUserName.getString() : null;
        DataStr toUserName = msgData.getToUserName();
        Iterator it = C20803r.m97728o(string2, toUserName != null ? toUserName.getString() : null).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str3 = (String) next;
            if (str3 != null && C19606c0.m93814G(str3, "@chatroom", false, 2, null)) {
                break;
            }
        }
        String str4 = (String) next;
        if (str4 == null) {
            return null;
        }
        DataStr content2 = msgData.getContent();
        String string3 = content2 != null ? content2.getString() : null;
        InterfaceC19621k interfaceC19621kM93974f = new C19626o("^.+修改群名为[“\"]([^\"”]+)[”\"]$").m93974f(string3 != null ? string3 : "");
        if (interfaceC19621kM93974f == null || (listMo93945b = interfaceC19621kM93974f.mo93945b()) == null || (str = listMo93945b.get(1)) == null) {
            return null;
        }
        return new C2779g(str4, str, msgData.getCreateTime(), msgData.getMsgSeq(), true);
    }

    /* JADX INFO: renamed from: a */
    public static final List m12234a(MessageSyncResult messageSyncResult) {
        messageSyncResult.getClass();
        MessageSyncData data = messageSyncResult.getData();
        List<MsgData> addMsgs = data != null ? data.getAddMsgs() : null;
        if (addMsgs == null) {
            addMsgs = C20803r.m97725l();
        }
        List listM97555u0 = C20771a0.m97555u0(addMsgs, new b(new a()));
        ArrayList arrayList = new ArrayList();
        Iterator it = listM97555u0.iterator();
        while (it.hasNext()) {
            C2779g c2779gM12231a = m12231a((MsgData) it.next());
            if (c2779gM12231a != null) {
                arrayList.add(c2779gM12231a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static final C16590f0 m12235a(String str) {
        Object objM95611b;
        try {
            C20233o.a aVar = C20233o.f100018b;
            AbstractC16597j abstractC16597jM83168f = SerializationExtsKt.getDefaultJson().m83168f(str);
            objM95611b = C20233o.m95611b(abstractC16597jM83168f instanceof C16590f0 ? (C16590f0) abstractC16597jM83168f : null);
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        C16590f0 c16590f0 = (C16590f0) (C20233o.m95616g(objM95611b) ? null : objM95611b);
        return c16590f0 == null ? new C16590f0(C20795m0.m97642h()) : c16590f0;
    }

    /* JADX INFO: renamed from: a */
    public static final String m12232a(C16590f0 c16590f0, String... strArr) {
        for (String str : strArr) {
            String strM12233a = m12233a((AbstractC16597j) c16590f0.get(str));
            if (strM12233a.length() > 0) {
                return strM12233a;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static final String m12233a(AbstractC16597j abstractC16597j) {
        if (!(abstractC16597j instanceof AbstractC16596i0)) {
            return abstractC16597j instanceof C16590f0 ? m12233a((AbstractC16597j) ((C16590f0) abstractC16597j).get("string")) : "";
        }
        String strM83234g = C16601l.m83234g((AbstractC16596i0) abstractC16597j);
        if (strM83234g == null) {
            strM83234g = "";
        }
        String string = C19614g0.m93920m1(strM83234g).toString();
        if (C15526s.m79938b(string, "null")) {
            string = null;
        }
        return string == null ? "" : string;
    }
}
