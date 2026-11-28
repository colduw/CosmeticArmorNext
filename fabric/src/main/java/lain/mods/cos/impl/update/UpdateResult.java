package lain.mods.cos.impl.update;

public class UpdateResult {
    private final VerStates verStates;
    private final String latestVersion;
    private final String recommendedVersion;
    private final String currentVersion;

    public UpdateResult(VerStates verStates, String latestVersion, String recommendedVersion, String currentVersion) {
        this.verStates = verStates;
        this.latestVersion = latestVersion;
        this.recommendedVersion = recommendedVersion;
        this.currentVersion = currentVersion;
    }

    public VerStates verStates() {
        return verStates;
    }

    public String latestVersion() {
        return latestVersion;
    }

    public String recommendedVersion() {
        return recommendedVersion;
    }

    public String currentVersion() {
        return currentVersion;
    }
}
