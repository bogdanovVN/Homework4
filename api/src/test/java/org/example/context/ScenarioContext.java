package org.example.context;

import io.cucumber.spring.ScenarioScope;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@ScenarioScope
public class ScenarioContext {

    private final Map<String, Object> context = new HashMap<>();

    public void setContext(String key, Object value) {
        context.put(key, value);
    }

    public Object getContext(String key) {
        return context.get(key);
    }

    /**
     * Returns the value stored under {@code key} cast to {@code type}.
     *
     * @throws IllegalStateException if nothing is stored under the key
     *                               or the stored value has a different type
     */
    public <T> T getContext(String key, Class<T> type) {
        Object value = context.get(key);
        if (value == null) {
            throw new IllegalStateException(
                    "No value found in scenario context for key '%s'".formatted(key));
        }
        if (!type.isInstance(value)) {
            throw new IllegalStateException(
                    "Value for key '%s' is of type %s, expected %s"
                            .formatted(key, value.getClass().getName(), type.getName()));
        }
        return type.cast(value);
    }

    public boolean hasContext(String key) {
        return context.containsKey(key);
    }

    public void removeContext(String key) {
        context.remove(key);
    }

    public void clear() {
        context.clear();
    }
}
