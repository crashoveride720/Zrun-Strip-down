package com.baidu.platform.comapi.bmsdk.xmlui;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes3.dex */
public class BmXmlParse {
    /* JADX INFO: renamed from: a */
    public static Document m40612a(byte[] bArr) {
        Document document = null;
        if (bArr == null || bArr.length < 10) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                try {
                    try {
                        try {
                            document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(byteArrayInputStream);
                            byteArrayInputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            byteArrayInputStream.close();
                        }
                    } catch (SAXException e11) {
                        e11.printStackTrace();
                        byteArrayInputStream.close();
                    }
                } catch (ParserConfigurationException e12) {
                    e12.printStackTrace();
                    byteArrayInputStream.close();
                }
            } catch (Throwable th2) {
                try {
                    byteArrayInputStream.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
                throw th2;
            }
        } catch (IOException e14) {
            e14.printStackTrace();
        }
        if (document != null) {
            m40613a(document.getDocumentElement());
        }
        return document;
    }

    private static native String nativeConvertRichText2Xml(String str);

    /* JADX INFO: renamed from: a */
    private static void m40613a(Node node) {
        while (node != null) {
            Node previousSibling = node.getPreviousSibling();
            if ("#text".equalsIgnoreCase(node.getNodeName())) {
                node.getParentNode().removeChild(node);
            } else {
                NodeList childNodes = node.getChildNodes();
                if (childNodes != null && childNodes.getLength() > 0) {
                    m40613a(node.getLastChild());
                }
            }
            node = previousSibling;
        }
    }
}
