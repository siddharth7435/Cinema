package d5;
public final class c extends android.os.AsyncTask {
    public final synthetic String a;
    public final synthetic d5.d b;

    public c(d5.d p1, String p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public bridge synthetic Object doInBackground(Object[] p1)
    {
        return this.doInBackground(((Void[]) p1));
    }

    public varargs String doInBackground(Void[] p8)
    {
        d5.d v0 = this.b;
        String v1_2 = ((h6.h) g6.e.connect(this.a)).get().getElementsByClass("ml-item").iterator();
        while (v1_2.hasNext()) {
            flix.com.vision.models.VideoSource v2_11 = ((org.jsoup.nodes.b) v1_2.next()).getElementsByTag("A").first();
            if (v2_11 != null) {
                int v3_5 = v0.removeSpecialChars(v2_11.attr("oldtitle"));
                String v4_1 = new StringBuilder();
                v4_1.append(v0.removeSpecialChars(v0.a.getTitle()));
                v4_1.append(v0.a.year);
                v4_1.append("hindi");
                String v4_2 = v4_1.toString();
                if (v3_5 != 0) {
                    if (!v3_5.toLowerCase().equals(v4_2.toLowerCase())) {
                        if (v3_5.equalsIgnoreCase(v4_2)) {
                        }
                    }
                    java.util.Iterator v8_3;
                    String v1_8 = v2_11.attr("href");
                    if (!v1_8.startsWith("/")) {
                        flix.com.vision.models.VideoSource v2_14 = new StringBuilder();
                        v2_14.append(v0.domain);
                        v2_14.append("/");
                        v2_14.append(v1_8);
                        v8_3 = v2_14.toString();
                    } else {
                        java.util.Iterator v8_5 = new StringBuilder();
                        v8_5.append(v0.domain);
                        v8_5.append(v1_8);
                        v8_3 = v8_5.toString();
                    }
                    java.util.Iterator v8_10 = ((h6.h) g6.e.connect(v8_3)).get().getElementsByClass("movieplay").iterator();
                    while (v8_10.hasNext()) {
                        String v1_15 = ((org.jsoup.nodes.b) v8_10.next()).getElementsByTag("IFRAME").first();
                        if (v1_15 != null) {
                            String v1_1 = v1_15.attr("src");
                            if ((v1_1 != null) && (!v1_1.isEmpty())) {
                                if (v1_1.startsWith("//")) {
                                    flix.com.vision.models.VideoSource v2_4 = new StringBuilder();
                                    v2_4.append("http:");
                                    v2_4.append(v1_1);
                                    v1_1 = v2_4.toString();
                                }
                                flix.com.vision.models.VideoSource v2_6 = new flix.com.vision.models.VideoSource();
                                v2_6.streamUrl = v1_1;
                                v2_6.external_link = 1;
                                v2_6.isHindi = 1;
                                v2_6.label = v0.checkLinkLabel(v1_1);
                                v0.addLink(v2_6);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public bridge synthetic void onPostExecute(Object p1)
    {
        this.onPostExecute(((String) p1));
        return;
    }

    public void onPostExecute(String p1)
    {
        super.onPostExecute(p1);
        return;
    }
}
