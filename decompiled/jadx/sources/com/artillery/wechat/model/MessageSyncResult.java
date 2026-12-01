package com.artillery.wechat.model;

import ao.C1301a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16287i;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import np.InterfaceC16580a0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p765yn.C20771a0;
import p765yn.C20781f0;
import p765yn.C20803r;
import p765yn.C20804s;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC14683j
public final class MessageSyncResult {
    public static final Companion Companion = new Companion(null);
    private final Integer Code;
    private final MessageSyncData Data;
    private final String Message;
    private final Boolean Success;

    public /* synthetic */ MessageSyncResult(int i10, Integer num, Boolean bool, String str, MessageSyncData messageSyncData, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.Code = null;
        } else {
            this.Code = num;
        }
        if ((i10 & 2) == 0) {
            this.Success = null;
        } else {
            this.Success = bool;
        }
        if ((i10 & 4) == 0) {
            this.Message = null;
        } else {
            this.Message = str;
        }
        if ((i10 & 8) == 0) {
            this.Data = null;
        } else {
            this.Data = messageSyncData;
        }
    }

    public static /* synthetic */ MessageSyncResult copy$default(MessageSyncResult messageSyncResult, Integer num, Boolean bool, String str, MessageSyncData messageSyncData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = messageSyncResult.Code;
        }
        if ((i10 & 2) != 0) {
            bool = messageSyncResult.Success;
        }
        if ((i10 & 4) != 0) {
            str = messageSyncResult.Message;
        }
        if ((i10 & 8) != 0) {
            messageSyncData = messageSyncResult.Data;
        }
        return messageSyncResult.copy(num, bool, str, messageSyncData);
    }

    @InterfaceC16580a0(names = {"msg", "message"})
    public static /* synthetic */ void getMessage$annotations() {
    }

    public static final /* synthetic */ void write$Self$WeChat_release(MessageSyncResult messageSyncResult, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || messageSyncResult.Code != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16354w0.f85579a, messageSyncResult.Code);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || messageSyncResult.Success != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16287i.f85485a, messageSyncResult.Success);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || messageSyncResult.Message != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, messageSyncResult.Message);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && messageSyncResult.Data == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 3, MessageSyncData$$serializer.INSTANCE, messageSyncResult.Data);
    }

    public final Integer component1() {
        return this.Code;
    }

    public final Boolean component2() {
        return this.Success;
    }

    public final String component3() {
        return this.Message;
    }

    public final MessageSyncData component4() {
        return this.Data;
    }

    public final MessageSyncResult copy(Integer num, Boolean bool, String str, MessageSyncData messageSyncData) {
        return new MessageSyncResult(num, bool, str, messageSyncData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageSyncResult)) {
            return false;
        }
        MessageSyncResult messageSyncResult = (MessageSyncResult) obj;
        return C15526s.m79938b(this.Code, messageSyncResult.Code) && C15526s.m79938b(this.Success, messageSyncResult.Success) && C15526s.m79938b(this.Message, messageSyncResult.Message) && C15526s.m79938b(this.Data, messageSyncResult.Data);
    }

    public final Integer getCode() {
        return this.Code;
    }

    public final MessageSyncData getData() {
        return this.Data;
    }

    public final String getMessage() {
        return this.Message;
    }

    public final Boolean getSuccess() {
        return this.Success;
    }

    public int hashCode() {
        Integer num = this.Code;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.Success;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.Message;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        MessageSyncData messageSyncData = this.Data;
        return iHashCode3 + (messageSyncData != null ? messageSyncData.hashCode() : 0);
    }

    public final boolean isNewMessage() {
        MessageSyncData messageSyncData = this.Data;
        List<MsgData> addMsgs = messageSyncData != null ? messageSyncData.getAddMsgs() : null;
        return !(addMsgs == null || addMsgs.isEmpty());
    }

    public final boolean isRealSuccess() {
        return isSucceed() && isNewMessage();
    }

    public final boolean isSucceed() {
        Integer num = this.Code;
        return num != null && num.intValue() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:119:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:127:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:131:0x0208  */
    /* JADX WARN: Code duplicated, block: B:134:0x0210  */
    /* JADX WARN: Code duplicated, block: B:135:0x0215  */
    /* JADX WARN: Code duplicated, block: B:138:0x021c  */
    /* JADX WARN: Code duplicated, block: B:142:0x0228  */
    /* JADX WARN: Code duplicated, block: B:71:0x0133  */
    public final List<WxMessage> queryMessageList(String str) {
        int i10;
        boolean z10;
        String strExtractSenderId;
        String pushContent;
        String pushContent2;
        String str2;
        String strExtractSenderDisplayName;
        MessageType.Document document;
        String str3;
        DataStr content;
        String string;
        String str4;
        DataStr content2;
        String string2;
        String str5;
        String documentName;
        MessageSyncData messageSyncData = this.Data;
        String str6 = null;
        List<MsgData> addMsgs = messageSyncData != null ? messageSyncData.getAddMsgs() : null;
        if (addMsgs == null) {
            addMsgs = C20803r.m97725l();
        }
        Iterable iterableM97520I0 = C20771a0.m97520I0(addMsgs);
        final Comparator comparator = new Comparator() { // from class: com.artillery.wechat.model.MessageSyncResult$queryMessageList$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                Long l10 = 0L;
                Long createTime = ((MsgData) ((C20781f0) t10).m97594b()).getCreateTime();
                if (createTime == null) {
                    createTime = l10;
                }
                Long createTime2 = ((MsgData) ((C20781f0) t11).m97594b()).getCreateTime();
                return C1301a.m6936a(createTime, createTime2 != null ? createTime2 : 0L);
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.artillery.wechat.model.MessageSyncResult$queryMessageList$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                Long l10 = 0L;
                int iCompare = comparator.compare(t10, t11);
                if (iCompare != 0) {
                    return iCompare;
                }
                Long msgSeq = ((MsgData) ((C20781f0) t10).m97594b()).getMsgSeq();
                if (msgSeq == null) {
                    msgSeq = l10;
                }
                Long msgSeq2 = ((MsgData) ((C20781f0) t11).m97594b()).getMsgSeq();
                return C1301a.m6936a(msgSeq, msgSeq2 != null ? msgSeq2 : 0L);
            }
        };
        List listM97555u0 = C20771a0.m97555u0(iterableM97520I0, new Comparator() { // from class: com.artillery.wechat.model.MessageSyncResult$queryMessageList$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                int iCompare = comparator2.compare(t10, t11);
                return iCompare != 0 ? iCompare : C1301a.m6936a(Integer.valueOf(((C20781f0) t10).m97593a()), Integer.valueOf(((C20781f0) t11).m97593a()));
            }
        });
        ArrayList arrayList = new ArrayList(C20804s.m97735v(listM97555u0, 10));
        Iterator it = listM97555u0.iterator();
        while (it.hasNext()) {
            arrayList.add((MsgData) ((C20781f0) it.next()).m97594b());
        }
        ArrayList<MsgData> arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            i10 = 2;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            MsgData msgData = (MsgData) next;
            if (!C15526s.m79938b(MessageType.Companion.m12555of(msgData.getMsgType()), MessageType.UNKNOWN.INSTANCE) && msgData.getMsgSeq() != null) {
                String pushContent3 = msgData.getPushContent();
                if (pushContent3 == null || pushContent3.length() == 0) {
                    DataStr content3 = msgData.getContent();
                    String strOrEmpty = content3 != null ? content3.orEmpty() : null;
                    if (strOrEmpty == null || strOrEmpty.length() == 0) {
                    }
                }
                Integer msgType = msgData.getMsgType();
                int type = MessageType.Document.INSTANCE.getType();
                if (msgType != null && msgType.intValue() == type) {
                    DataStr content4 = msgData.getContent();
                    String string3 = content4 != null ? content4.getString() : null;
                    if (!C19614g0.m93895a0(string3 != null ? string3 : "", "<overwrite_newmsgid>", false, 2, null)) {
                    }
                }
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(C20804s.m97735v(arrayList2, 10));
        for (MsgData msgData2 : arrayList2) {
            MessageType messageTypeM12555of = MessageType.Companion.m12555of(msgData2.getMsgType());
            DataStr fromUserName = msgData2.getFromUserName();
            String strOrEmpty2 = fromUserName != null ? fromUserName.orEmpty() : str6;
            DataStr toUserName = msgData2.getToUserName();
            String strOrEmpty3 = toUserName != null ? toUserName.orEmpty() : str6;
            boolean zM79938b = C15526s.m79938b(strOrEmpty2, str);
            if (C19606c0.m93814G(strOrEmpty2 == null ? "" : strOrEmpty2, "@chatroom", false, i10, str6)) {
                z10 = true;
            } else if (C19606c0.m93814G(strOrEmpty3 == null ? "" : strOrEmpty3, "@chatroom", false, i10, str6)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 || zM79938b) {
                strExtractSenderId = str6;
            } else {
                DataStr content5 = msgData2.getContent();
                strExtractSenderId = ResultKt.extractSenderId(content5 != null ? content5.getString() : str6);
            }
            DataStr content6 = msgData2.getContent();
            if (content6 == null || (pushContent = content6.getString()) == null) {
                pushContent = msgData2.getPushContent();
            }
            WxMessageMetadata wxMessageMetadata = WxMessageMetadataKt.parseWxMessageMetadata(messageTypeM12555of, pushContent);
            DataStr content7 = msgData2.getContent();
            if (content7 == null || (pushContent2 = content7.getString()) == null) {
                pushContent2 = msgData2.getPushContent();
            }
            String strMessageDisplayText = ResultKt.messageDisplayText(messageTypeM12555of, pushContent2, strExtractSenderId);
            DataStr content8 = msgData2.getContent();
            Long msgSeq = msgData2.getMsgSeq();
            int type2 = (zM79938b ? ReceiveType.Send.INSTANCE : ReceiveType.Receive.INSTANCE).getType();
            int type3 = messageTypeM12555of.getType();
            Long newMsgId = msgData2.getNewMsgId();
            if (zM79938b) {
                strExtractSenderId = str;
            } else {
                if (z10) {
                    if (strExtractSenderId == null) {
                        str2 = null;
                        if (strOrEmpty2 == null || C19606c0.m93814G(strOrEmpty2, "@chatroom", false, i10, null)) {
                            strExtractSenderId = null;
                        }
                    }
                    if (zM79938b) {
                        strExtractSenderDisplayName = str2;
                    } else {
                        strExtractSenderDisplayName = ResultKt.extractSenderDisplayName(msgData2.getPushContent());
                    }
                    String messageKind = wxMessageMetadata.getMessageKind();
                    document = MessageType.Document.INSTANCE;
                    if (C15526s.m79938b(messageTypeM12555of, document)) {
                        documentName = wxMessageMetadata.getDocumentName();
                        if (documentName == null) {
                            str3 = "";
                        } else {
                            str3 = documentName;
                        }
                    } else {
                        str3 = str2;
                    }
                    Integer appMsgType = wxMessageMetadata.getAppMsgType();
                    String appMsgTitle = wxMessageMetadata.getAppMsgTitle();
                    String appMsgDescription = wxMessageMetadata.getAppMsgDescription();
                    WxRedPacketInfo redPacket = wxMessageMetadata.getRedPacket();
                    WxTransferInfo transfer = wxMessageMetadata.getTransfer();
                    WxLocationInfo location = wxMessageMetadata.getLocation();
                    content = msgData2.getContent();
                    if (content != null) {
                        string = content.getString();
                    } else {
                        string = str2;
                    }
                    if (!C15526s.m79938b(messageTypeM12555of, document) || C15526s.m79938b(messageTypeM12555of, MessageType.Location.INSTANCE)) {
                        str4 = string;
                    } else {
                        str4 = str2;
                    }
                    content2 = msgData2.getContent();
                    if (content2 != null) {
                        string2 = content2.getString();
                    } else {
                        string2 = str2;
                    }
                    if (!C15526s.m79938b(messageTypeM12555of, document) || C15526s.m79938b(messageTypeM12555of, MessageType.Location.INSTANCE)) {
                        str5 = string2;
                    } else {
                        str5 = str2;
                    }
                    str6 = str2;
                    arrayList3.add(new WxMessage(strMessageDisplayText, msgSeq, Integer.valueOf(type2), Integer.valueOf(type3), strOrEmpty2, strOrEmpty3, (Boolean) null, content8, newMsgId, strExtractSenderId, strExtractSenderDisplayName, (String) null, (String) null, messageKind, str3, appMsgType, appMsgTitle, appMsgDescription, redPacket, transfer, location, str4, str5, msgData2.getCreateTime(), (String) null, (String) null, (String) null, (String) null, 251664448, (C15509j) null));
                    i10 = 2;
                } else {
                    str2 = null;
                }
                strExtractSenderId = strOrEmpty2;
                if (zM79938b) {
                    strExtractSenderDisplayName = str2;
                } else {
                    strExtractSenderDisplayName = ResultKt.extractSenderDisplayName(msgData2.getPushContent());
                }
                String messageKind2 = wxMessageMetadata.getMessageKind();
                document = MessageType.Document.INSTANCE;
                if (C15526s.m79938b(messageTypeM12555of, document)) {
                    documentName = wxMessageMetadata.getDocumentName();
                    if (documentName == null) {
                        str3 = "";
                    } else {
                        str3 = documentName;
                    }
                } else {
                    str3 = str2;
                }
                Integer appMsgType2 = wxMessageMetadata.getAppMsgType();
                String appMsgTitle2 = wxMessageMetadata.getAppMsgTitle();
                String appMsgDescription2 = wxMessageMetadata.getAppMsgDescription();
                WxRedPacketInfo redPacket2 = wxMessageMetadata.getRedPacket();
                WxTransferInfo transfer2 = wxMessageMetadata.getTransfer();
                WxLocationInfo location2 = wxMessageMetadata.getLocation();
                content = msgData2.getContent();
                if (content != null) {
                    string = content.getString();
                } else {
                    string = str2;
                }
                if (C15526s.m79938b(messageTypeM12555of, document)) {
                    str4 = string;
                } else {
                    str4 = string;
                }
                content2 = msgData2.getContent();
                if (content2 != null) {
                    string2 = content2.getString();
                } else {
                    string2 = str2;
                }
                if (C15526s.m79938b(messageTypeM12555of, document)) {
                    str5 = string2;
                } else {
                    str5 = string2;
                }
                str6 = str2;
                arrayList3.add(new WxMessage(strMessageDisplayText, msgSeq, Integer.valueOf(type2), Integer.valueOf(type3), strOrEmpty2, strOrEmpty3, (Boolean) null, content8, newMsgId, strExtractSenderId, strExtractSenderDisplayName, (String) null, (String) null, messageKind2, str3, appMsgType2, appMsgTitle2, appMsgDescription2, redPacket2, transfer2, location2, str4, str5, msgData2.getCreateTime(), (String) null, (String) null, (String) null, (String) null, 251664448, (C15509j) null));
                i10 = 2;
            }
            str2 = null;
            if (zM79938b) {
                strExtractSenderDisplayName = str2;
            } else {
                strExtractSenderDisplayName = ResultKt.extractSenderDisplayName(msgData2.getPushContent());
            }
            String messageKind3 = wxMessageMetadata.getMessageKind();
            document = MessageType.Document.INSTANCE;
            if (C15526s.m79938b(messageTypeM12555of, document)) {
                documentName = wxMessageMetadata.getDocumentName();
                if (documentName == null) {
                    str3 = "";
                } else {
                    str3 = documentName;
                }
            } else {
                str3 = str2;
            }
            Integer appMsgType3 = wxMessageMetadata.getAppMsgType();
            String appMsgTitle3 = wxMessageMetadata.getAppMsgTitle();
            String appMsgDescription3 = wxMessageMetadata.getAppMsgDescription();
            WxRedPacketInfo redPacket3 = wxMessageMetadata.getRedPacket();
            WxTransferInfo transfer3 = wxMessageMetadata.getTransfer();
            WxLocationInfo location3 = wxMessageMetadata.getLocation();
            content = msgData2.getContent();
            if (content != null) {
                string = content.getString();
            } else {
                string = str2;
            }
            if (C15526s.m79938b(messageTypeM12555of, document)) {
                str4 = string;
            } else {
                str4 = string;
            }
            content2 = msgData2.getContent();
            if (content2 != null) {
                string2 = content2.getString();
            } else {
                string2 = str2;
            }
            if (C15526s.m79938b(messageTypeM12555of, document)) {
                str5 = string2;
            } else {
                str5 = string2;
            }
            str6 = str2;
            arrayList3.add(new WxMessage(strMessageDisplayText, msgSeq, Integer.valueOf(type2), Integer.valueOf(type3), strOrEmpty2, strOrEmpty3, (Boolean) null, content8, newMsgId, strExtractSenderId, strExtractSenderDisplayName, (String) null, (String) null, messageKind3, str3, appMsgType3, appMsgTitle3, appMsgDescription3, redPacket3, transfer3, location3, str4, str5, msgData2.getCreateTime(), (String) null, (String) null, (String) null, (String) null, 251664448, (C15509j) null));
            i10 = 2;
        }
        return arrayList3;
    }

    public String toString() {
        return "MessageSyncResult(Code=" + this.Code + ", Success=" + this.Success + ", Message=" + this.Message + ", Data=" + this.Data + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<MessageSyncResult> serializer() {
            return MessageSyncResult$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public MessageSyncResult() {
        this((Integer) null, (Boolean) null, (String) null, (MessageSyncData) null, 15, (C15509j) null);
    }

    public MessageSyncResult(Integer num, Boolean bool, String str, MessageSyncData messageSyncData) {
        this.Code = num;
        this.Success = bool;
        this.Message = str;
        this.Data = messageSyncData;
    }

    public /* synthetic */ MessageSyncResult(Integer num, Boolean bool, String str, MessageSyncData messageSyncData, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : messageSyncData);
    }
}
