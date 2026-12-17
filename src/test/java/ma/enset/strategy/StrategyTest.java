package ma.enset.strategy;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StrategyTest {

    private PrintStream originalOut;
    private ByteArrayOutputStream capture;

    @BeforeEach
    void captureConsole() {
        originalOut = System.out;
        capture = new ByteArrayOutputStream();
        System.setOut(new PrintStream(capture, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restoreConsole() {
        System.setOut(originalOut);
    }

    private String sortie() {
        return capture.toString(StandardCharsets.UTF_8);
    }

    @Test
    void leContexteUtiliseLaStrategieParDefaut() {
        Context context = new Context();
        context.performOperation();
        assertTrue(sortie().contains("Default Strategy"));
    }

    @Test
    void leContexteDelegueALaStrategieInjectee() {
        Context context = new Context();
        context.setStrategy(new StrategyImpl1());
        context.performOperation();
        assertTrue(sortie().contains("Strategy 1"));

        context.setStrategy(new StrategyImpl2());
        context.performOperation();
        assertTrue(sortie().contains("Strategy 2"));
        assertTrue(context.getStrategy() instanceof StrategyImpl2);
    }

    @Test
    void setStrategyRefuseNull() {
        Context context = new Context();
        assertThrows(IllegalArgumentException.class, () -> context.setStrategy(null));
    }

    @Test
    void leRegistreChargeParReflexionEtMetEnCache() {
        StrategyRegistry registry = new StrategyRegistry();
        Strategy first = registry.resolve("ma.enset.strategy.StrategyImpl3");
        Strategy second = registry.resolve("ma.enset.strategy.StrategyImpl3");

        assertTrue(first instanceof StrategyImpl3);
        assertSame(first, second, "La deuxieme resolution doit provenir du cache");
        assertSame(first, registry.resolve("  ma.enset.strategy.StrategyImpl3  "));

        Strategy autre = registry.resolve("ma.enset.strategy.DefaultStrategy");
        assertNotSame(first, autre);
        assertTrue(autre instanceof DefaultStrategy);
    }

    @Test
    void leRegistreSignaleLesClassesInvalides() {
        StrategyRegistry registry = new StrategyRegistry();
        assertThrows(IllegalArgumentException.class, () -> registry.resolve(""));
        assertThrows(IllegalArgumentException.class, () -> registry.resolve("ma.enset.strategy.ClasseInexistante"));
        assertThrows(IllegalArgumentException.class,
                () -> registry.resolve("java.lang.String"));
    }

    @Test
    void toutesLesStrategiesSontInstanciablesParReflexion() {
        StrategyRegistry registry = new StrategyRegistry();
        for (String nom : new String[]{
                "ma.enset.strategy.DefaultStrategy",
                "ma.enset.strategy.StrategyImpl1",
                "ma.enset.strategy.StrategyImpl2",
                "ma.enset.strategy.StrategyImpl3"}) {
            Strategy strategy = registry.resolve(nom);
            assertDoesNotThrow(strategy::doOperation);
        }
    }
}
