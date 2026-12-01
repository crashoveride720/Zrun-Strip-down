package p278d8;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

/* JADX INFO: renamed from: d8.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13030g {

    /* JADX INFO: renamed from: a */
    public static final String f73496a = System.getProperty("line.separator");

    /* JADX INFO: renamed from: a */
    public static String m70185a(Throwable th2) {
        List listM70187c;
        ArrayList arrayList = new ArrayList();
        while (th2 != null && !arrayList.contains(th2)) {
            arrayList.add(th2);
            th2 = th2.getCause();
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        int i10 = size - 1;
        List listM70187c2 = m70187c((Throwable) arrayList.get(i10));
        while (true) {
            int i11 = size - 1;
            if (i11 < 0) {
                break;
            }
            if (i11 != 0) {
                listM70187c = m70187c((Throwable) arrayList.get(size - 2));
                m70186b(listM70187c2, listM70187c);
            } else {
                listM70187c = listM70187c2;
            }
            if (i11 == i10) {
                arrayList2.add(((Throwable) arrayList.get(i11)).toString());
            } else {
                arrayList2.add(" Caused by: " + ((Throwable) arrayList.get(i11)).toString());
            }
            arrayList2.addAll(listM70187c2);
            listM70187c2 = listM70187c;
            size = i11;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append(f73496a);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static void m70186b(List list, List list2) {
        int size = list.size() - 1;
        for (int size2 = list2.size() - 1; size >= 0 && size2 >= 0; size2--) {
            if (((String) list.get(size)).equals((String) list2.get(size2))) {
                list.remove(size);
            }
            size--;
        }
    }

    /* JADX INFO: renamed from: c */
    public static List m70187c(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        StringTokenizer stringTokenizer = new StringTokenizer(stringWriter.toString(), f73496a);
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf("at");
            if (iIndexOf != -1 && strNextToken.substring(0, iIndexOf).trim().isEmpty()) {
                arrayList.add(strNextToken);
                z10 = true;
            } else if (z10) {
                break;
            }
        }
        return arrayList;
    }
}
