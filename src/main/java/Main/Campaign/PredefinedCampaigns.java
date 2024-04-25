package Main.Campaign;

import Main.Level.Level;
import Main.Level.PredefinedLevels;

import java.util.ArrayList;
import java.util.List;

public class PredefinedCampaigns {
    public static List<Campaign> getPredefinedCampaigns () {
        List<Campaign> predefinedCampaigns = new ArrayList<>();

        predefinedCampaigns.add(createCampaign1());
        predefinedCampaigns.add(createCampaign2());
        predefinedCampaigns.add(createCampaign3());

        return predefinedCampaigns;
    }

    private static Campaign createCampaign1() {
        List<Level> levels1 = PredefinedLevels.getPredefinedLevels().subList(0, 3);
        return new Campaign(levels1, "Campaign 1");
    }

    private static Campaign createCampaign2() {
        List<Level> levels2 = PredefinedLevels.getPredefinedLevels().subList(3, 6);
        return new Campaign(levels2, "Campaign 2");
    }

    private static Campaign createCampaign3() {
        List<Level> levels3 = PredefinedLevels.getPredefinedLevels().subList(6, 9);
        return new Campaign(levels3, "Campaign 3");
    }
}

