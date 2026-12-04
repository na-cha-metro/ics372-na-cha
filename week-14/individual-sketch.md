# Individual Sketch Week 14
**Student:** Na Cha
**Date:** 12/3/2026

---

## 1. Tonight's Prompt

# Week 14: Individual Sketch
### ICS372 | Object-Oriented Design and Implementation

**20 minutes, alone.** Commit to `week-14/individual-sketch.md`.

## Checklist

Check every box before you commit. **10 points.**

- [X] Step 1 has (a), (b) and (c), each in the shape the step shows, and a sentence saying why under (a) and under (b) **(4 pts)**
- [X] Step 2 has every class you added or changed, in Java, in one code block **(4 pts)**
- [X] Section 2 of the template says what you're least sure of **(2 pts)**
- [X] Committed to `week-14/individual-sketch.md` **(required: nothing is graded without it)**

---

Tonight you start from code somebody else wrote. The case is below. Read it whole before you start: the five facts about Java's serialization, every class, the test, and the requirements at the end.

The case is the shop's model from Week 13's lecture, plus a way to save it. What's new is `implements Serializable` and `serialVersionUID` in four classes, and `save`, `load`, `write` and `read` at the bottom of `Shop`. The application calls `shop.save(folder)` when it closes and `Shop.load(folder)` when it opens, and uses the shop that `load` returns until it closes again. The counter shows `shop.availableItems()`.

Copy steps 1 and 2 into **section 1 of your sketch file** and put your work directly under each step.

**Step 1: Run the case.** Here is everything that happens to the shop over three days. Nothing else happens to it.

- **Tuesday.** A shop is built with espresso (100) and oat milk (40) in stock, and the manager adds the Oat Latte: $5.25, made with espresso and oat milk. At closing, the application calls `shop.save(folder)`.
- **Wednesday.** At opening, the application calls `Shop.load(folder)`. A barista marks oat milk out, which calls `shop.markOut("oat milk")`. At closing, the application calls `shop.save(folder)`.
- **Wednesday night.** A programmer renames the field `priceInCents` in `MenuItem` to `basePriceInCents`, using IntelliJ's Rename, which fixes every line that uses it. Nothing else changes. Everything compiles, and the case's test still passes.
- **Thursday.** At opening, the application calls `Shop.load(folder)`.

Answer (a), (b) and (c), each under its letter, in exactly these shapes. Replace `yes or no` with one of them and `N` with a number.

(a) On Wednesday, after oat milk is marked out:

```
Oat Latte on the counter Wednesday: no
Oat milk objects after loading: 2
```
Oak is out, so only Latte, but still 2 objects.

Under it, one sentence saying why.

(b) On Thursday, after loading:

```
Oat Latte's price on Thursday: $0
The price rule ran while loading: no
```
Because cents is 0.

Under it, one sentence saying why. The price rule is the `if` in `MenuItem.setPriceInCents`.

(c) A class knows the shop is saved if it has any line that's there only because the shop gets saved.

```
Classes in model that know the shop is saved: 5 of 5
```
Ingredient, Inventory, Menu, MenuItem, Shop

Under it, their names, separated by commas.

**Step 2: Your fix.** Change the case so that after loading, each ingredient is one object; Thursday's Oat Latte is $5.25, rename and all; and loading keeps the rule that a price must be more than zero.

Write every class you added or changed in Java, in one code block. Any approach you can make work is fine. If you're not sure your idea compiles, write it anyway and put a comment on the line you're unsure of.

