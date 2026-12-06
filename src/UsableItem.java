public class UsableItem {
        private String name;
        private ItemType itemType; 
        private int amount; 
        private StatType stat; 
        //Constructor
        public UsableItem(String name, ItemType itemType, int amount, StatType stat){
//validators
            if(amount <=0){
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        
        if(itemType == ItemType.BUFF && stat == null){
            throw new IllegalArgumentException("Item Type must BUFF a stat.");
        }

            this.name = name;
            this.itemType = itemType;
            this.amount = amount;
            this.stat = stat;

        }
 //getters
        public String getName(){ 
            return name; 
        } 
        public ItemType getItemType(){
            return itemType;
        }
        //validators

        public void use(Character target){ 
            if (itemType == ItemType.HEAL){
                target.heal(amount);
            }
            if (itemType == ItemType.BUFF){
                target.increaseStat(stat, amount);
                System.out.println(stat + " went up by " + amount);
            }
        }
        public String toString(){ 
            if(itemType == ItemType.HEAL){
                return name + "(heals " + amount + "hp)";
            }else if (itemType == ItemType.BUFF){
                return name + "(+" + amount + stat;
            }
            return name;
        } 

        } 
