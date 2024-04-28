package Main.Campaign;

import Main.Level.Level;
import Main.Level.PredefinedLevels;

import java.util.ArrayList;
import java.util.List;

public class PredefinedCampaigns {
    public static List<Campaign> getPredefinedCampaigns () {
        List<Campaign> predefinedCampaigns = new ArrayList<>();

        predefinedCampaigns.add(createCampaign5());
        predefinedCampaigns.add(createCampaign1());
        predefinedCampaigns.add(createCampaign2());
        predefinedCampaigns.add(createCampaign3());
        predefinedCampaigns.add(createCampaign4());

        return predefinedCampaigns;
    }

    private static Campaign createCampaign1() {
        List<Level> levels1 = PredefinedLevels.getPredefinedLevels().subList(0, 4);
        return new Campaign(levels1, "Easy Campaign");
    }

    private static Campaign createCampaign2() {
        List<Level> levels2 = PredefinedLevels.getPredefinedLevels().subList(4, 8);
        return new Campaign(levels2, "Intermediate Campaign");
    }

    private static Campaign createCampaign3() {
        List<Level> levels3 = PredefinedLevels.getPredefinedLevels().subList(8, 13);
        return new Campaign(levels3, "Advanced Campaign");
    }

    private static Campaign createCampaign4() {
        List<Level> levels3 = PredefinedLevels.getPredefinedLevels().subList(13, 15);
        return new Campaign(levels3, "Expert Campaign");
    }

    private static Campaign createCampaign5() {
        List<Level> levels3 = PredefinedLevels.getPredefinedLevels();
        return new Campaign(levels3, "Full Campaign");
    }
}

