package com.gildedrose;

public class Item {

    public String name;

    public int sellIn;

    public int quality;

    public Item(String name, int sellIn, int quality) {
        this.name = name;
        this.sellIn = sellIn;
        this.quality = quality;
    }

   @Override
   public String toString() {
        return this.name + ", " + this.sellIn + ", " + this.quality;
    }

}

abstract class ShelfItem{
         protected final Item item;
         ShelfItem (Item item) {this.item = item;}
         static final int MAX_QUALITY = 50;
         static final int MIN_QUALITY = 0;
        
         static final String AGED_BRIE = "Aged Brie";
         static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
         static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
         static final String CONJURED = "Conjured";

    
    
         static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
         static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;
         abstract void updateQuality();
    boolean hasPassedSellByDate(Item item) {
        return item.sellIn <= 0;

    }

     void increaseQuality(Item item, int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

     void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(MIN_QUALITY, item.quality - amount);
    }
}


class AgedBrie extends ShelfItem {
    AgedBrie(Item item) { super(item); }
    protected void updateQuality() { increaseQuality(hasPassedSellByDate() ? 2 : 1); }
}

