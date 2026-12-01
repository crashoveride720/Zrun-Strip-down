package p357h1;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.C0721a;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: h1.g */
/* JADX INFO: loaded from: classes.dex */
public class C14093g {

    /* JADX INFO: renamed from: b */
    public static HashMap<String, Constructor<? extends AbstractC14090d>> f77743b;

    /* JADX INFO: renamed from: a */
    public HashMap<Integer, ArrayList<AbstractC14090d>> f77744a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends AbstractC14090d>> map = new HashMap<>();
        f77743b = map;
        try {
            map.put("KeyAttribute", C14091e.class.getConstructor(null));
            f77743b.put("KeyPosition", C14094h.class.getConstructor(null));
            f77743b.put("KeyCycle", C14092f.class.getConstructor(null));
            f77743b.put("KeyTimeCycle", C14096j.class.getConstructor(null));
            f77743b.put("KeyTrigger", C14097k.class.getConstructor(null));
        } catch (NoSuchMethodException e10) {
            Log.e("KeyFrames", "unable to load", e10);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C14093g(Context context, XmlPullParser xmlPullParser) {
        HashMap<String, C0721a> map;
        HashMap<String, C0721a> map2;
        AbstractC14090d c14096j;
        try {
            int eventType = xmlPullParser.getEventType();
            AbstractC14090d abstractC14090d = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (f77743b.containsKey(name)) {
                        switch (name.hashCode()) {
                            case -300573030:
                                if (!name.equals("KeyTimeCycle")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                c14096j = new C14096j();
                                c14096j.mo74086e(context, Xml.asAttributeSet(xmlPullParser));
                                m74166c(c14096j);
                                abstractC14090d = c14096j;
                                break;
                                break;
                            case -298435811:
                                if (!name.equals("KeyAttribute")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                c14096j = new C14091e();
                                c14096j.mo74086e(context, Xml.asAttributeSet(xmlPullParser));
                                m74166c(c14096j);
                                abstractC14090d = c14096j;
                                break;
                                break;
                            case 540053991:
                                if (!name.equals("KeyCycle")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                c14096j = new C14092f();
                                c14096j.mo74086e(context, Xml.asAttributeSet(xmlPullParser));
                                m74166c(c14096j);
                                abstractC14090d = c14096j;
                                break;
                                break;
                            case 1153397896:
                                if (!name.equals("KeyPosition")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                c14096j = new C14094h();
                                c14096j.mo74086e(context, Xml.asAttributeSet(xmlPullParser));
                                m74166c(c14096j);
                                abstractC14090d = c14096j;
                                break;
                                break;
                            case 1308496505:
                                if (!name.equals("KeyTrigger")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                c14096j = new C14097k();
                                c14096j.mo74086e(context, Xml.asAttributeSet(xmlPullParser));
                                m74166c(c14096j);
                                abstractC14090d = c14096j;
                                break;
                                break;
                            default:
                                throw new NullPointerException("Key " + name + " not found");
                        }
                    }
                    if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (abstractC14090d != null && (map2 = abstractC14090d.f77703e) != null) {
                            C0721a.m3538i(context, xmlPullParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && abstractC14090d != null && (map = abstractC14090d.f77703e) != null) {
                        C0721a.m3538i(context, xmlPullParser, map);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            Log.e("KeyFrames", "Error parsing XML resource", e10);
        } catch (XmlPullParserException e11) {
            Log.e("KeyFrames", "Error parsing XML resource", e11);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74164a(C14099m c14099m) {
        ArrayList<AbstractC14090d> arrayList = this.f77744a.get(-1);
        if (arrayList != null) {
            c14099m.m74242b(arrayList);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m74165b(C14099m c14099m) {
        ArrayList<AbstractC14090d> arrayList = this.f77744a.get(Integer.valueOf(c14099m.f77844c));
        if (arrayList != null) {
            c14099m.m74242b(arrayList);
        }
        ArrayList<AbstractC14090d> arrayList2 = this.f77744a.get(-1);
        if (arrayList2 != null) {
            for (AbstractC14090d abstractC14090d : arrayList2) {
                if (abstractC14090d.m74087f(((ConstraintLayout.C0718b) c14099m.f77843b.getLayoutParams()).f3356c0)) {
                    c14099m.m74241a(abstractC14090d);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m74166c(AbstractC14090d abstractC14090d) {
        if (!this.f77744a.containsKey(Integer.valueOf(abstractC14090d.f77700b))) {
            this.f77744a.put(Integer.valueOf(abstractC14090d.f77700b), new ArrayList<>());
        }
        ArrayList<AbstractC14090d> arrayList = this.f77744a.get(Integer.valueOf(abstractC14090d.f77700b));
        if (arrayList != null) {
            arrayList.add(abstractC14090d);
        }
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<AbstractC14090d> m74167d(int i10) {
        return this.f77744a.get(Integer.valueOf(i10));
    }

    public C14093g() {
    }
}
