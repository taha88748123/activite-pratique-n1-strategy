package ma.enset.strategy;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/**
 * Charge une implementation de Strategy a partir de son nom complet de classe
 * (reflexion) et met en cache les instances creees.
 *
 * Les strategies etant sans etat, une seule instance par classe suffit :
 * le cache joue le role d'un registre de quasi-singletons / flyweights.
 */
public class StrategyRegistry {

    private final Map<String, Strategy> cache = new HashMap<>();

    public Strategy resolve(String className) {
        if (className == null || className.isBlank()) {
            throw new IllegalArgumentException("Le nom de classe est obligatoire");
        }
        String name = className.trim();

        Strategy cached = cache.get(name);
        if (cached != null) {
            return cached;
        }

        try {
            Class<?> clazz = Class.forName(name);
            if (!Strategy.class.isAssignableFrom(clazz)) {
                throw new IllegalArgumentException(
                        name + " n'implemente pas l'interface " + Strategy.class.getName());
            }
            Constructor<?> constructor = clazz.getConstructor();
            Strategy strategy = (Strategy) constructor.newInstance();
            cache.put(name, strategy);
            return strategy;
        } catch (ClassNotFoundException e) {
            throw new IllegalArgumentException("Classe introuvable : " + name, e);
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException(
                    name + " doit posseder un constructeur public sans argument", e);
        } catch (ReflectiveOperationException e) {
            throw new IllegalArgumentException("Impossible d'instancier " + name + " : " + e.getMessage(), e);
        }
    }

    public int size() {
        return cache.size();
    }
}
