package Main;

import Main.Level.Level;
import Main.Level.PredefinedLevels;

import java.util.ArrayList;
import java.util.List;

public class PredefinedCampaigns {
    private static final List<Campaign> predefinedCampaigns = new ArrayList<>();

    static {
        predefinedCampaigns.add(new Campaign(PredefinedLevels.getPredefinedLevels().subList(0,3)));
        predefinedCampaigns.add(new Campaign(PredefinedLevels.getPredefinedLevels()));
    }

    public static List<Campaign> getPredefinedCampaigns () {
        return predefinedCampaigns;
    }
}

