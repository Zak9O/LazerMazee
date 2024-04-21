package View;

import Main.Campaign.Campaign;

public class GameState {
    private Campaign campaign;

    public GameState() { }

    public Campaign getCampaign() {
        return campaign;
    }

    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }

    public void resetCampaign() {
        campaign = null;
    }

}