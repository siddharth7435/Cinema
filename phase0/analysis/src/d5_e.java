package d5;
public final class e extends android.os.AsyncTask {
    public final synthetic String a;
    public final synthetic d5.f b;

    public e(d5.f p1, String p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public bridge synthetic Object doInBackground(Object[] p1)
    {
        return this.doInBackground(((Void[]) p1));
    }

    public varargs String doInBackground(Void[] p10)
    {
        d5.f v2 = this.b;
        java.util.Iterator v3_1 = ((h6.h) g6.e.connect(this.a)).get().getElementsByClass("cont_display").iterator();
        while (v3_1.hasNext()) {
            String v4_5 = ((org.jsoup.nodes.b) v3_1.next()).getElementsByTag("A").first();
            if (v4_5 != null) {
                String v5_4 = v2.removeSpecialChars(v4_5.attr("title"));
                String v6_1 = new StringBuilder();
                v6_1.append(v2.removeSpecialChars(v2.a.getTitle()));
                v6_1.append(v2.a.year);
                String v6_2 = v6_1.toString();
                if ((v5_4 != null) && (v5_4.toLowerCase().contains(v6_2.toLowerCase()))) {
                    String v4_6 = v4_5.attr("href");
                    if ((v4_6 != null) && (!v4_6.startsWith("http"))) {
                        if (!v4_6.startsWith("/")) {
                            String v5_11 = new StringBuilder();
                            v5_11.append(v2.domain);
                            v5_11.append("/");
                            v5_11.append(v4_6);
                            v4_6 = v5_11.toString();
                        } else {
                            String v5_13 = new StringBuilder();
                            v5_13.append(v2.domain);
                            v5_13.append(v4_6);
                            v4_6 = v5_13.toString();
                        }
                    }
                    String v4_11 = ((h6.h) g6.e.connect(v4_6)).get().getElementsByTag("A").iterator();
                    while (v4_11.hasNext()) {
                        String v5_16 = ((org.jsoup.nodes.b) v4_11.next());
                        if (v2.removeSpecialChars(v5_16.text()).contains(v6_2)) {
                            String v5_0 = v5_16.attr("href");
                            if ((v5_0 != null) && (!v5_0.isEmpty())) {
                                if (v5_0.startsWith("//")) {
                                    flix.com.vision.models.VideoSource v7_4 = new StringBuilder();
                                    v7_4.append("http:");
                                    v7_4.append(v5_0);
                                    v5_0 = v7_4.toString();
                                }
                                flix.com.vision.models.VideoSource v7_6 = new flix.com.vision.models.VideoSource();
                                v7_6.streamUrl = v5_0;
                                v7_6.external_link = 1;
                                v7_6.label = v2.checkLinkLabel(v5_0);
                                v7_6.isHindi = 1;
                                v2.addLink(v7_6);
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
