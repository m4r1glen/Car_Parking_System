public enum SpotStatus {
    AVAILABLE('A'),
    OCCUPIED('O'),
    RESERVED('R'),
    MAINTENANCE('M');

    private final char symbol;

    SpotStatus(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }
}
