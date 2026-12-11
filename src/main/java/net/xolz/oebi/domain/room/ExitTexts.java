package net.xolz.oebi.domain.room;

public record ExitTexts(String leave, String arrive, String self) {
    public static ExitTexts defaults() {
        return new ExitTexts(
                "{who} leaves through the {exit}.",
                "{who} arrives through the {exit}.",
                "I go through the {exit}."
        );
    }
}
