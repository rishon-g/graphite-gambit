package Screens;

import Game.GdxGame;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class MenuButtonTest {

    @BeforeAll
    static void testMode() {
        GdxGame.setTestMode();
    }

    @Test
    void testClickRunsActionOnlyWhenEnabled() {
        AtomicInteger clicks = new AtomicInteger();

        new MenuButton("Start", 0, 0, 1, false, clicks::incrementAndGet).click();
        new MenuButton("Locked", 0, 0, 1, true, clicks::incrementAndGet).click();
        new MenuButton("No action", 0, 0, 1, false, null).click();

        assertEquals(1, clicks.get(), "only the enabled button with an action should run it");
    }
}
