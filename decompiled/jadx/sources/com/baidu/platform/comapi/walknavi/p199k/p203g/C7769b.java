package com.baidu.platform.comapi.walknavi.p199k.p203g;

import android.app.Activity;
import android.content.res.XmlResourceParser;
import android.util.Log;
import com.baidu.mapapi.bikenavi.model.C3765a;
import com.baidu.mapapi.bikenavi.model.C3766b;
import com.baidu.mapapi.bikenavi.model.C3767c;
import com.baidu.mapapi.walknavi.model.C3924a;
import com.baidu.mapapi.walknavi.model.C3925b;
import com.baidu.mapapi.walknavi.model.C3926c;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.platform.comapi.bikenavi.widget.C7585b;
import com.baidu.platform.comapi.bikenavi.widget.ViewOnClickListenerC7584a;
import com.baidu.platform.comapi.walknavi.p199k.p202f.AbstractC7766b;
import com.baidu.platform.comapi.walknavi.p199k.p202f.C7767c;
import com.baidu.platform.comapi.walknavi.widget.C7781c;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.g.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7769b {

    /* JADX INFO: renamed from: a */
    private C3926c f37781a;

    /* JADX INFO: renamed from: b */
    private C3925b f37782b;

    /* JADX INFO: renamed from: c */
    private C3924a f37783c;

    /* JADX INFO: renamed from: d */
    private C3767c f37784d;

    /* JADX INFO: renamed from: e */
    private C3766b f37785e;

    /* JADX INFO: renamed from: f */
    private C3765a f37786f;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.g.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        static final C7769b f37787a = new C7769b();
    }

    private C7769b() {
        this.f37781a = null;
        this.f37782b = null;
        this.f37783c = null;
        this.f37784d = null;
        this.f37785e = null;
        this.f37786f = null;
    }

    /* JADX INFO: renamed from: b */
    private void m41755b(XmlPullParser xmlPullParser, int i10, int i11) {
        if (xmlPullParser == null || i10 < 0 || i11 != 5 || this.f37785e == null) {
            return;
        }
        if ("BMSDK_TEXT_SPEED".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37785e.m16570a(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_SPEED_UNIT".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37785e.m16572b(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m41756c(XmlPullParser xmlPullParser, int i10, int i11) {
        if (xmlPullParser == null || i10 < 0 || i11 != 4 || this.f37784d == null) {
            return;
        }
        if ("BMSDK_LAYOUT_GPS".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37784d.m16578c(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_IMAGE_BGUIDANCE_ICON".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37784d.m16580d(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_BGUIDANCE_TV".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37784d.m16582e(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_BGPS_WEAK".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37784d.m16576b(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_BGPS_HINT".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37784d.m16574a(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m41757d(XmlPullParser xmlPullParser, int i10, int i11) {
        if (xmlPullParser == null || i10 < 0 || i11 != 3 || this.f37783c == null) {
            return;
        }
        if ("BMSDK_LAYOUT_BOTSET_QUIT".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37783c.m17254a(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_IMAGE_QUIT_ICON".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37783c.m17258c(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_QUIT_TV".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37783c.m17260d(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_LOOKOVER".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37783c.m17256b(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_REMAIN_CONTENT".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37783c.m17262e(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
    }

    /* JADX INFO: renamed from: e */
    private void m41758e(XmlPullParser xmlPullParser, int i10, int i11) {
        if (xmlPullParser == null || i10 < 0 || i11 != 2 || this.f37782b == null) {
            return;
        }
        if ("BMSDK_LAYOUT_CALORIE".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37782b.m17268f(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_CALORIE_HINT".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37782b.m17263a(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_IMAGE_CALORIE_ICON".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37782b.m17264b(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_CONSUME_CALORIE_TIMES".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37782b.m17266d(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_LAYOUT_CALORIE_BTN".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37782b.m17267e(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_CALORIE_NUMBER".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37782b.m17265c(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_CALORIE_UNIT".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37782b.m17269g(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
    }

    /* JADX INFO: renamed from: f */
    private void m41759f(XmlPullParser xmlPullParser, int i10, int i11) {
        if (xmlPullParser == null || i10 < 0 || i11 != 1 || this.f37781a == null) {
            return;
        }
        if ("BMSDK_LAYOUT_GUIDE".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37781a.m17275f(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_LAYOUT_GUIDE".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37781a.m17274e(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), StyleAttr.NAME_BACKGROUND));
        }
        if ("BMSDK_IMAGE_IVICON".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37781a.m17273d(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_LAYOUT_GPS_WEAK".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37781a.m17272c(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_GUIDE_REMAIN".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37781a.m17276g(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_GUIDE".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37781a.m17277h(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_GPS_WEAK".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37781a.m17271b(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_GPS_HINT".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37781a.m17270a(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
    }

    /* JADX INFO: renamed from: g */
    private void m41760g(XmlPullParser xmlPullParser, int i10, int i11) {
        if (xmlPullParser == null || i10 <= 0) {
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            if (MapItem.KEY_CLICK_TAG.equals(xmlPullParser.getAttributeName(i12))) {
                switch (i11) {
                    case 1:
                        m41759f(xmlPullParser, i12, i11);
                        break;
                    case 2:
                        m41758e(xmlPullParser, i12, i11);
                        break;
                    case 3:
                        m41757d(xmlPullParser, i12, i11);
                        break;
                    case 4:
                        m41756c(xmlPullParser, i12, i11);
                        break;
                    case 5:
                        m41755b(xmlPullParser, i12, i11);
                        break;
                    case 6:
                        m41754a(xmlPullParser, i12, i11);
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m41762a(Activity activity, int i10, int i11, AbstractC7766b abstractC7766b) {
        m41753a(i10);
        if (activity == null) {
            Log.i("CustomWNaviView", "Current Activity is null");
            return false;
        }
        XmlResourceParser layout = activity.getResources().getLayout(i11);
        if (layout == null) {
            Log.i("CustomWNaviView", "Load parser layout resource failed.");
            return false;
        }
        try {
            for (int eventType = layout.getEventType(); eventType != 1; eventType = layout.next()) {
                if (eventType == 0) {
                    Log.i("CustomWNaviView", "START_DOCUMENT - " + layout.getName());
                } else if (eventType == 2) {
                    Log.i("CustomWNaviView", "START_TAG -- " + layout.getName());
                    m41760g(layout, layout.getAttributeCount(), i10);
                } else if (eventType == 3) {
                    Log.i("CustomWNaviView", "END_TAG --" + layout.getName());
                }
            }
            Log.i("CustomWNaviView", "END_DOCUMENT - " + layout.getName());
            m41761a(i10, abstractC7766b);
            return true;
        } catch (IOException e10) {
            e10.printStackTrace();
            Log.i("CustomWNaviView", "layout parser failed.");
            return false;
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
            Log.i("CustomWNaviView", "layout parser failed.");
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7769b m41752a() {
        return b.f37787a;
    }

    /* JADX INFO: renamed from: a */
    private void m41753a(int i10) {
        if (i10 <= 0) {
            return;
        }
        switch (i10) {
            case 1:
                this.f37781a = new C3926c();
                break;
            case 2:
                this.f37782b = new C3925b();
                break;
            case 3:
                this.f37783c = new C3924a();
                break;
            case 4:
                this.f37784d = new C3767c();
                break;
            case 5:
                this.f37785e = new C3766b();
                break;
            case 6:
                this.f37786f = new C3765a();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41761a(int i10, AbstractC7766b abstractC7766b) {
        if (i10 <= 0 || abstractC7766b == null) {
            return;
        }
        switch (i10) {
            case 1:
                ((C7781c) abstractC7766b).m41812a(this.f37781a);
                break;
            case 2:
                ((C7767c) abstractC7766b).m41732a(this.f37782b);
                break;
            case 3:
                ((C7767c) abstractC7766b).m41731a(this.f37783c);
                break;
            case 4:
                ((C7585b) abstractC7766b).m40356a(this.f37784d);
                break;
            case 5:
                ((ViewOnClickListenerC7584a) abstractC7766b).m40343a(this.f37785e);
                break;
            case 6:
                ((ViewOnClickListenerC7584a) abstractC7766b).m40342a(this.f37786f);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m41754a(XmlPullParser xmlPullParser, int i10, int i11) {
        if (xmlPullParser == null || i10 < 0 || i11 != 6 || this.f37786f == null) {
            return;
        }
        if ("BMSDK_IMAGE_QUIT_ICON".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37786f.m16568c(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_LOOKOVER".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37786f.m16566b(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
        if ("BMSDK_TEXT_REMAIN".equals(xmlPullParser.getAttributeValue(i10))) {
            this.f37786f.m16564a(xmlPullParser.getAttributeValue(xmlPullParser.getAttributeNamespace(i10), "id"));
        }
    }
}
