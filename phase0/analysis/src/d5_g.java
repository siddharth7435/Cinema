package d5;
public final class g extends android.os.AsyncTask {
    public final synthetic String a;
    public final synthetic d5.h b;

    public g(d5.h p1, String p2)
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
        d5.h v0 = this.b;
        String v1_6 = ((h6.h) g6.e.connect(this.a)).get().getElementsByTag("ARTICLE").iterator();
        while (v1_6.hasNext()) {
            flix.com.vision.models.VideoSource v2_12 = ((org.jsoup.nodes.b) v1_6.next()).getElementsByTag("A").first();
            if (v2_12 != null) {
                int v3_5 = v0.removeSpecialChars(v2_12.attr("title"));
                String v4_1 = new StringBuilder();
                v4_1.append(v0.removeSpecialChars(v0.a.getTitle()));
                v4_1.append(v0.a.year);
                String v4_2 = v4_1.toString();
                if (v3_5 != 0) {
                    if (!v3_5.toLowerCase().equals(v4_2.toLowerCase())) {
                        String v4_5 = java.util.Locale.ROOT;
                        int v3_6 = v3_5.toLowerCase(v4_5);
                        String v5_7 = new StringBuilder();
                        v5_7.append(v0.a.getTitle());
                        v5_7.append("hindi");
                        if (v3_6.contains(v0.removeSpecialChars(v5_7.toString()).toLowerCase(v4_5))) {
                        }
                    }
                    String v1_13 = v2_12.attr("href");
                    if ((v1_13 != null) && (!v1_13.startsWith("http"))) {
                        if (!v1_13.startsWith("/")) {
                            flix.com.vision.models.VideoSource v2_18 = new StringBuilder();
                            v2_18.append(v0.domain);
                            v2_18.append("/");
                            v2_18.append(v1_13);
                            v1_13 = v2_18.toString();
                        } else {
                            StringBuilder v8_7 = new StringBuilder();
                            v8_7.append(v0.domain);
                            v8_7.append(v1_13);
                            v1_13 = v8_7.toString();
                        }
                    }
                    StringBuilder v8_3 = ((h6.h) g6.e.connect(v1_13)).get().getElementsByTag("IFRAME").iterator();
                    while (v8_3.hasNext()) {
                        String v1_4 = ((org.jsoup.nodes.b) v8_3.next());
                        if (v1_4 != null) {
                            String v1_5 = v1_4.attr("src");
                            if ((v1_5 != null) && (!v1_5.isEmpty())) {
                                if (v1_5.startsWith("//")) {
                                    flix.com.vision.models.VideoSource v2_5 = new StringBuilder();
                                    v2_5.append("http:");
                                    v2_5.append(v1_5);
                                    v1_5 = v2_5.toString();
                                }
                                flix.com.vision.models.VideoSource v2_7 = new flix.com.vision.models.VideoSource();
                                v2_7.streamUrl = v1_5;
                                v2_7.external_link = 1;
                                v2_7.isHindi = 1;
                                v2_7.label = v0.checkLinkLabel(v1_5);
                                v0.addLink(v2_7);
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
