package com.l1ghts.client.ui;

/** Translucent dark-violet glass palette (ARGB). */
public final class Theme {
	private Theme() {}

	public static final int OVERLAY = 0x7803000B;
	public static final int WINDOW = 0xD9161420;
	public static final int SIDEBAR = 0xA90D0B15;
	public static final int SURFACE = 0xA91C1928;
	public static final int SURFACE2 = 0xB3242033;
	public static final int SURFACE3 = 0xC02F2842;
	public static final int BORDER = 0x887F6AA8;
	public static final int ACCENT = 0xFF9B6CFF;
	public static final int ACCENT_HI = 0xFFC7A8FF;
	public static final int ACCENT_DIM = 0x705D3A91;
	public static final int TEXT = 0xFFF7F3FF;
	public static final int MUTED = 0xFFB4AFC3;
	public static final int FAINT = 0xFF817A91;
	public static final int GREEN = 0xFF61E6B2;
	public static final int RED = 0xFFFF7D91;
	public static final int AMBER = 0xFFFFD477;
	public static final int DOT_RED = 0xFFFF6961;
	public static final int DOT_YELLOW = 0xFFFFC44F;
	public static final int DOT_GREEN = 0xFF42D878;

	public static int withAlpha(int argb, int alpha) {
		return (alpha << 24) | (argb & 0x00FFFFFF);
	}

	public static int ratingColor(String label) {
		return switch (label) {
			case "STRONG BUY" -> GREEN;
			case "BUY" -> 0xFF9AEBC0;
			case "HOLD" -> AMBER;
			case "SELL" -> 0xFFFFAB72;
			case "AVOID" -> RED;
			default -> MUTED;
		};
	}

	public static int signColor(double v) {
		return Double.isNaN(v) ? MUTED : v > 0 ? GREEN : v < 0 ? RED : TEXT;
	}
}
