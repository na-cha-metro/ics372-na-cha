# Design Log: Week 14
**Student:** Na Cha 
**Group:** 4
**Date:** 12/3/26

**Last week's feedback:** Not posted yet
**Where I used it:** Not posted yet

---

## Part 1: The Problem

> Tonight wasn't the activity you did. In two or three sentences, say what the problem actually was.

The problem tonight was implementing what is saved on a our shop, using serilization, and adapter to save data that is important if the shop crashes or goes out, so it can restore the previous state easier.

---

## Part 2: What We Ended With

> Describe what your group ended with, as of your group's last commit tonight, clearly enough that someone who wasn't in your room could rebuild it. Name the file it's in.

As of tonight, we ended up using serilization save to back up our saved records of inventory, ingredients, menu, and Record of completed orders. The file is in our src main, specifically `src/main/java/edu/metrostate/oodi/brewandbyte/shop/SerializedShopStore.java`. We also have the interface `src/main/java/edu/metrostate/oodi/brewandbyte/shop/ShopStore.java` for Serilization. 

---

## Part 3: One Decision That Moved or Held

> Take one decision you made alone in your sketch. Say what you chose and why it looked right at the time. Then say what happened to it tonight: what changed it, or what you heard and held against.

While my group did not particularly disagree, we all had similar thinking, I proposed that we save critical information for an object to be able to reconstruct itself in the saves. It looked right at the time, but I realized that some constructor objects can be missing if we only save certain fields like stock in inventory.

---

## Part 4: Argue the Other Side

> Take the option your group didn't choose and make its strongest case, fairly enough that someone who wanted it would recognize their own argument. Then say what beat it, or that nothing did.

Backing up the saves of customized items, not on the menu. Certain drinks customizations are similar or ordered by multiple customers that prefer the same customization. So at that point, shouldn't we add a certain check to see if its popular enough to be backed up as well? However, this is not very safe, as some items might be backed up along with the customized items that are not good enough to be on the menu when it returns to a previous save or loads.

---

## Part 5: What Could Break

> Name one specific thing in your design that could turn out wrong, the situation that would expose it, and what you'd need to see to find out.

Easily the data part. While we can assume it would save the data as expected, there is the issue of data corruption that the save() might throw or not be able to catch in `SerializedShopStore`. If we don't have good checks, that can be an issue, when returning to the saved state.