```java
package edu.metrostate.oodi.brewandbyte.model;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Shop {
    private final Menu menu;
    private final Inventory inventory;

    public Shop(Menu menu, Inventory inventory) {
        this.menu = menu;
        this.inventory = inventory;
    }

    public void addMenuItem(String name, int priceInCents, List<String> ingredientNames) {
        List<Ingredient> recipe = new ArrayList<>();

        //ingredient one obj
        // though I am not quite sure where exactly I need
        // to implement this in the classes
        // but there is such a case where the quantity is 0
        // and ingredients are duped
        for (String n : ingredientNames) {
            inventory.add(new Ingredient(n, 0) );
        }
        //

        for (String ingredientName : ingredientNames) {
            recipe.add(inventory.get(ingredientName));
        }
        menu.add(new MenuItem(name, priceInCents, recipe));
    }

    public void changePrice(String name, int priceInCents) {
        menu.get(name).setPriceInCents(priceInCents);
    }

    public void markOut(String ingredientName) {
        inventory.get(ingredientName).markOut();
    }

    public List<MenuItem> menuItems() {
        return menu.getItems();
    }

    public List<MenuItem> availableItems() {
        return menu.availableItems();
    }

    public void save(Path folder) throws IOException {
        write(menu, folder.resolve("menu.ser"));
        write(inventory, folder.resolve("inventory.ser"));
    }

    public static Shop load(Path folder) throws IOException, ClassNotFoundException {
        Menu menu = (Menu) read(folder.resolve("menu.ser"));
        Inventory inventory = (Inventory) read(folder.resolve("inventory.ser"));
        return new Shop(menu, inventory);
    }

    private static void write(Object object, Path file) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
            out.writeObject(object);
        }
    }

    private static Object read(Path file) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            return in.readObject();
        }
    }
}

```


**Section 2 of the template: what you're not sure about.** Name the part of your fix you're least sure would work, and what would show you.

**Do step 1 first, and quickly.** Step 2 is the one that matters, and a rough fix you can explain is worth more than a perfect step 1.

---

## How Java's Serialization Works

The case saves with Java's built-in serialization: `ObjectOutputStream.writeObject` saves an object to a file, and `ObjectInputStream.readObject` builds it back. These five facts are all you need for step 1.

1. `writeObject(x)` saves `x`, every object `x`'s fields refer to, every object those refer to, and so on. Every class it reaches must implement `Serializable`, an interface with no methods, or saving throws `NotSerializableException`.
2. Each field is saved as its name and its value. Fields marked `static` or `transient` aren't saved.
3. Inside one file, an object that's reached twice is saved once, and comes back as one object. Objects saved to two different files come back as two different objects, even if they started as one.
4. `readObject()` builds each object without running any of its constructors or methods. Each field gets the saved value with the same name. A field with no saved value of that name gets `0`, `false` or `null`.
5. `serialVersionUID` is a class's version number. While it stays the same, a file saved before the class changed still loads, as fact 4 says. If it changes, loading throws `InvalidClassException` and nothing in that file loads.

---

## The Case

Money is in whole cents, so $5.25 is `525`. The case compiles, and its test passes. Package and import lines are left out.

**`src/main/.../model/Ingredient.java`**

```java
public class Ingredient implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String name;
    private int quantity;

    public Ingredient(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public boolean isOut() { return quantity == 0; }
    public void markOut() { quantity = 0; }

    public void restock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("A restock must add something.");
        }
        quantity += amount;
    }
}
```

**`src/main/.../model/Inventory.java`**

```java
public class Inventory implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Map<String, Ingredient> ingredients = new HashMap<>();

    public void add(Ingredient ingredient) {
        ingredients.put(ingredient.getName(), ingredient);
    }

    public Ingredient get(String name) {
        Ingredient ingredient = ingredients.get(name);
        if (ingredient == null) {
            throw new IllegalArgumentException("We don't stock " + name + ".");
        }
        return ingredient;
    }
}
```

**`src/main/.../model/MenuItem.java`**

```java
public class MenuItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String name;
    private int priceInCents;
    private final List<Ingredient> ingredients;

    public MenuItem(String name, int priceInCents, List<Ingredient> ingredients) {
        this.name = name;
        setPriceInCents(priceInCents);
        this.ingredients = List.copyOf(ingredients);
    }

    public String getName() { return name; }
    public int getPriceInCents() { return priceInCents; }

    public void setPriceInCents(int priceInCents) {
        if (priceInCents <= 0) {
            throw new IllegalArgumentException("The price must be more than zero.");
        }
        this.priceInCents = priceInCents;
    }

    public boolean isAvailable() {
        for (Ingredient ingredient : ingredients) {
            if (ingredient.isOut()) {
                return false;
            }
        }
        return true;
    }
}
```

