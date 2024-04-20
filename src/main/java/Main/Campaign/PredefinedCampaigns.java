package Main.Campaign;

import Main.Level.Level;
import Main.Level.PredefinedLevels;

import java.util.ArrayList;
import java.util.List;

public class PredefinedCampaigns {
    private static final List<Campaign> predefinedCampaigns = new ArrayList<>();

    static {
        List<Level> levels1 = PredefinedLevels.getPredefinedLevels().subList(0, 3);
        Campaign campaign1 = new Campaign(levels1, "Campaign 1");
        predefinedCampaigns.add(campaign1);

        List<Level> levels2 = PredefinedLevels.getPredefinedLevels().subList(3, 6);
        Campaign campaign2 = new Campaign(levels2, "Campaign 2");
        predefinedCampaigns.add(campaign2);

        List<Level> levels3 = PredefinedLevels.getPredefinedLevels().subList(6, 9);
        Campaign campaign3 = new Campaign(levels3, "Campaign 3");
        predefinedCampaigns.add(campaign3);
    }

    public static List<Campaign> getPredefinedCampaigns () {
        return predefinedCampaigns;
    }

}

