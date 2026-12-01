package com.baidu.platform.comapi.bmsdk.xmlui;

import android.graphics.Color;
import android.text.TextUtils;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmFrameLayout;
import com.baidu.platform.comapi.bmsdk.p173ui.BmGroupUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmHorizontalLayout;
import com.baidu.platform.comapi.bmsdk.p173ui.BmImageUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmLabelUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmRichView;
import com.baidu.platform.comapi.bmsdk.p173ui.BmVerticalLayout;
import com.baidu.platform.comapi.bmsdk.style.BmGuessResource;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.tts.client.SpeechSynthesizer;
import org.bouncycastle.i18n.TextBundle;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* JADX INFO: renamed from: com.baidu.platform.comapi.bmsdk.xmlui.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7598a {
    /* JADX INFO: renamed from: a */
    private void m40616a(BmBaseUI bmBaseUI, String str, String str2) {
        if ("name".equals(str)) {
            bmBaseUI.setName(str2);
            return;
        }
        if (MapItem.KEY_CLICK_TAG.equals(str)) {
            bmBaseUI.setTag(str2);
            return;
        }
        if ("bkImage".equals(str)) {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            bmBaseUI.m40581a(new BmGuessResource(str2));
            return;
        }
        int i10 = 0;
        if ("bkColor".equals(str)) {
            if (str2.charAt(0) == '#') {
                bmBaseUI.m40583b(Color.parseColor(str2));
                return;
            } else {
                bmBaseUI.m40583b(Integer.parseInt(str2));
                return;
            }
        }
        if ("bkColorL".equals(str)) {
            if (str2.charAt(0) == '#') {
                bmBaseUI.m40585c(Color.parseColor(str2));
                return;
            } else {
                bmBaseUI.m40585c(Integer.parseInt(str2));
                return;
            }
        }
        if ("bkColorR".equals(str)) {
            if (str2.charAt(0) == '#') {
                bmBaseUI.m40586d(Color.parseColor(str2));
                return;
            } else {
                bmBaseUI.m40586d(Integer.parseInt(str2));
                return;
            }
        }
        if ("width".equals(str)) {
            if ("auto".equals(str2)) {
                bmBaseUI.m40591i(-2);
                return;
            } else {
                bmBaseUI.m40591i(Integer.parseInt(str2));
                return;
            }
        }
        if ("height".equals(str)) {
            if ("auto".equals(str2)) {
                bmBaseUI.m40588f(-2);
                return;
            } else {
                bmBaseUI.m40588f(Integer.parseInt(str2));
                return;
            }
        }
        if ("clickAction".equals(str)) {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            bmBaseUI.m40578a(str2);
            bmBaseUI.m40582a(true);
            return;
        }
        if ("padding".equals(str)) {
            String[] strArrSplit = str2.split(SystemInfoUtil.COMMA);
            if (strArrSplit == null || strArrSplit.length != 4) {
                return;
            }
            bmBaseUI.m40584b(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
            return;
        }
        if ("margin".equals(str)) {
            String[] strArrSplit2 = str2.split(SystemInfoUtil.COMMA);
            if (strArrSplit2 == null || strArrSplit2.length != 4) {
                return;
            }
            bmBaseUI.m40580a(Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1]), Integer.parseInt(strArrSplit2[2]), Integer.parseInt(strArrSplit2[3]));
            return;
        }
        if ("visibility".equals(str)) {
            if (MapBundleKey.MapObjKey.OBJ_SL_VISI.equals(str2)) {
                bmBaseUI.m40590h(1);
                return;
            } else if ("gone".equals(str2)) {
                bmBaseUI.m40590h(4);
                return;
            } else {
                if ("invisible".equals(str2)) {
                    bmBaseUI.m40590h(1);
                    return;
                }
                return;
            }
        }
        if ("vcenterInparent".equals(str)) {
            if (SpeechSynthesizer.PARAM_OPEN_UPLOG.equals(str2)) {
                bmBaseUI.m40587e(32);
                return;
            }
            return;
        }
        if ("layoutWeight".equals(str)) {
            bmBaseUI.m40589g(Integer.parseInt(str2));
            return;
        }
        if (!"alignParent".equals(str)) {
            "trim".equals(str);
            return;
        }
        String[] strArrSplit3 = str2.split("\\|");
        if (strArrSplit3 != null && strArrSplit3.length > 0) {
            int length = strArrSplit3.length;
            int i11 = 0;
            while (i10 < length) {
                String str3 = strArrSplit3[i10];
                if (str3.contains("left")) {
                    i11 |= 1;
                } else if (str3.contains("right")) {
                    i11 |= 4;
                } else if (str3.contains("top")) {
                    i11 |= 2;
                } else if (str3.contains("bottom")) {
                    i11 |= 8;
                } else if (str3.contains("hcenter")) {
                    i11 |= 16;
                } else if (str3.contains("vcenter")) {
                    i11 |= 32;
                } else if (str3.contains("center")) {
                    i11 |= 48;
                }
                i10++;
            }
            i10 = i11;
        }
        bmBaseUI.m40579a(i10);
    }

    /* JADX INFO: renamed from: b */
    private BmHorizontalLayout m40622b(Node node) {
        BmHorizontalLayout bmHorizontalLayout = new BmHorizontalLayout();
        if (node.getAttributes() != null) {
            m40618a(bmHorizontalLayout, node);
        }
        return bmHorizontalLayout;
    }

    /* JADX INFO: renamed from: c */
    private BmImageUI m40623c(Node node) {
        BmImageUI bmImageUI = new BmImageUI();
        if (node.getAttributes() != null) {
            m40619a(bmImageUI, node);
        }
        return bmImageUI;
    }

    /* JADX INFO: renamed from: d */
    private BmLabelUI m40624d(Node node) {
        BmLabelUI bmLabelUI = new BmLabelUI();
        if (node.getAttributes() != null) {
            m40620a(bmLabelUI, node);
        }
        return bmLabelUI;
    }

    /* JADX INFO: renamed from: e */
    private BmVerticalLayout m40625e(Node node) {
        BmVerticalLayout bmVerticalLayout = new BmVerticalLayout();
        if (node.getAttributes() != null) {
            m40621a(bmVerticalLayout, node);
        }
        return bmVerticalLayout;
    }

    /* JADX INFO: renamed from: f */
    public final BmBaseUI m40628f(Node node) {
        String nodeName = node.getNodeName();
        nodeName.getClass();
        switch (nodeName) {
            case "VerticalLayout":
                return m40625e(node);
            case "Label":
                return m40624d(node);
            case "ImageView":
                return m40623c(node);
            case "FrameLayout":
                return m40615a(node);
            case "HorizontalLayout":
                return m40622b(node);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public BmBaseUI m40627b(Document document) {
        if (document != null) {
            return m40614a(document.getDocumentElement(), (BmGroupUI) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private BmBaseUI m40614a(Node node, BmGroupUI bmGroupUI) {
        BmBaseUI bmBaseUI = null;
        if (node == null) {
            return null;
        }
        for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            BmBaseUI bmBaseUIM40628f = m40628f(firstChild);
            if (bmBaseUIM40628f != null) {
                if (firstChild.hasChildNodes()) {
                    m40614a(firstChild, (BmGroupUI) bmBaseUIM40628f);
                }
                if ((bmGroupUI == null || bmGroupUI.m40592a(bmBaseUIM40628f)) && bmBaseUI == null) {
                    bmBaseUI = bmBaseUIM40628f;
                }
            }
        }
        return bmBaseUI;
    }

    /* JADX INFO: renamed from: a */
    private BmFrameLayout m40615a(Node node) {
        BmFrameLayout bmFrameLayout = new BmFrameLayout();
        if (node.getAttributes() != null) {
            m40617a(bmFrameLayout, node);
        }
        return bmFrameLayout;
    }

    /* JADX INFO: renamed from: a */
    public BmRichView m40626a(Document document) {
        BmBaseUI bmBaseUIM40627b = m40627b(document);
        if (bmBaseUIM40627b == null) {
            return null;
        }
        BmRichView bmRichView = new BmRichView();
        bmRichView.m40606a(bmBaseUIM40627b);
        return bmRichView;
    }

    /* JADX INFO: renamed from: a */
    private void m40620a(BmLabelUI bmLabelUI, Node node) {
        NamedNodeMap attributes = node.getAttributes();
        int length = attributes.getLength();
        BmTextStyle bmTextStyle = new BmTextStyle();
        for (int i10 = 0; i10 < length; i10++) {
            Node nodeItem = attributes.item(i10);
            String nodeName = nodeItem.getNodeName();
            String nodeValue = nodeItem.getNodeValue();
            if (!TextUtils.isEmpty(nodeName) && !TextUtils.isEmpty(nodeValue)) {
                if (TextBundle.TEXT_ENTRY.equals(nodeName)) {
                    bmLabelUI.m40599b(nodeValue);
                } else if ("maxLines".equals(nodeName)) {
                    bmLabelUI.m40600j(Integer.parseInt(nodeValue));
                } else if ("fontSize".equals(nodeName)) {
                    bmTextStyle.m40563e(Integer.parseInt(nodeValue));
                } else if ("fontOption".equals(nodeName)) {
                    if ("normal".equals(nodeValue)) {
                        bmTextStyle.m40561c(0);
                    } else if ("bold".equals(nodeValue)) {
                        bmTextStyle.m40561c(1);
                    } else if ("italic".equals(nodeValue)) {
                        bmTextStyle.m40561c(2);
                    }
                } else if (StyleAttr.NAME_TEXT_COLOR.equals(nodeName)) {
                    if (nodeValue.charAt(0) == '#') {
                        bmTextStyle.m40562d(Color.parseColor(nodeValue));
                    } else {
                        bmTextStyle.m40562d(Integer.parseInt(nodeValue));
                    }
                } else if ("borderColor".equals(nodeName)) {
                    if (nodeValue.charAt(0) == '#') {
                        bmTextStyle.m40559a(Color.parseColor(nodeValue));
                    } else {
                        bmTextStyle.m40559a(Integer.parseInt(nodeValue));
                    }
                } else if ("borderWidth".equals(nodeName)) {
                    bmTextStyle.m40560b(Integer.parseInt(nodeValue));
                } else if ("gravity".equals(nodeName)) {
                    if ("left".equals(nodeValue)) {
                        bmLabelUI.m40587e(1);
                    } else if ("right".equals(nodeValue)) {
                        bmLabelUI.m40587e(4);
                    } else if ("hcenter".equals(nodeValue)) {
                        bmLabelUI.m40587e(16);
                    } else if ("top".equals(nodeValue)) {
                        bmLabelUI.m40587e(2);
                    } else if ("bottom".equals(nodeValue)) {
                        bmLabelUI.m40587e(8);
                    } else if ("vcenter".equals(nodeValue)) {
                        bmLabelUI.m40587e(32);
                    } else if ("bottom|hcenter".equals(nodeValue)) {
                        bmLabelUI.m40587e(24);
                    } else if ("center".equals(nodeValue)) {
                        bmLabelUI.m40587e(48);
                    }
                } else {
                    m40616a(bmLabelUI, nodeName, nodeValue);
                }
            }
        }
        bmLabelUI.m40597a(bmTextStyle);
    }

    /* JADX INFO: renamed from: a */
    private void m40619a(BmImageUI bmImageUI, Node node) {
        NamedNodeMap attributes = node.getAttributes();
        int length = attributes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            Node nodeItem = attributes.item(i10);
            String nodeName = nodeItem.getNodeName();
            String nodeValue = nodeItem.getNodeValue();
            if (!TextUtils.isEmpty(nodeName) && !TextUtils.isEmpty(nodeValue)) {
                if ("frImage".equals(nodeName)) {
                    if (!TextUtils.isEmpty(nodeValue)) {
                        bmImageUI.m40594b(new BmGuessResource(nodeValue));
                    }
                } else if ("mask".equals(nodeName)) {
                    if (!TextUtils.isEmpty(nodeValue)) {
                        bmImageUI.m40595c(new BmGuessResource(nodeValue));
                    }
                } else {
                    m40616a(bmImageUI, nodeName, nodeValue);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40621a(BmVerticalLayout bmVerticalLayout, Node node) {
        NamedNodeMap attributes = node.getAttributes();
        int length = attributes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            Node nodeItem = attributes.item(i10);
            String nodeName = nodeItem.getNodeName();
            String nodeValue = nodeItem.getNodeValue();
            if (!TextUtils.isEmpty(nodeName) && !TextUtils.isEmpty(nodeValue)) {
                if (!"gravity".equals(nodeName) && !"childhalign".equals(nodeName)) {
                    m40616a(bmVerticalLayout, nodeName, nodeValue);
                } else if ("left".equals(nodeValue)) {
                    bmVerticalLayout.m40587e(1);
                } else if ("right".equals(nodeValue)) {
                    bmVerticalLayout.m40587e(4);
                } else if ("hcenter".equals(nodeValue)) {
                    bmVerticalLayout.m40587e(16);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40618a(BmHorizontalLayout bmHorizontalLayout, Node node) {
        NamedNodeMap attributes = node.getAttributes();
        int length = attributes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            Node nodeItem = attributes.item(i10);
            String nodeName = nodeItem.getNodeName();
            String nodeValue = nodeItem.getNodeValue();
            if (!TextUtils.isEmpty(nodeName) && !TextUtils.isEmpty(nodeValue)) {
                if (!"gravity".equals(nodeName) && !"childvalign".equals(nodeName)) {
                    m40616a(bmHorizontalLayout, nodeName, nodeValue);
                } else if ("top".equals(nodeValue)) {
                    bmHorizontalLayout.m40587e(2);
                } else if ("bottom".equals(nodeValue)) {
                    bmHorizontalLayout.m40587e(8);
                } else if ("vcenter".equals(nodeValue)) {
                    bmHorizontalLayout.m40587e(32);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40617a(BmFrameLayout bmFrameLayout, Node node) {
        NamedNodeMap attributes = node.getAttributes();
        int length = attributes.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            Node nodeItem = attributes.item(i10);
            String nodeName = nodeItem.getNodeName();
            String nodeValue = nodeItem.getNodeValue();
            if (!TextUtils.isEmpty(nodeName) && !TextUtils.isEmpty(nodeValue)) {
                if (!"gravity".equals(nodeName) && !"childalign".equals(nodeName)) {
                    m40616a(bmFrameLayout, nodeName, nodeValue);
                } else if ("left".equals(nodeValue)) {
                    bmFrameLayout.m40587e(1);
                } else if ("right".equals(nodeValue)) {
                    bmFrameLayout.m40587e(4);
                } else if ("center".equals(nodeValue)) {
                    bmFrameLayout.m40587e(48);
                } else if ("hcenter".equals(nodeValue)) {
                    bmFrameLayout.m40587e(16);
                } else if ("top".equals(nodeValue)) {
                    bmFrameLayout.m40587e(2);
                } else if ("bottom".equals(nodeValue)) {
                    bmFrameLayout.m40587e(8);
                } else if ("vcenter".equals(nodeValue)) {
                    bmFrameLayout.m40587e(32);
                } else if ("bottom|hcenter".equals(nodeValue)) {
                    bmFrameLayout.m40587e(24);
                }
            }
        }
    }
}
