package support;

import shop.Cart;

/** PicoContainer shares one scenario-scoped state object between glue classes. */
public class World {
    public Cart cart = new Cart();
    public RuntimeException caughtException;

    public void reset() {
        cart = new Cart();
        caughtException = null;
    }
}
