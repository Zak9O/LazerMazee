package Main.Verifier;

public enum VerificationStatusCode {
    NoLaserPiece, Ok, LaserOutOfBounds, NotAllTokensHit, NotAllTargetsHit, LaserCrashedIntoPiece;
    public boolean isOk() {
        return this == Ok;
    }

    @Override
    public String toString() {
        if (super.toString().equals("Ok")) {
            return "I am amazed!";
        }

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
