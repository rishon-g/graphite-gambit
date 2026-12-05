package Objects;

import Entities.Player;
import Game.GdxGame;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import utils.GameTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ExitPointTest extends GameTest {

    private Player mockPlayer;

    @BeforeEach
    public void setUp() {
        mockPlayer = mock(Player.class);
    }

    @Test
    public void testConstructor_InitializesScale() {
        ExitPoint exit = new ExitPoint(mockWorld);

        // make sure scale is correct
        assertEquals(ExitPoint.DEFAULT_WIDTH, exit.transform.size.x, "incorrect default width");
        assertEquals(ExitPoint.DEFAULT_HEIGHT, exit.transform.size.y, "incorrect default height");
    }

    @Test
    public void testPlayerCollide_TriggersWinAndDies() {
        ExitPoint exit = new ExitPoint(mockWorld);
        assertFalse(exit.dead, "exit point should start alive");

        exit.playerCollide(mockPlayer);
        // player should win
        verify(mockWorld, times(1)).winGame();

        // should successfully mark itself for garbage collection
        assertTrue(exit.dead, "Exit point should mark itself dead after being collected");
    }

    @Test
    public void testUpdateInternal_DoesNothing() {
        ExitPoint exit = new ExitPoint(mockWorld);
        float initialX = exit.transform.position.x;
        float initialY = exit.transform.position.y;

        exit.updateInternal(0.1f);

        // verify the object is completely static
        assertEquals(initialX, exit.transform.position.x, "exitpoint should not move");
        assertEquals(initialY, exit.transform.position.y, "exitpoint should not move");
    }

    @Test
    public void testRender_DrawsTrophyWhiteTintedAtWorldUnitScale() {
        ExitPoint exit = new ExitPoint(mockWorld);
        exit.transform.setPosition(512, 640);
        SpriteBatch batch = mock(SpriteBatch.class);

        exit.render(batch, 0.1f);

        verify(batch).setColor(Color.WHITE);
        verify(batch).draw(any(Texture.class), eq(512 * GdxGame.UNIT_SCALE), eq(640 * GdxGame.UNIT_SCALE),
                eq(ExitPoint.DEFAULT_WIDTH * GdxGame.UNIT_SCALE), eq(ExitPoint.DEFAULT_HEIGHT * GdxGame.UNIT_SCALE));
    }
}
