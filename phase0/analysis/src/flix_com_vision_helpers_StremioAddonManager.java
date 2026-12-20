package flix.com.vision.helpers;
public abstract class StremioAddonManager {

    public static java.util.ArrayList a()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(new flix.com.vision.models.StremioAddon("torrentio", "Torrentio", "The most popular Stremio Addon. Provides cached torrents from many providers.", "0.0.14", "https://torrentio.strem.fun/static/favicon.ico", "https://torrentio.strem.fun/manifest.json", 0, 0));
        v0_1.add(new flix.com.vision.models.StremioAddon("annatar", "Annatar", "Provides streams for movies and series from various torrent trackers.", "2.1.2", "https://annatar.elfhosted.com/static/favicon.ico", "https://annatar.elfhosted.com/manifest.json", 0, 0));
        v0_1.add(new flix.com.vision.models.StremioAddon("knightcrawler", "KnightCrawler", "Provides torrent streams from Torrentio\'s internal engine via ElfHosted.", "1.0.0", "https://knightcrawler.elfhosted.com/static/favicon.ico", "https://knightcrawler.elfhosted.com/manifest.json", 0, 0));
        return v0_1;
    }

    public static java.util.List getActiveAddons()
    {
        java.util.Iterator v0_0 = flix.com.vision.helpers.StremioAddonManager.getAddons();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v0_1 = v0_0.iterator();
        while (v0_1.hasNext()) {
            flix.com.vision.models.StremioAddon v2_1 = ((flix.com.vision.models.StremioAddon) v0_1.next());
            if (v2_1.isActive) {
                v1_1.add(v2_1);
            }
        }
        return v1_1;
    }

    public static java.util.List getAddons()
    {
        if ((flix.com.vision.App.getInstance() != null) && (flix.com.vision.App.getInstance().s != null)) {
            java.util.ArrayList v0_1 = flix.com.vision.App.getInstance().s.getString("stremio_addons", 0);
            if ((v0_1 != null) && (!v0_1.isEmpty())) {
                try {
                    java.util.ArrayList v0_3 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_1, new flix.com.vision.helpers.StremioAddonManager$1().getType()));
                } catch (java.util.ArrayList v0_4) {
                    v0_4.printStackTrace();
                    return flix.com.vision.helpers.StremioAddonManager.a();
                }
                if (v0_3 != null) {
                    if (!v0_3.isEmpty()) {
                        return v0_3;
                    } else {
                    }
                }
                return flix.com.vision.helpers.StremioAddonManager.a();
            } else {
                return flix.com.vision.helpers.StremioAddonManager.a();
            }
        } else {
            return flix.com.vision.helpers.StremioAddonManager.a();
        }
    }

    public static void removeAddon(String p3)
    {
        java.util.List v0 = flix.com.vision.helpers.StremioAddonManager.getAddons();
        int v1 = 0;
        while (v1 < v0.size()) {
            if (!((flix.com.vision.models.StremioAddon) v0.get(v1)).id.equals(p3)) {
                v1++;
            } else {
                v0.remove(v1);
                break;
            }
        }
        flix.com.vision.helpers.StremioAddonManager.saveAddons(v0);
        return;
    }

    public static void saveAddons(java.util.List p2)
    {
        if ((flix.com.vision.App.getInstance() != null) && (flix.com.vision.App.getInstance().s != null)) {
            String v2_1 = new com.google.gson.Gson().toJson(p2);
            flix.com.vision.App.getInstance().s.edit().putString("stremio_addons", v2_1).apply();
            e5.q.pushStremioAddons(v2_1);
        }
        return;
    }

    public static void updateAddon(flix.com.vision.models.StremioAddon p4)
    {
        java.util.List v0 = flix.com.vision.helpers.StremioAddonManager.getAddons();
        int v1 = 0;
        while (v1 < v0.size()) {
            if ((!((flix.com.vision.models.StremioAddon) v0.get(v1)).id.equals(p4.id)) && (!((flix.com.vision.models.StremioAddon) v0.get(v1)).manifestUrl.equals(p4.manifestUrl))) {
                v1++;
            } else {
                v0.set(v1, p4);
            }
            flix.com.vision.helpers.StremioAddonManager.saveAddons(v0);
            return;
        }
        v0.add(p4);
        flix.com.vision.helpers.StremioAddonManager.saveAddons(v0);
        return;
    }
}
