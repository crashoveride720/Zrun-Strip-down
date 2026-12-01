package com.artillery.wechat.model;

import bo.InterfaceC2014e;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.io.StringReader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import okhttp3.internal.p524ws.WebSocketProtocol;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import p314eo.AbstractC13440k;
import p314eo.InterfaceC13435f;
import p508o6.C16666h;
import p666uo.AbstractC19127k;
import p666uo.C19128l;
import p666uo.C19138v;
import p666uo.InterfaceC19125i;
import p687vo.C19602a0;
import p687vo.C19604b0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20793l0;
import p765yn.C20795m0;
import p765yn.C20802q;
import p765yn.C20804s;
import to.C18912h;

/* JADX INFO: loaded from: classes.dex */
public final class WxMessageMetadataKt {

    /* JADX INFO: renamed from: com.artillery.wechat.model.WxMessageMetadataKt$descendants$1 */
    @InterfaceC13435f(m71960c = "com.artillery.wechat.model.WxMessageMetadataKt$descendants$1", m71961f = "WxMessageMetadata.kt", m71962l = {FAUEnum.PR_TRACK_FAILED, FAUEnum.PR_TRACK_ERROR}, m71963m = "invokeSuspend")
    public static final class C28621 extends AbstractC13440k implements InterfaceC16571p<AbstractC19127k<? super Element>, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ String $name;
        final /* synthetic */ Element $this_descendants;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28621(Element element, String str, InterfaceC2014e<? super C28621> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$this_descendants = element;
            this.$name = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C28621 c28621 = new C28621(this.$this_descendants, this.$name, interfaceC2014e);
            c28621.L$0 = obj;
            return c28621;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(AbstractC19127k<? super Element> abstractC19127k, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C28621) create(abstractC19127k, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0047 A[PHI: r1 r8
          0x0047: PHI (r1v5 java.util.Iterator) = (r1v3 java.util.Iterator), (r1v4 java.util.Iterator), (r1v10 java.util.Iterator) binds: [B:10:0x0036, B:19:0x0081, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]
          0x0047: PHI (r8v4 uo.k) = (r8v2 uo.k), (r8v3 uo.k), (r8v10 uo.k) binds: [B:10:0x0036, B:19:0x0081, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:13:0x004d  */
        /* JADX WARN: Code duplicated, block: B:15:0x005f  */
        /* JADX WARN: Code duplicated, block: B:18:0x006e A[PHI: r1 r4 r8
          0x006e: PHI (r1v4 java.util.Iterator) = (r1v5 java.util.Iterator), (r1v5 java.util.Iterator), (r1v8 java.util.Iterator) binds: [B:14:0x005d, B:16:0x006b, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]
          0x006e: PHI (r4v0 org.w3c.dom.Element) = (r4v5 org.w3c.dom.Element), (r4v5 org.w3c.dom.Element), (r4v8 org.w3c.dom.Element) binds: [B:14:0x005d, B:16:0x006b, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]
          0x006e: PHI (r8v3 uo.k) = (r8v4 uo.k), (r8v4 uo.k), (r8v7 uo.k) binds: [B:14:0x005d, B:16:0x006b, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0081 -> B:11:0x0047). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L36
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r7.L$1
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r4 = r7.L$0
                uo.k r4 = (p666uo.AbstractC19127k) r4
                p739xn.C20234p.m95621b(r8)
                r8 = r4
                goto L47
            L1b:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r8)
                r8 = 0
                return r8
            L22:
                java.lang.Object r1 = r7.L$2
                org.w3c.dom.Element r1 = (org.w3c.dom.Element) r1
                java.lang.Object r4 = r7.L$1
                java.util.Iterator r4 = (java.util.Iterator) r4
                java.lang.Object r5 = r7.L$0
                uo.k r5 = (p666uo.AbstractC19127k) r5
                p739xn.C20234p.m95621b(r8)
                r8 = r4
                r4 = r1
                r1 = r8
                r8 = r5
                goto L6e
            L36:
                p739xn.C20234p.m95621b(r8)
                java.lang.Object r8 = r7.L$0
                uo.k r8 = (p666uo.AbstractC19127k) r8
                org.w3c.dom.Element r1 = r7.$this_descendants
                java.util.List r1 = com.artillery.wechat.model.WxMessageMetadataKt.access$directChildren(r1)
                java.util.Iterator r1 = r1.iterator()
            L47:
                boolean r4 = r1.hasNext()
                if (r4 == 0) goto L84
                java.lang.Object r4 = r1.next()
                org.w3c.dom.Element r4 = (org.w3c.dom.Element) r4
                java.lang.String r5 = r4.getTagName()
                java.lang.String r6 = r7.$name
                boolean r5 = p687vo.C19606c0.m93815H(r5, r6, r3)
                if (r5 == 0) goto L6e
                r7.L$0 = r8
                r7.L$1 = r1
                r7.L$2 = r4
                r7.label = r3
                java.lang.Object r5 = r8.mo92569a(r4, r7)
                if (r5 != r0) goto L6e
                goto L83
            L6e:
                java.lang.String r5 = r7.$name
                uo.i r4 = com.artillery.wechat.model.WxMessageMetadataKt.access$descendants(r4, r5)
                r7.L$0 = r8
                r7.L$1 = r1
                r5 = 0
                r7.L$2 = r5
                r7.label = r2
                java.lang.Object r4 = r8.m92574c(r4, r7)
                if (r4 != r0) goto L47
            L83:
                return r0
            L84:
                xn.e0 r8 = p739xn.C20221e0.f100007a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artillery.wechat.model.WxMessageMetadataKt.C28621.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC19125i<Element> descendants(Element element, String str) {
        return C19128l.m92576b(new C28621(element, str, null));
    }

    private static final Element directChild(Element element, String str) {
        Object next;
        Iterator<T> it = directChildren(element).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (C19606c0.m93815H(((Element) next).getTagName(), str, true)) {
                return (Element) next;
            }
        }
        next = null;
        return (Element) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Element> directChildren(Element element) {
        List listM97716c = C20802q.m97716c();
        NodeList childNodes = element.getChildNodes();
        int length = childNodes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            Node nodeItem = childNodes.item(i10);
            if (nodeItem instanceof Element) {
                listM97716c.add(nodeItem);
            }
        }
        return C20802q.m97714a(listM97716c);
    }

    private static final String directText(Element element, String str) {
        String textContent;
        Element elementDirectChild = directChild(element, str);
        String string = (elementDirectChild == null || (textContent = elementDirectChild.getTextContent()) == null) ? null : C19614g0.m93920m1(textContent).toString();
        return string == null ? "" : string;
    }

    private static final String firstNonEmpty(String... strArr) {
        String str;
        String string;
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            str = null;
            if (i10 < length) {
                String str2 = strArr[i10];
                if (str2 != null && (string = C19614g0.m93920m1(str2).toString()) != null && string.length() > 0) {
                    str = string;
                }
                if (str != null) {
                    break;
                }
                i10++;
            } else {
                break;
            }
        }
        return str == null ? "" : str;
    }

    private static final Element parseMessageXml(String str) {
        Object objM95611b;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        int iM93919m0 = C19614g0.m93919m0(str2, "<msg", 0, false, 6, null);
        if (iM93919m0 < 0) {
            return null;
        }
        try {
            C20233o.a aVar = C20233o.f100018b;
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setNamespaceAware(false);
            documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
            try {
                documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th2));
            }
            try {
                documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th3) {
                C20233o.a aVar3 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th3));
            }
            try {
                documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th4) {
                C20233o.a aVar4 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th4));
            }
            try {
                documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th5) {
                C20233o.a aVar5 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th5));
            }
            objM95611b = C20233o.m95611b(documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(new StringReader(str2.substring(iM93919m0)))).getDocumentElement());
        } catch (Throwable th6) {
            C20233o.a aVar6 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th6));
        }
        return (Element) (C20233o.m95616g(objM95611b) ? null : objM95611b);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0244  */
    /* JADX WARN: Code duplicated, block: B:102:0x0269  */
    /* JADX WARN: Code duplicated, block: B:105:0x0273  */
    /* JADX WARN: Code duplicated, block: B:106:0x0276  */
    /* JADX WARN: Code duplicated, block: B:109:0x0281  */
    /* JADX WARN: Code duplicated, block: B:110:0x0284  */
    /* JADX WARN: Code duplicated, block: B:113:0x028f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0292  */
    /* JADX WARN: Code duplicated, block: B:117:0x029d  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:133:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:137:0x030a  */
    /* JADX WARN: Code duplicated, block: B:138:0x030d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0318  */
    /* JADX WARN: Code duplicated, block: B:142:0x031b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0326  */
    /* JADX WARN: Code duplicated, block: B:146:0x0329  */
    /* JADX WARN: Code duplicated, block: B:149:0x0334  */
    /* JADX WARN: Code duplicated, block: B:150:0x0337  */
    /* JADX WARN: Code duplicated, block: B:153:0x0342  */
    /* JADX WARN: Code duplicated, block: B:154:0x0345  */
    /* JADX WARN: Code duplicated, block: B:157:0x037b  */
    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:52:0x0136  */
    /* JADX WARN: Code duplicated, block: B:54:0x0146  */
    /* JADX WARN: Code duplicated, block: B:56:0x0156  */
    /* JADX WARN: Code duplicated, block: B:58:0x0164  */
    /* JADX WARN: Code duplicated, block: B:60:0x0174  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:97:0x0239  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final WxMessageMetadata parseWxMessageMetadata(MessageType messageType, String str) {
        String str2;
        String str3;
        Element messageXml;
        Element element;
        Integer numM93802v;
        String strDirectText;
        String strDirectText2;
        Element elementDirectChild;
        Map mapM97642h;
        String str4;
        WxRedPacketInfo wxRedPacketInfo;
        WxTransferInfo wxTransferInfo;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        List<Element> listDirectChildren;
        Element element2;
        Double dM93798s;
        double dDoubleValue;
        Double dM93798s2;
        messageType.getClass();
        String str30 = "appMessage";
        if (C15526s.m79938b(messageType, MessageType.Text.INSTANCE)) {
            str2 = TextBundle.TEXT_ENTRY;
        } else if (C15526s.m79938b(messageType, MessageType.Image.INSTANCE)) {
            str2 = "image";
        } else if (C15526s.m79938b(messageType, MessageType.Audio.INSTANCE)) {
            str2 = "voice";
        } else if (C15526s.m79938b(messageType, MessageType.Video.INSTANCE)) {
            str2 = "video";
        } else {
            if (!C15526s.m79938b(messageType, MessageType.AnimatedEmoticons.INSTANCE)) {
                if (C15526s.m79938b(messageType, MessageType.Location.INSTANCE)) {
                    str3 = "location";
                } else if (C15526s.m79938b(messageType, MessageType.Document.INSTANCE)) {
                    str3 = "appMessage";
                } else {
                    if (!C15526s.m79938b(messageType, MessageType.UNKNOWN.INSTANCE)) {
                        C16666h.m83504a();
                        return null;
                    }
                    str2 = NetworkUtil.NETWORK_CLASS_UNKNOWN;
                }
                if ((!C15526s.m79938b(messageType, MessageType.Document.INSTANCE) || C15526s.m79938b(messageType, MessageType.Location.INSTANCE)) && (messageXml = parseMessageXml(str)) != null) {
                    if (C15526s.m79938b(messageType, MessageType.Location.INSTANCE)) {
                        element2 = (Element) C19138v.m92594B(descendants(messageXml, "location"));
                        if (element2 == null) {
                            return new WxMessageMetadata(str3, null, null, null, null, null, null, null, 254, null);
                        }
                        String attribute = element2.getAttribute("x");
                        attribute.getClass();
                        dM93798s = C19602a0.m93798s(attribute);
                        if (dM93798s != null) {
                            return new WxMessageMetadata(str3, null, null, null, null, null, null, null, 254, null);
                        }
                        dDoubleValue = dM93798s.doubleValue();
                        String attribute2 = element2.getAttribute("y");
                        attribute2.getClass();
                        dM93798s2 = C19602a0.m93798s(attribute2);
                        if (dM93798s2 != null) {
                            return new WxMessageMetadata(str3, null, null, null, null, null, null, null, 254, null);
                        }
                        double dDoubleValue2 = dM93798s2.doubleValue();
                        String attribute3 = element2.getAttribute("scale");
                        attribute3.getClass();
                        Integer numM93802v2 = C19604b0.m93802v(attribute3);
                        int iIntValue = numM93802v2 != null ? numM93802v2.intValue() : 0;
                        String attribute4 = element2.getAttribute(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                        attribute4.getClass();
                        String attribute5 = element2.getAttribute(AnnotatedPrivateKey.LABEL);
                        attribute5.getClass();
                        String attribute6 = element2.getAttribute("poiid");
                        attribute6.getClass();
                        String attribute7 = element2.getAttribute("cityname");
                        attribute7.getClass();
                        return new WxMessageMetadata("location", null, null, null, null, null, null, new WxLocationInfo(dDoubleValue, dDoubleValue2, iIntValue, attribute4, attribute5, attribute6, attribute7), WebSocketProtocol.PAYLOAD_SHORT, null);
                    }
                    element = (Element) C19138v.m92594B(descendants(messageXml, "appmsg"));
                    if (element == null) {
                        return new WxMessageMetadata(str3, null, null, null, null, null, null, null, 254, null);
                    }
                    numM93802v = C19604b0.m93802v(directText(element, "type"));
                    strDirectText = directText(element, MessageBundle.TITLE_ENTRY);
                    strDirectText2 = directText(element, "des");
                    elementDirectChild = directChild(element, "wcpayinfo");
                    if (elementDirectChild != null || (listDirectChildren = directChildren(elementDirectChild)) == null) {
                        mapM97642h = null;
                    } else {
                        mapM97642h = new LinkedHashMap(C18912h.m91892d(C20793l0.m97638d(C20804s.m97735v(listDirectChildren, 10)), 16));
                        for (Element element3 : listDirectChildren) {
                            String tagName = element3.getTagName();
                            tagName.getClass();
                            String lowerCase = tagName.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            String textContent = element3.getTextContent();
                            textContent.getClass();
                            C20232n c20232nM95628a = C20238t.m95628a(lowerCase, C19614g0.m93920m1(textContent).toString());
                            mapM97642h.put(c20232nM95628a.m95608c(), c20232nM95628a.m95609d());
                        }
                    }
                    if (mapM97642h == null) {
                        mapM97642h = C20795m0.m97642h();
                    }
                    if ((numM93802v != null || numM93802v.intValue() != 6) && (numM93802v == null || numM93802v.intValue() != 74)) {
                        if (numM93802v != null && numM93802v.intValue() == 2000) {
                            str30 = "transfer";
                        } else if (numM93802v != null && numM93802v.intValue() == 2001) {
                            str30 = "redPacket";
                        }
                    }
                    if (C15526s.m79938b(str30, "document") || strDirectText.length() <= 0) {
                        str4 = null;
                    } else {
                        str4 = strDirectText;
                    }
                    if (C15526s.m79938b(str30, "redPacket")) {
                        String strFirstNonEmpty = firstNonEmpty(mapM97642h.get("receivertitle"), mapM97642h.get("sendertitle"), strDirectText2);
                        str17 = (String) mapM97642h.get("receivertitle");
                        if (str17 == null) {
                            str17 = "";
                        }
                        str18 = (String) mapM97642h.get("sendertitle");
                        if (str18 == null) {
                            str19 = "";
                        } else {
                            str19 = str18;
                        }
                        str20 = (String) mapM97642h.get("receiverdes");
                        if (str20 == null) {
                            str21 = "";
                        } else {
                            str21 = str20;
                        }
                        str22 = (String) mapM97642h.get("senderdes");
                        if (str22 == null) {
                            str23 = "";
                        } else {
                            str23 = str22;
                        }
                        str24 = (String) mapM97642h.get("scenetext");
                        if (str24 == null) {
                            str25 = "";
                        } else {
                            str25 = str24;
                        }
                        int intOrZero = toIntOrZero((String) mapM97642h.get("sceneid"));
                        int intOrZero2 = toIntOrZero((String) mapM97642h.get("innertype"));
                        str26 = (String) mapM97642h.get("paymsgid");
                        if (str26 == null) {
                            str27 = "";
                        } else {
                            str27 = str26;
                        }
                        str28 = (String) mapM97642h.get("nativeurl");
                        if (str28 == null) {
                            str29 = "";
                        } else {
                            str29 = str28;
                        }
                        wxRedPacketInfo = new WxRedPacketInfo(strDirectText, strFirstNonEmpty, str17, str19, str21, str23, str25, intOrZero, intOrZero2, str27, str29, toIntOrZero((String) mapM97642h.get("invalidtime")));
                    } else {
                        wxRedPacketInfo = null;
                    }
                    if (C15526s.m79938b(str30, "transfer")) {
                        str5 = (String) mapM97642h.get("feedesc");
                        if (str5 == null) {
                            str6 = "";
                        } else {
                            str6 = str5;
                        }
                        str7 = (String) mapM97642h.get("transcationid");
                        if (str7 == null) {
                            str8 = "";
                        } else {
                            str8 = str7;
                        }
                        str9 = (String) mapM97642h.get("transferid");
                        if (str9 == null) {
                            str10 = "";
                        } else {
                            str10 = str9;
                        }
                        str11 = (String) mapM97642h.get("pay_memo");
                        if (str11 == null) {
                            str12 = "";
                        } else {
                            str12 = str11;
                        }
                        str13 = (String) mapM97642h.get("receiver_username");
                        if (str13 == null) {
                            str14 = "";
                        } else {
                            str14 = str13;
                        }
                        str15 = (String) mapM97642h.get("payer_username");
                        if (str15 == null) {
                            str16 = "";
                        } else {
                            str16 = str15;
                        }
                        wxTransferInfo = new WxTransferInfo(strDirectText, str6, str8, str10, str12, str14, str16, toIntOrZero((String) mapM97642h.get("paysubtype")), toIntOrZero((String) mapM97642h.get("invalidtime")), toIntOrZero((String) mapM97642h.get("begintransfertime")), toIntOrZero((String) mapM97642h.get("effectivedate")));
                    } else {
                        wxTransferInfo = null;
                    }
                    return new WxMessageMetadata(str30, str4, numM93802v, strDirectText, strDirectText2, wxRedPacketInfo, wxTransferInfo, null, 128, null);
                }
                return new WxMessageMetadata(str3, null, null, null, null, null, null, null, 254, null);
            }
            str2 = "emoji";
        }
        str3 = str2;
        if (!C15526s.m79938b(messageType, MessageType.Document.INSTANCE)) {
        }
        if (C15526s.m79938b(messageType, MessageType.Location.INSTANCE)) {
            element2 = (Element) C19138v.m92594B(descendants(messageXml, "location"));
            if (element2 == null) {
                return new WxMessageMetadata(str3, null, null, null, null, null, null, null, 254, null);
            }
            String attribute8 = element2.getAttribute("x");
            attribute8.getClass();
            dM93798s = C19602a0.m93798s(attribute8);
            if (dM93798s != null) {
                return new WxMessageMetadata(str3, null, null, null, null, null, null, null, 254, null);
            }
            dDoubleValue = dM93798s.doubleValue();
            String attribute9 = element2.getAttribute("y");
            attribute9.getClass();
            dM93798s2 = C19602a0.m93798s(attribute9);
            if (dM93798s2 != null) {
                return new WxMessageMetadata(str3, null, null, null, null, null, null, null, 254, null);
            }
            double dDoubleValue3 = dM93798s2.doubleValue();
            String attribute10 = element2.getAttribute("scale");
            attribute10.getClass();
            Integer numM93802v3 = C19604b0.m93802v(attribute10);
            if (numM93802v3 != null) {
            }
            String attribute11 = element2.getAttribute(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
            attribute11.getClass();
            String attribute12 = element2.getAttribute(AnnotatedPrivateKey.LABEL);
            attribute12.getClass();
            String attribute13 = element2.getAttribute("poiid");
            attribute13.getClass();
            String attribute14 = element2.getAttribute("cityname");
            attribute14.getClass();
            return new WxMessageMetadata("location", null, null, null, null, null, null, new WxLocationInfo(dDoubleValue, dDoubleValue3, iIntValue, attribute11, attribute12, attribute13, attribute14), WebSocketProtocol.PAYLOAD_SHORT, null);
        }
        element = (Element) C19138v.m92594B(descendants(messageXml, "appmsg"));
        if (element == null) {
            return new WxMessageMetadata(str3, null, null, null, null, null, null, null, 254, null);
        }
        numM93802v = C19604b0.m93802v(directText(element, "type"));
        strDirectText = directText(element, MessageBundle.TITLE_ENTRY);
        strDirectText2 = directText(element, "des");
        elementDirectChild = directChild(element, "wcpayinfo");
        if (elementDirectChild != null) {
            mapM97642h = null;
        } else {
            mapM97642h = null;
        }
        if (mapM97642h == null) {
            mapM97642h = C20795m0.m97642h();
        }
        str30 = numM93802v != null ? "document" : "document";
        if (C15526s.m79938b(str30, "document")) {
            str4 = null;
        } else {
            str4 = null;
        }
        if (C15526s.m79938b(str30, "redPacket")) {
            String strFirstNonEmpty2 = firstNonEmpty(mapM97642h.get("receivertitle"), mapM97642h.get("sendertitle"), strDirectText2);
            str17 = (String) mapM97642h.get("receivertitle");
            if (str17 == null) {
                str17 = "";
            }
            str18 = (String) mapM97642h.get("sendertitle");
            if (str18 == null) {
                str19 = "";
            } else {
                str19 = str18;
            }
            str20 = (String) mapM97642h.get("receiverdes");
            if (str20 == null) {
                str21 = "";
            } else {
                str21 = str20;
            }
            str22 = (String) mapM97642h.get("senderdes");
            if (str22 == null) {
                str23 = "";
            } else {
                str23 = str22;
            }
            str24 = (String) mapM97642h.get("scenetext");
            if (str24 == null) {
                str25 = "";
            } else {
                str25 = str24;
            }
            int intOrZero3 = toIntOrZero((String) mapM97642h.get("sceneid"));
            int intOrZero4 = toIntOrZero((String) mapM97642h.get("innertype"));
            str26 = (String) mapM97642h.get("paymsgid");
            if (str26 == null) {
                str27 = "";
            } else {
                str27 = str26;
            }
            str28 = (String) mapM97642h.get("nativeurl");
            if (str28 == null) {
                str29 = "";
            } else {
                str29 = str28;
            }
            wxRedPacketInfo = new WxRedPacketInfo(strDirectText, strFirstNonEmpty2, str17, str19, str21, str23, str25, intOrZero3, intOrZero4, str27, str29, toIntOrZero((String) mapM97642h.get("invalidtime")));
        } else {
            wxRedPacketInfo = null;
        }
        if (C15526s.m79938b(str30, "transfer")) {
            str5 = (String) mapM97642h.get("feedesc");
            if (str5 == null) {
                str6 = "";
            } else {
                str6 = str5;
            }
            str7 = (String) mapM97642h.get("transcationid");
            if (str7 == null) {
                str8 = "";
            } else {
                str8 = str7;
            }
            str9 = (String) mapM97642h.get("transferid");
            if (str9 == null) {
                str10 = "";
            } else {
                str10 = str9;
            }
            str11 = (String) mapM97642h.get("pay_memo");
            if (str11 == null) {
                str12 = "";
            } else {
                str12 = str11;
            }
            str13 = (String) mapM97642h.get("receiver_username");
            if (str13 == null) {
                str14 = "";
            } else {
                str14 = str13;
            }
            str15 = (String) mapM97642h.get("payer_username");
            if (str15 == null) {
                str16 = "";
            } else {
                str16 = str15;
            }
            wxTransferInfo = new WxTransferInfo(strDirectText, str6, str8, str10, str12, str14, str16, toIntOrZero((String) mapM97642h.get("paysubtype")), toIntOrZero((String) mapM97642h.get("invalidtime")), toIntOrZero((String) mapM97642h.get("begintransfertime")), toIntOrZero((String) mapM97642h.get("effectivedate")));
        } else {
            wxTransferInfo = null;
        }
        return new WxMessageMetadata(str30, str4, numM93802v, strDirectText, strDirectText2, wxRedPacketInfo, wxTransferInfo, null, 128, null);
    }

    private static final int toIntOrZero(String str) {
        Integer numM93802v;
        if (str == null || (numM93802v = C19604b0.m93802v(str)) == null) {
            return 0;
        }
        return numM93802v.intValue();
    }
}