**`src/main/.../model/Menu.java`**

```java
public class Menu implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<MenuItem> items = new ArrayList<>();

    public void add(MenuItem item) {
        if (find(item.getName()) != null) {
            throw new IllegalArgumentException(item.getName() + " is already on the menu.");
        }
        items.add(item);
    }

    public MenuItem get(String name) {
        MenuItem item = find(name);
        if (item == null) {
            throw new IllegalArgumentException(name + " isn't on the menu.");
        }
        return item;
    }

    public List<MenuItem> getItems() {
        return List.copyOf(items);
    }

    public List<MenuItem> availableItems() {
        List<MenuItem> available = new ArrayList<>();
        for (MenuItem item : items) {
            if (item.isAvailable()) {
                available.add(item);
            }
        }
        return available;
    }

    private MenuItem find(String name) {
        for (MenuItem item : items) {
            if (item.getName().equals(name)) {
                return item;
            }
        }
        return null;
    }
}
```

**`src/main/.../model/Shop.java`**

```java
public class Shop {
    private final Menu menu;
    private final Inventory inventory;

    public Shop(Menu menu, Inventory inventory) {
        this.menu = menu;
        this.inventory = inventory;
    }

    public void addMenuItem(String name, int priceInCents, List<String> ingredientNames) {
        List<Ingredient> recipe = new ArrayList<>();
        for (String ingredientName : ingredientNames) {
            recipe.add(inventory.get(ingredientName));
        }
        menu.add(new MenuItem(name, priceInCents, recipe));
    }

    public void changePrice(String name, int priceInCents) {
        menu.get(name).setPriceInCents(priceInCents);
    }

    public void markOut(String ingredientName) {
        inventory.get(ingredientName).markOut();
    }

    public List<MenuItem> menuItems() {
        return menu.getItems();
    }

    public List<MenuItem> availableItems() {
        return menu.availableItems();
    }

    public void save(Path folder) throws IOException {
        write(menu, folder.resolve("menu.ser"));
        write(inventory, folder.resolve("inventory.ser"));
    }

    public static Shop load(Path folder) throws IOException, ClassNotFoundException {
        Menu menu = (Menu) read(folder.resolve("menu.ser"));
        Inventory inventory = (Inventory) read(folder.resolve("inventory.ser"));
        return new Shop(menu, inventory);
    }

    private static void write(Object object, Path file) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
            out.writeObject(object);
        }
    }

    private static Object read(Path file) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            return in.readObject();
        }
    }
}
```

**`src/test/.../model/SaveTest.java`**

```java
class SaveTest {
    @Test
    void theMenuComesBackAfterASave(@TempDir Path folder) throws Exception {
        Inventory inventory = new Inventory();
        inventory.add(new Ingredient("espresso", 100));
        inventory.add(new Ingredient("oat milk", 40));
        Shop shop = new Shop(new Menu(), inventory);
        shop.addMenuItem("Oat Latte", 525, List.of("espresso", "oat milk"));

        shop.save(folder);
        Shop loaded = Shop.load(folder);

        assertEquals(1, loaded.menuItems().size());
        assertEquals(525, loaded.menuItems().get(0).getPriceInCents());
    }
}
```

**The requirements**

- **1.3** Nothing should ever get lost. If the power goes out I need everything back when it comes on.
- **3.6** If we're out of something the barista needs to be able to tell the system, so it stops showing up on the menu.
- **4.2** A manager can add a menu item, change the price of one, or take one off the menu.


---

## 2. What I'm Not Sure About

I am not sure about the step 2 implementation to make the ingredient objects. As I used a loop and new ingredients with given ingredient list names. Possible dupe ingredients and 0 quantities.

---

**Commit this file before group discussion begins.**