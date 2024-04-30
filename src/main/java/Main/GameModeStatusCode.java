package Main;

public enum GameModeStatusCode {
    RandomLevelCompleted,
    RandomLevelFailed,
    CampaignModeFailed,
    CampaignLevelFailed,
    CampaignLevelSolved,
    CampaignModeCompleted,
    SpecificLevelCompleted,
    SpecificLevelFailed, SandboxLevelCompleted, SandboxLevelFailed;

    @Override
    public String toString() {
        String name = super.toString();
        StringBuilder formattedName = new StringBuilder();

        for (int i = 0; i < name.length(); i++) {
            char currentChar = name.charAt(i);
            if (i > 0 && Character.isUpperCase(currentChar)) {
                formattedName.append(" ");
            }
            formattedName.append(currentChar);
        }

        return formattedName.toString();
    }

}
